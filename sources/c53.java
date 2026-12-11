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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class c53 {
    public final Context a;

    public c53(Context context, byte b) {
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

    public static q43 a(c53 c53Var, Object obj) {
        if (obj.equals("androidx.credentials.TYPE_CLEAR_RESTORE_CREDENTIAL")) {
            return c53Var.c();
        }
        if (obj instanceof az4) {
            Iterator it = ((az4) obj).a.iterator();
            while (it.hasNext()) {
                if (((p43) it.next()) instanceof cz4) {
                    return c53Var.c();
                }
            }
        }
        Context context = c53Var.a;
        context.getClass();
        if (context.getPackageManager().hasSystemFeature("android.software.leanback") || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            return c53Var.c();
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            f53 f53Var = new f53(context);
            f53 f53Var2 = f53Var.isAvailableOnDevice() ? f53Var : null;
            return f53Var2 == null ? c53Var.c() : f53Var2;
        }
        if (i <= 33) {
            return c53Var.c();
        }
        return null;
    }

    public final PackageInfo b(int i, String str) {
        return this.a.getPackageManager().getPackageInfo(str, i);
    }

    public final q43 c() {
        String string;
        Context context = this.a;
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), ru7.P1);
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
        List k = sn2.k(arrayList);
        if (k.isEmpty()) {
            return null;
        }
        Iterator it = k.iterator();
        q43 q43Var = null;
        while (it.hasNext()) {
            try {
                Object newInstance = Class.forName((String) it.next()).getConstructor(Context.class).newInstance(context);
                newInstance.getClass();
                q43 q43Var2 = (q43) newInstance;
                if (!q43Var2.isAvailableOnDevice()) {
                    continue;
                } else {
                    if (q43Var != null) {
                        Log.i("CredProviderFactory", "Only one active OEM CredentialProvider allowed");
                        return null;
                    }
                    q43Var = q43Var2;
                }
            } catch (Throwable unused) {
            }
        }
        return q43Var;
    }
}
