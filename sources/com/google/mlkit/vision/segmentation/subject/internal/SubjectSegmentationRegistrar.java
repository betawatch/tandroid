package com.google.mlkit.vision.segmentation.subject.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class SubjectSegmentationRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        pu2 b = qu2.b(i5g.class);
        b.a(xk3.b(bu7.class));
        b.f = vqh.e;
        qu2 b2 = b.b();
        pu2 b3 = qu2.b(etf.class);
        b3.a(xk3.b(i5g.class));
        b3.a(xk3.b(lc4.class));
        b3.f = ju7.d;
        qu2 b4 = b3.b();
        llf llfVar = bmf.f;
        Object[] objArr = {b2, b4};
        fdh.a(2, objArr);
        return bmf.m(2, objArr);
    }
}
