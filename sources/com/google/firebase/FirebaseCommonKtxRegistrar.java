package com.google.firebase;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<ir2> getComponents() {
        hr2 a = ir2.a(new a59(yd0.class, ty2.class));
        a.a(new wf3(new a59(yd0.class, Executor.class), 1, 0));
        a.f = q9f.c;
        ir2 b = a.b();
        hr2 a2 = ir2.a(new a59(p66.class, ty2.class));
        a2.a(new wf3(new a59(p66.class, Executor.class), 1, 0));
        a2.f = qcf.c;
        ir2 b2 = a2.b();
        hr2 a3 = ir2.a(new a59(zk0.class, ty2.class));
        a3.a(new wf3(new a59(zk0.class, Executor.class), 1, 0));
        a3.f = wff.c;
        ir2 b3 = a3.b();
        hr2 a4 = ir2.a(new a59(qdc.class, ty2.class));
        a4.a(new wf3(new a59(qdc.class, Executor.class), 1, 0));
        a4.f = lof.c;
        return wm2.b(b, b2, b3, a4.b());
    }
}
