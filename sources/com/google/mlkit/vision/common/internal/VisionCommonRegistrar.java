package com.google.mlkit.vision.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class VisionCommonRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ps2 b = qs2.b(ap7.class);
        b.a(new lh3(2, 0, zo7.class));
        b.f = ktf.e;
        Object[] objArr = {b.b()};
        for (int i = 0; i < 1; i++) {
            zhf zhfVar = lmf.f;
            if (objArr[i] == null) {
                oad.f(ms9.j(i, "at index "));
                return null;
            }
        }
        zhf zhfVar2 = lmf.f;
        return new quf(1, objArr);
    }
}
