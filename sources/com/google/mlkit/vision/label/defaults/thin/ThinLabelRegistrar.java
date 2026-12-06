package com.google.mlkit.vision.label.defaults.thin;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class ThinLabelRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        zr2 b = as2.b(n6e.class);
        b.a(vg3.b(gl7.class));
        b.f = lcf.r;
        as2 b2 = b.b();
        zr2 b3 = as2.b(n0e.class);
        b3.a(vg3.b(n6e.class));
        b3.a(vg3.b(v74.class));
        b3.f = rif.s;
        as2 b4 = b3.b();
        zr2 b5 = as2.b(jn7.class);
        b5.e = true;
        b5.a(new vg3(1, 1, n0e.class));
        b5.f = grf.s;
        as2 b6 = b5.b();
        ipd ipdVar = tpd.f;
        Object[] objArr = {b2, b4, b6};
        aef.a(3, objArr);
        return new msd(3, objArr);
    }
}
