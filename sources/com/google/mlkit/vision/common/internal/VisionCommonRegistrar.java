package com.google.mlkit.vision.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class VisionCommonRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        nq2 b = oq2.b(bk7.class);
        b.a(new ze3(2, 0, ak7.class));
        b.f = rlf.e;
        Object[] objArr = {b.b()};
        for (int i = 0; i < 1; i++) {
            haf hafVar = tef.f;
            if (objArr[i] == null) {
                m6d.h(ck9.k(i, "at index "));
                return null;
            }
        }
        haf hafVar2 = tef.f;
        return new xmf(1, objArr);
    }
}
