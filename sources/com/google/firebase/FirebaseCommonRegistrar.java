package com.google.firebase;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class FirebaseCommonRegistrar implements ComponentRegistrar {
    public static /* synthetic */ String a(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        return (applicationInfo == null || Build.VERSION.SDK_INT < 24) ? "" : String.valueOf(applicationInfo.minSdkVersion);
    }

    public static String b(String str) {
        return str.replace(' ', '_').replace('/', '_');
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        String str;
        ArrayList arrayList = new ArrayList();
        ut2 b = vt2.b(gi3.class);
        byte b2 = 0;
        b.a(new ak3(2, 0, ub0.class));
        b.f = new ie3((byte) 21);
        arrayList.add(b.b());
        kg9 kg9Var = new kg9(if0.class, Executor.class);
        ut2 ut2Var = new ut2(yf3.class, vq5.class, wq5.class);
        ut2Var.a(ak3.b(Context.class));
        ut2Var.a(ak3.b(aq4.class));
        ut2Var.a(new ak3(2, 0, uq5.class));
        ut2Var.a(new ak3(1, 1, gi3.class));
        ut2Var.a(new ak3(kg9Var, 1, 0));
        ut2Var.f = new wf3(kg9Var, b2);
        arrayList.add(ut2Var.b());
        arrayList.add(kef.a("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(kef.a("fire-core", "22.2.1"));
        arrayList.add(kef.a("device-name", b(Build.PRODUCT)));
        arrayList.add(kef.a("device-model", b(Build.DEVICE)));
        arrayList.add(kef.a("device-brand", b(Build.BRAND)));
        arrayList.add(kef.b("android-target-sdk", new cq4(b2)));
        arrayList.add(kef.b("android-min-sdk", new cq4((byte) 1)));
        arrayList.add(kef.b("android-platform", new cq4((byte) 2)));
        arrayList.add(kef.b("android-installer", new cq4((byte) 3)));
        try {
            p96.b.getClass();
            str = "2.2.10";
        } catch (NoClassDefFoundError unused) {
            str = null;
        }
        if (str != null) {
            arrayList.add(kef.a("kotlin", str));
        }
        return arrayList;
    }
}
