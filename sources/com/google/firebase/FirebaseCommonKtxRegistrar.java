package com.google.firebase;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<vr2> getComponents() {
        ur2 a = vr2.a(new t59(le0.class, mz2.class));
        a.a(new pg3(new t59(le0.class, Executor.class), 1, 0));
        a.f = raf.c;
        vr2 b = a.b();
        ur2 a2 = vr2.a(new t59(j76.class, mz2.class));
        a2.a(new pg3(new t59(j76.class, Executor.class), 1, 0));
        a2.f = rdf.c;
        vr2 b2 = a2.b();
        ur2 a3 = vr2.a(new t59(ll0.class, mz2.class));
        a3.a(new pg3(new t59(ll0.class, Executor.class), 1, 0));
        a3.f = xgf.c;
        vr2 b3 = a3.b();
        ur2 a4 = vr2.a(new t59(nec.class, mz2.class));
        a4.a(new pg3(new t59(nec.class, Executor.class), 1, 0));
        a4.f = mpf.c;
        return kn2.b(b, b2, b3, a4.b());
    }
}
