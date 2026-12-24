package com.google.mlkit.vision.segmentation.subject.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class SubjectSegmentationRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        xu2 b = yu2.b(cme.class);
        b.a(fl3.b(fu7.class));
        b.f = o7g.e;
        yu2 b2 = b.b();
        xu2 b3 = yu2.b(x9e.class);
        b3.a(fl3.b(cme.class));
        b3.a(fl3.b(sc4.class));
        b3.f = nu7.d;
        yu2 b4 = b3.b();
        e2e e2eVar = u2e.f;
        Object[] objArr = {b2, b4};
        utf.a(2, objArr);
        return u2e.m(2, objArr);
    }
}
