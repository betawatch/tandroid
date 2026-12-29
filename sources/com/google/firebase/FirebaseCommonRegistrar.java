package com.google.firebase;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
        bs2 b = cs2.b(ig3.class);
        byte b2 = 0;
        b.a(new ci3(2, 0, cc0.class));
        b.f = new ic3((byte) 21);
        arrayList.add(b.b());
        sa9 sa9Var = new sa9(mf0.class, Executor.class);
        bs2 bs2Var = new bs2(yd3.class, gm5.class, hm5.class);
        bs2Var.a(ci3.b(Context.class));
        bs2Var.a(ci3.b(en4.class));
        bs2Var.a(new ci3(2, 0, fm5.class));
        bs2Var.a(new ci3(1, 1, ig3.class));
        bs2Var.a(new ci3(sa9Var, 1, 0));
        bs2Var.f = new wd3(sa9Var, b2);
        arrayList.add(bs2Var.b());
        arrayList.add(muh.a("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(muh.a("fire-core", "22.2.1"));
        arrayList.add(muh.a("device-name", b(Build.PRODUCT)));
        arrayList.add(muh.a("device-model", b(Build.DEVICE)));
        arrayList.add(muh.a("device-brand", b(Build.BRAND)));
        arrayList.add(muh.b("android-target-sdk", new gn4(b2)));
        arrayList.add(muh.b("android-min-sdk", new gn4((byte) 1)));
        arrayList.add(muh.b("android-platform", new gn4((byte) 2)));
        arrayList.add(muh.b("android-installer", new gn4((byte) 3)));
        try {
            t46.b.getClass();
            str = "2.2.10";
        } catch (NoClassDefFoundError unused) {
            str = null;
        }
        if (str != null) {
            arrayList.add(muh.a("kotlin", str));
        }
        return arrayList;
    }
}
