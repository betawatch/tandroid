package com.google.firebase;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
        es2 b = fs2.b(wf3.class);
        b.a(new ah3(2, 0, ib0.class));
        b.f = new mc3((byte) 16);
        arrayList.add(b.b());
        r89 r89Var = new r89(we0.class, Executor.class);
        es2 es2Var = new es2(rd3.class, el5.class, fl5.class);
        es2Var.a(ah3.b(Context.class));
        es2Var.a(ah3.b(sl4.class));
        es2Var.a(new ah3(2, 0, dl5.class));
        es2Var.a(new ah3(1, 1, wf3.class));
        es2Var.a(new ah3(r89Var, 1, 0));
        es2Var.f = new pd3(r89Var, (byte) 0);
        arrayList.add(es2Var.b());
        arrayList.add(u1f.a("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(u1f.a("fire-core", "22.2.1"));
        arrayList.add(u1f.a("device-name", b(Build.PRODUCT)));
        arrayList.add(u1f.a("device-model", b(Build.DEVICE)));
        arrayList.add(u1f.a("device-brand", b(Build.BRAND)));
        arrayList.add(u1f.b("android-target-sdk", new hu3((byte) 26)));
        arrayList.add(u1f.b("android-min-sdk", new hu3((byte) 27)));
        arrayList.add(u1f.b("android-platform", new hu3((byte) 28)));
        arrayList.add(u1f.b("android-installer", new hu3((byte) 29)));
        try {
            m36.b.getClass();
            str = "2.2.10";
        } catch (NoClassDefFoundError unused) {
            str = null;
        }
        if (str != null) {
            arrayList.add(u1f.a("kotlin", str));
        }
        return arrayList;
    }
}
