package com.google.firebase.crashlytics;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {
    public static final /* synthetic */ int d = 0;
    public final n99 a = new n99(xe0.class, ExecutorService.class);
    public final n99 b = new n99(yl0.class, ExecutorService.class);
    public final n99 c = new n99(ca6.class, ExecutorService.class);

    static {
        Map map = mn4.b;
        pja pjaVar = pja.a;
        if (map.containsKey(pjaVar)) {
            Log.d("FirebaseSessions", "Dependency " + pjaVar + " already added.");
            return;
        }
        map.put(pjaVar, new kn4(new CountDownLatch(1)));
        Log.d("FirebaseSessions", "Dependency to " + pjaVar + " added.");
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
        return Arrays.asList(b.b(), r3f.a("fire-cls", "20.1.1"));
    }
}
