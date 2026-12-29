package com.google.mlkit.vision.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class VisionCommonRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        bs2 b = cs2.b(jq7.class);
        b.a(new ci3(2, 0, iq7.class));
        b.f = ll2.f;
        Object[] objArr = {b.b()};
        for (int i = 0; i < 1; i++) {
            o8i o8iVar = zci.f;
            if (objArr[i] == null) {
                i3g.j(mob.j(i, "at index "));
                return null;
            }
        }
        o8i o8iVar2 = zci.f;
        return new eli(1, objArr);
    }
}
