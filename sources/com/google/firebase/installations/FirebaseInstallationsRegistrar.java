package com.google.firebase.installations;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* JADX INFO: Access modifiers changed from: private */
    public static kl4 lambda$getComponents$0(gs2 gs2Var) {
        return new jl4((bl4) gs2Var.b(bl4.class), gs2Var.e(kj5.class), (ExecutorService) gs2Var.j(new s59(le0.class, ExecutorService.class)), new zda((Executor) gs2Var.j(new s59(ll0.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<vr2> getComponents() {
        ur2 b = vr2.b(kl4.class);
        b.a = LIBRARY_NAME;
        b.a(pg3.b(bl4.class));
        byte b2 = 1;
        b.a(new pg3(0, 1, kj5.class));
        b.a(new pg3(new s59(le0.class, ExecutorService.class), 1, 0));
        b.a(new pg3(new s59(ll0.class, Executor.class), 1, 0));
        b.f = new dl4(b2);
        vr2 b3 = b.b();
        jj5 jj5Var = new jj5((byte) 0);
        ur2 b4 = vr2.b(jj5.class);
        b4.e = true;
        b4.f = new tr2(jj5Var, b2);
        return Arrays.asList(b3, b4.b(), eze.a(LIBRARY_NAME, "19.1.2"));
    }
}
