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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class b23 implements hdg {
    public final Context a;

    public b23(Context context) {
        context.getClass();
        this.a = context;
    }

    public static p13 b(b23 b23Var, Object obj) {
        if (obj.equals("androidx.credentials.TYPE_CLEAR_RESTORE_CREDENTIAL")) {
            return b23Var.c();
        }
        if (obj instanceof jw4) {
            Iterator it = ((jw4) obj).a.iterator();
            while (it.hasNext()) {
                if (((o13) it.next()) instanceof lw4) {
                    return b23Var.c();
                }
            }
        }
        Context context = b23Var.a;
        context.getClass();
        if (context.getPackageManager().hasSystemFeature("android.software.leanback") || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            return b23Var.c();
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            e23 e23Var = new e23(context);
            e23 e23Var2 = e23Var.isAvailableOnDevice() ? e23Var : null;
            return e23Var2 == null ? b23Var.c() : e23Var2;
        }
        if (i <= 33) {
            return b23Var.c();
        }
        return null;
    }

    @Override // ldg
    public final Object a() {
        return this.a;
    }

    public final p13 c() {
        String string;
        Context context = this.a;
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), jq7.P1);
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
        List k = dl2.k(arrayList);
        if (k.isEmpty()) {
            return null;
        }
        Iterator it = k.iterator();
        p13 p13Var = null;
        while (it.hasNext()) {
            try {
                Object newInstance = Class.forName((String) it.next()).getConstructor(Context.class).newInstance(context);
                newInstance.getClass();
                p13 p13Var2 = (p13) newInstance;
                if (!p13Var2.isAvailableOnDevice()) {
                    continue;
                } else {
                    if (p13Var != null) {
                        Log.i("CredProviderFactory", "Only one active OEM CredentialProvider allowed");
                        return null;
                    }
                    p13Var = p13Var2;
                }
            } catch (Throwable unused) {
            }
        }
        return p13Var;
    }

    public /* synthetic */ b23(Context context, boolean z) {
        this.a = context;
    }
}
