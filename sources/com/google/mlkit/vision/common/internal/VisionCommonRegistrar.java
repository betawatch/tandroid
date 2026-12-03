package com.google.mlkit.vision.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public class VisionCommonRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        vr2 b = wr2.b(tm7.class);
        b.a(new qg3(2, 0, sm7.class));
        b.f = lpf.e;
        Object[] objArr = {b.b()};
        for (int i = 0; i < 1; i++) {
            bef befVar = nif.f;
            if (objArr[i] == null) {
                h7d.j(ep9.j(i, "at index "));
                return null;
            }
        }
        bef befVar2 = nif.f;
        return new rqf(1, objArr);
    }
}
