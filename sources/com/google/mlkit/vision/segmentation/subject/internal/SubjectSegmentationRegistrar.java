package com.google.mlkit.vision.segmentation.subject.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class SubjectSegmentationRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ps2 b = qs2.b(e9e.class);
        b.a(lh3.b(an7.class));
        b.f = glf.e;
        qs2 b2 = b.b();
        ps2 b3 = qs2.b(zwd.class);
        b3.a(lh3.b(e9e.class));
        b3.a(lh3.b(p84.class));
        b3.f = bm2.e;
        qs2 b4 = b3.b();
        gpd gpdVar = wpd.f;
        Object[] objArr = {b2, b4};
        lgf.a(2, objArr);
        return wpd.m(2, objArr);
    }
}
