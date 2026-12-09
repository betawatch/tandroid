package com.google.mlkit.vision.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class VisionCommonRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        es2 b = fs2.b(ro7.class);
        b.a(new ah3(2, 0, qo7.class));
        b.f = zrf.e;
        Object[] objArr = {b.b()};
        for (int i = 0; i < 1; i++) {
            pgf pgfVar = blf.f;
            if (objArr[i] == null) {
                c9d.i(op9.k(i, "at index "));
                return null;
            }
        }
        pgf pgfVar2 = blf.f;
        return new ftf(1, objArr);
    }
}
