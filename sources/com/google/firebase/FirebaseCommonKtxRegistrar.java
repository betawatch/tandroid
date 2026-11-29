package com.google.firebase;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<lr2> getComponents() {
        kr2 a = lr2.a(new z29(oe0.class, vy2.class));
        a.a(new zf3(new z29(oe0.class, Executor.class), 1, 0));
        a.f = i7f.c;
        lr2 b = a.b();
        kr2 a2 = lr2.a(new z29(j56.class, vy2.class));
        a2.a(new zf3(new z29(j56.class, Executor.class), 1, 0));
        a2.f = iaf.c;
        lr2 b2 = a2.b();
        kr2 a3 = lr2.a(new z29(ol0.class, vy2.class));
        a3.a(new zf3(new z29(ol0.class, Executor.class), 1, 0));
        a3.f = odf.c;
        lr2 b3 = a3.b();
        kr2 a4 = lr2.a(new z29(pbc.class, vy2.class));
        a4.a(new zf3(new z29(pbc.class, Executor.class), 1, 0));
        a4.f = dmf.c;
        return an2.b(b, b2, b3, a4.b());
    }
}
