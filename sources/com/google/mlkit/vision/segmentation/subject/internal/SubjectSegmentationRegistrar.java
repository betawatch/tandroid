package com.google.mlkit.vision.segmentation.subject.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class SubjectSegmentationRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        nq2 b = oq2.b(y0e.class);
        b.a(ze3.b(rh7.class));
        b.f = cdf.e;
        oq2 b2 = b.b();
        nq2 b3 = oq2.b(uod.class);
        b3.a(ze3.b(y0e.class));
        b3.a(ze3.b(z54.class));
        b3.f = zj2.e;
        oq2 b4 = b3.b();
        ahd ahdVar = qhd.f;
        Object[] objArr = {b2, b4};
        z7f.a(2, objArr);
        return qhd.m(2, objArr);
    }
}
