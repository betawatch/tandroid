package com.google.mlkit.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public class CommonComponentRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ur2 b = vr2.b(xk7.class);
        b.a(pg3.b(pk7.class));
        b.f = new kgd((byte) 0);
        vr2 b2 = b.b();
        ur2 b3 = vr2.b(rk7.class);
        b3.f = new xmd((byte) 0);
        vr2 b4 = b3.b();
        ur2 b5 = vr2.b(if9.class);
        b5.a(new pg3(2, 0, hf9.class));
        b5.f = new kgd((byte) 1);
        vr2 b6 = b5.b();
        ur2 b7 = vr2.b(r74.class);
        b7.a(new pg3(1, 1, rk7.class));
        b7.f = new ckd();
        vr2 b8 = b7.b();
        ur2 b9 = vr2.b(ek2.class);
        b9.f = new xmd((byte) 1);
        vr2 b10 = b9.b();
        ur2 b11 = vr2.b(gl2.class);
        b11.a(pg3.b(ek2.class));
        b11.f = new tnd();
        vr2 b12 = b11.b();
        ur2 b13 = vr2.b(lhe.class);
        b13.a(pg3.b(pk7.class));
        b13.f = new qhd((byte) 2);
        vr2 b14 = b13.b();
        ur2 b15 = vr2.b(hf9.class);
        b15.e = true;
        b15.a(new pg3(1, 1, lhe.class));
        b15.f = new agd();
        vr2 b16 = b15.b();
        mhd mhdVar = cid.n;
        Object[] objArr = {apa.b, b2, b4, b6, b8, b10, b12, b14, b16};
        xaf.a(9, objArr);
        return new mjd(9, objArr);
    }
}
