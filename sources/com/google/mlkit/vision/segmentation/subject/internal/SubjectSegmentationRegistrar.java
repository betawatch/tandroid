package com.google.mlkit.vision.segmentation.subject.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class SubjectSegmentationRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        kr2 b = lr2.b(l1e.class);
        b.a(zf3.b(ni7.class));
        b.f = odf.e;
        lr2 b2 = b.b();
        kr2 b3 = lr2.b(gpd.class);
        b3.a(zf3.b(l1e.class));
        b3.a(zf3.b(u64.class));
        b3.f = yk2.e;
        lr2 b4 = b3.b();
        mhd mhdVar = cid.f;
        Object[] objArr = {b2, b4};
        l8f.a(2, objArr);
        return cid.m(2, objArr);
    }
}
