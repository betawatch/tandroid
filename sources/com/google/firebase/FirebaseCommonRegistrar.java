package com.google.firebase;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
        ou2 b = pu2.b(bj3.class);
        b.a(new wk3(2, 0, sc0.class));
        b.f = new df3((byte) 21);
        arrayList.add(b.b());
        zg9 zg9Var = new zg9(fg0.class, Executor.class);
        ou2 ou2Var = new ou2(tg3.class, rr5.class, sr5.class);
        ou2Var.a(wk3.b(Context.class));
        ou2Var.a(wk3.b(xq4.class));
        ou2Var.a(new wk3(2, 0, qr5.class));
        ou2Var.a(new wk3(1, 1, bj3.class));
        ou2Var.a(new wk3(zg9Var, 1, 0));
        ou2Var.f = new rg3(zg9Var, (byte) 0);
        arrayList.add(ou2Var.b());
        arrayList.add(syg.a("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(syg.a("fire-core", "22.2.1"));
        arrayList.add(syg.a("device-name", b(Build.PRODUCT)));
        arrayList.add(syg.a("device-model", b(Build.DEVICE)));
        arrayList.add(syg.a("device-brand", b(Build.BRAND)));
        arrayList.add(syg.b("android-target-sdk", new zq4((byte) 1)));
        arrayList.add(syg.b("android-min-sdk", new zq4((byte) 2)));
        arrayList.add(syg.b("android-platform", new zq4((byte) 3)));
        arrayList.add(syg.b("android-installer", new zq4((byte) 4)));
        try {
            na6.b.getClass();
            str = "2.2.10";
        } catch (NoClassDefFoundError unused) {
            str = null;
        }
        if (str != null) {
            arrayList.add(syg.a("kotlin", str));
        }
        return arrayList;
    }
}
