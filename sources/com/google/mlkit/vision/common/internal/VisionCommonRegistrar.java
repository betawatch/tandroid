package com.google.mlkit.vision.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class VisionCommonRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        vr2 b = wr2.b(en7.class);
        b.a(new pg3(2, 0, dn7.class));
        b.f = arf.e;
        Object[] objArr = {b.b()};
        for (int i = 0; i < 1; i++) {
            qff qffVar = ckf.f;
            if (objArr[i] == null) {
                b8d.i(io9.j(i, "at index "));
                return null;
            }
        }
        qff qffVar2 = ckf.f;
        return new gsf(1, objArr);
    }
}
