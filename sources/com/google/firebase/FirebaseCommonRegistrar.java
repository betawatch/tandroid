package com.google.firebase;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
        ds2 b = es2.b(vf3.class);
        b.a(new zg3(2, 0, ib0.class));
        b.f = new kc3((byte) 16);
        arrayList.add(b.b());
        i89 i89Var = new i89(we0.class, Executor.class);
        ds2 ds2Var = new ds2(pd3.class, dl5.class, el5.class);
        ds2Var.a(zg3.b(Context.class));
        ds2Var.a(zg3.b(sl4.class));
        ds2Var.a(new zg3(2, 0, cl5.class));
        ds2Var.a(new zg3(1, 1, vf3.class));
        ds2Var.a(new zg3(i89Var, 1, 0));
        ds2Var.f = new nd3(i89Var, (byte) 0);
        arrayList.add(ds2Var.b());
        arrayList.add(l1f.a("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(l1f.a("fire-core", "22.2.1"));
        arrayList.add(l1f.a("device-name", b(Build.PRODUCT)));
        arrayList.add(l1f.a("device-model", b(Build.DEVICE)));
        arrayList.add(l1f.a("device-brand", b(Build.BRAND)));
        arrayList.add(l1f.b("android-target-sdk", new fu3((byte) 26)));
        arrayList.add(l1f.b("android-min-sdk", new fu3((byte) 27)));
        arrayList.add(l1f.b("android-platform", new fu3((byte) 28)));
        arrayList.add(l1f.b("android-installer", new fu3((byte) 29)));
        try {
            k36.b.getClass();
            str = "2.2.10";
        } catch (NoClassDefFoundError unused) {
            str = null;
        }
        if (str != null) {
            arrayList.add(l1f.a("kotlin", str));
        }
        return arrayList;
    }
}
