package com.google.firebase.crashlytics;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {
    public static final /* synthetic */ int d = 0;
    public final sa9 a = new sa9(mf0.class, ExecutorService.class);
    public final sa9 b = new sa9(pm0.class, ExecutorService.class);
    public final sa9 c = new sa9(la6.class, ExecutorService.class);

    static {
        Map map = ho4.b;
        ika ikaVar = ika.a;
        if (map.containsKey(ikaVar)) {
            Log.d("FirebaseSessions", "Dependency " + ikaVar + " already added.");
            return;
        }
        map.put(ikaVar, new fo4(new CountDownLatch(1)));
        Log.d("FirebaseSessions", "Dependency to " + ikaVar + " added.");
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        bs2 b = cs2.b(hn4.class);
        b.a = "fire-cls";
        b.a(ci3.b(en4.class));
        b.a(ci3.b(nn4.class));
        b.a(new ci3(this.a, 1, 0));
        b.a(new ci3(this.b, 1, 0));
        b.a(new ci3(this.c, 1, 0));
        b.a(new ci3(0, 2, w03.class));
        b.a(new ci3(0, 2, xk.class));
        b.a(new ci3(0, 2, zn4.class));
        b.f = new ao2(this, (byte) 5);
        b.c(2);
        return Arrays.asList(b.b(), muh.a("fire-cls", "20.1.1"));
    }
}
