package com.google.firebase;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<fs2> getComponents() {
        es2 a = fs2.a(new r89(we0.class, wz2.class));
        a.a(new ah3(new r89(we0.class, Executor.class), 1, 0));
        a.f = edf.c;
        fs2 b = a.b();
        es2 a2 = fs2.a(new r89(f96.class, wz2.class));
        a2.a(new ah3(new r89(f96.class, Executor.class), 1, 0));
        a2.f = egf.c;
        fs2 b2 = a2.b();
        es2 a3 = fs2.a(new r89(xl0.class, wz2.class));
        a3.a(new ah3(new r89(xl0.class, Executor.class), 1, 0));
        a3.f = kjf.c;
        fs2 b3 = a3.b();
        es2 a4 = fs2.a(new r89(dhc.class, wz2.class));
        a4.a(new ah3(new r89(dhc.class, Executor.class), 1, 0));
        a4.f = zrf.c;
        return tn2.b(b, b2, b3, a4.b());
    }
}
