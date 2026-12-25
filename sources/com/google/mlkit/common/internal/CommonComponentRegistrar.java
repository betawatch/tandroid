package com.google.mlkit.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class CommonComponentRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        vu2 b = wu2.b(zt7.class);
        b.a(dl3.b(rt7.class));
        b.f = new k3d((byte) 1);
        wu2 b2 = b.b();
        vu2 b3 = wu2.b(tt7.class);
        b3.f = new rud((byte) 1);
        wu2 b4 = b3.b();
        vu2 b5 = wu2.b(oq9.class);
        b5.a(new dl3(2, 0, nq9.class));
        b5.f = new k3d((byte) 2);
        wu2 b6 = b5.b();
        vu2 b7 = wu2.b(qc4.class);
        b7.a(new dl3(1, 1, tt7.class));
        b7.f = new dod();
        wu2 b8 = b7.b();
        vu2 b9 = wu2.b(dn2.class);
        b9.f = new rud((byte) 2);
        wu2 b10 = b9.b();
        vu2 b11 = wu2.b(fo2.class);
        b11.a(dl3.b(dn2.class));
        b11.f = new bvd((byte) 2);
        wu2 b12 = b11.b();
        vu2 b13 = wu2.b(jxe.class);
        b13.a(dl3.b(rt7.class));
        b13.f = new cnd((byte) 3);
        wu2 b14 = b13.b();
        vu2 b15 = wu2.b(nq9.class);
        b15.e = true;
        b15.a(new dl3(1, 1, jxe.class));
        b15.f = new fwd();
        wu2 b16 = b15.b();
        pxd pxdVar = dyd.n;
        Object[] objArr = {f1b.b, b2, b4, b6, b8, b10, b12, b14, b16};
        xrf.a(9, objArr);
        return new nzd(9, objArr);
    }
}
