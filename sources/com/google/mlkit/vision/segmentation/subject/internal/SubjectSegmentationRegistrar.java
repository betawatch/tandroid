package com.google.mlkit.vision.segmentation.subject.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public class SubjectSegmentationRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        vr2 b = wr2.b(t4e.class);
        b.a(qg3.b(pk7.class));
        b.f = wgf.e;
        wr2 b2 = b.b();
        vr2 b3 = wr2.b(psd.class);
        b3.a(qg3.b(t4e.class));
        b3.a(qg3.b(s74.class));
        b3.f = hl2.e;
        wr2 b4 = b3.b();
        vkd vkdVar = lld.f;
        Object[] objArr = {b2, b4};
        vbf.a(2, objArr);
        return lld.m(2, objArr);
    }
}
