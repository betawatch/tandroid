package com.google.firebase;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<as2> getComponents() {
        zr2 a = as2.a(new l79(re0.class, rz2.class));
        a.a(new vg3(new l79(re0.class, Executor.class), 1, 0));
        a.f = lcf.c;
        as2 b = a.b();
        zr2 a2 = as2.a(new l79(y76.class, rz2.class));
        a2.a(new vg3(new l79(y76.class, Executor.class), 1, 0));
        a2.f = lff.c;
        as2 b2 = a2.b();
        zr2 a3 = as2.a(new l79(sl0.class, rz2.class));
        a3.a(new vg3(new l79(sl0.class, Executor.class), 1, 0));
        a3.f = rif.c;
        as2 b3 = a3.b();
        zr2 a4 = as2.a(new l79(jgc.class, rz2.class));
        a4.a(new vg3(new l79(jgc.class, Executor.class), 1, 0));
        a4.f = grf.c;
        return on2.b(b, b2, b3, a4.b());
    }
}
