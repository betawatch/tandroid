package com.google.mlkit.vision.segmentation.subject.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class SubjectSegmentationRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ur2 b = vr2.b(t4e.class);
        b.a(pg3.b(ok7.class));
        b.f = wgf.e;
        vr2 b2 = b.b();
        ur2 b3 = vr2.b(psd.class);
        b3.a(pg3.b(t4e.class));
        b3.a(pg3.b(r74.class));
        b3.f = gl2.e;
        vr2 b4 = b3.b();
        vkd vkdVar = lld.f;
        Object[] objArr = {b2, b4};
        vbf.a(2, objArr);
        return lld.m(2, objArr);
    }
}
