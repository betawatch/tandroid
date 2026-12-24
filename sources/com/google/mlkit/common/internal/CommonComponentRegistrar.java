package com.google.mlkit.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class CommonComponentRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        xu2 b = yu2.b(nu7.class);
        b.a(fl3.b(fu7.class));
        b.f = new v4d((byte) 1);
        yu2 b2 = b.b();
        xu2 b3 = yu2.b(hu7.class);
        b3.f = new awd((byte) 1);
        yu2 b4 = b3.b();
        xu2 b5 = yu2.b(or9.class);
        b5.a(new fl3(2, 0, nr9.class));
        b5.f = new v4d((byte) 2);
        yu2 b6 = b5.b();
        xu2 b7 = yu2.b(sc4.class);
        b7.a(new fl3(1, 1, hu7.class));
        b7.f = new npd();
        yu2 b8 = b7.b();
        xu2 b9 = yu2.b(fn2.class);
        b9.f = new awd((byte) 2);
        yu2 b10 = b9.b();
        xu2 b11 = yu2.b(ho2.class);
        b11.a(fl3.b(fn2.class));
        b11.f = new kwd((byte) 2);
        yu2 b12 = b11.b();
        xu2 b13 = yu2.b(sye.class);
        b13.a(fl3.b(fu7.class));
        b13.f = new kod((byte) 3);
        yu2 b14 = b13.b();
        xu2 b15 = yu2.b(nr9.class);
        b15.e = true;
        b15.a(new fl3(1, 1, sye.class));
        b15.f = new oxd();
        yu2 b16 = b15.b();
        yyd yydVar = mzd.n;
        Object[] objArr = {f2b.b, b2, b4, b6, b8, b10, b12, b14, b16};
        ftf.a(9, objArr);
        return new w0e(9, objArr);
    }
}
