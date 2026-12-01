package com.google.firebase;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
        a59 a59Var = new a59(yd0.class, Executor.class);
        hr2 hr2Var = new hr2(nc3.class, ri5.class, si5.class);
        hr2Var.a(wf3.b(Context.class));
        hr2Var.a(wf3.b(ik4.class));
        hr2Var.a(new wf3(2, 0, qi5.class));
        hr2Var.a(new wf3(1, 1, te3.class));
        hr2Var.a(new wf3(a59Var, 1, 0));
        hr2Var.f = new lc3(a59Var, (byte) 0);
        arrayList.add(hr2Var.b());
        arrayList.add(gye.a("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(gye.a("fire-core", "22.2.1"));
        arrayList.add(gye.a("device-name", b(Build.PRODUCT)));
        arrayList.add(gye.a("device-model", b(Build.DEVICE)));
        arrayList.add(gye.a("device-brand", b(Build.BRAND)));
        arrayList.add(gye.b("android-target-sdk", new et3((byte) 26)));
        arrayList.add(gye.b("android-min-sdk", new et3((byte) 27)));
        arrayList.add(gye.b("android-platform", new et3((byte) 28)));
        arrayList.add(gye.b("android-installer", new et3((byte) 29)));
        try {
            y06.b.getClass();
            str = "2.2.10";
        } catch (NoClassDefFoundError unused) {
            str = null;
        }
        if (str != null) {
            arrayList.add(gye.a("kotlin", str));
        }
        return arrayList;
    }
}
