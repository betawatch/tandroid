package com.google.mlkit.vision.segmentation.subject.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public class SubjectSegmentationRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ur2 b = vr2.b(u4e.class);
        b.a(pg3.b(pk7.class));
        b.f = xgf.e;
        vr2 b2 = b.b();
        ur2 b3 = vr2.b(qsd.class);
        b3.a(pg3.b(u4e.class));
        b3.a(pg3.b(r74.class));
        b3.f = gl2.e;
        vr2 b4 = b3.b();
        wkd wkdVar = mld.f;
        Object[] objArr = {b2, b4};
        wbf.a(2, objArr);
        return mld.m(2, objArr);
    }
}
