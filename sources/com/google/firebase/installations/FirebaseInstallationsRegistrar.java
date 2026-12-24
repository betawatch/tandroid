package com.google.firebase.installations;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* JADX INFO: Access modifiers changed from: private */
    public static lm4 lambda$getComponents$0(zs2 zs2Var) {
        return new km4((dm4) zs2Var.b(dm4.class), zs2Var.d(om5.class), (ExecutorService) zs2Var.j(new kb9(xe0.class, ExecutorService.class)), new mja((Executor) zs2Var.j(new kb9(xl0.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<os2> getComponents() {
        ns2 b = os2.b(lm4.class);
        b.a = LIBRARY_NAME;
        b.a(ih3.b(dm4.class));
        byte b2 = 0;
        b.a(new ih3(0, 1, om5.class));
        b.a(new ih3(new kb9(xe0.class, ExecutorService.class), 1, 0));
        b.a(new ih3(new kb9(xl0.class, Executor.class), 1, 0));
        b.f = new nm4(b2);
        os2 b3 = b.b();
        nm5 nm5Var = new nm5(b2);
        ns2 b4 = os2.b(nm5.class);
        b4.e = true;
        b4.f = new ms2(nm5Var, (byte) 1);
        return Arrays.asList(b3, b4.b(), z6f.a(LIBRARY_NAME, "19.1.2"));
    }
}
