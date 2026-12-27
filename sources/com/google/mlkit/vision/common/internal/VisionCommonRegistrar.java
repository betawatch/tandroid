package com.google.mlkit.vision.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class VisionCommonRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ou2 b = pu2.b(uv7.class);
        b.a(new wk3(2, 0, tv7.class));
        b.f = yn2.f;
        Object[] objArr = {b.b()};
        for (int i = 0; i < 1; i++) {
            ych ychVar = jhh.f;
            if (objArr[i] == null) {
                j9f.i(uwb.i(i, "at index "));
                return null;
            }
        }
        ych ychVar2 = jhh.f;
        return new oph(1, objArr);
    }
}
