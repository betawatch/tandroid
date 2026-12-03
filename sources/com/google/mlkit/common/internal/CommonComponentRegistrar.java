package com.google.mlkit.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public class CommonComponentRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        vr2 b = wr2.b(xk7.class);
        b.a(qg3.b(pk7.class));
        b.f = new jgd((byte) 0);
        wr2 b2 = b.b();
        vr2 b3 = wr2.b(rk7.class);
        b3.f = new wmd((byte) 0);
        wr2 b4 = b3.b();
        vr2 b5 = wr2.b(if9.class);
        b5.a(new qg3(2, 0, hf9.class));
        b5.f = new jgd((byte) 1);
        wr2 b6 = b5.b();
        vr2 b7 = wr2.b(s74.class);
        b7.a(new qg3(1, 1, rk7.class));
        b7.f = new bkd();
        wr2 b8 = b7.b();
        vr2 b9 = wr2.b(fk2.class);
        b9.f = new wmd((byte) 1);
        wr2 b10 = b9.b();
        vr2 b11 = wr2.b(hl2.class);
        b11.a(qg3.b(fk2.class));
        b11.f = new snd();
        wr2 b12 = b11.b();
        vr2 b13 = wr2.b(khe.class);
        b13.a(qg3.b(pk7.class));
        b13.f = new phd((byte) 2);
        wr2 b14 = b13.b();
        vr2 b15 = wr2.b(hf9.class);
        b15.e = true;
        b15.a(new qg3(1, 1, khe.class));
        b15.f = new zfd();
        wr2 b16 = b15.b();
        lhd lhdVar = bid.n;
        Object[] objArr = {apa.b, b2, b4, b6, b8, b10, b12, b14, b16};
        waf.a(9, objArr);
        return new ljd(9, objArr);
    }
}
