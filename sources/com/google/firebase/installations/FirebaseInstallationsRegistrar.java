package com.google.firebase.installations;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* JADX INFO: Access modifiers changed from: private */
    public static sm4 lambda$getComponents$0(bt2 bt2Var) {
        return new rm4((jm4) bt2Var.a(jm4.class), bt2Var.e(bm5.class), (ExecutorService) bt2Var.l(new n99(xe0.class, ExecutorService.class)), new oha((Executor) bt2Var.l(new n99(yl0.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<qs2> getComponents() {
        ps2 b = qs2.b(sm4.class);
        b.a = LIBRARY_NAME;
        b.a(lh3.b(jm4.class));
        byte b2 = 1;
        b.a(new lh3(0, 1, bm5.class));
        b.a(new lh3(new n99(xe0.class, ExecutorService.class), 1, 0));
        b.a(new lh3(new n99(yl0.class, Executor.class), 1, 0));
        b.f = new lm4(b2);
        qs2 b3 = b.b();
        am5 am5Var = new am5((byte) 0);
        ps2 b4 = qs2.b(am5.class);
        b4.e = true;
        b4.f = new os2(am5Var, b2);
        return Arrays.asList(b3, b4.b(), r3f.a(LIBRARY_NAME, "19.1.2"));
    }
}
