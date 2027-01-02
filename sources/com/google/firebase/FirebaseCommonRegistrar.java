package com.google.firebase;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
        pp2 b = qp2.b(nd3.class);
        byte b2 = 0;
        b.a(new hf3(2, 0, wb0.class));
        b.f = new o93((byte) 21);
        arrayList.add(b.b());
        y19 y19Var = new y19(ff0.class, Executor.class);
        pp2 pp2Var = new pp2(fb3.class, gh5.class, hh5.class);
        pp2Var.a(hf3.b(Context.class));
        pp2Var.a(hf3.b(xi4.class));
        pp2Var.a(new hf3(2, 0, fh5.class));
        pp2Var.a(new hf3(1, 1, nd3.class));
        pp2Var.a(new hf3(y19Var, 1, 0));
        pp2Var.f = new db3(y19Var, b2);
        arrayList.add(pp2Var.b());
        arrayList.add(t2i.a("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(t2i.a("fire-core", "22.2.1"));
        arrayList.add(t2i.a("device-name", b(Build.PRODUCT)));
        arrayList.add(t2i.a("device-model", b(Build.DEVICE)));
        arrayList.add(t2i.a("device-brand", b(Build.BRAND)));
        arrayList.add(t2i.b("android-target-sdk", new zi4(b2)));
        arrayList.add(t2i.b("android-min-sdk", new zi4((byte) 1)));
        arrayList.add(t2i.b("android-platform", new zi4((byte) 2)));
        arrayList.add(t2i.b("android-installer", new zi4((byte) 3)));
        try {
            gz5.b.getClass();
            str = "2.2.10";
        } catch (NoClassDefFoundError unused) {
            str = null;
        }
        if (str != null) {
            arrayList.add(t2i.a("kotlin", str));
        }
        return arrayList;
    }
}
