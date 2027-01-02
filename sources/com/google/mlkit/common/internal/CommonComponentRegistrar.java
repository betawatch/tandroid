package com.google.mlkit.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class CommonComponentRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        pp2 b = qp2.b(qh7.class);
        b.a(hf3.b(ih7.class));
        b.f = new oqf((byte) 1);
        qp2 b2 = b.b();
        pp2 b3 = qp2.b(kh7.class);
        b3.f = new njf((byte) 2);
        qp2 b4 = b3.b();
        pp2 b5 = qp2.b(sa9.class);
        b5.a(new hf3(2, 0, ra9.class));
        b5.f = new oqf((byte) 2);
        qp2 b6 = b5.b();
        pp2 b7 = qp2.b(e54.class);
        b7.a(new hf3(1, 1, kh7.class));
        b7.f = new rhf();
        qp2 b8 = b7.b();
        pp2 b9 = qp2.b(ci2.class);
        b9.f = new njf((byte) 3);
        qp2 b10 = b9.b();
        pp2 b11 = qp2.b(cj2.class);
        b11.a(hf3.b(ci2.class));
        b11.f = new wof((byte) 3);
        qp2 b12 = b11.b();
        pp2 b13 = qp2.b(hjh.class);
        b13.a(hf3.b(ih7.class));
        b13.f = new qhf((byte) 4);
        qp2 b14 = b13.b();
        pp2 b15 = qp2.b(ra9.class);
        b15.e = true;
        b15.a(new hf3(1, 1, hjh.class));
        b15.f = new lqf();
        qp2 b16 = b15.b();
        pjg pjgVar = dkg.n;
        Object[] objArr = {dha.b, b2, b4, b6, b8, b10, b12, b14, b16};
        mhi.a(9, objArr);
        return new nlg(9, objArr);
    }
}
