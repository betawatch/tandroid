package com.google.firebase.crashlytics;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {
    public static final /* synthetic */ int d = 0;
    public final ei9 a = new ei9(ig0.class, ExecutorService.class);
    public final ei9 b = new ei9(pn0.class, ExecutorService.class);
    public final ei9 c = new ei9(rg6.class, ExecutorService.class);

    static {
        Map map = ks4.b;
        eta etaVar = eta.a;
        if (map.containsKey(etaVar)) {
            Log.d("FirebaseSessions", "Dependency " + etaVar + " already added.");
            return;
        }
        map.put(etaVar, new is4(new CountDownLatch(1)));
        Log.d("FirebaseSessions", "Dependency to " + etaVar + " added.");
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        xu2 b = yu2.b(kr4.class);
        b.a = "fire-cls";
        b.a(fl3.b(hr4.class));
        b.a(fl3.b(qr4.class));
        b.a(new fl3(this.a, 1, 0));
        b.a(new fl3(this.b, 1, 0));
        b.a(new fl3(this.c, 1, 0));
        b.a(new fl3(0, 2, y33.class));
        b.a(new fl3(0, 2, ml.class));
        b.a(new fl3(0, 2, cs4.class));
        b.f = new wq2(this, (byte) 5);
        b.c(2);
        return Arrays.asList(b.b(), xgf.a("fire-cls", "20.1.1"));
    }
}
