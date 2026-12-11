package com.google.firebase.crashlytics;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {
    public static final /* synthetic */ int d = 0;
    public final i89 a = new i89(we0.class, ExecutorService.class);
    public final i89 b = new i89(yl0.class, ExecutorService.class);
    public final i89 c = new i89(d96.class, ExecutorService.class);

    static {
        Map map = vm4.b;
        aia aiaVar = aia.a;
        if (map.containsKey(aiaVar)) {
            Log.d("FirebaseSessions", "Dependency " + aiaVar + " already added.");
            return;
        }
        map.put(aiaVar, new tm4(new CountDownLatch(1)));
        Log.d("FirebaseSessions", "Dependency to " + aiaVar + " added.");
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ds2 b = es2.b(vl4.class);
        b.a = "fire-cls";
        b.a(zg3.b(sl4.class));
        b.a(zg3.b(bm4.class));
        b.a(new zg3(this.a, 1, 0));
        b.a(new zg3(this.b, 1, 0));
        b.a(new zg3(this.c, 1, 0));
        b.a(new zg3(0, 2, e13.class));
        b.a(new zg3(0, 2, kk.class));
        b.a(new zg3(0, 2, nm4.class));
        b.f = new lv2(this, (byte) 4);
        b.c(2);
        return Arrays.asList(b.b(), l1f.a("fire-cls", "20.1.1"));
    }
}
