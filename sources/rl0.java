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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class rl0 implements xpd {
    public final Context a;

    public rl0(Context context, byte b) {
        switch (b) {
            case 1:
                context.getClass();
                this.a = context;
                break;
            case 2:
                this.a = context;
                break;
            default:
                context.getClass();
                this.a = context;
                break;
        }
    }

    public static i63 b(rl0 rl0Var, Object obj) {
        if (obj.equals("androidx.credentials.TYPE_CLEAR_RESTORE_CREDENTIAL")) {
            return rl0Var.d();
        }
        if (obj instanceof u35) {
            Iterator it = ((u35) obj).a.iterator();
            while (it.hasNext()) {
                if (((h63) it.next()) instanceof w35) {
                    return rl0Var.d();
                }
            }
        }
        Context context = rl0Var.a;
        context.getClass();
        if (context.getPackageManager().hasSystemFeature("android.software.leanback") || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            return rl0Var.d();
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            w63 w63Var = new w63(context);
            w63 w63Var2 = w63Var.isAvailableOnDevice() ? w63Var : null;
            return w63Var2 == null ? rl0Var.d() : w63Var2;
        }
        if (i <= 33) {
            return rl0Var.d();
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0068, code lost:
    
        if (android.os.Build.VERSION.SDK_INT >= 26) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006f, code lost:
    
        if (android.os.Build.VERSION.SDK_INT >= 34) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int c(ew4 ew4Var) {
        String str = ew4Var.t;
        if (str == null || !ns7.k(str)) {
            return le9.c(0, 0, 0, 0);
        }
        String str2 = ew4Var.t;
        str2.getClass();
        switch (str2) {
            case "image/jpeg":
            case "image/webp":
            case "image/bmp":
            case "image/png":
                return le9.c(4, 0, 0, 0);
        }
        return le9.c(1, 0, 0, 0);
    }

    @Override // bqd
    public final Object a() {
        return this.a;
    }

    public final i63 d() {
        String string;
        Context context = this.a;
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), v18.P1);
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
        List k = hp2.k(arrayList);
        if (k.isEmpty()) {
            return null;
        }
        Iterator it = k.iterator();
        i63 i63Var = null;
        while (it.hasNext()) {
            try {
                Object newInstance = Class.forName((String) it.next()).getConstructor(Context.class).newInstance(context);
                newInstance.getClass();
                i63 i63Var2 = (i63) newInstance;
                if (!i63Var2.isAvailableOnDevice()) {
                    continue;
                } else {
                    if (i63Var != null) {
                        Log.i("CredProviderFactory", "Only one active OEM CredentialProvider allowed");
                        return null;
                    }
                    i63Var = i63Var2;
                }
            } catch (Throwable unused) {
            }
        }
        return i63Var;
    }
}
