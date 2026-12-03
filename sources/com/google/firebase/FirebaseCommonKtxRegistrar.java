package com.google.firebase;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<wr2> getComponents() {
        vr2 a = wr2.a(new t59(me0.class, nz2.class));
        a.a(new qg3(new t59(me0.class, Executor.class), 1, 0));
        a.f = qaf.c;
        wr2 b = a.b();
        vr2 a2 = wr2.a(new t59(k76.class, nz2.class));
        a2.a(new qg3(new t59(k76.class, Executor.class), 1, 0));
        a2.f = qdf.c;
        wr2 b2 = a2.b();
        vr2 a3 = wr2.a(new t59(ml0.class, nz2.class));
        a3.a(new qg3(new t59(ml0.class, Executor.class), 1, 0));
        a3.f = wgf.c;
        wr2 b3 = a3.b();
        vr2 a4 = wr2.a(new t59(nec.class, nz2.class));
        a4.a(new qg3(new t59(nec.class, Executor.class), 1, 0));
        a4.f = lpf.c;
        return ln2.b(b, b2, b3, a4.b());
    }
}
