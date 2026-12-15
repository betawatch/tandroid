package com.google.mlkit.vision.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class VisionCommonRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ps2 b = qs2.b(dp7.class);
        b.a(new lh3(2, 0, cp7.class));
        b.f = utf.e;
        Object[] objArr = {b.b()};
        for (int i = 0; i < 1; i++) {
            jif jifVar = vmf.f;
            if (objArr[i] == null) {
                xad.f(ps9.j(i, "at index "));
                return null;
            }
        }
        jif jifVar2 = vmf.f;
        return new avf(1, objArr);
    }
}
