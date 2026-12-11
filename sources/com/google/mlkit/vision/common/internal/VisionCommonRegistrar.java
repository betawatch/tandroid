package com.google.mlkit.vision.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class VisionCommonRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ds2 b = es2.b(eo7.class);
        b.a(new zg3(2, 0, do7.class));
        b.f = rrf.e;
        Object[] objArr = {b.b()};
        for (int i = 0; i < 1; i++) {
            hgf hgfVar = tkf.f;
            if (objArr[i] == null) {
                t8d.i(gp9.k(i, "at index "));
                return null;
            }
        }
        hgf hgfVar2 = tkf.f;
        return new xsf(1, objArr);
    }
}
