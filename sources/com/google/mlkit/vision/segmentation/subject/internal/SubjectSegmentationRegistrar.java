package com.google.mlkit.vision.segmentation.subject.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class SubjectSegmentationRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        hr2 b = ir2.b(t3e.class);
        b.a(wf3.b(vj7.class));
        b.f = wff.e;
        ir2 b2 = b.b();
        hr2 b3 = ir2.b(prd.class);
        b3.a(wf3.b(t3e.class));
        b3.a(wf3.b(x64.class));
        b3.f = tk2.e;
        ir2 b4 = b3.b();
        vjd vjdVar = lkd.f;
        Object[] objArr = {b2, b4};
        vaf.a(2, objArr);
        return lkd.m(2, objArr);
    }
}
