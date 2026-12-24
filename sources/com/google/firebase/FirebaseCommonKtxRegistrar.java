package com.google.firebase;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<yu2> getComponents() {
        xu2 a = yu2.a(new ei9(ig0.class, n23.class));
        a.a(new fl3(new ei9(ig0.class, Executor.class), 1, 0));
        a.f = wuf.c;
        yu2 b = a.b();
        xu2 a2 = yu2.a(new ei9(rg6.class, n23.class));
        a2.a(new fl3(new ei9(rg6.class, Executor.class), 1, 0));
        a2.f = cyf.c;
        yu2 b2 = a2.b();
        xu2 a3 = yu2.a(new ei9(pn0.class, n23.class));
        a3.a(new fl3(new ei9(pn0.class, Executor.class), 1, 0));
        a3.f = q6g.c;
        yu2 b3 = a3.b();
        xu2 a4 = yu2.a(new ei9(stc.class, n23.class));
        a4.a(new fl3(new ei9(stc.class, Executor.class), 1, 0));
        a4.f = o7g.c;
        return kq2.b(b, b2, b3, a4.b());
    }
}
