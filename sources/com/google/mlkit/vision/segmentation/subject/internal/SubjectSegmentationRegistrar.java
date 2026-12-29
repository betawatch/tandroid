package com.google.mlkit.vision.segmentation.subject.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class SubjectSegmentationRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        bs2 b = cs2.b(jzg.class);
        b.a(ci3.b(do7.class));
        b.f = wki.e;
        cs2 b2 = b.b();
        bs2 b3 = cs2.b(gng.class);
        b3.a(ci3.b(jzg.class));
        b3.a(ci3.b(x84.class));
        b3.f = lo7.d;
        cs2 b4 = b3.b();
        nfg nfgVar = dgg.f;
        Object[] objArr = {b2, b4};
        p7i.a(2, objArr);
        return dgg.m(2, objArr);
    }
}
