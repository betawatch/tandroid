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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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

    public static k73 a(rm0 rm0Var, Object obj) {
        if (obj.equals("androidx.credentials.TYPE_CLEAR_RESTORE_CREDENTIAL")) {
            return rm0Var.c();
        }
        if (obj instanceof w45) {
            Iterator it = ((w45) obj).a.iterator();
            while (it.hasNext()) {
                if (((j73) it.next()) instanceof y45) {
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
            y73 y73Var = new y73(context);
            y73 y73Var2 = y73Var.isAvailableOnDevice() ? y73Var : null;
            return y73Var2 == null ? rm0Var.c() : y73Var2;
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
    public static int b(gx4 gx4Var) {
        String str = gx4Var.t;
        if (str == null || !lt7.k(str)) {
            return hd9.b(0, 0, 0, 0);
        }
        String str2 = gx4Var.t;
        str2.getClass();
        switch (str2) {
            case "image/jpeg":
            case "image/webp":
            case "image/bmp":
            case "image/png":
                return hd9.b(4, 0, 0, 0);
        }
        return hd9.b(1, 0, 0, 0);
    }

    public final k73 c() {
        String string;
        Context context = this.a;
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), v28.P1);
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
        List k = hq2.k(arrayList);
        if (k.isEmpty()) {
            return null;
        }
        Iterator it = k.iterator();
        k73 k73Var = null;
        while (it.hasNext()) {
            try {
                Object newInstance = Class.forName((String) it.next()).getConstructor(Context.class).newInstance(context);
                newInstance.getClass();
                k73 k73Var2 = (k73) newInstance;
                if (!k73Var2.isAvailableOnDevice()) {
                    continue;
                } else {
                    if (k73Var != null) {
                        Log.i("CredProviderFactory", "Only one active OEM CredentialProvider allowed");
                        return null;
                    }
                    k73Var = k73Var2;
                }
            } catch (Throwable unused) {
            }
        }
        return k73Var;
    }
}
