package com.google.firebase.messaging;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ FirebaseMessaging lambda$getComponents$0(c59 c59Var, tr2 tr2Var) {
        ik4 ik4Var = (ik4) tr2Var.a(ik4.class);
        if (tr2Var.a(tk4.class) == null) {
            return new FirebaseMessaging(ik4Var, tr2Var.c(te3.class), tr2Var.c(ri5.class), (rk4) tr2Var.a(rk4.class), tr2Var.e(c59Var), (jjb) tr2Var.a(jjb.class));
        }
        nic.d();
        return null;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<ir2> getComponents() {
        c59 c59Var = new c59(iac.class, kac.class);
        hr2 b = ir2.b(FirebaseMessaging.class);
        b.a = LIBRARY_NAME;
        b.a(wf3.b(ik4.class));
        b.a(new wf3(0, 0, tk4.class));
        b.a(new wf3(0, 1, te3.class));
        b.a(new wf3(0, 1, ri5.class));
        b.a(wf3.b(rk4.class));
        b.a(new wf3(c59Var, 0, 1));
        b.a(wf3.b(jjb.class));
        b.f = new lc3(c59Var, (byte) 1);
        b.c(1);
        return Arrays.asList(b.b(), hye.a(LIBRARY_NAME, "25.1.3"));
    }
}
