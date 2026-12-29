package com.google.mlkit.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class CommonComponentRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        bs2 b = cs2.b(lo7.class);
        b.a(ci3.b(do7.class));
        b.f = new mif((byte) 1);
        cs2 b2 = b.b();
        bs2 b3 = cs2.b(fo7.class);
        b3.f = new k9g((byte) 1);
        cs2 b4 = b3.b();
        bs2 b5 = cs2.b(vj9.class);
        b5.a(new ci3(2, 0, uj9.class));
        b5.f = new mif((byte) 2);
        cs2 b6 = b5.b();
        bs2 b7 = cs2.b(x84.class);
        b7.a(new ci3(1, 1, fo7.class));
        b7.f = new w2g();
        cs2 b8 = b7.b();
        bs2 b9 = cs2.b(kk2.class);
        b9.f = new k9g((byte) 2);
        cs2 b10 = b9.b();
        bs2 b11 = cs2.b(ll2.class);
        b11.a(ci3.b(kk2.class));
        b11.f = new vgf((byte) 3);
        cs2 b12 = b11.b();
        bs2 b13 = cs2.b(ach.class);
        b13.a(ci3.b(do7.class));
        b13.f = new v1g((byte) 3);
        cs2 b14 = b13.b();
        bs2 b15 = cs2.b(uj9.class);
        b15.e = true;
        b15.a(new ci3(1, 1, ach.class));
        b15.f = new jif();
        cs2 b16 = b15.b();
        gcg gcgVar = ucg.n;
        Object[] objArr = {ssa.b, b2, b4, b6, b8, b10, b12, b14, b16};
        d7i.a(9, objArr);
        return new eeg(9, objArr);
    }
}
