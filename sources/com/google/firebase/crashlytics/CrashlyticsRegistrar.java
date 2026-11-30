package com.google.firebase.crashlytics;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {
    public static final /* synthetic */ int d = 0;
    public final y39 a = new y39(od0.class, ExecutorService.class);
    public final y39 b = new y39(ok0.class, ExecutorService.class);
    public final y39 c = new y39(r56.class, ExecutorService.class);

    static {
        Map map = pk4.b;
        bea beaVar = bea.a;
        if (map.containsKey(beaVar)) {
            Log.d("FirebaseSessions", "Dependency " + beaVar + " already added.");
            return;
        }
        map.put(beaVar, new nk4(new CountDownLatch(1)));
        StringBuilder sb = new StringBuilder("Dependency to ");
        sb.append(beaVar);
        ls2.w(sb, " added.", "FirebaseSessions");
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        oq2 b = pq2.b(pj4.class);
        b.a = "fire-cls";
        b.a(cf3.b(mj4.class));
        b.a(cf3.b(vj4.class));
        b.a(new cf3(this.a, 1, 0));
        b.a(new cf3(this.b, 1, 0));
        b.a(new cf3(this.c, 1, 0));
        b.a(new cf3(0, 2, kz2.class));
        b.a(new cf3(0, 2, rj.class));
        b.a(new cf3(0, 2, hk4.class));
        b.f = new hu2(this, (byte) 3);
        b.c(2);
        return Arrays.asList(b.b(), axe.a("fire-cls", "20.1.1"));
    }
}
