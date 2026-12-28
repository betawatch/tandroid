package com.google.firebase.crashlytics;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {
    public static final /* synthetic */ int d = 0;
    public final z89 a = new z89(mf0.class, ExecutorService.class);
    public final z89 b = new z89(pm0.class, ExecutorService.class);
    public final z89 c = new z89(ha6.class, ExecutorService.class);

    static {
        Map map = go4.b;
        oia oiaVar = oia.a;
        if (map.containsKey(oiaVar)) {
            Log.d("FirebaseSessions", "Dependency " + oiaVar + " already added.");
            return;
        }
        map.put(oiaVar, new eo4(new CountDownLatch(1)));
        Log.d("FirebaseSessions", "Dependency to " + oiaVar + " added.");
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        as2 b = bs2.b(gn4.class);
        b.a = "fire-cls";
        b.a(bi3.b(dn4.class));
        b.a(bi3.b(mn4.class));
        b.a(new bi3(this.a, 1, 0));
        b.a(new bi3(this.b, 1, 0));
        b.a(new bi3(this.c, 1, 0));
        b.a(new bi3(0, 2, v03.class));
        b.a(new bi3(0, 2, xk.class));
        b.a(new bi3(0, 2, yn4.class));
        b.f = new zn2(this, (byte) 5);
        b.c(2);
        return Arrays.asList(b.b(), tqh.a("fire-cls", "20.1.1"));
    }
}
