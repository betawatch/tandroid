package com.google.firebase;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
        hr2 b = ir2.b(te3.class);
        b.a(new wf3(2, 0, ka0.class));
        b.f = new jb3((byte) 16);
        arrayList.add(b.b());
        c59 c59Var = new c59(yd0.class, Executor.class);
        hr2 hr2Var = new hr2(nc3.class, qi5.class, ri5.class);
        hr2Var.a(wf3.b(Context.class));
        hr2Var.a(wf3.b(ik4.class));
        hr2Var.a(new wf3(2, 0, pi5.class));
        hr2Var.a(new wf3(1, 1, te3.class));
        hr2Var.a(new wf3(c59Var, 1, 0));
        hr2Var.f = new lc3(c59Var, (byte) 0);
        arrayList.add(hr2Var.b());
        arrayList.add(hye.a("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(hye.a("fire-core", "22.2.1"));
        arrayList.add(hye.a("device-name", b(Build.PRODUCT)));
        arrayList.add(hye.a("device-model", b(Build.DEVICE)));
        arrayList.add(hye.a("device-brand", b(Build.BRAND)));
        arrayList.add(hye.b("android-target-sdk", new dt3((byte) 26)));
        arrayList.add(hye.b("android-min-sdk", new dt3((byte) 27)));
        arrayList.add(hye.b("android-platform", new dt3((byte) 28)));
        arrayList.add(hye.b("android-installer", new dt3((byte) 29)));
        try {
            x06.b.getClass();
            str = "2.2.10";
        } catch (NoClassDefFoundError unused) {
            str = null;
        }
        if (str != null) {
            arrayList.add(hye.a("kotlin", str));
        }
        return arrayList;
    }
}
