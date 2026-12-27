package com.google.mlkit.vision.segmentation.subject.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class SubjectSegmentationRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ou2 b = pu2.b(t3g.class);
        b.a(wk3.b(nt7.class));
        b.f = gph.e;
        pu2 b2 = b.b();
        ou2 b3 = pu2.b(prf.class);
        b3.a(wk3.b(t3g.class));
        b3.a(wk3.b(kc4.class));
        b3.f = vt7.d;
        pu2 b4 = b3.b();
        wjf wjfVar = mkf.f;
        Object[] objArr = {b2, b4};
        rbh.a(2, objArr);
        return mkf.m(2, objArr);
    }
}
