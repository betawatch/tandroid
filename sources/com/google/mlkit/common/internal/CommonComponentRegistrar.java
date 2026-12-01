package com.google.mlkit.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class CommonComponentRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        hr2 b = ir2.b(dk7.class);
        b.a(wf3.b(vj7.class));
        b.f = new kfd((byte) 0);
        ir2 b2 = b.b();
        hr2 b3 = ir2.b(xj7.class);
        b3.f = new wld((byte) 0);
        ir2 b4 = b3.b();
        hr2 b5 = ir2.b(re9.class);
        b5.a(new wf3(2, 0, qe9.class));
        b5.f = new kfd((byte) 1);
        ir2 b6 = b5.b();
        hr2 b7 = ir2.b(x64.class);
        b7.a(new wf3(1, 1, xj7.class));
        b7.f = new cjd();
        ir2 b8 = b7.b();
        hr2 b9 = ir2.b(rj2.class);
        b9.f = new wld((byte) 1);
        ir2 b10 = b9.b();
        hr2 b11 = ir2.b(tk2.class);
        b11.a(wf3.b(rj2.class));
        b11.f = new smd();
        ir2 b12 = b11.b();
        hr2 b13 = ir2.b(mge.class);
        b13.a(wf3.b(vj7.class));
        b13.f = new qgd((byte) 2);
        ir2 b14 = b13.b();
        hr2 b15 = ir2.b(qe9.class);
        b15.e = true;
        b15.a(new wf3(1, 1, mge.class));
        b15.f = new afd();
        ir2 b16 = b15.b();
        mgd mgdVar = chd.n;
        Object[] objArr = {koa.b, b2, b4, b6, b8, b10, b12, b14, b16};
        w9f.a(9, objArr);
        return new mid(9, objArr);
    }
}
