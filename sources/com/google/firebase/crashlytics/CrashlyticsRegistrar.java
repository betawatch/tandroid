package com.google.firebase.crashlytics;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {
    public static final /* synthetic */ int d = 0;
    public final kb9 a = new kb9(xe0.class, ExecutorService.class);
    public final kb9 b = new kb9(xl0.class, ExecutorService.class);
    public final kb9 c = new kb9(qa6.class, ExecutorService.class);

    static {
        Map map = in4.b;
        ola olaVar = ola.a;
        if (map.containsKey(olaVar)) {
            Log.d("FirebaseSessions", "Dependency " + olaVar + " already added.");
            return;
        }
        map.put(olaVar, new gn4(new CountDownLatch(1)));
        Log.d("FirebaseSessions", "Dependency to " + olaVar + " added.");
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ns2 b = os2.b(fm4.class);
        b.a = "fire-cls";
        b.a(ih3.b(dm4.class));
        b.a(ih3.b(lm4.class));
        b.a(new ih3(this.a, 1, 0));
        b.a(new ih3(this.b, 1, 0));
        b.a(new ih3(this.c, 1, 0));
        b.a(new ih3(0, 2, o13.class));
        b.a(new ih3(0, 2, lk.class));
        b.a(new ih3(0, 2, ym4.class));
        b.f = new uv2(this, (byte) 4);
        b.c(2);
        return Arrays.asList(b.b(), a7f.a("fire-cls", "20.1.1"));
    }
}
