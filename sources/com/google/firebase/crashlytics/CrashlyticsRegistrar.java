package com.google.firebase.crashlytics;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {
    public static final /* synthetic */ int d = 0;
    public final yh9 a = new yh9(fg0.class, ExecutorService.class);
    public final yh9 b = new yh9(ln0.class, ExecutorService.class);
    public final yh9 c = new yh9(jg6.class, ExecutorService.class);

    static {
        Map map = cs4.b;
        wsa wsaVar = wsa.a;
        if (map.containsKey(wsaVar)) {
            Log.d("FirebaseSessions", "Dependency " + wsaVar + " already added.");
            return;
        }
        map.put(wsaVar, new as4(new CountDownLatch(1)));
        Log.d("FirebaseSessions", "Dependency to " + wsaVar + " added.");
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        pu2 b = qu2.b(br4.class);
        b.a = "fire-cls";
        b.a(xk3.b(yq4.class));
        b.a(xk3.b(hr4.class));
        b.a(new xk3(this.a, 1, 0));
        b.a(new xk3(this.b, 1, 0));
        b.a(new xk3(this.c, 1, 0));
        b.a(new xk3(0, 2, q33.class));
        b.a(new xk3(0, 2, kl.class));
        b.a(new xk3(0, 2, tr4.class));
        b.f = new oq2(this, (byte) 5);
        b.c(2);
        return Arrays.asList(b.b(), g0h.a("fire-cls", "20.1.1"));
    }
}
