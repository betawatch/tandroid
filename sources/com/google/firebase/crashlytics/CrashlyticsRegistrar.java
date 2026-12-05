package com.google.firebase.crashlytics;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {
    public static final /* synthetic */ int d = 0;
    public final c79 a = new c79(me0.class, ExecutorService.class);
    public final c79 b = new c79(ml0.class, ExecutorService.class);
    public final c79 c = new c79(t76.class, ExecutorService.class);

    static {
        Map map = qm4.b;
        cha chaVar = cha.a;
        if (map.containsKey(chaVar)) {
            Log.d("FirebaseSessions", "Dependency " + chaVar + " already added.");
            return;
        }
        map.put(chaVar, new om4(new CountDownLatch(1)));
        Log.d("FirebaseSessions", "Dependency to " + chaVar + " added.");
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        vr2 b = wr2.b(pl4.class);
        b.a = "fire-cls";
        b.a(pg3.b(ml4.class));
        b.a(pg3.b(vl4.class));
        b.a(new pg3(this.a, 1, 0));
        b.a(new pg3(this.b, 1, 0));
        b.a(new pg3(this.c, 1, 0));
        b.a(new pg3(0, 2, w03.class));
        b.a(new pg3(0, 2, zj.class));
        b.a(new pg3(0, 2, hm4.class));
        b.f = new dv2(this, (byte) 4);
        b.c(2);
        return Arrays.asList(b.b(), v0f.a("fire-cls", "20.1.1"));
    }
}
