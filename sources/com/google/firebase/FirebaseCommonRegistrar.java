package com.google.firebase;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
        oq2 b = pq2.b(yd3.class);
        b.a(new cf3(2, 0, aa0.class));
        b.f = new pa3((byte) 16);
        arrayList.add(b.b());
        y39 y39Var = new y39(od0.class, Executor.class);
        oq2 oq2Var = new oq2(tb3.class, th5.class, uh5.class);
        oq2Var.a(cf3.b(Context.class));
        oq2Var.a(cf3.b(mj4.class));
        oq2Var.a(new cf3(2, 0, sh5.class));
        oq2Var.a(new cf3(1, 1, yd3.class));
        oq2Var.a(new cf3(y39Var, 1, 0));
        oq2Var.f = new rb3(y39Var, (byte) 0);
        arrayList.add(oq2Var.b());
        arrayList.add(axe.a("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(axe.a("fire-core", "22.2.1"));
        arrayList.add(axe.a("device-name", b(Build.PRODUCT)));
        arrayList.add(axe.a("device-model", b(Build.DEVICE)));
        arrayList.add(axe.a("device-brand", b(Build.BRAND)));
        arrayList.add(axe.b("android-target-sdk", new js3((byte) 26)));
        arrayList.add(axe.b("android-min-sdk", new js3((byte) 27)));
        arrayList.add(axe.b("android-platform", new js3((byte) 28)));
        arrayList.add(axe.b("android-installer", new js3((byte) 29)));
        try {
            a06.b.getClass();
            str = "2.2.10";
        } catch (NoClassDefFoundError unused) {
            str = null;
        }
        if (str != null) {
            arrayList.add(axe.a("kotlin", str));
        }
        return arrayList;
    }
}
