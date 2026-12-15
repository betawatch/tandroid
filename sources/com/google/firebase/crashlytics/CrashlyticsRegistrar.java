package com.google.firebase.crashlytics;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {
    public static final /* synthetic */ int d = 0;
    public final p99 a = new p99(xe0.class, ExecutorService.class);
    public final p99 b = new p99(yl0.class, ExecutorService.class);
    public final p99 c = new p99(ea6.class, ExecutorService.class);

    static {
        Map map = mn4.b;
        rja rjaVar = rja.a;
        if (map.containsKey(rjaVar)) {
            Log.d("FirebaseSessions", "Dependency " + rjaVar + " already added.");
            return;
        }
        map.put(rjaVar, new kn4(new CountDownLatch(1)));
        Log.d("FirebaseSessions", "Dependency to " + rjaVar + " added.");
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ps2 b = qs2.b(mm4.class);
        b.a = "fire-cls";
        b.a(lh3.b(jm4.class));
        b.a(lh3.b(sm4.class));
        b.a(new lh3(this.a, 1, 0));
        b.a(new lh3(this.b, 1, 0));
        b.a(new lh3(this.c, 1, 0));
        b.a(new lh3(0, 2, q13.class));
        b.a(new lh3(0, 2, lk.class));
        b.a(new lh3(0, 2, en4.class));
        b.f = new ow2(this, (byte) 3);
        b.c(2);
        return Arrays.asList(b.b(), t3f.a("fire-cls", "20.1.1"));
    }
}
