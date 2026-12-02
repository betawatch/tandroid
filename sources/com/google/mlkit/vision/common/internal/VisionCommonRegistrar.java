package com.google.mlkit.vision.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
