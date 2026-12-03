package com.google.firebase.crashlytics;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {
    public static final /* synthetic */ int d = 0;
    public final s59 a = new s59(le0.class, ExecutorService.class);
    public final s59 b = new s59(ll0.class, ExecutorService.class);
    public final s59 c = new s59(i76.class, ExecutorService.class);

    static {
        Map map = gm4.b;
        ufa ufaVar = ufa.a;
        if (map.containsKey(ufaVar)) {
            Log.d("FirebaseSessions", "Dependency " + ufaVar + " already added.");
            return;
        }
        map.put(ufaVar, new em4(new CountDownLatch(1)));
        Log.d("FirebaseSessions", "Dependency to " + ufaVar + " added.");
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ur2 b = vr2.b(el4.class);
        b.a = "fire-cls";
        b.a(pg3.b(bl4.class));
        b.a(pg3.b(kl4.class));
        b.a(new pg3(this.a, 1, 0));
        b.a(new pg3(this.b, 1, 0));
        b.a(new pg3(this.c, 1, 0));
        b.a(new pg3(0, 2, w03.class));
        b.a(new pg3(0, 2, yj.class));
        b.a(new pg3(0, 2, xl4.class));
        b.f = new dv2(this, (byte) 4);
        b.c(2);
        return Arrays.asList(b.b(), eze.a("fire-cls", "20.1.1"));
    }
}
