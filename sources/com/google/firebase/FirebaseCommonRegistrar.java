package com.google.firebase;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
        vr2 b = wr2.b(nf3.class);
        b.a(new qg3(2, 0, ya0.class));
        b.f = new dc3((byte) 16);
        arrayList.add(b.b());
        t59 t59Var = new t59(me0.class, Executor.class);
        vr2 vr2Var = new vr2(hd3.class, mj5.class, nj5.class);
        vr2Var.a(qg3.b(Context.class));
        vr2Var.a(qg3.b(cl4.class));
        vr2Var.a(new qg3(2, 0, lj5.class));
        vr2Var.a(new qg3(1, 1, nf3.class));
        vr2Var.a(new qg3(t59Var, 1, 0));
        vr2Var.f = new fd3(t59Var, (byte) 0);
        arrayList.add(vr2Var.b());
        arrayList.add(eze.a("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(eze.a("fire-core", "22.2.1"));
        arrayList.add(eze.a("device-name", b(Build.PRODUCT)));
        arrayList.add(eze.a("device-model", b(Build.DEVICE)));
        arrayList.add(eze.a("device-brand", b(Build.BRAND)));
        arrayList.add(eze.b("android-target-sdk", new yt3((byte) 26)));
        arrayList.add(eze.b("android-min-sdk", new yt3((byte) 27)));
        arrayList.add(eze.b("android-platform", new yt3((byte) 28)));
        arrayList.add(eze.b("android-installer", new yt3((byte) 29)));
        try {
            t16.b.getClass();
            str = "2.2.10";
        } catch (NoClassDefFoundError unused) {
            str = null;
        }
        if (str != null) {
            arrayList.add(eze.a("kotlin", str));
        }
        return arrayList;
    }
}
