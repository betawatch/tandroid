package com.google.firebase;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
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
        kr2 b = lr2.b(ve3.class);
        b.a(new zf3(2, 0, ab0.class));
        b.f = new lb3((byte) 16);
        arrayList.add(b.b());
        z29 z29Var = new z29(oe0.class, Executor.class);
        kr2 kr2Var = new kr2(pc3.class, kh5.class, lh5.class);
        kr2Var.a(zf3.b(Context.class));
        kr2Var.a(zf3.b(oj4.class));
        kr2Var.a(new zf3(2, 0, jh5.class));
        kr2Var.a(new zf3(1, 1, ve3.class));
        kr2Var.a(new zf3(z29Var, 1, 0));
        kr2Var.f = new nc3(z29Var, (byte) 0);
        arrayList.add(kr2Var.b());
        arrayList.add(sve.a("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(sve.a("fire-core", "22.2.1"));
        arrayList.add(sve.a("device-name", b(Build.PRODUCT)));
        arrayList.add(sve.a("device-model", b(Build.DEVICE)));
        arrayList.add(sve.a("device-brand", b(Build.BRAND)));
        arrayList.add(sve.b("android-target-sdk", new et3((byte) 26)));
        arrayList.add(sve.b("android-min-sdk", new et3((byte) 27)));
        arrayList.add(sve.b("android-platform", new et3((byte) 28)));
        arrayList.add(sve.b("android-installer", new et3((byte) 29)));
        try {
            sz5.b.getClass();
            str = "2.2.10";
        } catch (NoClassDefFoundError unused) {
            str = null;
        }
        if (str != null) {
            arrayList.add(sve.a("kotlin", str));
        }
        return arrayList;
    }
}
