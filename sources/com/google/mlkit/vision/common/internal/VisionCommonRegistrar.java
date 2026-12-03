package com.google.mlkit.vision.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
