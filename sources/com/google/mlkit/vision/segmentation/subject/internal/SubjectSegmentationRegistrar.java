package com.google.mlkit.vision.segmentation.subject.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class SubjectSegmentationRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        es2 b = fs2.b(h7e.class);
        b.a(ah3.b(mm7.class));
        b.f = kjf.e;
        fs2 b2 = b.b();
        es2 b3 = fs2.b(cvd.class);
        b3.a(ah3.b(h7e.class));
        b3.a(ah3.b(z74.class));
        b3.f = pl2.e;
        fs2 b4 = b3.b();
        jnd jndVar = znd.f;
        Object[] objArr = {b2, b4};
        oef.a(2, objArr);
        return znd.m(2, objArr);
    }
}
