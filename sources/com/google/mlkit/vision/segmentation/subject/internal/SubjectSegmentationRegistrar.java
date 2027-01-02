package com.google.mlkit.vision.segmentation.subject.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class SubjectSegmentationRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        pp2 b = qp2.b(q6h.class);
        b.a(hf3.b(ih7.class));
        b.f = asi.e;
        qp2 b2 = b.b();
        pp2 b3 = qp2.b(oug.class);
        b3.a(hf3.b(q6h.class));
        b3.a(hf3.b(e54.class));
        b3.f = qh7.e;
        qp2 b4 = b3.b();
        xmg xmgVar = nng.f;
        Object[] objArr = {b2, b4};
        gji.a(2, objArr);
        return nng.m(2, objArr);
    }
}
