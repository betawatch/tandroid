package com.google.firebase.installations;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* JADX INFO: Access modifiers changed from: private */
    public static jq4 lambda$getComponents$0(gu2 gu2Var) {
        return new iq4((aq4) gu2Var.b(aq4.class), gu2Var.e(vq5.class), (ExecutorService) gu2Var.i(new kg9(if0.class, ExecutorService.class)), new npa((Executor) gu2Var.i(new kg9(om0.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<vt2> getComponents() {
        ut2 b = vt2.b(jq4.class);
        b.a = LIBRARY_NAME;
        b.a(ak3.b(aq4.class));
        b.a(new ak3(0, 1, vq5.class));
        b.a(new ak3(new kg9(if0.class, ExecutorService.class), 1, 0));
        b.a(new ak3(new kg9(om0.class, Executor.class), 1, 0));
        b.f = new cq4((byte) 5);
        vt2 b2 = b.b();
        uq5 uq5Var = new uq5();
        ut2 b3 = vt2.b(uq5.class);
        b3.e = true;
        b3.f = new tt2(uq5Var, (byte) 1);
        return Arrays.asList(b2, b3.b(), kef.a(LIBRARY_NAME, "19.1.2"));
    }
}
