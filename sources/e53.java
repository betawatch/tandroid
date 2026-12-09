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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class e53 {
    public final Context a;

    public e53(Context context, byte b) {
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

    public static s43 a(e53 e53Var, Object obj) {
        if (obj.equals("androidx.credentials.TYPE_CLEAR_RESTORE_CREDENTIAL")) {
            return e53Var.c();
        }
        if (obj instanceof cz4) {
            Iterator it = ((cz4) obj).a.iterator();
            while (it.hasNext()) {
                if (((r43) it.next()) instanceof ez4) {
                    return e53Var.c();
                }
            }
        }
        Context context = e53Var.a;
        context.getClass();
        if (context.getPackageManager().hasSystemFeature("android.software.leanback") || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            return e53Var.c();
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            h53 h53Var = new h53(context);
            h53 h53Var2 = h53Var.isAvailableOnDevice() ? h53Var : null;
            return h53Var2 == null ? e53Var.c() : h53Var2;
        }
        if (i <= 33) {
            return e53Var.c();
        }
        return null;
    }

    public final PackageInfo b(int i, String str) {
        return this.a.getPackageManager().getPackageInfo(str, i);
    }

    public final s43 c() {
        String string;
        Context context = this.a;
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), dv7.P1);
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
        s43 s43Var = null;
        while (it.hasNext()) {
            try {
                Object newInstance = Class.forName((String) it.next()).getConstructor(Context.class).newInstance(context);
                newInstance.getClass();
                s43 s43Var2 = (s43) newInstance;
                if (!s43Var2.isAvailableOnDevice()) {
                    continue;
                } else {
                    if (s43Var != null) {
                        Log.i("CredProviderFactory", "Only one active OEM CredentialProvider allowed");
                        return null;
                    }
                    s43Var = s43Var2;
                }
            } catch (Throwable unused) {
            }
        }
        return s43Var;
    }
}
