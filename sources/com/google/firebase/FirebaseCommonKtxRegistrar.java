package com.google.firebase;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<es2> getComponents() {
        ds2 a = es2.a(new i89(we0.class, tz2.class));
        a.a(new zg3(new i89(we0.class, Executor.class), 1, 0));
        a.f = wcf.c;
        es2 b = a.b();
        ds2 a2 = es2.a(new i89(d96.class, tz2.class));
        a2.a(new zg3(new i89(d96.class, Executor.class), 1, 0));
        a2.f = wff.c;
        es2 b2 = a2.b();
        ds2 a3 = es2.a(new i89(yl0.class, tz2.class));
        a3.a(new zg3(new i89(yl0.class, Executor.class), 1, 0));
        a3.f = cjf.c;
        es2 b3 = a3.b();
        ds2 a4 = es2.a(new i89(rgc.class, tz2.class));
        a4.a(new zg3(new i89(rgc.class, Executor.class), 1, 0));
        a4.f = rrf.c;
        return tn2.b(b, b2, b3, a4.b());
    }
}
