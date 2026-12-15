package com.google.firebase;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
        m99 m99Var = new m99(xe0.class, Executor.class);
        ps2 ps2Var = new ps2(de3.class, am5.class, bm5.class);
        ps2Var.a(lh3.b(Context.class));
        ps2Var.a(lh3.b(im4.class));
        ps2Var.a(new lh3(2, 0, zl5.class));
        ps2Var.a(new lh3(1, 1, ig3.class));
        ps2Var.a(new lh3(m99Var, 1, 0));
        ps2Var.f = new be3(m99Var, (byte) 0);
        arrayList.add(ps2Var.b());
        arrayList.add(p3f.a("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(p3f.a("fire-core", "22.2.1"));
        arrayList.add(p3f.a("device-name", b(Build.PRODUCT)));
        arrayList.add(p3f.a("device-model", b(Build.DEVICE)));
        arrayList.add(p3f.a("device-brand", b(Build.BRAND)));
        arrayList.add(p3f.b("android-target-sdk", new vu3((byte) 26)));
        arrayList.add(p3f.b("android-min-sdk", new vu3((byte) 27)));
        arrayList.add(p3f.b("android-platform", new vu3((byte) 28)));
        arrayList.add(p3f.b("android-installer", new vu3((byte) 29)));
        try {
            i46.b.getClass();
            str = "2.2.10";
        } catch (NoClassDefFoundError unused) {
            str = null;
        }
        if (str != null) {
            arrayList.add(p3f.a("kotlin", str));
        }
        return arrayList;
    }
}
