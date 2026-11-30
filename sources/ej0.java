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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ej0 implements f7d {
    public final Context a;

    public ej0(Context context, byte b) {
        switch (b) {
            case 1:
                context.getClass();
                this.a = context;
                break;
            case 2:
                this.a = context;
                break;
            default:
                this.a = context.getApplicationContext();
                break;
        }
    }

    public static t23 b(ej0 ej0Var, Object obj) {
        if (obj.equals("androidx.credentials.TYPE_CLEAR_RESTORE_CREDENTIAL")) {
            return ej0Var.c();
        }
        if (obj instanceof xv4) {
            Iterator it = ((xv4) obj).a.iterator();
            while (it.hasNext()) {
                if (((s23) it.next()) instanceof zv4) {
                    return ej0Var.c();
                }
            }
        }
        Context context = ej0Var.a;
        context.getClass();
        if (context.getPackageManager().hasSystemFeature("android.software.leanback") || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            return ej0Var.c();
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            h33 h33Var = new h33(context);
            h33 h33Var2 = h33Var.isAvailableOnDevice() ? h33Var : null;
            return h33Var2 == null ? ej0Var.c() : h33Var2;
        }
        if (i <= 33) {
            return ej0Var.c();
        }
        return null;
    }

    @Override // j7d
    public final Object a() {
        return this.a;
    }

    public final t23 c() {
        String string;
        Context context = this.a;
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), ep7.P1);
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
        List k = bm2.k(arrayList);
        if (k.isEmpty()) {
            return null;
        }
        Iterator it = k.iterator();
        t23 t23Var = null;
        while (it.hasNext()) {
            try {
                Object newInstance = Class.forName((String) it.next()).getConstructor(Context.class).newInstance(context);
                newInstance.getClass();
                t23 t23Var2 = (t23) newInstance;
                if (!t23Var2.isAvailableOnDevice()) {
                    continue;
                } else {
                    if (t23Var != null) {
                        Log.i("CredProviderFactory", "Only one active OEM CredentialProvider allowed");
                        return null;
                    }
                    t23Var = t23Var2;
                }
            } catch (Throwable unused) {
            }
        }
        return t23Var;
    }
}
