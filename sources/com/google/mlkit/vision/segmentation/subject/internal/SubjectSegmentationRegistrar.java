package com.google.mlkit.vision.segmentation.subject.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class SubjectSegmentationRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        as2 b = bs2.b(pvg.class);
        b.a(bi3.b(ym7.class));
        b.f = chi.e;
        bs2 b2 = b.b();
        as2 b3 = bs2.b(mjg.class);
        b3.a(bi3.b(pvg.class));
        b3.a(bi3.b(w84.class));
        b3.f = gn7.d;
        bs2 b4 = b3.b();
        tbg tbgVar = jcg.f;
        Object[] objArr = {b2, b4};
        x3i.a(2, objArr);
        return jcg.m(2, objArr);
    }
}
