package com.google.firebase;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<wr2> getComponents() {
        vr2 a = wr2.a(new c79(me0.class, mz2.class));
        a.a(new pg3(new c79(me0.class, Executor.class), 1, 0));
        a.f = fcf.c;
        wr2 b = a.b();
        vr2 a2 = wr2.a(new c79(t76.class, mz2.class));
        a2.a(new pg3(new c79(t76.class, Executor.class), 1, 0));
        a2.f = fff.c;
        wr2 b2 = a2.b();
        vr2 a3 = wr2.a(new c79(ml0.class, mz2.class));
        a3.a(new pg3(new c79(ml0.class, Executor.class), 1, 0));
        a3.f = lif.c;
        wr2 b3 = a3.b();
        vr2 a4 = wr2.a(new c79(cgc.class, mz2.class));
        a4.a(new pg3(new c79(cgc.class, Executor.class), 1, 0));
        a4.f = arf.c;
        return kn2.b(b, b2, b3, a4.b());
    }
}
