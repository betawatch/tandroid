package com.google.mlkit.vision.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
