package com.google.firebase;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<ir2> getComponents() {
        hr2 a = ir2.a(new c59(yd0.class, ty2.class));
        a.a(new wf3(new c59(yd0.class, Executor.class), 1, 0));
        a.f = r9f.c;
        ir2 b = a.b();
        hr2 a2 = ir2.a(new c59(o66.class, ty2.class));
        a2.a(new wf3(new c59(o66.class, Executor.class), 1, 0));
        a2.f = rcf.c;
        ir2 b2 = a2.b();
        hr2 a3 = ir2.a(new c59(zk0.class, ty2.class));
        a3.a(new wf3(new c59(zk0.class, Executor.class), 1, 0));
        a3.f = xff.c;
        ir2 b3 = a3.b();
        hr2 a4 = ir2.a(new c59(sdc.class, ty2.class));
        a4.a(new wf3(new c59(sdc.class, Executor.class), 1, 0));
        a4.f = mof.c;
        return wm2.b(b, b2, b3, a4.b());
    }
}
