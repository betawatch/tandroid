package com.google.mlkit.vision.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class VisionCommonRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        xu2 b = yu2.b(mw7.class);
        b.a(new fl3(2, 0, lw7.class));
        b.f = ho2.f;
        Object[] objArr = {b.b()};
        for (int i = 0; i < 1; i++) {
            gvf gvfVar = szf.f;
            if (objArr[i] == null) {
                uod.j(dg9.m(i, "at index "));
                return null;
            }
        }
        gvf gvfVar2 = szf.f;
        return new w7g(1, objArr);
    }
}
