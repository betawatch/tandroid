package com.google.firebase;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<qs2> getComponents() {
        ps2 a = qs2.a(new j99(xe0.class, g03.class));
        a.a(new lh3(new j99(xe0.class, Executor.class), 1, 0));
        a.f = oef.c;
        qs2 b = a.b();
        ps2 a2 = qs2.a(new j99(z96.class, g03.class));
        a2.a(new lh3(new j99(z96.class, Executor.class), 1, 0));
        a2.f = ohf.c;
        qs2 b2 = a2.b();
        ps2 a3 = qs2.a(new j99(yl0.class, g03.class));
        a3.a(new lh3(new j99(yl0.class, Executor.class), 1, 0));
        a3.f = ukf.c;
        qs2 b3 = a3.b();
        ps2 a4 = qs2.a(new j99(kic.class, g03.class));
        a4.a(new lh3(new j99(kic.class, Executor.class), 1, 0));
        a4.f = ktf.c;
        return fo2.b(b, b2, b3, a4.b());
    }
}
