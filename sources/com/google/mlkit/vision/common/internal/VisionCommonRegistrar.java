package com.google.mlkit.vision.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class VisionCommonRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        pu2 b = qu2.b(iw7.class);
        b.a(new xk3(2, 0, hw7.class));
        b.f = zn2.f;
        Object[] objArr = {b.b()};
        for (int i = 0; i < 1; i++) {
            neh nehVar = yih.f;
            if (objArr[i] == null) {
                yaf.i(ayb.i(i, "at index "));
                return null;
            }
        }
        neh nehVar2 = yih.f;
        return new drh(1, objArr);
    }
}
