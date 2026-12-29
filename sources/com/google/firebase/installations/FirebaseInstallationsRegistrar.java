package com.google.firebase.installations;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* JADX INFO: Access modifiers changed from: private */
    public static nn4 lambda$getComponents$0(ns2 ns2Var) {
        return new mn4((en4) ns2Var.b(en4.class), ns2Var.e(gm5.class), (ExecutorService) ns2Var.i(new sa9(mf0.class, ExecutorService.class)), new nia((Executor) ns2Var.i(new sa9(pm0.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<cs2> getComponents() {
        bs2 b = cs2.b(nn4.class);
        b.a = LIBRARY_NAME;
        b.a(ci3.b(en4.class));
        b.a(new ci3(0, 1, gm5.class));
        b.a(new ci3(new sa9(mf0.class, ExecutorService.class), 1, 0));
        b.a(new ci3(new sa9(pm0.class, Executor.class), 1, 0));
        b.f = new gn4((byte) 5);
        cs2 b2 = b.b();
        fm5 fm5Var = new fm5((byte) 0);
        bs2 b3 = cs2.b(fm5.class);
        b3.e = true;
        b3.f = new as2(fm5Var, (byte) 1);
        return Arrays.asList(b2, b3.b(), muh.a(LIBRARY_NAME, "19.1.2"));
    }
}
