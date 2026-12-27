package com.google.firebase.crashlytics;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {
    public static final /* synthetic */ int d = 0;
    public final zg9 a = new zg9(fg0.class, ExecutorService.class);
    public final zg9 b = new zg9(ln0.class, ExecutorService.class);
    public final zg9 c = new zg9(hg6.class, ExecutorService.class);

    static {
        Map map = bs4.b;
        xra xraVar = xra.a;
        if (map.containsKey(xraVar)) {
            Log.d("FirebaseSessions", "Dependency " + xraVar + " already added.");
            return;
        }
        map.put(xraVar, new zr4(new CountDownLatch(1)));
        Log.d("FirebaseSessions", "Dependency to " + xraVar + " added.");
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ou2 b = pu2.b(ar4.class);
        b.a = "fire-cls";
        b.a(wk3.b(xq4.class));
        b.a(wk3.b(gr4.class));
        b.a(new wk3(this.a, 1, 0));
        b.a(new wk3(this.b, 1, 0));
        b.a(new wk3(this.c, 1, 0));
        b.a(new wk3(0, 2, p33.class));
        b.a(new wk3(0, 2, kl.class));
        b.a(new wk3(0, 2, sr4.class));
        b.f = new nq2(this, (byte) 5);
        b.c(2);
        return Arrays.asList(b.b(), syg.a("fire-cls", "20.1.1"));
    }
}
