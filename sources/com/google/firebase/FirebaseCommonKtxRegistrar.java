package com.google.firebase;

import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<wu2> getComponents() {
        vu2 a = wu2.a(new eh9(ig0.class, l23.class));
        a.a(new dl3(new eh9(ig0.class, Executor.class), 1, 0));
        a.f = ntf.c;
        wu2 b = a.b();
        vu2 a2 = wu2.a(new eh9(og6.class, l23.class));
        a2.a(new dl3(new eh9(og6.class, Executor.class), 1, 0));
        a2.f = twf.c;
        wu2 b2 = a2.b();
        vu2 a3 = wu2.a(new eh9(on0.class, l23.class));
        a3.a(new dl3(new eh9(on0.class, Executor.class), 1, 0));
        a3.f = h5g.c;
        wu2 b3 = a3.b();
        vu2 a4 = wu2.a(new eh9(jsc.class, l23.class));
        a4.a(new dl3(new eh9(jsc.class, Executor.class), 1, 0));
        a4.f = f6g.c;
        return iq2.b(b, b2, b3, a4.b());
    }
}
