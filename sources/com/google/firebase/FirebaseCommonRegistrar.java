package com.google.firebase;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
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
        zr2 b = as2.b(sf3.class);
        b.a(new vg3(2, 0, db0.class));
        b.f = new hc3((byte) 16);
        arrayList.add(b.b());
        l79 l79Var = new l79(re0.class, Executor.class);
        zr2 zr2Var = new zr2(md3.class, ak5.class, bk5.class);
        zr2Var.a(vg3.b(Context.class));
        zr2Var.a(vg3.b(ol4.class));
        zr2Var.a(new vg3(2, 0, zj5.class));
        zr2Var.a(new vg3(1, 1, sf3.class));
        zr2Var.a(new vg3(l79Var, 1, 0));
        zr2Var.f = new kd3(l79Var, (byte) 0);
        arrayList.add(zr2Var.b());
        arrayList.add(z0f.a("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(z0f.a("fire-core", "22.2.1"));
        arrayList.add(z0f.a("device-name", b(Build.PRODUCT)));
        arrayList.add(z0f.a("device-model", b(Build.DEVICE)));
        arrayList.add(z0f.a("device-brand", b(Build.BRAND)));
        arrayList.add(z0f.b("android-target-sdk", new du3((byte) 26)));
        arrayList.add(z0f.b("android-min-sdk", new du3((byte) 27)));
        arrayList.add(z0f.b("android-platform", new du3((byte) 28)));
        arrayList.add(z0f.b("android-installer", new du3((byte) 29)));
        try {
            h26.b.getClass();
            str = "2.2.10";
        } catch (NoClassDefFoundError unused) {
            str = null;
        }
        if (str != null) {
            arrayList.add(z0f.a("kotlin", str));
        }
        return arrayList;
    }
}
