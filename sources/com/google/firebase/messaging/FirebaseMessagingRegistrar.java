package com.google.firebase.messaging;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ FirebaseMessaging lambda$getComponents$0(yh9 yh9Var, bv2 bv2Var) {
        yq4 yq4Var = (yq4) bv2Var.a(yq4.class);
        if (bv2Var.a(jr4.class) == null) {
            return new FirebaseMessaging(yq4Var, bv2Var.c(cj3.class), bv2Var.c(ur5.class), (hr4) bv2Var.a(hr4.class), bv2Var.f(yh9Var), (hyb) bv2Var.a(hyb.class));
        }
        zwd.f();
        return null;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<qu2> getComponents() {
        yh9 yh9Var = new yh9(n9e.class, p9e.class);
        pu2 b = qu2.b(FirebaseMessaging.class);
        b.a = LIBRARY_NAME;
        b.a(xk3.b(yq4.class));
        b.a(new xk3(0, 0, jr4.class));
        b.a(new xk3(0, 1, cj3.class));
        b.a(new xk3(0, 1, ur5.class));
        b.a(xk3.b(hr4.class));
        b.a(new xk3(yh9Var, 0, 1));
        b.a(xk3.b(hyb.class));
        b.f = new sg3(yh9Var, (byte) 1);
        b.c(1);
        return Arrays.asList(b.b(), g0h.a(LIBRARY_NAME, "25.1.3"));
    }
}
