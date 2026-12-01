package com.google.mlkit.vision.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class VisionCommonRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        hr2 b = ir2.b(dm7.class);
        b.a(new wf3(2, 0, cm7.class));
        b.f = lof.e;
        Object[] objArr = {b.b()};
        for (int i = 0; i < 1; i++) {
            bdf bdfVar = nhf.f;
            if (objArr[i] == null) {
                s5d.j(mm9.j(i, "at index "));
                return null;
            }
        }
        bdf bdfVar2 = nhf.f;
        return new rpf(1, objArr);
    }
}
