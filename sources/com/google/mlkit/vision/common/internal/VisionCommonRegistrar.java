package com.google.mlkit.vision.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class VisionCommonRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ur2 b = vr2.b(sm7.class);
        b.a(new pg3(2, 0, rm7.class));
        b.f = lpf.e;
        Object[] objArr = {b.b()};
        for (int i = 0; i < 1; i++) {
            bef befVar = nif.f;
            if (objArr[i] == null) {
                g7d.j(cn9.k(i, "at index "));
                return null;
            }
        }
        bef befVar2 = nif.f;
        return new rqf(1, objArr);
    }
}
