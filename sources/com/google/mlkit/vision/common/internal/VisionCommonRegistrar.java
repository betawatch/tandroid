package com.google.mlkit.vision.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public class VisionCommonRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        hr2 b = ir2.b(dm7.class);
        b.a(new wf3(2, 0, cm7.class));
        b.f = mof.e;
        Object[] objArr = {b.b()};
        for (int i = 0; i < 1; i++) {
            cdf cdfVar = ohf.f;
            if (objArr[i] == null) {
                u5d.j(nm9.j(i, "at index "));
                return null;
            }
        }
        cdf cdfVar2 = ohf.f;
        return new spf(1, objArr);
    }
}
