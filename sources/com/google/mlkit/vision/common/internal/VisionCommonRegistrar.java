package com.google.mlkit.vision.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class VisionCommonRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        pp2 b = qp2.b(oj7.class);
        b.a(new hf3(2, 0, nj7.class));
        b.f = cj2.f;
        Object[] objArr = {b.b()};
        for (int i = 0; i < 1; i++) {
            vfi vfiVar = gki.f;
            if (objArr[i] == null) {
                tag.j(dja.j(i, "at index "));
                return null;
            }
        }
        vfi vfiVar2 = gki.f;
        return new isi(1, objArr);
    }
}
