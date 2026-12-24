package com.google.firebase;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
        ns2 b = os2.b(fg3.class);
        b.a(new ih3(2, 0, jb0.class));
        b.f = new tc3((byte) 16);
        arrayList.add(b.b());
        kb9 kb9Var = new kb9(xe0.class, Executor.class);
        ns2 ns2Var = new ns2(xd3.class, om5.class, pm5.class);
        ns2Var.a(ih3.b(Context.class));
        ns2Var.a(ih3.b(dm4.class));
        ns2Var.a(new ih3(2, 0, nm5.class));
        ns2Var.a(new ih3(1, 1, fg3.class));
        ns2Var.a(new ih3(kb9Var, 1, 0));
        ns2Var.f = new vd3(kb9Var, (byte) 0);
        arrayList.add(ns2Var.b());
        arrayList.add(a7f.a("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(a7f.a("fire-core", "22.2.1"));
        arrayList.add(a7f.a("device-name", b(Build.PRODUCT)));
        arrayList.add(a7f.a("device-model", b(Build.DEVICE)));
        arrayList.add(a7f.a("device-brand", b(Build.BRAND)));
        arrayList.add(a7f.b("android-target-sdk", new xu3((byte) 25)));
        arrayList.add(a7f.b("android-min-sdk", new xu3((byte) 26)));
        arrayList.add(a7f.b("android-platform", new xu3((byte) 27)));
        arrayList.add(a7f.b("android-installer", new xu3((byte) 28)));
        try {
            w46.b.getClass();
            str = "2.2.10";
        } catch (NoClassDefFoundError unused) {
            str = null;
        }
        if (str != null) {
            arrayList.add(a7f.a("kotlin", str));
        }
        return arrayList;
    }
}
