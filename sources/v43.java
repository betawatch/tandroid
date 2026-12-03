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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class v43 implements zad {
    public final Context a;

    public v43(Context context) {
        context.getClass();
        this.a = context;
    }

    public static j43 b(v43 v43Var, Object obj) {
        if (obj.equals("androidx.credentials.TYPE_CLEAR_RESTORE_CREDENTIAL")) {
            return v43Var.d();
        }
        if (obj instanceof ky4) {
            Iterator it = ((ky4) obj).a.iterator();
            while (it.hasNext()) {
                if (((i43) it.next()) instanceof my4) {
                    return v43Var.d();
                }
            }
        }
        Context context = v43Var.a;
        context.getClass();
        if (context.getPackageManager().hasSystemFeature("android.software.leanback") || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            return v43Var.d();
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            y43 y43Var = new y43(context);
            y43 y43Var2 = y43Var.isAvailableOnDevice() ? y43Var : null;
            return y43Var2 == null ? v43Var.d() : y43Var2;
        }
        if (i <= 33) {
            return v43Var.d();
        }
        return null;
    }

    @Override // dbd
    public final Object a() {
        return this.a;
    }

    public final PackageInfo c(int i, String str) {
        return this.a.getPackageManager().getPackageInfo(str, i);
    }

    public final j43 d() {
        String string;
        Context context = this.a;
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), es7.P1);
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
        List k = kn2.k(arrayList);
        if (k.isEmpty()) {
            return null;
        }
        Iterator it = k.iterator();
        j43 j43Var = null;
        while (it.hasNext()) {
            try {
                Object newInstance = Class.forName((String) it.next()).getConstructor(Context.class).newInstance(context);
                newInstance.getClass();
                j43 j43Var2 = (j43) newInstance;
                if (!j43Var2.isAvailableOnDevice()) {
                    continue;
                } else {
                    if (j43Var != null) {
                        Log.i("CredProviderFactory", "Only one active OEM CredentialProvider allowed");
                        return null;
                    }
                    j43Var = j43Var2;
                }
            } catch (Throwable unused) {
            }
        }
        return j43Var;
    }
}
