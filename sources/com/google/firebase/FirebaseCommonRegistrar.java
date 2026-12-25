package com.google.firebase;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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
        vu2 b = wu2.b(jj3.class);
        b.a(new dl3(2, 0, uc0.class));
        b.f = new kf3((byte) 21);
        arrayList.add(b.b());
        eh9 eh9Var = new eh9(ig0.class, Executor.class);
        vu2 vu2Var = new vu2(ah3.class, yr5.class, zr5.class);
        vu2Var.a(dl3.b(Context.class));
        vu2Var.a(dl3.b(fr4.class));
        vu2Var.a(new dl3(2, 0, xr5.class));
        vu2Var.a(new dl3(1, 1, jj3.class));
        vu2Var.a(new dl3(eh9Var, 1, 0));
        vu2Var.f = new yg3(eh9Var, (byte) 0);
        arrayList.add(vu2Var.b());
        arrayList.add(rff.a("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(rff.a("fire-core", "22.2.1"));
        arrayList.add(rff.a("device-name", b(Build.PRODUCT)));
        arrayList.add(rff.a("device-model", b(Build.DEVICE)));
        arrayList.add(rff.a("device-brand", b(Build.BRAND)));
        arrayList.add(rff.b("android-target-sdk", new hr4((byte) 1)));
        arrayList.add(rff.b("android-min-sdk", new hr4((byte) 2)));
        arrayList.add(rff.b("android-platform", new hr4((byte) 3)));
        arrayList.add(rff.b("android-installer", new hr4((byte) 4)));
        try {
            ua6.b.getClass();
            str = "2.2.10";
        } catch (NoClassDefFoundError unused) {
            str = null;
        }
        if (str != null) {
            arrayList.add(rff.a("kotlin", str));
        }
        return arrayList;
    }
}
