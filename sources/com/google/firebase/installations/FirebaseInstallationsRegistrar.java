package com.google.firebase.installations;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* JADX INFO: Access modifiers changed from: private */
    public static bm4 lambda$getComponents$0(ps2 ps2Var) {
        return new am4((sl4) ps2Var.a(sl4.class), ps2Var.c(dl5.class), (ExecutorService) ps2Var.f(new i89(we0.class, ExecutorService.class)), new fga((Executor) ps2Var.f(new i89(yl0.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<es2> getComponents() {
        ds2 b = es2.b(bm4.class);
        b.a = LIBRARY_NAME;
        b.a(zg3.b(sl4.class));
        byte b2 = 1;
        b.a(new zg3(0, 1, dl5.class));
        b.a(new zg3(new i89(we0.class, ExecutorService.class), 1, 0));
        b.a(new zg3(new i89(yl0.class, Executor.class), 1, 0));
        b.f = new ul4(b2);
        es2 b3 = b.b();
        cl5 cl5Var = new cl5((byte) 0);
        ds2 b4 = es2.b(cl5.class);
        b4.e = true;
        b4.f = new cs2(cl5Var, b2);
        return Arrays.asList(b3, b4.b(), l1f.a(LIBRARY_NAME, "19.1.2"));
    }
}
