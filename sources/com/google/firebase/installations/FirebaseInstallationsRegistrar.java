package com.google.firebase.installations;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* JADX INFO: Access modifiers changed from: private */
    public static ll4 lambda$getComponents$0(hs2 hs2Var) {
        return new kl4((cl4) hs2Var.b(cl4.class), hs2Var.e(mj5.class), (ExecutorService) hs2Var.j(new t59(me0.class, ExecutorService.class)), new aea((Executor) hs2Var.j(new t59(ml0.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<wr2> getComponents() {
        vr2 b = wr2.b(ll4.class);
        b.a = LIBRARY_NAME;
        b.a(qg3.b(cl4.class));
        byte b2 = 1;
        b.a(new qg3(0, 1, mj5.class));
        b.a(new qg3(new t59(me0.class, ExecutorService.class), 1, 0));
        b.a(new qg3(new t59(ml0.class, Executor.class), 1, 0));
        b.f = new el4(b2);
        wr2 b3 = b.b();
        lj5 lj5Var = new lj5((byte) 0);
        vr2 b4 = wr2.b(lj5.class);
        b4.e = true;
        b4.f = new ur2(lj5Var, b2);
        return Arrays.asList(b3, b4.b(), eze.a(LIBRARY_NAME, "19.1.2"));
    }
}
