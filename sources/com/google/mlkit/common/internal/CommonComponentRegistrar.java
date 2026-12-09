package com.google.mlkit.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class CommonComponentRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        es2 b = fs2.b(um7.class);
        b.a(ah3.b(mm7.class));
        b.f = new xid((byte) 0);
        fs2 b2 = b.b();
        es2 b3 = fs2.b(om7.class);
        b3.f = new kpd((byte) 0);
        fs2 b4 = b3.b();
        es2 b5 = fs2.b(bi9.class);
        b5.a(new ah3(2, 0, ai9.class));
        b5.f = new xid((byte) 1);
        fs2 b6 = b5.b();
        es2 b7 = fs2.b(z74.class);
        b7.a(new ah3(1, 1, om7.class));
        b7.f = new pmd();
        fs2 b8 = b7.b();
        es2 b9 = fs2.b(nk2.class);
        b9.f = new kpd((byte) 1);
        fs2 b10 = b9.b();
        es2 b11 = fs2.b(pl2.class);
        b11.a(ah3.b(nk2.class));
        b11.f = new gqd();
        fs2 b12 = b11.b();
        es2 b13 = fs2.b(yje.class);
        b13.a(ah3.b(mm7.class));
        b13.f = new dkd((byte) 2);
        fs2 b14 = b13.b();
        es2 b15 = fs2.b(ai9.class);
        b15.e = true;
        b15.a(new ah3(1, 1, yje.class));
        b15.f = new nid();
        fs2 b16 = b15.b();
        zjd zjdVar = pkd.n;
        Object[] objArr = {qra.b, b2, b4, b6, b8, b10, b12, b14, b16};
        odf.a(9, objArr);
        return new zld(9, objArr);
    }
}
