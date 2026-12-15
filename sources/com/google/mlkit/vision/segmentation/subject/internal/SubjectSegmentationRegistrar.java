package com.google.mlkit.vision.segmentation.subject.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class SubjectSegmentationRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ps2 b = qs2.b(s8e.class);
        b.a(lh3.b(wm7.class));
        b.f = ukf.e;
        qs2 b2 = b.b();
        ps2 b3 = qs2.b(nwd.class);
        b3.a(lh3.b(s8e.class));
        b3.a(lh3.b(m84.class));
        b3.f = bm2.e;
        qs2 b4 = b3.b();
        uod uodVar = kpd.f;
        Object[] objArr = {b2, b4};
        zff.a(2, objArr);
        return kpd.m(2, objArr);
    }
}
