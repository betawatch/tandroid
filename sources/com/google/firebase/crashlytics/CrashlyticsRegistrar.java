package com.google.firebase.crashlytics;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {
    public static final /* synthetic */ int d = 0;
    public final z29 a = new z29(oe0.class, ExecutorService.class);
    public final z29 b = new z29(ol0.class, ExecutorService.class);
    public final z29 c = new z29(j56.class, ExecutorService.class);

    static {
        Map map = sk4.b;
        bda bdaVar = bda.a;
        if (map.containsKey(bdaVar)) {
            Log.d("FirebaseSessions", "Dependency " + bdaVar + " already added.");
            return;
        }
        map.put(bdaVar, new qk4(new CountDownLatch(1)));
        StringBuilder sb = new StringBuilder("Dependency to ");
        sb.append(bdaVar);
        ht2.x(sb, " added.", "FirebaseSessions");
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        kr2 b = lr2.b(rj4.class);
        b.a = "fire-cls";
        b.a(zf3.b(oj4.class));
        b.a(zf3.b(xj4.class));
        b.a(new zf3(this.a, 1, 0));
        b.a(new zf3(this.b, 1, 0));
        b.a(new zf3(this.c, 1, 0));
        b.a(new zf3(0, 2, f03.class));
        b.a(new zf3(0, 2, rk.class));
        b.a(new zf3(0, 2, jk4.class));
        b.f = new uh2(this, (byte) 6);
        b.c(2);
        return Arrays.asList(b.b(), sve.a("fire-cls", "20.1.1"));
    }
}
