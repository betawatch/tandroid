package com.google.firebase.installations;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* JADX INFO: Access modifiers changed from: private */
    public static gr4 lambda$getComponents$0(av2 av2Var) {
        return new fr4((xq4) av2Var.a(xq4.class), av2Var.c(rr5.class), (ExecutorService) av2Var.g(new zg9(fg0.class, ExecutorService.class)), new xpa((Executor) av2Var.g(new zg9(ln0.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<pu2> getComponents() {
        ou2 b = pu2.b(gr4.class);
        b.a = LIBRARY_NAME;
        b.a(wk3.b(xq4.class));
        b.a(new wk3(0, 1, rr5.class));
        b.a(new wk3(new zg9(fg0.class, ExecutorService.class), 1, 0));
        b.a(new wk3(new zg9(ln0.class, Executor.class), 1, 0));
        b.f = new zq4((byte) 6);
        pu2 b2 = b.b();
        qr5 qr5Var = new qr5();
        ou2 b3 = pu2.b(qr5.class);
        b3.e = true;
        b3.f = new nu2(qr5Var, (byte) 1);
        return Arrays.asList(b2, b3.b(), syg.a(LIBRARY_NAME, "19.1.2"));
    }
}
