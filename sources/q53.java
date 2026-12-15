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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class q53 {
    public final Context a;

    public q53(Context context, byte b) {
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

    public static e53 a(q53 q53Var, Object obj) {
        if (obj.equals("androidx.credentials.TYPE_CLEAR_RESTORE_CREDENTIAL")) {
            return q53Var.c();
        }
        if (obj instanceof qz4) {
            Iterator it = ((qz4) obj).a.iterator();
            while (it.hasNext()) {
                if (((d53) it.next()) instanceof sz4) {
                    return q53Var.c();
                }
            }
        }
        Context context = q53Var.a;
        context.getClass();
        if (context.getPackageManager().hasSystemFeature("android.software.leanback") || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            return q53Var.c();
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            t53 t53Var = new t53(context);
            t53 t53Var2 = t53Var.isAvailableOnDevice() ? t53Var : null;
            return t53Var2 == null ? q53Var.c() : t53Var2;
        }
        if (i <= 33) {
            return q53Var.c();
        }
        return null;
    }

    public final PackageInfo b(int i, String str) {
        return this.a.getPackageManager().getPackageInfo(str, i);
    }

    public final e53 c() {
        String string;
        Context context = this.a;
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), rv7.P1);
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
        List k = eo2.k(arrayList);
        if (k.isEmpty()) {
            return null;
        }
        Iterator it = k.iterator();
        e53 e53Var = null;
        while (it.hasNext()) {
            try {
                Object newInstance = Class.forName((String) it.next()).getConstructor(Context.class).newInstance(context);
                newInstance.getClass();
                e53 e53Var2 = (e53) newInstance;
                if (!e53Var2.isAvailableOnDevice()) {
                    continue;
                } else {
                    if (e53Var != null) {
                        Log.i("CredProviderFactory", "Only one active OEM CredentialProvider allowed");
                        return null;
                    }
                    e53Var = e53Var2;
                }
            } catch (Throwable unused) {
            }
        }
        return e53Var;
    }
}
