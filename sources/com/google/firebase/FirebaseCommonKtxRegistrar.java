package com.google.firebase;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<mq2> getComponents() {
        lq2 a = mq2.a(new k59(gf0.class, xx2.class));
        a.a(new kg3(new k59(gf0.class, Executor.class), 1, 0));
        a.f = rfi.b;
        mq2 b = a.b();
        lq2 a2 = mq2.a(new k59(a76.class, xx2.class));
        a2.a(new kg3(new k59(a76.class, Executor.class), 1, 0));
        a2.f = wii.c;
        mq2 b2 = a2.b();
        lq2 a3 = mq2.a(new k59(jm0.class, xx2.class));
        a3.a(new kg3(new k59(jm0.class, Executor.class), 1, 0));
        a3.f = jri.c;
        mq2 b3 = a3.b();
        lq2 a4 = mq2.a(new k59(lff.class, xx2.class));
        a4.a(new kg3(new k59(lff.class, Executor.class), 1, 0));
        a4.f = hsi.c;
        return am2.b(b, b2, b3, a4.b());
    }
}
