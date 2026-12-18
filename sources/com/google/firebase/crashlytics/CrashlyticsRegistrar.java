package com.google.firebase.crashlytics;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {
    public static final /* synthetic */ int d = 0;
    public final kg9 a = new kg9(if0.class, ExecutorService.class);
    public final kg9 b = new kg9(om0.class, ExecutorService.class);
    public final kg9 c = new kg9(if6.class, ExecutorService.class);

    static {
        Map map = er4.b;
        nra nraVar = nra.a;
        if (map.containsKey(nraVar)) {
            Log.d("FirebaseSessions", "Dependency " + nraVar + " already added.");
            return;
        }
        map.put(nraVar, new cr4(new CountDownLatch(1)));
        Log.d("FirebaseSessions", "Dependency to " + nraVar + " added.");
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ut2 b = vt2.b(dq4.class);
        b.a = "fire-cls";
        b.a(ak3.b(aq4.class));
        b.a(ak3.b(jq4.class));
        b.a(new ak3(this.a, 1, 0));
        b.a(new ak3(this.b, 1, 0));
        b.a(new ak3(this.c, 1, 0));
        b.a(new ak3(0, 2, v23.class));
        b.a(new ak3(0, 2, mk.class));
        b.a(new ak3(0, 2, vq4.class));
        b.f = new lz2(this, (byte) 2);
        b.c(2);
        return Arrays.asList(b.b(), kef.a("fire-cls", "20.1.1"));
    }
}
