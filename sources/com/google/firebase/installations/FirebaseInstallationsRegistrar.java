package com.google.firebase.installations;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* JADX INFO: Access modifiers changed from: private */
    public static or4 lambda$getComponents$0(hv2 hv2Var) {
        return new nr4((fr4) hv2Var.a(fr4.class), hv2Var.c(yr5.class), (ExecutorService) hv2Var.g(new eh9(ig0.class, ExecutorService.class)), new eqa((Executor) hv2Var.g(new eh9(on0.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<wu2> getComponents() {
        vu2 b = wu2.b(or4.class);
        b.a = LIBRARY_NAME;
        b.a(dl3.b(fr4.class));
        b.a(new dl3(0, 1, yr5.class));
        b.a(new dl3(new eh9(ig0.class, ExecutorService.class), 1, 0));
        b.a(new dl3(new eh9(on0.class, Executor.class), 1, 0));
        b.f = new hr4((byte) 6);
        wu2 b2 = b.b();
        xr5 xr5Var = new xr5();
        vu2 b3 = wu2.b(xr5.class);
        b3.e = true;
        b3.f = new uu2(xr5Var, (byte) 1);
        return Arrays.asList(b2, b3.b(), rff.a(LIBRARY_NAME, "19.1.2"));
    }
}
