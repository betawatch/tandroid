package com.google.firebase;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<os2> getComponents() {
        ns2 a = os2.a(new kb9(xe0.class, d03.class));
        a.a(new ih3(new kb9(xe0.class, Executor.class), 1, 0));
        a.f = lif.c;
        os2 b = a.b();
        ns2 a2 = os2.a(new kb9(qa6.class, d03.class));
        a2.a(new ih3(new kb9(qa6.class, Executor.class), 1, 0));
        a2.f = llf.c;
        os2 b2 = a2.b();
        ns2 a3 = os2.a(new kb9(xl0.class, d03.class));
        a3.a(new ih3(new kb9(xl0.class, Executor.class), 1, 0));
        a3.f = rof.c;
        os2 b3 = a3.b();
        ns2 a4 = os2.a(new kb9(jlc.class, d03.class));
        a4.a(new ih3(new kb9(jlc.class, Executor.class), 1, 0));
        a4.f = gxf.c;
        return do2.b(b, b2, b3, a4.b());
    }
}
