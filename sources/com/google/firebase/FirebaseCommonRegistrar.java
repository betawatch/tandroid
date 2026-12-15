package com.google.firebase;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
        ps2 b = qs2.b(ig3.class);
        b.a(new lh3(2, 0, jb0.class));
        b.f = new yc3((byte) 16);
        arrayList.add(b.b());
        p99 p99Var = new p99(xe0.class, Executor.class);
        ps2 ps2Var = new ps2(de3.class, dm5.class, em5.class);
        ps2Var.a(lh3.b(Context.class));
        ps2Var.a(lh3.b(jm4.class));
        ps2Var.a(new lh3(2, 0, cm5.class));
        ps2Var.a(new lh3(1, 1, ig3.class));
        ps2Var.a(new lh3(p99Var, 1, 0));
        ps2Var.f = new be3(p99Var, (byte) 0);
        arrayList.add(ps2Var.b());
        arrayList.add(t3f.a("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(t3f.a("fire-core", "22.2.1"));
        arrayList.add(t3f.a("device-name", b(Build.PRODUCT)));
        arrayList.add(t3f.a("device-model", b(Build.DEVICE)));
        arrayList.add(t3f.a("device-brand", b(Build.BRAND)));
        arrayList.add(t3f.b("android-target-sdk", new wu3((byte) 26)));
        arrayList.add(t3f.b("android-min-sdk", new wu3((byte) 27)));
        arrayList.add(t3f.b("android-platform", new wu3((byte) 28)));
        arrayList.add(t3f.b("android-installer", new wu3((byte) 29)));
        try {
            l46.b.getClass();
            str = "2.2.10";
        } catch (NoClassDefFoundError unused) {
            str = null;
        }
        if (str != null) {
            arrayList.add(t3f.a("kotlin", str));
        }
        return arrayList;
    }
}
