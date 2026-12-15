package com.google.firebase;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
        n99 n99Var = new n99(xe0.class, Executor.class);
        ps2 ps2Var = new ps2(de3.class, bm5.class, cm5.class);
        ps2Var.a(lh3.b(Context.class));
        ps2Var.a(lh3.b(jm4.class));
        ps2Var.a(new lh3(2, 0, am5.class));
        ps2Var.a(new lh3(1, 1, ig3.class));
        ps2Var.a(new lh3(n99Var, 1, 0));
        ps2Var.f = new be3(n99Var, (byte) 0);
        arrayList.add(ps2Var.b());
        arrayList.add(r3f.a("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(r3f.a("fire-core", "22.2.1"));
        arrayList.add(r3f.a("device-name", b(Build.PRODUCT)));
        arrayList.add(r3f.a("device-model", b(Build.DEVICE)));
        arrayList.add(r3f.a("device-brand", b(Build.BRAND)));
        arrayList.add(r3f.b("android-target-sdk", new wu3((byte) 26)));
        arrayList.add(r3f.b("android-min-sdk", new wu3((byte) 27)));
        arrayList.add(r3f.b("android-platform", new wu3((byte) 28)));
        arrayList.add(r3f.b("android-installer", new wu3((byte) 29)));
        try {
            j46.b.getClass();
            str = "2.2.10";
        } catch (NoClassDefFoundError unused) {
            str = null;
        }
        if (str != null) {
            arrayList.add(r3f.a("kotlin", str));
        }
        return arrayList;
    }
}
