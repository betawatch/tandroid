package com.google.firebase;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<qs2> getComponents() {
        ps2 a = qs2.a(new m99(xe0.class, g03.class));
        a.a(new lh3(new m99(xe0.class, Executor.class), 1, 0));
        a.f = yef.c;
        qs2 b = a.b();
        ps2 a2 = qs2.a(new m99(ba6.class, g03.class));
        a2.a(new lh3(new m99(ba6.class, Executor.class), 1, 0));
        a2.f = yhf.c;
        qs2 b2 = a2.b();
        ps2 a3 = qs2.a(new m99(yl0.class, g03.class));
        a3.a(new lh3(new m99(yl0.class, Executor.class), 1, 0));
        a3.f = elf.c;
        qs2 b3 = a3.b();
        ps2 a4 = qs2.a(new m99(ric.class, g03.class));
        a4.a(new lh3(new m99(ric.class, Executor.class), 1, 0));
        a4.f = utf.c;
        return fo2.b(b, b2, b3, a4.b());
    }
}
