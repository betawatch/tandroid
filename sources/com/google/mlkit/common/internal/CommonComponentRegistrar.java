package com.google.mlkit.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class CommonComponentRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ur2 b = vr2.b(wk7.class);
        b.a(pg3.b(ok7.class));
        b.f = new jgd((byte) 0);
        vr2 b2 = b.b();
        ur2 b3 = vr2.b(qk7.class);
        b3.f = new wmd((byte) 0);
        vr2 b4 = b3.b();
        ur2 b5 = vr2.b(hf9.class);
        b5.a(new pg3(2, 0, gf9.class));
        b5.f = new jgd((byte) 1);
        vr2 b6 = b5.b();
        ur2 b7 = vr2.b(r74.class);
        b7.a(new pg3(1, 1, qk7.class));
        b7.f = new bkd();
        vr2 b8 = b7.b();
        ur2 b9 = vr2.b(ek2.class);
        b9.f = new wmd((byte) 1);
        vr2 b10 = b9.b();
        ur2 b11 = vr2.b(gl2.class);
        b11.a(pg3.b(ek2.class));
        b11.f = new snd();
        vr2 b12 = b11.b();
        ur2 b13 = vr2.b(khe.class);
        b13.a(pg3.b(ok7.class));
        b13.f = new phd((byte) 2);
        vr2 b14 = b13.b();
        ur2 b15 = vr2.b(gf9.class);
        b15.e = true;
        b15.a(new pg3(1, 1, khe.class));
        b15.f = new zfd();
        vr2 b16 = b15.b();
        lhd lhdVar = bid.n;
        Object[] objArr = {zoa.b, b2, b4, b6, b8, b10, b12, b14, b16};
        waf.a(9, objArr);
        return new ljd(9, objArr);
    }
}
