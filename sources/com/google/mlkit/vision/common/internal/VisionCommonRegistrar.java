package com.google.mlkit.vision.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class VisionCommonRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        vu2 b = wu2.b(yv7.class);
        b.a(new dl3(2, 0, xv7.class));
        b.f = fo2.f;
        Object[] objArr = {b.b()};
        for (int i = 0; i < 1; i++) {
            xtf xtfVar = jyf.f;
            if (objArr[i] == null) {
                pod.j(bxb.i(i, "at index "));
                return null;
            }
        }
        xtf xtfVar2 = jyf.f;
        return new n6g(1, objArr);
    }
}
