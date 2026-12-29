package com.google.firebase;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<cs2> getComponents() {
        bs2 a = cs2.a(new sa9(mf0.class, mz2.class));
        a.a(new ci3(new sa9(mf0.class, Executor.class), 1, 0));
        a.f = d8i.c;
        cs2 b = a.b();
        bs2 a2 = cs2.a(new sa9(la6.class, mz2.class));
        a2.a(new ci3(new sa9(la6.class, Executor.class), 1, 0));
        a2.f = jbi.c;
        cs2 b2 = a2.b();
        bs2 a3 = cs2.a(new sa9(pm0.class, mz2.class));
        a3.a(new ci3(new sa9(pm0.class, Executor.class), 1, 0));
        a3.f = yji.c;
        cs2 b3 = a3.b();
        bs2 a4 = cs2.a(new sa9(g7f.class, mz2.class));
        a4.a(new ci3(new sa9(g7f.class, Executor.class), 1, 0));
        a4.f = wki.c;
        return on2.b(b, b2, b3, a4.b());
    }
}
