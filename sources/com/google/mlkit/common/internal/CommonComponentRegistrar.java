package com.google.mlkit.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class CommonComponentRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        lq2 b = mq2.b(fk7.class);
        b.a(kg3.b(xj7.class));
        b.f = new pqf((byte) 1);
        mq2 b2 = b.b();
        lq2 b3 = mq2.b(zj7.class);
        b3.f = new ojf((byte) 2);
        mq2 b4 = b3.b();
        lq2 b5 = mq2.b(le9.class);
        b5.a(new kg3(2, 0, ke9.class));
        b5.f = new pqf((byte) 2);
        mq2 b6 = b5.b();
        lq2 b7 = mq2.b(w64.class);
        b7.a(new kg3(1, 1, zj7.class));
        b7.f = new shf();
        mq2 b8 = b7.b();
        lq2 b9 = mq2.b(yi2.class);
        b9.f = new ojf((byte) 3);
        mq2 b10 = b9.b();
        lq2 b11 = mq2.b(yj2.class);
        b11.a(kg3.b(yi2.class));
        b11.f = new yof((byte) 3);
        mq2 b12 = b11.b();
        lq2 b13 = mq2.b(ojh.class);
        b13.a(kg3.b(xj7.class));
        b13.f = new rhf((byte) 4);
        mq2 b14 = b13.b();
        lq2 b15 = mq2.b(ke9.class);
        b15.e = true;
        b15.a(new kg3(1, 1, ojh.class));
        b15.f = new mqf();
        mq2 b16 = b15.b();
        vjg vjgVar = jkg.n;
        Object[] objArr = {yla.b, b2, b4, b6, b8, b10, b12, b14, b16};
        sfi.a(9, objArr);
        return new tlg(9, objArr);
    }
}
