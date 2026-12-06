package com.google.firebase.installations;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* JADX INFO: Access modifiers changed from: private */
    public static xl4 lambda$getComponents$0(ls2 ls2Var) {
        return new wl4((ol4) ls2Var.b(ol4.class), ls2Var.e(ak5.class), (ExecutorService) ls2Var.j(new l79(re0.class, ExecutorService.class)), new sfa((Executor) ls2Var.j(new l79(sl0.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<as2> getComponents() {
        zr2 b = as2.b(xl4.class);
        b.a = LIBRARY_NAME;
        b.a(vg3.b(ol4.class));
        byte b2 = 1;
        b.a(new vg3(0, 1, ak5.class));
        b.a(new vg3(new l79(re0.class, ExecutorService.class), 1, 0));
        b.a(new vg3(new l79(sl0.class, Executor.class), 1, 0));
        b.f = new ql4(b2);
        as2 b3 = b.b();
        zj5 zj5Var = new zj5((byte) 0);
        zr2 b4 = as2.b(zj5.class);
        b4.e = true;
        b4.f = new yr2(zj5Var, b2);
        return Arrays.asList(b3, b4.b(), z0f.a(LIBRARY_NAME, "19.1.2"));
    }
}
