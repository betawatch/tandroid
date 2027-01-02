package com.google.mlkit.vision.label.defaults.thin;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class ThinLabelRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        pp2 b = qp2.b(p6h.class);
        b.a(hf3.b(ih7.class));
        b.f = qii.r;
        qp2 b2 = b.b();
        pp2 b3 = qp2.b(q0h.class);
        b3.a(hf3.b(p6h.class));
        b3.a(hf3.b(e54.class));
        b3.f = asi.s;
        qp2 b4 = b3.b();
        pp2 b5 = qp2.b(nj7.class);
        b5.e = true;
        b5.a(new hf3(1, 1, q0h.class));
        b5.f = cj2.w;
        qp2 b6 = b5.b();
        opg opgVar = xpg.f;
        Object[] objArr = {b2, b4, b6};
        qji.a(3, objArr);
        return new psg(3, objArr);
    }
}
