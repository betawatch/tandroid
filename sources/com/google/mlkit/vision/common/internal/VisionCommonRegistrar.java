package com.google.mlkit.vision.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class VisionCommonRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        kr2 b = lr2.b(wk7.class);
        b.a(new zf3(2, 0, vk7.class));
        b.f = dmf.e;
        Object[] objArr = {b.b()};
        for (int i = 0; i < 1; i++) {
            taf tafVar = fff.f;
            if (objArr[i] == null) {
                w3d.j(mk9.k(i, "at index "));
                return null;
            }
        }
        taf tafVar2 = fff.f;
        return new jnf(1, objArr);
    }
}
