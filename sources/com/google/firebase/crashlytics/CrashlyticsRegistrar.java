package com.google.firebase.crashlytics;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {
    public static final /* synthetic */ int d = 0;
    public final a59 a = new a59(yd0.class, ExecutorService.class);
    public final a59 b = new a59(zk0.class, ExecutorService.class);
    public final a59 c = new a59(p66.class, ExecutorService.class);

    static {
        Map map = ml4.b;
        ffa ffaVar = ffa.a;
        if (map.containsKey(ffaVar)) {
            Log.d("FirebaseSessions", "Dependency " + ffaVar + " already added.");
            return;
        }
        map.put(ffaVar, new kl4(new CountDownLatch(1)));
        StringBuilder sb = new StringBuilder("Dependency to ");
        sb.append(ffaVar);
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
        return Arrays.asList(b.b(), gye.a("fire-cls", "20.1.1"));
    }
}
