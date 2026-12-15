package com.google.firebase.crashlytics;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {
    public static final /* synthetic */ int d = 0;
    public final j99 a = new j99(xe0.class, ExecutorService.class);
    public final j99 b = new j99(yl0.class, ExecutorService.class);
    public final j99 c = new j99(z96.class, ExecutorService.class);

    static {
        Map map = jn4.b;
        lja ljaVar = lja.a;
        if (map.containsKey(ljaVar)) {
            Log.d("FirebaseSessions", "Dependency " + ljaVar + " already added.");
            return;
        }
        map.put(ljaVar, new hn4(new CountDownLatch(1)));
        Log.d("FirebaseSessions", "Dependency to " + ljaVar + " added.");
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ps2 b = qs2.b(jm4.class);
        b.a = "fire-cls";
        b.a(lh3.b(gm4.class));
        b.a(lh3.b(pm4.class));
        b.a(new lh3(this.a, 1, 0));
        b.a(new lh3(this.b, 1, 0));
        b.a(new lh3(this.c, 1, 0));
        b.a(new lh3(0, 2, q13.class));
        b.a(new lh3(0, 2, lk.class));
        b.a(new lh3(0, 2, bn4.class));
        b.f = new ow2(this, (byte) 3);
        b.c(2);
        return Arrays.asList(b.b(), f3f.a("fire-cls", "20.1.1"));
    }
}
