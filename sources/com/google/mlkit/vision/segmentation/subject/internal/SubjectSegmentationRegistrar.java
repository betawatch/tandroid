package com.google.mlkit.vision.segmentation.subject.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class SubjectSegmentationRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        oq2 b = pq2.b(r2e.class);
        b.a(cf3.b(ui7.class));
        b.f = uef.e;
        pq2 b2 = b.b();
        oq2 b3 = pq2.b(mqd.class);
        b3.a(cf3.b(r2e.class));
        b3.a(cf3.b(b64.class));
        b3.f = ak2.e;
        pq2 b4 = b3.b();
        sid sidVar = ijd.f;
        Object[] objArr = {b2, b4};
        s9f.a(2, objArr);
        return ijd.m(2, objArr);
    }
}
