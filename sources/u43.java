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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class u43 implements zad {
    public final Context a;

    public u43(Context context) {
        context.getClass();
        this.a = context;
    }

    public static i43 b(u43 u43Var, Object obj) {
        if (obj.equals("androidx.credentials.TYPE_CLEAR_RESTORE_CREDENTIAL")) {
            return u43Var.d();
        }
        if (obj instanceof iy4) {
            Iterator it = ((iy4) obj).a.iterator();
            while (it.hasNext()) {
                if (((h43) it.next()) instanceof ky4) {
                    return u43Var.d();
                }
            }
        }
        Context context = u43Var.a;
        context.getClass();
        if (context.getPackageManager().hasSystemFeature("android.software.leanback") || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            return u43Var.d();
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            x43 x43Var = new x43(context);
            x43 x43Var2 = x43Var.isAvailableOnDevice() ? x43Var : null;
            return x43Var2 == null ? u43Var.d() : x43Var2;
        }
        if (i <= 33) {
            return u43Var.d();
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

    public final i43 d() {
        String string;
        Context context = this.a;
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), ds7.P1);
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
        List k = jn2.k(arrayList);
        if (k.isEmpty()) {
            return null;
        }
        Iterator it = k.iterator();
        i43 i43Var = null;
        while (it.hasNext()) {
            try {
                Object newInstance = Class.forName((String) it.next()).getConstructor(Context.class).newInstance(context);
                newInstance.getClass();
                i43 i43Var2 = (i43) newInstance;
                if (!i43Var2.isAvailableOnDevice()) {
                    continue;
                } else {
                    if (i43Var != null) {
                        Log.i("CredProviderFactory", "Only one active OEM CredentialProvider allowed");
                        return null;
                    }
                    i43Var = i43Var2;
                }
            } catch (Throwable unused) {
            }
        }
        return i43Var;
    }
}
