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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class t43 implements c14 {
    public final Context a;

    public t43(Context context, byte b) {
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

    public static h43 b(t43 t43Var, Object obj) {
        if (obj.equals("androidx.credentials.TYPE_CLEAR_RESTORE_CREDENTIAL")) {
            return t43Var.c();
        }
        if (obj instanceof t05) {
            Iterator it = ((t05) obj).a.iterator();
            while (it.hasNext()) {
                if (((g43) it.next()) instanceof v05) {
                    return t43Var.c();
                }
            }
        }
        Context context = t43Var.a;
        context.getClass();
        if (context.getPackageManager().hasSystemFeature("android.software.leanback") || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            return t43Var.c();
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            w43 w43Var = new w43(context);
            w43 w43Var2 = w43Var.isAvailableOnDevice() ? w43Var : null;
            return w43Var2 == null ? t43Var.c() : w43Var2;
        }
        if (i <= 33) {
            return t43Var.c();
        }
        return null;
    }

    @Override // c14
    public final void a(pmh pmhVar) {
        ot2 ot2Var = new ot2("EmojiCompatInitializer", (byte) 0);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), ot2Var);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new ex2(this, pmhVar, threadPoolExecutor, (byte) 20));
    }

    public final h43 c() {
        String string;
        Context context = this.a;
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), ex7.P1);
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
        List k = nn2.k(arrayList);
        if (k.isEmpty()) {
            return null;
        }
        Iterator it = k.iterator();
        h43 h43Var = null;
        while (it.hasNext()) {
            try {
                Object newInstance = Class.forName((String) it.next()).getConstructor(Context.class).newInstance(context);
                newInstance.getClass();
                h43 h43Var2 = (h43) newInstance;
                if (!h43Var2.isAvailableOnDevice()) {
                    continue;
                } else {
                    if (h43Var != null) {
                        Log.i("CredProviderFactory", "Only one active OEM CredentialProvider allowed");
                        return null;
                    }
                    h43Var = h43Var2;
                }
            } catch (Throwable unused) {
            }
        }
        return h43Var;
    }
}
