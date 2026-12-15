package com.google.firebase.installations;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* JADX INFO: Access modifiers changed from: private */
    public static rm4 lambda$getComponents$0(bt2 bt2Var) {
        return new qm4((im4) bt2Var.a(im4.class), bt2Var.e(am5.class), (ExecutorService) bt2Var.l(new m99(xe0.class, ExecutorService.class)), new nha((Executor) bt2Var.l(new m99(yl0.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<qs2> getComponents() {
        ps2 b = qs2.b(rm4.class);
        b.a = LIBRARY_NAME;
        b.a(lh3.b(im4.class));
        byte b2 = 1;
        b.a(new lh3(0, 1, am5.class));
        b.a(new lh3(new m99(xe0.class, ExecutorService.class), 1, 0));
        b.a(new lh3(new m99(yl0.class, Executor.class), 1, 0));
        b.f = new km4(b2);
        qs2 b3 = b.b();
        zl5 zl5Var = new zl5((byte) 0);
        ps2 b4 = qs2.b(zl5.class);
        b4.e = true;
        b4.f = new os2(zl5Var, b2);
        return Arrays.asList(b3, b4.b(), p3f.a(LIBRARY_NAME, "19.1.2"));
    }
}
