package com.google.mlkit.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class CommonComponentRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        zr2 b = as2.b(ol7.class);
        b.a(vg3.b(gl7.class));
        b.f = new eid((byte) 0);
        as2 b2 = b.b();
        zr2 b3 = as2.b(il7.class);
        b3.f = new rod((byte) 0);
        as2 b4 = b3.b();
        zr2 b5 = as2.b(yg9.class);
        b5.a(new vg3(2, 0, xg9.class));
        b5.f = new eid((byte) 1);
        as2 b6 = b5.b();
        zr2 b7 = as2.b(v74.class);
        b7.a(new vg3(1, 1, il7.class));
        b7.f = new wld();
        as2 b8 = b7.b();
        zr2 b9 = as2.b(jk2.class);
        b9.f = new rod((byte) 1);
        as2 b10 = b9.b();
        zr2 b11 = as2.b(ll2.class);
        b11.a(vg3.b(jk2.class));
        b11.f = new npd();
        as2 b12 = b11.b();
        zr2 b13 = as2.b(fje.class);
        b13.a(vg3.b(gl7.class));
        b13.f = new kjd((byte) 2);
        as2 b14 = b13.b();
        zr2 b15 = as2.b(xg9.class);
        b15.e = true;
        b15.a(new vg3(1, 1, fje.class));
        b15.f = new uhd();
        as2 b16 = b15.b();
        gjd gjdVar = wjd.n;
        Object[] objArr = {uqa.b, b2, b4, b6, b8, b10, b12, b14, b16};
        ucf.a(9, objArr);
        return new gld(9, objArr);
    }
}
