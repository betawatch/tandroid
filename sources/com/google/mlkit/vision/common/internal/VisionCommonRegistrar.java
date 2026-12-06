package com.google.mlkit.vision.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class VisionCommonRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        zr2 b = as2.b(kn7.class);
        b.a(new vg3(2, 0, jn7.class));
        b.f = grf.e;
        Object[] objArr = {b.b()};
        for (int i = 0; i < 1; i++) {
            wff wffVar = ikf.f;
            if (objArr[i] == null) {
                i8d.i(to9.k(i, "at index "));
                return null;
            }
        }
        wff wffVar2 = ikf.f;
        return new msf(1, objArr);
    }
}
