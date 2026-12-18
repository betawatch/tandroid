package com.google.mlkit.vision.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class VisionCommonRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ut2 b = vt2.b(bv7.class);
        b.a(new ak3(2, 0, av7.class));
        b.f = en2.f;
        Object[] objArr = {b.b()};
        for (int i = 0; i < 1; i++) {
            tsf tsfVar = fxf.f;
            if (objArr[i] == null) {
                ild.c(le9.l(i, "at index "));
                return null;
            }
        }
        tsf tsfVar2 = fxf.f;
        return new k5g(1, objArr);
    }
}
