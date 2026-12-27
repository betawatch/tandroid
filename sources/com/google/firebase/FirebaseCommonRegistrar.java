package com.google.firebase;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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
        pu2 b = qu2.b(cj3.class);
        byte b2 = 0;
        b.a(new xk3(2, 0, sc0.class));
        b.f = new ef3((byte) 21);
        arrayList.add(b.b());
        yh9 yh9Var = new yh9(fg0.class, Executor.class);
        pu2 pu2Var = new pu2(ug3.class, tr5.class, ur5.class);
        pu2Var.a(xk3.b(Context.class));
        pu2Var.a(xk3.b(yq4.class));
        pu2Var.a(new xk3(2, 0, sr5.class));
        pu2Var.a(new xk3(1, 1, cj3.class));
        pu2Var.a(new xk3(yh9Var, 1, 0));
        pu2Var.f = new sg3(yh9Var, b2);
        arrayList.add(pu2Var.b());
        arrayList.add(g0h.a("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(g0h.a("fire-core", "22.2.1"));
        arrayList.add(g0h.a("device-name", b(Build.PRODUCT)));
        arrayList.add(g0h.a("device-model", b(Build.DEVICE)));
        arrayList.add(g0h.a("device-brand", b(Build.BRAND)));
        arrayList.add(g0h.b("android-target-sdk", new ar4(b2)));
        arrayList.add(g0h.b("android-min-sdk", new ar4((byte) 1)));
        arrayList.add(g0h.b("android-platform", new ar4((byte) 2)));
        arrayList.add(g0h.b("android-installer", new ar4((byte) 3)));
        try {
            pa6.b.getClass();
            str = "2.2.10";
        } catch (NoClassDefFoundError unused) {
            str = null;
        }
        if (str != null) {
            arrayList.add(g0h.a("kotlin", str));
        }
        return arrayList;
    }
}
