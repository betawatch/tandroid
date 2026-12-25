package com.google.firebase.crashlytics;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {
    public static final /* synthetic */ int d = 0;
    public final eh9 a = new eh9(ig0.class, ExecutorService.class);
    public final eh9 b = new eh9(on0.class, ExecutorService.class);
    public final eh9 c = new eh9(og6.class, ExecutorService.class);

    static {
        Map map = is4.b;
        esa esaVar = esa.a;
        if (map.containsKey(esaVar)) {
            Log.d("FirebaseSessions", "Dependency " + esaVar + " already added.");
            return;
        }
        map.put(esaVar, new gs4(new CountDownLatch(1)));
        Log.d("FirebaseSessions", "Dependency to " + esaVar + " added.");
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        vu2 b = wu2.b(ir4.class);
        b.a = "fire-cls";
        b.a(dl3.b(fr4.class));
        b.a(dl3.b(or4.class));
        b.a(new dl3(this.a, 1, 0));
        b.a(new dl3(this.b, 1, 0));
        b.a(new dl3(this.c, 1, 0));
        b.a(new dl3(0, 2, w33.class));
        b.a(new dl3(0, 2, ml.class));
        b.a(new dl3(0, 2, as4.class));
        b.f = new uq2(this, (byte) 5);
        b.c(2);
        return Arrays.asList(b.b(), rff.a("fire-cls", "20.1.1"));
    }
}
