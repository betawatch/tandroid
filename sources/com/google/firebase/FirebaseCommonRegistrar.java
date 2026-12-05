package com.google.firebase;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
        vr2 b = wr2.b(mf3.class);
        b.a(new pg3(2, 0, ya0.class));
        b.f = new cc3((byte) 16);
        arrayList.add(b.b());
        c79 c79Var = new c79(me0.class, Executor.class);
        vr2 vr2Var = new vr2(gd3.class, uj5.class, vj5.class);
        vr2Var.a(pg3.b(Context.class));
        vr2Var.a(pg3.b(ml4.class));
        vr2Var.a(new pg3(2, 0, tj5.class));
        vr2Var.a(new pg3(1, 1, mf3.class));
        vr2Var.a(new pg3(c79Var, 1, 0));
        vr2Var.f = new ed3(c79Var, (byte) 0);
        arrayList.add(vr2Var.b());
        arrayList.add(v0f.a("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(v0f.a("fire-core", "22.2.1"));
        arrayList.add(v0f.a("device-name", b(Build.PRODUCT)));
        arrayList.add(v0f.a("device-model", b(Build.DEVICE)));
        arrayList.add(v0f.a("device-brand", b(Build.BRAND)));
        arrayList.add(v0f.b("android-target-sdk", new zt3((byte) 26)));
        arrayList.add(v0f.b("android-min-sdk", new zt3((byte) 27)));
        arrayList.add(v0f.b("android-platform", new zt3((byte) 28)));
        arrayList.add(v0f.b("android-installer", new zt3((byte) 29)));
        try {
            c26.b.getClass();
            str = "2.2.10";
        } catch (NoClassDefFoundError unused) {
            str = null;
        }
        if (str != null) {
            arrayList.add(v0f.a("kotlin", str));
        }
        return arrayList;
    }
}
