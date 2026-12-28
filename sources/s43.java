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
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class s43 implements b14 {
    public final Context a;

    public s43(Context context, byte b) {
        switch (b) {
            case 1:
                this.a = context.getApplicationContext();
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

    public static g43 b(s43 s43Var, Object obj) {
        if (obj.equals("androidx.credentials.TYPE_CLEAR_RESTORE_CREDENTIAL")) {
            return s43Var.c();
        }
        if (obj instanceof s05) {
            Iterator it = ((s05) obj).a.iterator();
            while (it.hasNext()) {
                if (((f43) it.next()) instanceof u05) {
                    return s43Var.c();
                }
            }
        }
        Context context = s43Var.a;
        context.getClass();
        if (context.getPackageManager().hasSystemFeature("android.software.leanback") || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            return s43Var.c();
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            v43 v43Var = new v43(context);
            v43 v43Var2 = v43Var.isAvailableOnDevice() ? v43Var : null;
            return v43Var2 == null ? s43Var.c() : v43Var2;
        }
        if (i <= 33) {
            return s43Var.c();
        }
        return null;
    }

    @Override // b14
    public final void a(xih xihVar) {
        nt2 nt2Var = new nt2("EmojiCompatInitializer", (byte) 0);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), nt2Var);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new u03(this, xihVar, threadPoolExecutor, (byte) 19));
    }

    public final g43 c() {
        String string;
        Context context = this.a;
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), yv7.P1);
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
        List k = mn2.k(arrayList);
        if (k.isEmpty()) {
            return null;
        }
        Iterator it = k.iterator();
        g43 g43Var = null;
        while (it.hasNext()) {
            try {
                Object newInstance = Class.forName((String) it.next()).getConstructor(Context.class).newInstance(context);
                newInstance.getClass();
                g43 g43Var2 = (g43) newInstance;
                if (!g43Var2.isAvailableOnDevice()) {
                    continue;
                } else {
                    if (g43Var != null) {
                        Log.i("CredProviderFactory", "Only one active OEM CredentialProvider allowed");
                        return null;
                    }
                    g43Var = g43Var2;
                }
            } catch (Throwable unused) {
            }
        }
        return g43Var;
    }
}
