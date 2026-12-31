package com.google.firebase;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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
        lq2 b = mq2.b(re3.class);
        byte b2 = 0;
        b.a(new kg3(2, 0, xb0.class));
        b.f = new ta3((byte) 21);
        arrayList.add(b.b());
        k59 k59Var = new k59(gf0.class, Executor.class);
        lq2 lq2Var = new lq2(jc3.class, cj5.class, dj5.class);
        lq2Var.a(kg3.b(Context.class));
        lq2Var.a(kg3.b(rk4.class));
        lq2Var.a(new kg3(2, 0, bj5.class));
        lq2Var.a(new kg3(1, 1, re3.class));
        lq2Var.a(new kg3(k59Var, 1, 0));
        lq2Var.f = new hc3(k59Var, b2);
        arrayList.add(lq2Var.b());
        arrayList.add(n2i.a("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(n2i.a("fire-core", "22.2.1"));
        arrayList.add(n2i.a("device-name", b(Build.PRODUCT)));
        arrayList.add(n2i.a("device-model", b(Build.DEVICE)));
        arrayList.add(n2i.a("device-brand", b(Build.BRAND)));
        arrayList.add(n2i.b("android-target-sdk", new tk4(b2)));
        arrayList.add(n2i.b("android-min-sdk", new tk4((byte) 1)));
        arrayList.add(n2i.b("android-platform", new tk4((byte) 2)));
        arrayList.add(n2i.b("android-installer", new tk4((byte) 3)));
        try {
            i16.b.getClass();
            str = "2.2.10";
        } catch (NoClassDefFoundError unused) {
            str = null;
        }
        if (str != null) {
            arrayList.add(n2i.a("kotlin", str));
        }
        return arrayList;
    }
}
