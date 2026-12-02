package com.google.firebase.installations;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* JADX INFO: Access modifiers changed from: private */
    public static rk4 lambda$getComponents$0(tr2 tr2Var) {
        return new qk4((ik4) tr2Var.a(ik4.class), tr2Var.c(qi5.class), (ExecutorService) tr2Var.f(new c59(yd0.class, ExecutorService.class)), new lda((Executor) tr2Var.f(new c59(zk0.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<ir2> getComponents() {
        hr2 b = ir2.b(rk4.class);
        b.a = LIBRARY_NAME;
        b.a(wf3.b(ik4.class));
        byte b2 = 1;
        b.a(new wf3(0, 1, qi5.class));
        b.a(new wf3(new c59(yd0.class, ExecutorService.class), 1, 0));
        b.a(new wf3(new c59(zk0.class, Executor.class), 1, 0));
        b.f = new kk4(b2);
        ir2 b3 = b.b();
        pi5 pi5Var = new pi5((byte) 0);
        hr2 b4 = ir2.b(pi5.class);
        b4.e = true;
        b4.f = new gr2(pi5Var, b2);
        return Arrays.asList(b3, b4.b(), hye.a(LIBRARY_NAME, "19.1.2"));
    }
}
