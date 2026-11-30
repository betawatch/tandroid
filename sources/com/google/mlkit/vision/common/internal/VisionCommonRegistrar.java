package com.google.mlkit.vision.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class VisionCommonRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        oq2 b = pq2.b(dl7.class);
        b.a(new cf3(2, 0, cl7.class));
        b.f = jnf.e;
        Object[] objArr = {b.b()};
        for (int i = 0; i < 1; i++) {
            zbf zbfVar = lgf.f;
            if (objArr[i] == null) {
                p4d.j(jl9.j(i, "at index "));
                return null;
            }
        }
        zbf zbfVar2 = lgf.f;
        return new pof(1, objArr);
    }
}
