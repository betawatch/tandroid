package com.google.firebase.installations;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* JADX INFO: Access modifiers changed from: private */
    public static pm4 lambda$getComponents$0(bt2 bt2Var) {
        return new om4((gm4) bt2Var.a(gm4.class), bt2Var.e(yl5.class), (ExecutorService) bt2Var.m(new j99(xe0.class, ExecutorService.class)), new kha((Executor) bt2Var.m(new j99(yl0.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<qs2> getComponents() {
        ps2 b = qs2.b(pm4.class);
        b.a = LIBRARY_NAME;
        b.a(lh3.b(gm4.class));
        byte b2 = 1;
        b.a(new lh3(0, 1, yl5.class));
        b.a(new lh3(new j99(xe0.class, ExecutorService.class), 1, 0));
        b.a(new lh3(new j99(yl0.class, Executor.class), 1, 0));
        b.f = new im4(b2);
        qs2 b3 = b.b();
        xl5 xl5Var = new xl5((byte) 0);
        ps2 b4 = qs2.b(xl5.class);
        b4.e = true;
        b4.f = new os2(xl5Var, b2);
        return Arrays.asList(b3, b4.b(), f3f.a(LIBRARY_NAME, "19.1.2"));
    }
}
