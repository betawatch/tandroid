package com.google.mlkit.vision.segmentation.subject.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public class SubjectSegmentationRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        hr2 b = ir2.b(u3e.class);
        b.a(wf3.b(vj7.class));
        b.f = xff.e;
        ir2 b2 = b.b();
        hr2 b3 = ir2.b(qrd.class);
        b3.a(wf3.b(u3e.class));
        b3.a(wf3.b(w64.class));
        b3.f = tk2.e;
        ir2 b4 = b3.b();
        wjd wjdVar = mkd.f;
        Object[] objArr = {b2, b4};
        waf.a(2, objArr);
        return mkd.m(2, objArr);
    }
}
