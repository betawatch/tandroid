package com.google.firebase;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<qu2> getComponents() {
        pu2 a = qu2.a(new yh9(fg0.class, f23.class));
        a.a(new xk3(new yh9(fg0.class, Executor.class), 1, 0));
        a.f = ceh.c;
        qu2 b = a.b();
        pu2 a2 = qu2.a(new yh9(jg6.class, f23.class));
        a2.a(new xk3(new yh9(jg6.class, Executor.class), 1, 0));
        a2.f = ihh.c;
        qu2 b2 = a2.b();
        pu2 a3 = qu2.a(new yh9(ln0.class, f23.class));
        a3.a(new xk3(new yh9(ln0.class, Executor.class), 1, 0));
        a3.f = wph.c;
        qu2 b3 = a3.b();
        pu2 a4 = qu2.a(new yh9(wce.class, f23.class));
        a4.a(new xk3(new yh9(wce.class, Executor.class), 1, 0));
        a4.f = vqh.c;
        return cq2.b(b, b2, b3, a4.b());
    }
}
