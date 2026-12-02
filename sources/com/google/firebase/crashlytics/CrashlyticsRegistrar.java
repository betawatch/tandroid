package com.google.firebase.crashlytics;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {
    public static final /* synthetic */ int d = 0;
    public final c59 a = new c59(yd0.class, ExecutorService.class);
    public final c59 b = new c59(zk0.class, ExecutorService.class);
    public final c59 c = new c59(o66.class, ExecutorService.class);

    static {
        Map map = ml4.b;
        gfa gfaVar = gfa.a;
        if (map.containsKey(gfaVar)) {
            Log.d("FirebaseSessions", "Dependency " + gfaVar + " already added.");
            return;
        }
        map.put(gfaVar, new kl4(new CountDownLatch(1)));
        StringBuilder sb = new StringBuilder("Dependency to ");
        sb.append(gfaVar);
        et2.w(sb, " added.", "FirebaseSessions");
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        hr2 b = ir2.b(lk4.class);
        b.a = "fire-cls";
        b.a(wf3.b(ik4.class));
        b.a(wf3.b(rk4.class));
        b.a(new wf3(this.a, 1, 0));
        b.a(new wf3(this.b, 1, 0));
        b.a(new wf3(this.c, 1, 0));
        b.a(new wf3(0, 2, d03.class));
        b.a(new wf3(0, 2, qj.class));
        b.a(new wf3(0, 2, dl4.class));
        b.f = new ku2(this, (byte) 4);
        b.c(2);
        return Arrays.asList(b.b(), hye.a("fire-cls", "20.1.1"));
    }
}
