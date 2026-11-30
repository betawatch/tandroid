package com.google.firebase;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<pq2> getComponents() {
        oq2 a = pq2.a(new y39(od0.class, ay2.class));
        a.a(new cf3(new y39(od0.class, Executor.class), 1, 0));
        a.f = o8f.c;
        pq2 b = a.b();
        oq2 a2 = pq2.a(new y39(r56.class, ay2.class));
        a2.a(new cf3(new y39(r56.class, Executor.class), 1, 0));
        a2.f = obf.c;
        pq2 b2 = a2.b();
        oq2 a3 = pq2.a(new y39(ok0.class, ay2.class));
        a3.a(new cf3(new y39(ok0.class, Executor.class), 1, 0));
        a3.f = uef.c;
        pq2 b3 = a3.b();
        oq2 a4 = pq2.a(new y39(lcc.class, ay2.class));
        a4.a(new cf3(new y39(lcc.class, Executor.class), 1, 0));
        a4.f = jnf.c;
        return dm2.b(b, b2, b3, a4.b());
    }
}
