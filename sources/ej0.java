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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ej0 {
    public final Context a;

    public ej0(Context context, byte b) {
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

    public static v23 a(ej0 ej0Var, Object obj) {
        if (obj.equals("androidx.credentials.TYPE_CLEAR_RESTORE_CREDENTIAL")) {
            return ej0Var.b();
        }
        if (obj instanceof sw4) {
            Iterator it = ((sw4) obj).a.iterator();
            while (it.hasNext()) {
                if (((u23) it.next()) instanceof uw4) {
                    return ej0Var.b();
                }
            }
        }
        Context context = ej0Var.a;
        context.getClass();
        if (context.getPackageManager().hasSystemFeature("android.software.leanback") || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            return ej0Var.b();
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            j33 j33Var = new j33(context);
            j33 j33Var2 = j33Var.isAvailableOnDevice() ? j33Var : null;
            return j33Var2 == null ? ej0Var.b() : j33Var2;
        }
        if (i <= 33) {
            return ej0Var.b();
        }
        return null;
    }

    public final v23 b() {
        String string;
        Context context = this.a;
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), lq7.P1);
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
        List k = cm2.k(arrayList);
        if (k.isEmpty()) {
            return null;
        }
        Iterator it = k.iterator();
        v23 v23Var = null;
        while (it.hasNext()) {
            try {
                Object newInstance = Class.forName((String) it.next()).getConstructor(Context.class).newInstance(context);
                newInstance.getClass();
                v23 v23Var2 = (v23) newInstance;
                if (!v23Var2.isAvailableOnDevice()) {
                    continue;
                } else {
                    if (v23Var != null) {
                        Log.i("CredProviderFactory", "Only one active OEM CredentialProvider allowed");
                        return null;
                    }
                    v23Var = v23Var2;
                }
            } catch (Throwable unused) {
            }
        }
        return v23Var;
    }
}
