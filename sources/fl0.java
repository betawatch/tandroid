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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class fl0 {
    public final Context a;

    public fl0(Context context, byte b) {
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

    public static a53 a(fl0 fl0Var, Object obj) {
        if (obj.equals("androidx.credentials.TYPE_CLEAR_RESTORE_CREDENTIAL")) {
            return fl0Var.d();
        }
        if (obj instanceof xz4) {
            Iterator it = ((xz4) obj).a.iterator();
            while (it.hasNext()) {
                if (((z43) it.next()) instanceof zz4) {
                    return fl0Var.d();
                }
            }
        }
        Context context = fl0Var.a;
        context.getClass();
        if (context.getPackageManager().hasSystemFeature("android.software.leanback") || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            return fl0Var.d();
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            o53 o53Var = new o53(context);
            o53 o53Var2 = o53Var.isAvailableOnDevice() ? o53Var : null;
            return o53Var2 == null ? fl0Var.d() : o53Var2;
        }
        if (i <= 33) {
            return fl0Var.d();
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006a, code lost:
    
        if (android.os.Build.VERSION.SDK_INT >= 26) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0071, code lost:
    
        if (android.os.Build.VERSION.SDK_INT >= 34) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int c(is4 is4Var) {
        String str = is4Var.t;
        if (str == null || !yn7.k(str)) {
            return j47.a(0, 0, 0, 0);
        }
        String str2 = is4Var.t;
        String str3 = spc.a;
        str2.getClass();
        switch (str2) {
            case "image/jpeg":
            case "image/webp":
            case "image/bmp":
            case "image/png":
                return j47.a(4, 0, 0, 0);
        }
        return j47.a(1, 0, 0, 0);
    }

    public final PackageInfo b(int i, String str) {
        return this.a.getPackageManager().getPackageInfo(str, i);
    }

    public final a53 d() {
        String string;
        Context context = this.a;
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), xw7.P1);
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
        List k = co2.k(arrayList);
        if (k.isEmpty()) {
            return null;
        }
        Iterator it = k.iterator();
        a53 a53Var = null;
        while (it.hasNext()) {
            try {
                Object newInstance = Class.forName((String) it.next()).getConstructor(Context.class).newInstance(context);
                newInstance.getClass();
                a53 a53Var2 = (a53) newInstance;
                if (!a53Var2.isAvailableOnDevice()) {
                    continue;
                } else {
                    if (a53Var != null) {
                        Log.i("CredProviderFactory", "Only one active OEM CredentialProvider allowed");
                        return null;
                    }
                    a53Var = a53Var2;
                }
            } catch (Throwable unused) {
            }
        }
        return a53Var;
    }
}
