package com.google.mlkit.vision.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class VisionCommonRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ps2 b = qs2.b(gp7.class);
        b.a(new lh3(2, 0, fp7.class));
        b.f = ytf.e;
        Object[] objArr = {b.b()};
        for (int i = 0; i < 1; i++) {
            nif nifVar = zmf.f;
            if (objArr[i] == null) {
                bbd.f(ss9.j(i, "at index "));
                return null;
            }
        }
        nif nifVar2 = zmf.f;
        return new evf(1, objArr);
    }
}
