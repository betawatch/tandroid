package com.google.mlkit.vision.segmentation.subject.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class SubjectSegmentationRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ds2 b = es2.b(a7e.class);
        b.a(zg3.b(zl7.class));
        b.f = cjf.e;
        es2 b2 = b.b();
        ds2 b3 = es2.b(wud.class);
        b3.a(zg3.b(a7e.class));
        b3.a(zg3.b(y74.class));
        b3.f = pl2.e;
        es2 b4 = b3.b();
        cnd cndVar = snd.f;
        Object[] objArr = {b2, b4};
        gef.a(2, objArr);
        return snd.m(2, objArr);
    }
}
