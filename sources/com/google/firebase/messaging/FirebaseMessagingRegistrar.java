package com.google.firebase.messaging;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ FirebaseMessaging lambda$getComponents$0(zg9 zg9Var, av2 av2Var) {
        xq4 xq4Var = (xq4) av2Var.a(xq4.class);
        if (av2Var.a(ir4.class) == null) {
            return new FirebaseMessaging(xq4Var, av2Var.c(bj3.class), av2Var.c(sr5.class), (gr4) av2Var.a(gr4.class), av2Var.f(zg9Var), (bxb) av2Var.a(bxb.class));
        }
        mvd.f();
        return null;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<pu2> getComponents() {
        zg9 zg9Var = new zg9(b8e.class, d8e.class);
        ou2 b = pu2.b(FirebaseMessaging.class);
        b.a = LIBRARY_NAME;
        b.a(wk3.b(xq4.class));
        b.a(new wk3(0, 0, ir4.class));
        b.a(new wk3(0, 1, bj3.class));
        b.a(new wk3(0, 1, sr5.class));
        b.a(wk3.b(gr4.class));
        b.a(new wk3(zg9Var, 0, 1));
        b.a(wk3.b(bxb.class));
        b.f = new rg3(zg9Var, (byte) 1);
        b.c(1);
        return Arrays.asList(b.b(), syg.a(LIBRARY_NAME, "25.1.3"));
    }
}
