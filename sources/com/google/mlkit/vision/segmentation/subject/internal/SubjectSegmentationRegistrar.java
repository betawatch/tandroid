package com.google.mlkit.vision.segmentation.subject.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
