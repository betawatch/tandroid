package com.google.firebase.installations;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* JADX INFO: Access modifiers changed from: private */
    public static mn4 lambda$getComponents$0(ms2 ms2Var) {
        return new ln4((dn4) ms2Var.b(dn4.class), ms2Var.e(em5.class), (ExecutorService) ms2Var.i(new z89(mf0.class, ExecutorService.class)), new tga((Executor) ms2Var.i(new z89(pm0.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<bs2> getComponents() {
        as2 b = bs2.b(mn4.class);
        b.a = LIBRARY_NAME;
        b.a(bi3.b(dn4.class));
        b.a(new bi3(0, 1, em5.class));
        b.a(new bi3(new z89(mf0.class, ExecutorService.class), 1, 0));
        b.a(new bi3(new z89(pm0.class, Executor.class), 1, 0));
        b.f = new fn4((byte) 6);
        bs2 b2 = b.b();
        dm5 dm5Var = new dm5((byte) 0);
        as2 b3 = bs2.b(dm5.class);
        b3.e = true;
        b3.f = new zr2(dm5Var, (byte) 1);
        return Arrays.asList(b2, b3.b(), tqh.a(LIBRARY_NAME, "19.1.2"));
    }
}
