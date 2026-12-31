package com.google.firebase.installations;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* JADX INFO: Access modifiers changed from: private */
    public static al4 lambda$getComponents$0(xq2 xq2Var) {
        return new zk4((rk4) xq2Var.b(rk4.class), xq2Var.d(cj5.class), (ExecutorService) xq2Var.l(new k59(gf0.class, ExecutorService.class)), new gca((Executor) xq2Var.l(new k59(jm0.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<mq2> getComponents() {
        lq2 b = mq2.b(al4.class);
        b.a = LIBRARY_NAME;
        b.a(kg3.b(rk4.class));
        b.a(new kg3(0, 1, cj5.class));
        b.a(new kg3(new k59(gf0.class, ExecutorService.class), 1, 0));
        b.a(new kg3(new k59(jm0.class, Executor.class), 1, 0));
        b.f = new tk4((byte) 5);
        mq2 b2 = b.b();
        bj5 bj5Var = new bj5((byte) 0);
        lq2 b3 = mq2.b(bj5.class);
        b3.e = true;
        b3.f = new kq2(bj5Var, (byte) 1);
        return Arrays.asList(b2, b3.b(), n2i.a(LIBRARY_NAME, "19.1.2"));
    }
}
