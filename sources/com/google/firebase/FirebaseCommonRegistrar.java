package com.google.firebase;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
        nq2 b = oq2.b(vd3.class);
        b.a(new ze3(2, 0, aa0.class));
        b.f = new ma3((byte) 14);
        arrayList.add(b.b());
        q29 q29Var = new q29(od0.class, Executor.class);
        nq2 nq2Var = new nq2(qb3.class, pg5.class, qg5.class);
        nq2Var.a(ze3.b(Context.class));
        nq2Var.a(ze3.b(gj4.class));
        nq2Var.a(new ze3(2, 0, og5.class));
        nq2Var.a(new ze3(1, 1, vd3.class));
        nq2Var.a(new ze3(q29Var, 1, 0));
        nq2Var.f = new ob3(q29Var, (byte) 0);
        arrayList.add(nq2Var.b());
        arrayList.add(fve.a("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(fve.a("fire-core", "22.2.1"));
        arrayList.add(fve.a("device-name", b(Build.PRODUCT)));
        arrayList.add(fve.a("device-model", b(Build.DEVICE)));
        arrayList.add(fve.a("device-brand", b(Build.BRAND)));
        arrayList.add(fve.b("android-target-sdk", new bv3((byte) 24)));
        arrayList.add(fve.b("android-min-sdk", new bv3((byte) 25)));
        arrayList.add(fve.b("android-platform", new bv3((byte) 26)));
        arrayList.add(fve.b("android-installer", new bv3((byte) 27)));
        try {
            xy5.b.getClass();
            str = "2.2.10";
        } catch (NoClassDefFoundError unused) {
            str = null;
        }
        if (str != null) {
            arrayList.add(fve.a("kotlin", str));
        }
        return arrayList;
    }
}
