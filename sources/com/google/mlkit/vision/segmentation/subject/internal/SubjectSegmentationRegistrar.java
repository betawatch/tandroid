package com.google.mlkit.vision.segmentation.subject.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class SubjectSegmentationRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ut2 b = vt2.b(mje.class);
        b.a(ak3.b(ts7.class));
        b.f = c5g.e;
        vt2 b2 = b.b();
        ut2 b3 = vt2.b(i7e.class);
        b3.a(ak3.b(mje.class));
        b3.a(ak3.b(mb4.class));
        b3.f = bt7.d;
        vt2 b4 = b3.b();
        qzd qzdVar = g0e.f;
        Object[] objArr = {b2, b4};
        hrf.a(2, objArr);
        return g0e.m(2, objArr);
    }
}
