package com.google.mlkit.vision.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public class VisionCommonRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ur2 b = vr2.b(tm7.class);
        b.a(new pg3(2, 0, sm7.class));
        b.f = mpf.e;
        Object[] objArr = {b.b()};
        for (int i = 0; i < 1; i++) {
            cef cefVar = oif.f;
            if (objArr[i] == null) {
                h7d.j(dn9.k(i, "at index "));
                return null;
            }
        }
        cef cefVar2 = oif.f;
        return new sqf(1, objArr);
    }
}
