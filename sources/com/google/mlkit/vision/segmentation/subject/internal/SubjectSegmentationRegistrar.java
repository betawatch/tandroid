package com.google.mlkit.vision.segmentation.subject.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
