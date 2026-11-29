// default package

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ek0 {
    public final Context a;

    public ek0(Context context, byte b) {
        switch (b) {
            case 1:
                context.getClass();
                this.a = context;
                break;
            default:
                this.a = context.getApplicationContext();
                break;
        }
    }

    public static r33 a(ek0 ek0Var, Object obj) {
        if (obj.equals("androidx.credentials.TYPE_CLEAR_RESTORE_CREDENTIAL")) {
            return ek0Var.b();
        }
        if (obj instanceof sw4) {
            Iterator it = ((sw4) obj).a.iterator();
            while (it.hasNext()) {
                if (((q33) it.next()) instanceof uw4) {
                    return ek0Var.b();
                }
            }
        }
        Context context = ek0Var.a;
        context.getClass();
        if (context.getPackageManager().hasSystemFeature("android.software.leanback") || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            return ek0Var.b();
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            f43 f43Var = new f43(context);
            f43 f43Var2 = f43Var.isAvailableOnDevice() ? f43Var : null;
            return f43Var2 == null ? ek0Var.b() : f43Var2;
        }
        if (i <= 33) {
            return ek0Var.b();
        }
        return null;
    }

    public final r33 b() {
        String string;
        Context context = this.a;
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), op7.P1);
        ArrayList arrayList = new ArrayList();
        ServiceInfo[] serviceInfoArr = packageInfo.services;
        if (serviceInfoArr != null) {
            for (ServiceInfo serviceInfo : serviceInfoArr) {
                Bundle bundle = serviceInfo.metaData;
                if (bundle != null && (string = bundle.getString("androidx.credentials.CREDENTIAL_PROVIDER_KEY")) != null) {
                    arrayList.add(string);
                }
            }
        }
        List k = zm2.k(arrayList);
        if (k.isEmpty()) {
            return null;
        }
        Iterator it = k.iterator();
        r33 r33Var = null;
        while (it.hasNext()) {
            try {
                Object newInstance = Class.forName((String) it.next()).getConstructor(Context.class).newInstance(context);
                newInstance.getClass();
                r33 r33Var2 = (r33) newInstance;
                if (!r33Var2.isAvailableOnDevice()) {
                    continue;
                } else {
                    if (r33Var != null) {
                        Log.i("CredProviderFactory", "Only one active OEM CredentialProvider allowed");
                        return null;
                    }
                    r33Var = r33Var2;
                }
            } catch (Throwable unused) {
            }
        }
        return r33Var;
    }
}
