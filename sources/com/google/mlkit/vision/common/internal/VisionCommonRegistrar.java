package com.google.mlkit.vision.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class VisionCommonRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ps2 b = qs2.b(ep7.class);
        b.a(new lh3(2, 0, dp7.class));
        b.f = wtf.e;
        Object[] objArr = {b.b()};
        for (int i = 0; i < 1; i++) {
            lif lifVar = xmf.f;
            if (objArr[i] == null) {
                zad.f(qs9.j(i, "at index "));
                return null;
            }
        }
        lif lifVar2 = xmf.f;
        return new cvf(1, objArr);
    }
}
