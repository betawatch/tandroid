package com.google.firebase.crashlytics;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {
    public static final /* synthetic */ int d = 0;
    public final t59 a = new t59(le0.class, ExecutorService.class);
    public final t59 b = new t59(ll0.class, ExecutorService.class);
    public final t59 c = new t59(j76.class, ExecutorService.class);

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
        ur2 b = vr2.b(fl4.class);
        b.a = "fire-cls";
        b.a(pg3.b(cl4.class));
        b.a(pg3.b(ll4.class));
        b.a(new pg3(this.a, 1, 0));
        b.a(new pg3(this.b, 1, 0));
        b.a(new pg3(this.c, 1, 0));
        b.a(new pg3(0, 2, w03.class));
        b.a(new pg3(0, 2, yj.class));
        b.a(new pg3(0, 2, yl4.class));
        b.f = new dv2(this, (byte) 4);
        b.c(2);
        return Arrays.asList(b.b(), fze.a("fire-cls", "20.1.1"));
    }
}
