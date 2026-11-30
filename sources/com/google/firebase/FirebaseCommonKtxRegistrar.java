package com.google.firebase;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<oq2> getComponents() {
        nq2 a = oq2.a(new q29(od0.class, yx2.class));
        a.a(new ze3(new q29(od0.class, Executor.class), 1, 0));
        a.f = w6f.c;
        oq2 b = a.b();
        nq2 a2 = oq2.a(new q29(o46.class, yx2.class));
        a2.a(new ze3(new q29(o46.class, Executor.class), 1, 0));
        a2.f = w9f.c;
        oq2 b2 = a2.b();
        nq2 a3 = oq2.a(new q29(ok0.class, yx2.class));
        a3.a(new ze3(new q29(ok0.class, Executor.class), 1, 0));
        a3.f = cdf.c;
        oq2 b3 = a3.b();
        nq2 a4 = oq2.a(new q29(ebc.class, yx2.class));
        a4.a(new ze3(new q29(ebc.class, Executor.class), 1, 0));
        a4.f = rlf.c;
        return cm2.b(b, b2, b3, a4.b());
    }
}
