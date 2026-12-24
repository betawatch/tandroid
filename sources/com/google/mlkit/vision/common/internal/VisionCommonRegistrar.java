package com.google.mlkit.vision.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public class VisionCommonRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ns2 b = os2.b(iq7.class);
        b.a(new ih3(2, 0, hq7.class));
        b.f = gxf.e;
        Object[] objArr = {b.b()};
        for (int i = 0; i < 1; i++) {
            wlf wlfVar = iqf.f;
            if (objArr[i] == null) {
                hed.e(nu9.k(i, "at index "));
                return null;
            }
        }
        wlf wlfVar2 = iqf.f;
        return new myf(1, objArr);
    }
}
