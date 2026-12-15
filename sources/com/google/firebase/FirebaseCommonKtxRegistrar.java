package com.google.firebase;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<qs2> getComponents() {
        ps2 a = qs2.a(new p99(xe0.class, g03.class));
        a.a(new lh3(new p99(xe0.class, Executor.class), 1, 0));
        a.f = cff.c;
        qs2 b = a.b();
        ps2 a2 = qs2.a(new p99(ea6.class, g03.class));
        a2.a(new lh3(new p99(ea6.class, Executor.class), 1, 0));
        a2.f = cif.c;
        qs2 b2 = a2.b();
        ps2 a3 = qs2.a(new p99(yl0.class, g03.class));
        a3.a(new lh3(new p99(yl0.class, Executor.class), 1, 0));
        a3.f = ilf.c;
        qs2 b3 = a3.b();
        ps2 a4 = qs2.a(new p99(vic.class, g03.class));
        a4.a(new lh3(new p99(vic.class, Executor.class), 1, 0));
        a4.f = ytf.c;
        return fo2.b(b, b2, b3, a4.b());
    }
}
