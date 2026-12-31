package com.google.mlkit.vision.segmentation.subject.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class SubjectSegmentationRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        lq2 b = mq2.b(x6h.class);
        b.a(kg3.b(xj7.class));
        b.f = hsi.e;
        mq2 b2 = b.b();
        lq2 b3 = mq2.b(vug.class);
        b3.a(kg3.b(x6h.class));
        b3.a(kg3.b(w64.class));
        b3.f = fk7.e;
        mq2 b4 = b3.b();
        cng cngVar = sng.f;
        Object[] objArr = {b2, b4};
        ngi.a(2, objArr);
        return sng.m(2, objArr);
    }
}
