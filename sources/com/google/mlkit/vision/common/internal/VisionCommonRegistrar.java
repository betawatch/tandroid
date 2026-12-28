package com.google.mlkit.vision.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class VisionCommonRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        as2 b = bs2.b(ep7.class);
        b.a(new bi3(2, 0, dp7.class));
        b.f = kl2.f;
        Object[] objArr = {b.b()};
        for (int i = 0; i < 1; i++) {
            v4i v4iVar = g9i.f;
            if (objArr[i] == null) {
                i1g.h(emb.j(i, "at index "));
                return null;
            }
        }
        v4i v4iVar2 = g9i.f;
        return new khi(1, objArr);
    }
}
