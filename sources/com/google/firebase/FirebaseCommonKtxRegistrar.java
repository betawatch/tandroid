package com.google.firebase;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<qs2> getComponents() {
        ps2 a = qs2.a(new n99(xe0.class, g03.class));
        a.a(new lh3(new n99(xe0.class, Executor.class), 1, 0));
        a.f = aff.c;
        qs2 b = a.b();
        ps2 a2 = qs2.a(new n99(ca6.class, g03.class));
        a2.a(new lh3(new n99(ca6.class, Executor.class), 1, 0));
        a2.f = aif.c;
        qs2 b2 = a2.b();
        ps2 a3 = qs2.a(new n99(yl0.class, g03.class));
        a3.a(new lh3(new n99(yl0.class, Executor.class), 1, 0));
        a3.f = glf.c;
        qs2 b3 = a3.b();
        ps2 a4 = qs2.a(new n99(tic.class, g03.class));
        a4.a(new lh3(new n99(tic.class, Executor.class), 1, 0));
        a4.f = wtf.c;
        return fo2.b(b, b2, b3, a4.b());
    }
}
