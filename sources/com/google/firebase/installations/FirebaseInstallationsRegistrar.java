package com.google.firebase.installations;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* JADX INFO: Access modifiers changed from: private */
    public static qr4 lambda$getComponents$0(jv2 jv2Var) {
        return new pr4((hr4) jv2Var.a(hr4.class), jv2Var.c(cs5.class), (ExecutorService) jv2Var.g(new ei9(ig0.class, ExecutorService.class)), new era((Executor) jv2Var.g(new ei9(pn0.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<yu2> getComponents() {
        xu2 b = yu2.b(qr4.class);
        b.a = LIBRARY_NAME;
        b.a(fl3.b(hr4.class));
        b.a(new fl3(0, 1, cs5.class));
        b.a(new fl3(new ei9(ig0.class, ExecutorService.class), 1, 0));
        b.a(new fl3(new ei9(pn0.class, Executor.class), 1, 0));
        b.f = new jr4((byte) 5);
        yu2 b2 = b.b();
        bs5 bs5Var = new bs5();
        xu2 b3 = yu2.b(bs5.class);
        b3.e = true;
        b3.f = new wu2(bs5Var, (byte) 1);
        return Arrays.asList(b2, b3.b(), xgf.a(LIBRARY_NAME, "19.1.2"));
    }
}
