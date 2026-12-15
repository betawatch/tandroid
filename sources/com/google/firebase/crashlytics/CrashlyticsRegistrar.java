package com.google.firebase.crashlytics;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {
    public static final /* synthetic */ int d = 0;
    public final m99 a = new m99(xe0.class, ExecutorService.class);
    public final m99 b = new m99(yl0.class, ExecutorService.class);
    public final m99 c = new m99(ba6.class, ExecutorService.class);

    static {
        Map map = ln4.b;
        oja ojaVar = oja.a;
        if (map.containsKey(ojaVar)) {
            Log.d("FirebaseSessions", "Dependency " + ojaVar + " already added.");
            return;
        }
        map.put(ojaVar, new jn4(new CountDownLatch(1)));
        Log.d("FirebaseSessions", "Dependency to " + ojaVar + " added.");
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ps2 b = qs2.b(lm4.class);
        b.a = "fire-cls";
        b.a(lh3.b(im4.class));
        b.a(lh3.b(rm4.class));
        b.a(new lh3(this.a, 1, 0));
        b.a(new lh3(this.b, 1, 0));
        b.a(new lh3(this.c, 1, 0));
        b.a(new lh3(0, 2, q13.class));
        b.a(new lh3(0, 2, lk.class));
        b.a(new lh3(0, 2, dn4.class));
        b.f = new ow2(this, (byte) 3);
        b.c(2);
        return Arrays.asList(b.b(), p3f.a("fire-cls", "20.1.1"));
    }
}
