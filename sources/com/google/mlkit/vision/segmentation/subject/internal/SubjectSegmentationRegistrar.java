package com.google.mlkit.vision.segmentation.subject.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public class SubjectSegmentationRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ns2 b = os2.b(oce.class);
        b.a(ih3.b(eo7.class));
        b.f = rof.e;
        os2 b2 = b.b();
        ns2 b3 = os2.b(m0e.class);
        b3.a(ih3.b(oce.class));
        b3.a(ih3.b(m84.class));
        b3.f = bm2.e;
        os2 b4 = b3.b();
        qsd qsdVar = gtd.f;
        Object[] objArr = {b2, b4};
        tjf.a(2, objArr);
        return gtd.m(2, objArr);
    }
}
