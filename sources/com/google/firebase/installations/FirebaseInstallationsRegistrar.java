package com.google.firebase.installations;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* JADX INFO: Access modifiers changed from: private */
    public static xj4 lambda$getComponents$0(wr2 wr2Var) {
        return new wj4((oj4) wr2Var.a(oj4.class), wr2Var.d(kh5.class), (ExecutorService) wr2Var.g(new z29(oe0.class, ExecutorService.class)), new gba((Executor) wr2Var.g(new z29(ol0.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<lr2> getComponents() {
        kr2 b = lr2.b(xj4.class);
        b.a = LIBRARY_NAME;
        b.a(zf3.b(oj4.class));
        byte b2 = 1;
        b.a(new zf3(0, 1, kh5.class));
        b.a(new zf3(new z29(oe0.class, ExecutorService.class), 1, 0));
        b.a(new zf3(new z29(ol0.class, Executor.class), 1, 0));
        b.f = new qj4(b2);
        lr2 b3 = b.b();
        jh5 jh5Var = new jh5((byte) 0);
        kr2 b4 = lr2.b(jh5.class);
        b4.e = true;
        b4.f = new jr2(jh5Var, b2);
        return Arrays.asList(b3, b4.b(), sve.a(LIBRARY_NAME, "19.1.2"));
    }
}
