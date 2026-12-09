package com.google.firebase.installations;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* JADX INFO: Access modifiers changed from: private */
    public static bm4 lambda$getComponents$0(qs2 qs2Var) {
        return new am4((sl4) qs2Var.a(sl4.class), qs2Var.c(el5.class), (ExecutorService) qs2Var.f(new r89(we0.class, ExecutorService.class)), new nga((Executor) qs2Var.f(new r89(xl0.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<fs2> getComponents() {
        es2 b = fs2.b(bm4.class);
        b.a = LIBRARY_NAME;
        b.a(ah3.b(sl4.class));
        byte b2 = 1;
        b.a(new ah3(0, 1, el5.class));
        b.a(new ah3(new r89(we0.class, ExecutorService.class), 1, 0));
        b.a(new ah3(new r89(xl0.class, Executor.class), 1, 0));
        b.f = new ul4(b2);
        fs2 b3 = b.b();
        dl5 dl5Var = new dl5((byte) 0);
        es2 b4 = fs2.b(dl5.class);
        b4.e = true;
        b4.f = new ds2(dl5Var, b2);
        return Arrays.asList(b3, b4.b(), u1f.a(LIBRARY_NAME, "19.1.2"));
    }
}
