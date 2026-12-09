package com.google.firebase.crashlytics;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {
    public static final /* synthetic */ int d = 0;
    public final r89 a = new r89(we0.class, ExecutorService.class);
    public final r89 b = new r89(xl0.class, ExecutorService.class);
    public final r89 c = new r89(f96.class, ExecutorService.class);

    static {
        Map map = wm4.b;
        iia iiaVar = iia.a;
        if (map.containsKey(iiaVar)) {
            Log.d("FirebaseSessions", "Dependency " + iiaVar + " already added.");
            return;
        }
        map.put(iiaVar, new um4(new CountDownLatch(1)));
        Log.d("FirebaseSessions", "Dependency to " + iiaVar + " added.");
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        es2 b = fs2.b(vl4.class);
        b.a = "fire-cls";
        b.a(ah3.b(sl4.class));
        b.a(ah3.b(bm4.class));
        b.a(new ah3(this.a, 1, 0));
        b.a(new ah3(this.b, 1, 0));
        b.a(new ah3(this.c, 1, 0));
        b.a(new ah3(0, 2, g13.class));
        b.a(new ah3(0, 2, lk.class));
        b.a(new ah3(0, 2, nm4.class));
        b.f = new nv2(this, (byte) 4);
        b.c(2);
        return Arrays.asList(b.b(), u1f.a("fire-cls", "20.1.1"));
    }
}
