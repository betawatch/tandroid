package com.google.firebase.installations;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* JADX INFO: Access modifiers changed from: private */
    public static ll4 lambda$getComponents$0(gs2 gs2Var) {
        return new kl4((cl4) gs2Var.b(cl4.class), gs2Var.e(lj5.class), (ExecutorService) gs2Var.j(new t59(le0.class, ExecutorService.class)), new aea((Executor) gs2Var.j(new t59(ll0.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<vr2> getComponents() {
        ur2 b = vr2.b(ll4.class);
        b.a = LIBRARY_NAME;
        b.a(pg3.b(cl4.class));
        byte b2 = 1;
        b.a(new pg3(0, 1, lj5.class));
        b.a(new pg3(new t59(le0.class, ExecutorService.class), 1, 0));
        b.a(new pg3(new t59(ll0.class, Executor.class), 1, 0));
        b.f = new el4(b2);
        vr2 b3 = b.b();
        kj5 kj5Var = new kj5((byte) 0);
        ur2 b4 = vr2.b(kj5.class);
        b4.e = true;
        b4.f = new tr2(kj5Var, b2);
        return Arrays.asList(b3, b4.b(), fze.a(LIBRARY_NAME, "19.1.2"));
    }
}
