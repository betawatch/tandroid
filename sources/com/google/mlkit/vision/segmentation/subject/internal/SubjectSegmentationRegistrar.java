package com.google.mlkit.vision.segmentation.subject.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class SubjectSegmentationRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ps2 b = qs2.b(g9e.class);
        b.a(lh3.b(cn7.class));
        b.f = ilf.e;
        qs2 b2 = b.b();
        ps2 b3 = qs2.b(bxd.class);
        b3.a(lh3.b(g9e.class));
        b3.a(lh3.b(p84.class));
        b3.f = bm2.e;
        qs2 b4 = b3.b();
        ipd ipdVar = ypd.f;
        Object[] objArr = {b2, b4};
        ngf.a(2, objArr);
        return ypd.m(2, objArr);
    }
}
