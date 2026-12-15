package com.google.mlkit.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class CommonComponentRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ps2 b = qs2.b(hn7.class);
        b.a(lh3.b(zm7.class));
        b.f = new skd((byte) 0);
        qs2 b2 = b.b();
        ps2 b3 = qs2.b(bn7.class);
        b3.f = new frd((byte) 0);
        qs2 b4 = b3.b();
        ps2 b5 = qs2.b(xi9.class);
        b5.a(new lh3(2, 0, wi9.class));
        b5.f = new skd((byte) 1);
        qs2 b6 = b5.b();
        ps2 b7 = qs2.b(o84.class);
        b7.a(new lh3(1, 1, bn7.class));
        b7.f = new kod();
        qs2 b8 = b7.b();
        ps2 b9 = qs2.b(zk2.class);
        b9.f = new frd((byte) 1);
        qs2 b10 = b9.b();
        ps2 b11 = qs2.b(bm2.class);
        b11.a(lh3.b(zk2.class));
        b11.f = new bsd();
        qs2 b12 = b11.b();
        ps2 b13 = qs2.b(ule.class);
        b13.a(lh3.b(zm7.class));
        b13.f = new yld((byte) 2);
        qs2 b14 = b13.b();
        ps2 b15 = qs2.b(wi9.class);
        b15.e = true;
        b15.a(new lh3(1, 1, ule.class));
        b15.f = new ikd();
        qs2 b16 = b15.b();
        uld uldVar = kmd.n;
        Object[] objArr = {vsa.b, b2, b4, b6, b8, b10, b12, b14, b16};
        jff.a(9, objArr);
        return new und(9, objArr);
    }
}
