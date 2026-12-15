package com.google.mlkit.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class CommonComponentRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ps2 b = qs2.b(kn7.class);
        b.a(lh3.b(cn7.class));
        b.f = new wkd((byte) 0);
        qs2 b2 = b.b();
        ps2 b3 = qs2.b(en7.class);
        b3.f = new jrd((byte) 0);
        qs2 b4 = b3.b();
        ps2 b5 = qs2.b(aj9.class);
        b5.a(new lh3(2, 0, zi9.class));
        b5.f = new wkd((byte) 1);
        qs2 b6 = b5.b();
        ps2 b7 = qs2.b(p84.class);
        b7.a(new lh3(1, 1, en7.class));
        b7.f = new ood();
        qs2 b8 = b7.b();
        ps2 b9 = qs2.b(zk2.class);
        b9.f = new jrd((byte) 1);
        qs2 b10 = b9.b();
        ps2 b11 = qs2.b(bm2.class);
        b11.a(lh3.b(zk2.class));
        b11.f = new fsd();
        qs2 b12 = b11.b();
        ps2 b13 = qs2.b(yle.class);
        b13.a(lh3.b(cn7.class));
        b13.f = new cmd((byte) 2);
        qs2 b14 = b13.b();
        ps2 b15 = qs2.b(zi9.class);
        b15.e = true;
        b15.a(new lh3(1, 1, yle.class));
        b15.f = new mkd();
        qs2 b16 = b15.b();
        yld yldVar = omd.n;
        Object[] objArr = {ysa.b, b2, b4, b6, b8, b10, b12, b14, b16};
        nff.a(9, objArr);
        return new ynd(9, objArr);
    }
}
