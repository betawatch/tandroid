package com.google.mlkit.vision.segmentation.subject.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class SubjectSegmentationRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        vu2 b = wu2.b(tke.class);
        b.a(dl3.b(rt7.class));
        b.f = f6g.e;
        wu2 b2 = b.b();
        vu2 b3 = wu2.b(o8e.class);
        b3.a(dl3.b(tke.class));
        b3.a(dl3.b(qc4.class));
        b3.f = zt7.d;
        wu2 b4 = b3.b();
        v0e v0eVar = l1e.f;
        Object[] objArr = {b2, b4};
        msf.a(2, objArr);
        return l1e.m(2, objArr);
    }
}
