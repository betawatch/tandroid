package com.google.firebase.messaging;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ FirebaseMessaging lambda$getComponents$0(a59 a59Var, tr2 tr2Var) {
        ik4 ik4Var = (ik4) tr2Var.a(ik4.class);
        if (tr2Var.a(tk4.class) == null) {
            return new FirebaseMessaging(ik4Var, tr2Var.c(te3.class), tr2Var.c(si5.class), (rk4) tr2Var.a(rk4.class), tr2Var.e(a59Var), (ijb) tr2Var.a(ijb.class));
        }
        kic.d();
        return null;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<ir2> getComponents() {
        a59 a59Var = new a59(fac.class, hac.class);
        hr2 b = ir2.b(FirebaseMessaging.class);
        b.a = LIBRARY_NAME;
        b.a(wf3.b(ik4.class));
        b.a(new wf3(0, 0, tk4.class));
        b.a(new wf3(0, 1, te3.class));
        b.a(new wf3(0, 1, si5.class));
        b.a(wf3.b(rk4.class));
        b.a(new wf3(a59Var, 0, 1));
        b.a(wf3.b(ijb.class));
        b.f = new lc3(a59Var, (byte) 1);
        b.c(1);
        return Arrays.asList(b.b(), gye.a(LIBRARY_NAME, "25.1.3"));
    }
}
