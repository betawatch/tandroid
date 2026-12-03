package com.google.firebase;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<vr2> getComponents() {
        ur2 a = vr2.a(new s59(le0.class, mz2.class));
        a.a(new pg3(new s59(le0.class, Executor.class), 1, 0));
        a.f = qaf.c;
        vr2 b = a.b();
        ur2 a2 = vr2.a(new s59(i76.class, mz2.class));
        a2.a(new pg3(new s59(i76.class, Executor.class), 1, 0));
        a2.f = qdf.c;
        vr2 b2 = a2.b();
        ur2 a3 = vr2.a(new s59(ll0.class, mz2.class));
        a3.a(new pg3(new s59(ll0.class, Executor.class), 1, 0));
        a3.f = wgf.c;
        vr2 b3 = a3.b();
        ur2 a4 = vr2.a(new s59(mec.class, mz2.class));
        a4.a(new pg3(new s59(mec.class, Executor.class), 1, 0));
        a4.f = lpf.c;
        return kn2.b(b, b2, b3, a4.b());
    }
}
