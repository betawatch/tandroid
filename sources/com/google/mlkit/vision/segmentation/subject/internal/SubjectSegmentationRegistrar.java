package com.google.mlkit.vision.segmentation.subject.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class SubjectSegmentationRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        zr2 b = as2.b(o6e.class);
        b.a(vg3.b(gl7.class));
        b.f = rif.e;
        as2 b2 = b.b();
        zr2 b3 = as2.b(kud.class);
        b3.a(vg3.b(o6e.class));
        b3.a(vg3.b(v74.class));
        b3.f = ll2.e;
        as2 b4 = b3.b();
        qmd qmdVar = gnd.f;
        Object[] objArr = {b2, b4};
        tdf.a(2, objArr);
        return gnd.m(2, objArr);
    }
}
