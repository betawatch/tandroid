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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class e33 implements lz3 {
    public final Context a;

    public e33(Context context, byte b) {
        switch (b) {
            case 1:
                this.a = context.getApplicationContext();
                break;
            default:
                context.getClass();
                this.a = context;
                break;
        }
    }

    public static s23 b(e33 e33Var, Object obj) {
        if (obj.equals("androidx.credentials.TYPE_CLEAR_RESTORE_CREDENTIAL")) {
            return e33Var.c();
        }
        if (obj instanceof dy4) {
            Iterator it = ((dy4) obj).a.iterator();
            while (it.hasNext()) {
                if (((r23) it.next()) instanceof fy4) {
                    return e33Var.c();
                }
            }
        }
        Context context = e33Var.a;
        context.getClass();
        if (context.getPackageManager().hasSystemFeature("android.software.leanback") || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            return e33Var.c();
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            h33 h33Var = new h33(context);
            h33 h33Var2 = h33Var.isAvailableOnDevice() ? h33Var : null;
            return h33Var2 == null ? e33Var.c() : h33Var2;
        }
        if (i <= 33) {
            return e33Var.c();
        }
        return null;
    }

    @Override // lz3
    public final void a(svh svhVar) {
        yr2 yr2Var = new yr2("EmojiCompatInitializer", (byte) 0);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), yr2Var);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new ov2(this, svhVar, threadPoolExecutor, (byte) 20));
    }

    public final s23 c() {
        String string;
        Context context = this.a;
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), ws7.P1);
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
        List k = zl2.k(arrayList);
        if (k.isEmpty()) {
            return null;
        }
        Iterator it = k.iterator();
        s23 s23Var = null;
        while (it.hasNext()) {
            try {
                Object newInstance = Class.forName((String) it.next()).getConstructor(Context.class).newInstance(context);
                newInstance.getClass();
                s23 s23Var2 = (s23) newInstance;
                if (!s23Var2.isAvailableOnDevice()) {
                    continue;
                } else {
                    if (s23Var != null) {
                        Log.i("CredProviderFactory", "Only one active OEM CredentialProvider allowed");
                        return null;
                    }
                    s23Var = s23Var2;
                }
            } catch (Throwable unused) {
            }
        }
        return s23Var;
    }
}
