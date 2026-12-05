package com.google.firebase.installations;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* JADX INFO: Access modifiers changed from: private */
    public static vl4 lambda$getComponents$0(hs2 hs2Var) {
        return new ul4((ml4) hs2Var.a(ml4.class), hs2Var.c(uj5.class), (ExecutorService) hs2Var.f(new c79(me0.class, ExecutorService.class)), new hfa((Executor) hs2Var.f(new c79(ml0.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<wr2> getComponents() {
        vr2 b = wr2.b(vl4.class);
        b.a = LIBRARY_NAME;
        b.a(pg3.b(ml4.class));
        byte b2 = 1;
        b.a(new pg3(0, 1, uj5.class));
        b.a(new pg3(new c79(me0.class, ExecutorService.class), 1, 0));
        b.a(new pg3(new c79(ml0.class, Executor.class), 1, 0));
        b.f = new ol4(b2);
        wr2 b3 = b.b();
        tj5 tj5Var = new tj5((byte) 0);
        vr2 b4 = wr2.b(tj5.class);
        b4.e = true;
        b4.f = new ur2(tj5Var, b2);
        return Arrays.asList(b3, b4.b(), v0f.a(LIBRARY_NAME, "19.1.2"));
    }
}
