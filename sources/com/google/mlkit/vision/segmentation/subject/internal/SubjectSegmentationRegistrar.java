package com.google.mlkit.vision.segmentation.subject.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class SubjectSegmentationRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ps2 b = qs2.b(c9e.class);
        b.a(lh3.b(zm7.class));
        b.f = elf.e;
        qs2 b2 = b.b();
        ps2 b3 = qs2.b(xwd.class);
        b3.a(lh3.b(c9e.class));
        b3.a(lh3.b(o84.class));
        b3.f = bm2.e;
        qs2 b4 = b3.b();
        epd epdVar = upd.f;
        Object[] objArr = {b2, b4};
        jgf.a(2, objArr);
        return upd.m(2, objArr);
    }
}
