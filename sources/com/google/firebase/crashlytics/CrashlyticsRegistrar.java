package com.google.firebase.crashlytics;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {
    public static final /* synthetic */ int d = 0;
    public final k59 a = new k59(gf0.class, ExecutorService.class);
    public final k59 b = new k59(jm0.class, ExecutorService.class);
    public final k59 c = new k59(a76.class, ExecutorService.class);

    static {
        Map map = ul4.b;
        aea aeaVar = aea.a;
        if (map.containsKey(aeaVar)) {
            Log.d("FirebaseSessions", "Dependency " + aeaVar + " already added.");
            return;
        }
        map.put(aeaVar, new sl4(new CountDownLatch(1)));
        Log.d("FirebaseSessions", "Dependency to " + aeaVar + " added.");
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        lq2 b = mq2.b(uk4.class);
        b.a = "fire-cls";
        b.a(kg3.b(rk4.class));
        b.a(kg3.b(al4.class));
        b.a(new kg3(this.a, 1, 0));
        b.a(new kg3(this.b, 1, 0));
        b.a(new kg3(this.c, 1, 0));
        b.a(new kg3(0, 2, hz2.class));
        b.a(new kg3(0, 2, zk.class));
        b.a(new kg3(0, 2, ml4.class));
        b.f = new mm2(this, (byte) 5);
        b.c(2);
        return Arrays.asList(b.b(), n2i.a("fire-cls", "20.1.1"));
    }
}
