package com.google.firebase.installations;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* JADX INFO: Access modifiers changed from: private */
    public static vj4 lambda$getComponents$0(ar2 ar2Var) {
        return new uj4((mj4) ar2Var.a(mj4.class), ar2Var.d(th5.class), (ExecutorService) ar2Var.h(new y39(od0.class, ExecutorService.class)), new gca((Executor) ar2Var.h(new y39(ok0.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<pq2> getComponents() {
        oq2 b = pq2.b(vj4.class);
        b.a = LIBRARY_NAME;
        b.a(cf3.b(mj4.class));
        byte b2 = 1;
        b.a(new cf3(0, 1, th5.class));
        b.a(new cf3(new y39(od0.class, ExecutorService.class), 1, 0));
        b.a(new cf3(new y39(ok0.class, Executor.class), 1, 0));
        b.f = new oj4(b2);
        pq2 b3 = b.b();
        sh5 sh5Var = new sh5((byte) 0);
        oq2 b4 = pq2.b(sh5.class);
        b4.e = true;
        b4.f = new nq2(sh5Var, b2);
        return Arrays.asList(b3, b4.b(), axe.a(LIBRARY_NAME, "19.1.2"));
    }
}
