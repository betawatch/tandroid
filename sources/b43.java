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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class b43 {
    public final Context a;

    public b43(Context context, byte b) {
        switch (b) {
            case 1:
                this.a = context;
                break;
            default:
                context.getClass();
                this.a = context;
                break;
        }
    }

    public static p33 a(b43 b43Var, Object obj) {
        if (obj.equals("androidx.credentials.TYPE_CLEAR_RESTORE_CREDENTIAL")) {
            return b43Var.c();
        }
        if (obj instanceof ox4) {
            Iterator it = ((ox4) obj).a.iterator();
            while (it.hasNext()) {
                if (((o33) it.next()) instanceof qx4) {
                    return b43Var.c();
                }
            }
        }
        Context context = b43Var.a;
        context.getClass();
        if (context.getPackageManager().hasSystemFeature("android.software.leanback") || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            return b43Var.c();
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            e43 e43Var = new e43(context);
            e43 e43Var2 = e43Var.isAvailableOnDevice() ? e43Var : null;
            return e43Var2 == null ? b43Var.c() : e43Var2;
        }
        if (i <= 33) {
            return b43Var.c();
        }
        return null;
    }

    public final PackageInfo b(int i, String str) {
        return this.a.getPackageManager().getPackageInfo(str, i);
    }

    public final p33 c() {
        String string;
        Context context = this.a;
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), or7.P1);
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
        List k = vm2.k(arrayList);
        if (k.isEmpty()) {
            return null;
        }
        Iterator it = k.iterator();
        p33 p33Var = null;
        while (it.hasNext()) {
            try {
                Object newInstance = Class.forName((String) it.next()).getConstructor(Context.class).newInstance(context);
                newInstance.getClass();
                p33 p33Var2 = (p33) newInstance;
                if (!p33Var2.isAvailableOnDevice()) {
                    continue;
                } else {
                    if (p33Var != null) {
                        Log.i("CredProviderFactory", "Only one active OEM CredentialProvider allowed");
                        return null;
                    }
                    p33Var = p33Var2;
                }
            } catch (Throwable unused) {
            }
        }
        return p33Var;
    }
}
