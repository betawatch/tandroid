package com.google.mlkit.vision.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class VisionCommonRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        lq2 b = mq2.b(dm7.class);
        b.a(new kg3(2, 0, cm7.class));
        b.f = yj2.f;
        Object[] objArr = {b.b()};
        for (int i = 0; i < 1; i++) {
            cgi cgiVar = mki.f;
            if (objArr[i] == null) {
                scg.i(loa.k(i, "at index "));
                return null;
            }
        }
        cgi cgiVar2 = mki.f;
        return new psi(1, objArr);
    }
}
