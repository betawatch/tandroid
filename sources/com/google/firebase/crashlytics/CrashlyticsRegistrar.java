package com.google.firebase.crashlytics;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {
    public static final /* synthetic */ int d = 0;
    public final q29 a = new q29(od0.class, ExecutorService.class);
    public final q29 b = new q29(ok0.class, ExecutorService.class);
    public final q29 c = new q29(o46.class, ExecutorService.class);

    static {
        Map map = kk4.b;
        vca vcaVar = vca.a;
        if (map.containsKey(vcaVar)) {
            Log.d("FirebaseSessions", "Dependency " + vcaVar + " already added.");
            return;
        }
        map.put(vcaVar, new ik4(new CountDownLatch(1)));
        StringBuilder sb = new StringBuilder("Dependency to ");
        sb.append(vcaVar);
        ks2.x(sb, " added.", "FirebaseSessions");
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        nq2 b = oq2.b(ij4.class);
        b.a = "fire-cls";
        b.a(ze3.b(gj4.class));
        b.a(ze3.b(oj4.class));
        b.a(new ze3(this.a, 1, 0));
        b.a(new ze3(this.b, 1, 0));
        b.a(new ze3(this.c, 1, 0));
        b.a(new ze3(0, 2, jz2.class));
        b.a(new ze3(0, 2, qj.class));
        b.a(new ze3(0, 2, bk4.class));
        b.f = new qt2(this, (byte) 4);
        b.c(2);
        return Arrays.asList(b.b(), fve.a("fire-cls", "20.1.1"));
    }
}
