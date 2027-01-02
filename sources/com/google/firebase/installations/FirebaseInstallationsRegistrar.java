package com.google.firebase.installations;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* JADX INFO: Access modifiers changed from: private */
    public static gj4 lambda$getComponents$0(bq2 bq2Var) {
        return new fj4((xi4) bq2Var.b(xi4.class), bq2Var.e(gh5.class), (ExecutorService) bq2Var.h(new y19(ff0.class, ExecutorService.class)), new t7a((Executor) bq2Var.h(new y19(gm0.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<qp2> getComponents() {
        pp2 b = qp2.b(gj4.class);
        b.a = LIBRARY_NAME;
        b.a(hf3.b(xi4.class));
        b.a(new hf3(0, 1, gh5.class));
        b.a(new hf3(new y19(ff0.class, ExecutorService.class), 1, 0));
        b.a(new hf3(new y19(gm0.class, Executor.class), 1, 0));
        b.f = new zi4((byte) 5);
        qp2 b2 = b.b();
        fh5 fh5Var = new fh5((byte) 0);
        pp2 b3 = qp2.b(fh5.class);
        b3.e = true;
        b3.f = new op2(fh5Var, (byte) 1);
        return Arrays.asList(b2, b3.b(), t2i.a(LIBRARY_NAME, "19.1.2"));
    }
}
