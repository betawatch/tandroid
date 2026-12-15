package com.google.firebase;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
        j99 j99Var = new j99(xe0.class, Executor.class);
        ps2 ps2Var = new ps2(de3.class, yl5.class, zl5.class);
        ps2Var.a(lh3.b(Context.class));
        ps2Var.a(lh3.b(gm4.class));
        ps2Var.a(new lh3(2, 0, xl5.class));
        ps2Var.a(new lh3(1, 1, ig3.class));
        ps2Var.a(new lh3(j99Var, 1, 0));
        ps2Var.f = new be3(j99Var, (byte) 0);
        arrayList.add(ps2Var.b());
        arrayList.add(f3f.a("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(f3f.a("fire-core", "22.2.1"));
        arrayList.add(f3f.a("device-name", b(Build.PRODUCT)));
        arrayList.add(f3f.a("device-model", b(Build.DEVICE)));
        arrayList.add(f3f.a("device-brand", b(Build.BRAND)));
        arrayList.add(f3f.b("android-target-sdk", new tu3((byte) 26)));
        arrayList.add(f3f.b("android-min-sdk", new tu3((byte) 27)));
        arrayList.add(f3f.b("android-platform", new tu3((byte) 28)));
        arrayList.add(f3f.b("android-installer", new tu3((byte) 29)));
        try {
            g46.b.getClass();
            str = "2.2.10";
        } catch (NoClassDefFoundError unused) {
            str = null;
        }
        if (str != null) {
            arrayList.add(f3f.a("kotlin", str));
        }
        return arrayList;
    }
}
