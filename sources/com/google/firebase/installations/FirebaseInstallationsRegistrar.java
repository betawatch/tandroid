package com.google.firebase.installations;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* JADX INFO: Access modifiers changed from: private */
    public static oj4 lambda$getComponents$0(zq2 zq2Var) {
        return new nj4((gj4) zq2Var.a(gj4.class), zq2Var.d(pg5.class), (ExecutorService) zq2Var.g(new q29(od0.class, ExecutorService.class)), new aba((Executor) zq2Var.g(new q29(ok0.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<oq2> getComponents() {
        nq2 b = oq2.b(oj4.class);
        b.a = LIBRARY_NAME;
        b.a(ze3.b(gj4.class));
        b.a(new ze3(0, 1, pg5.class));
        b.a(new ze3(new q29(od0.class, ExecutorService.class), 1, 0));
        b.a(new ze3(new q29(ok0.class, Executor.class), 1, 0));
        b.f = new bv3((byte) 29);
        oq2 b2 = b.b();
        og5 og5Var = new og5((byte) 0);
        nq2 b3 = oq2.b(og5.class);
        b3.e = true;
        b3.f = new mq2(og5Var, (byte) 1);
        return Arrays.asList(b2, b3.b(), fve.a(LIBRARY_NAME, "19.1.2"));
    }
}
