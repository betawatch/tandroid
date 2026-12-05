package com.google.mlkit.vision.segmentation.subject.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class SubjectSegmentationRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        vr2 b = wr2.b(j6e.class);
        b.a(pg3.b(al7.class));
        b.f = lif.e;
        wr2 b2 = b.b();
        vr2 b3 = wr2.b(fud.class);
        b3.a(pg3.b(j6e.class));
        b3.a(pg3.b(r74.class));
        b3.f = gl2.e;
        wr2 b4 = b3.b();
        lmd lmdVar = bnd.f;
        Object[] objArr = {b2, b4};
        ndf.a(2, objArr);
        return bnd.m(2, objArr);
    }
}
