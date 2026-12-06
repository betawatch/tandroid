package com.google.firebase.crashlytics;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {
    public static final /* synthetic */ int d = 0;
    public final l79 a = new l79(re0.class, ExecutorService.class);
    public final l79 b = new l79(sl0.class, ExecutorService.class);
    public final l79 c = new l79(y76.class, ExecutorService.class);

    static {
        Map map = sm4.b;
        nha nhaVar = nha.a;
        if (map.containsKey(nhaVar)) {
            Log.d("FirebaseSessions", "Dependency " + nhaVar + " already added.");
            return;
        }
        map.put(nhaVar, new qm4(new CountDownLatch(1)));
        Log.d("FirebaseSessions", "Dependency to " + nhaVar + " added.");
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        zr2 b = as2.b(rl4.class);
        b.a = "fire-cls";
        b.a(vg3.b(ol4.class));
        b.a(vg3.b(xl4.class));
        b.a(new vg3(this.a, 1, 0));
        b.a(new vg3(this.b, 1, 0));
        b.a(new vg3(this.c, 1, 0));
        b.a(new vg3(0, 2, b13.class));
        b.a(new vg3(0, 2, fk.class));
        b.a(new vg3(0, 2, jm4.class));
        b.f = new yv2(this, (byte) 3);
        b.c(2);
        return Arrays.asList(b.b(), z0f.a("fire-cls", "20.1.1"));
    }
}
