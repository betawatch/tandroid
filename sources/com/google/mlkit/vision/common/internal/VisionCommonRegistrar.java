package com.google.mlkit.vision.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public class VisionCommonRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ns2 b = os2.b(iq7.class);
        b.a(new ih3(2, 0, hq7.class));
        b.f = gxf.e;
        Object[] objArr = {b.b()};
        for (int i = 0; i < 1; i++) {
            vlf vlfVar = hqf.f;
            if (objArr[i] == null) {
                hed.f(nu9.k(i, "at index "));
                return null;
            }
        }
        vlf vlfVar2 = hqf.f;
        return new myf(1, objArr);
    }
}
