package com.google.mlkit.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public class CommonComponentRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        hr2 b = ir2.b(dk7.class);
        b.a(wf3.b(vj7.class));
        b.f = new lfd((byte) 0);
        ir2 b2 = b.b();
        hr2 b3 = ir2.b(xj7.class);
        b3.f = new xld((byte) 0);
        ir2 b4 = b3.b();
        hr2 b5 = ir2.b(se9.class);
        b5.a(new wf3(2, 0, re9.class));
        b5.f = new lfd((byte) 1);
        ir2 b6 = b5.b();
        hr2 b7 = ir2.b(w64.class);
        b7.a(new wf3(1, 1, xj7.class));
        b7.f = new djd();
        ir2 b8 = b7.b();
        hr2 b9 = ir2.b(rj2.class);
        b9.f = new xld((byte) 1);
        ir2 b10 = b9.b();
        hr2 b11 = ir2.b(tk2.class);
        b11.a(wf3.b(rj2.class));
        b11.f = new tmd();
        ir2 b12 = b11.b();
        hr2 b13 = ir2.b(nge.class);
        b13.a(wf3.b(vj7.class));
        b13.f = new rgd((byte) 2);
        ir2 b14 = b13.b();
        hr2 b15 = ir2.b(re9.class);
        b15.e = true;
        b15.a(new wf3(1, 1, nge.class));
        b15.f = new bfd();
        ir2 b16 = b15.b();
        ngd ngdVar = dhd.n;
        Object[] objArr = {loa.b, b2, b4, b6, b8, b10, b12, b14, b16};
        x9f.a(9, objArr);
        return new nid(9, objArr);
    }
}
