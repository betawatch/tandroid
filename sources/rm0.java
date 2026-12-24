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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class rm0 {
    public final Context a;

    public rm0(Context context, byte b) {
        switch (b) {
            case 1:
                context.getClass();
                this.a = context;
                break;
            default:
                context.getClass();
                this.a = context;
                break;
        }
    }

    public static m73 a(rm0 rm0Var, Object obj) {
        if (obj.equals("androidx.credentials.TYPE_CLEAR_RESTORE_CREDENTIAL")) {
            return rm0Var.c();
        }
        if (obj instanceof y45) {
            Iterator it = ((y45) obj).a.iterator();
            while (it.hasNext()) {
                if (((l73) it.next()) instanceof a55) {
                    return rm0Var.c();
                }
            }
        }
        Context context = rm0Var.a;
        context.getClass();
        if (context.getPackageManager().hasSystemFeature("android.software.leanback") || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            return rm0Var.c();
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            a83 a83Var = new a83(context);
            a83 a83Var2 = a83Var.isAvailableOnDevice() ? a83Var : null;
            return a83Var2 == null ? rm0Var.c() : a83Var2;
        }
        if (i <= 33) {
            return rm0Var.c();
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
    public static int b(ix4 ix4Var) {
        String str = ix4Var.t;
        if (str == null || !zt7.k(str)) {
            return dg9.b(0, 0, 0, 0);
        }
        String str2 = ix4Var.t;
        str2.getClass();
        switch (str2) {
            case "image/jpeg":
            case "image/webp":
            case "image/bmp":
            case "image/png":
                return dg9.b(4, 0, 0, 0);
        }
        return dg9.b(1, 0, 0, 0);
    }

    public final m73 c() {
        String string;
        Context context = this.a;
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), j38.P1);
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
        List k = jq2.k(arrayList);
        if (k.isEmpty()) {
            return null;
        }
        Iterator it = k.iterator();
        m73 m73Var = null;
        while (it.hasNext()) {
            try {
                Object newInstance = Class.forName((String) it.next()).getConstructor(Context.class).newInstance(context);
                newInstance.getClass();
                m73 m73Var2 = (m73) newInstance;
                if (!m73Var2.isAvailableOnDevice()) {
                    continue;
                } else {
                    if (m73Var != null) {
                        Log.i("CredProviderFactory", "Only one active OEM CredentialProvider allowed");
                        return null;
                    }
                    m73Var = m73Var2;
                }
            } catch (Throwable unused) {
            }
        }
        return m73Var;
    }
}
