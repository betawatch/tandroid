package com.google.firebase;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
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
        xu2 b = yu2.b(lj3.class);
        byte b2 = 0;
        b.a(new fl3(2, 0, uc0.class));
        b.f = new mf3((byte) 21);
        arrayList.add(b.b());
        ei9 ei9Var = new ei9(ig0.class, Executor.class);
        xu2 xu2Var = new xu2(ch3.class, cs5.class, ds5.class);
        xu2Var.a(fl3.b(Context.class));
        xu2Var.a(fl3.b(hr4.class));
        xu2Var.a(new fl3(2, 0, bs5.class));
        xu2Var.a(new fl3(1, 1, lj3.class));
        xu2Var.a(new fl3(ei9Var, 1, 0));
        xu2Var.f = new ah3(ei9Var, b2);
        arrayList.add(xu2Var.b());
        arrayList.add(xgf.a("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(xgf.a("fire-core", "22.2.1"));
        arrayList.add(xgf.a("device-name", b(Build.PRODUCT)));
        arrayList.add(xgf.a("device-model", b(Build.DEVICE)));
        arrayList.add(xgf.a("device-brand", b(Build.BRAND)));
        arrayList.add(xgf.b("android-target-sdk", new jr4(b2)));
        arrayList.add(xgf.b("android-min-sdk", new jr4((byte) 1)));
        arrayList.add(xgf.b("android-platform", new jr4((byte) 2)));
        arrayList.add(xgf.b("android-installer", new jr4((byte) 3)));
        try {
            xa6.b.getClass();
            str = "2.2.10";
        } catch (NoClassDefFoundError unused) {
            str = null;
        }
        if (str != null) {
            arrayList.add(xgf.a("kotlin", str));
        }
        return arrayList;
    }
}
