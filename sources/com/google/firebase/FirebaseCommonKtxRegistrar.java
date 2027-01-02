package com.google.firebase;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<qp2> getComponents() {
        pp2 a = qp2.a(new y19(ff0.class, xw2.class));
        a.a(new hf3(new y19(ff0.class, Executor.class), 1, 0));
        a.f = kfi.b;
        qp2 b = a.b();
        pp2 a2 = qp2.a(new y19(v46.class, xw2.class));
        a2.a(new hf3(new y19(v46.class, Executor.class), 1, 0));
        a2.f = qii.c;
        qp2 b2 = a2.b();
        pp2 a3 = qp2.a(new y19(gm0.class, xw2.class));
        a3.a(new hf3(new y19(gm0.class, Executor.class), 1, 0));
        a3.f = cri.c;
        qp2 b3 = a3.b();
        pp2 a4 = qp2.a(new y19(kff.class, xw2.class));
        a4.a(new hf3(new y19(kff.class, Executor.class), 1, 0));
        a4.f = asi.c;
        return el2.b(b, b2, b3, a4.b());
    }
}
