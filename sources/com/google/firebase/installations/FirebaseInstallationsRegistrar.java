package com.google.firebase.installations;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* JADX INFO: Access modifiers changed from: private */
    public static sm4 lambda$getComponents$0(bt2 bt2Var) {
        return new rm4((jm4) bt2Var.a(jm4.class), bt2Var.e(dm5.class), (ExecutorService) bt2Var.l(new p99(xe0.class, ExecutorService.class)), new qha((Executor) bt2Var.l(new p99(yl0.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<qs2> getComponents() {
        ps2 b = qs2.b(sm4.class);
        b.a = LIBRARY_NAME;
        b.a(lh3.b(jm4.class));
        byte b2 = 1;
        b.a(new lh3(0, 1, dm5.class));
        b.a(new lh3(new p99(xe0.class, ExecutorService.class), 1, 0));
        b.a(new lh3(new p99(yl0.class, Executor.class), 1, 0));
        b.f = new lm4(b2);
        qs2 b3 = b.b();
        cm5 cm5Var = new cm5((byte) 0);
        ps2 b4 = qs2.b(cm5.class);
        b4.e = true;
        b4.f = new os2(cm5Var, b2);
        return Arrays.asList(b3, b4.b(), t3f.a(LIBRARY_NAME, "19.1.2"));
    }
}
