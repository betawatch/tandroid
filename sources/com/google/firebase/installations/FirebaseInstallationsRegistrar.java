package com.google.firebase.installations;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* JADX INFO: Access modifiers changed from: private */
    public static hr4 lambda$getComponents$0(bv2 bv2Var) {
        return new gr4((yq4) bv2Var.a(yq4.class), bv2Var.c(tr5.class), (ExecutorService) bv2Var.g(new yh9(fg0.class, ExecutorService.class)), new wqa((Executor) bv2Var.g(new yh9(ln0.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<qu2> getComponents() {
        pu2 b = qu2.b(hr4.class);
        b.a = LIBRARY_NAME;
        b.a(xk3.b(yq4.class));
        b.a(new xk3(0, 1, tr5.class));
        b.a(new xk3(new yh9(fg0.class, ExecutorService.class), 1, 0));
        b.a(new xk3(new yh9(ln0.class, Executor.class), 1, 0));
        b.f = new ar4((byte) 5);
        qu2 b2 = b.b();
        sr5 sr5Var = new sr5();
        pu2 b3 = qu2.b(sr5.class);
        b3.e = true;
        b3.f = new ou2(sr5Var, (byte) 1);
        return Arrays.asList(b2, b3.b(), g0h.a(LIBRARY_NAME, "19.1.2"));
    }
}
