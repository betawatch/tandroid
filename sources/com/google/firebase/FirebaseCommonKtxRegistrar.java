package com.google.firebase;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<bs2> getComponents() {
        as2 a = bs2.a(new z89(mf0.class, kz2.class));
        a.a(new bi3(new z89(mf0.class, Executor.class), 1, 0));
        a.f = k4i.c;
        bs2 b = a.b();
        as2 a2 = bs2.a(new z89(ha6.class, kz2.class));
        a2.a(new bi3(new z89(ha6.class, Executor.class), 1, 0));
        a2.f = q7i.c;
        bs2 b2 = a2.b();
        as2 a3 = bs2.a(new z89(pm0.class, kz2.class));
        a3.a(new bi3(new z89(pm0.class, Executor.class), 1, 0));
        a3.f = egi.c;
        bs2 b3 = a3.b();
        as2 a4 = bs2.a(new z89(o3f.class, kz2.class));
        a4.a(new bi3(new z89(o3f.class, Executor.class), 1, 0));
        a4.f = chi.c;
        return nn2.b(b, b2, b3, a4.b());
    }
}
