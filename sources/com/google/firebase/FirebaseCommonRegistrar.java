package com.google.firebase;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
        ur2 b = vr2.b(mf3.class);
        b.a(new pg3(2, 0, xa0.class));
        b.f = new cc3((byte) 16);
        arrayList.add(b.b());
        t59 t59Var = new t59(le0.class, Executor.class);
        ur2 ur2Var = new ur2(gd3.class, lj5.class, mj5.class);
        ur2Var.a(pg3.b(Context.class));
        ur2Var.a(pg3.b(cl4.class));
        ur2Var.a(new pg3(2, 0, kj5.class));
        ur2Var.a(new pg3(1, 1, mf3.class));
        ur2Var.a(new pg3(t59Var, 1, 0));
        ur2Var.f = new ed3(t59Var, (byte) 0);
        arrayList.add(ur2Var.b());
        arrayList.add(fze.a("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(fze.a("fire-core", "22.2.1"));
        arrayList.add(fze.a("device-name", b(Build.PRODUCT)));
        arrayList.add(fze.a("device-model", b(Build.DEVICE)));
        arrayList.add(fze.a("device-brand", b(Build.BRAND)));
        arrayList.add(fze.b("android-target-sdk", new xt3((byte) 26)));
        arrayList.add(fze.b("android-min-sdk", new xt3((byte) 27)));
        arrayList.add(fze.b("android-platform", new xt3((byte) 28)));
        arrayList.add(fze.b("android-installer", new xt3((byte) 29)));
        try {
            s16.b.getClass();
            str = "2.2.10";
        } catch (NoClassDefFoundError unused) {
            str = null;
        }
        if (str != null) {
            arrayList.add(fze.a("kotlin", str));
        }
        return arrayList;
    }
}
