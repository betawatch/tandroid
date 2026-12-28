package com.google.firebase;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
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
        as2 b = bs2.b(hg3.class);
        b.a(new bi3(2, 0, cc0.class));
        b.f = new hc3((byte) 21);
        arrayList.add(b.b());
        z89 z89Var = new z89(mf0.class, Executor.class);
        as2 as2Var = new as2(xd3.class, em5.class, fm5.class);
        as2Var.a(bi3.b(Context.class));
        as2Var.a(bi3.b(dn4.class));
        as2Var.a(new bi3(2, 0, dm5.class));
        as2Var.a(new bi3(1, 1, hg3.class));
        as2Var.a(new bi3(z89Var, 1, 0));
        as2Var.f = new vd3(z89Var, (byte) 0);
        arrayList.add(as2Var.b());
        arrayList.add(tqh.a("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(tqh.a("fire-core", "22.2.1"));
        arrayList.add(tqh.a("device-name", b(Build.PRODUCT)));
        arrayList.add(tqh.a("device-model", b(Build.DEVICE)));
        arrayList.add(tqh.a("device-brand", b(Build.BRAND)));
        arrayList.add(tqh.b("android-target-sdk", new fn4((byte) 1)));
        arrayList.add(tqh.b("android-min-sdk", new fn4((byte) 2)));
        arrayList.add(tqh.b("android-platform", new fn4((byte) 3)));
        arrayList.add(tqh.b("android-installer", new fn4((byte) 4)));
        try {
            s46.b.getClass();
            str = "2.2.10";
        } catch (NoClassDefFoundError unused) {
            str = null;
        }
        if (str != null) {
            arrayList.add(tqh.a("kotlin", str));
        }
        return arrayList;
    }
}
