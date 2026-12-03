package com.google.firebase.crashlytics;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {
    public static final /* synthetic */ int d = 0;
    public final t59 a = new t59(me0.class, ExecutorService.class);
    public final t59 b = new t59(ml0.class, ExecutorService.class);
    public final t59 c = new t59(k76.class, ExecutorService.class);

    static {
        Map map = hm4.b;
        vfa vfaVar = vfa.a;
        if (map.containsKey(vfaVar)) {
            Log.d("FirebaseSessions", "Dependency " + vfaVar + " already added.");
            return;
        }
        map.put(vfaVar, new fm4(new CountDownLatch(1)));
        Log.d("FirebaseSessions", "Dependency to " + vfaVar + " added.");
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        vr2 b = wr2.b(fl4.class);
        b.a = "fire-cls";
        b.a(qg3.b(cl4.class));
        b.a(qg3.b(ll4.class));
        b.a(new qg3(this.a, 1, 0));
        b.a(new qg3(this.b, 1, 0));
        b.a(new qg3(this.c, 1, 0));
        b.a(new qg3(0, 2, x03.class));
        b.a(new qg3(0, 2, zj.class));
        b.a(new qg3(0, 2, yl4.class));
        b.f = new ev2(this, (byte) 4);
        b.c(2);
        return Arrays.asList(b.b(), eze.a("fire-cls", "20.1.1"));
    }
}
