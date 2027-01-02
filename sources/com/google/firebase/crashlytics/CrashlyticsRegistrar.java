package com.google.firebase.crashlytics;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {
    public static final /* synthetic */ int d = 0;
    public final y19 a = new y19(ff0.class, ExecutorService.class);
    public final y19 b = new y19(gm0.class, ExecutorService.class);
    public final y19 c = new y19(v46.class, ExecutorService.class);

    static {
        Map map = bk4.b;
        n9a n9aVar = n9a.a;
        if (map.containsKey(n9aVar)) {
            Log.d("FirebaseSessions", "Dependency " + n9aVar + " already added.");
            return;
        }
        map.put(n9aVar, new zj4(new CountDownLatch(1)));
        Log.d("FirebaseSessions", "Dependency to " + n9aVar + " added.");
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        pp2 b = qp2.b(aj4.class);
        b.a = "fire-cls";
        b.a(hf3.b(xi4.class));
        b.a(hf3.b(gj4.class));
        b.a(new hf3(this.a, 1, 0));
        b.a(new hf3(this.b, 1, 0));
        b.a(new hf3(this.c, 1, 0));
        b.a(new hf3(0, 2, hy2.class));
        b.a(new hf3(0, 2, zk.class));
        b.a(new hf3(0, 2, sj4.class));
        b.f = new ql2(this, (byte) 5);
        b.c(2);
        return Arrays.asList(b.b(), t2i.a("fire-cls", "20.1.1"));
    }
}
