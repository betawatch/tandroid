package com.google.firebase.messaging;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ FirebaseMessaging lambda$getComponents$0(t59 t59Var, hs2 hs2Var) {
        cl4 cl4Var = (cl4) hs2Var.b(cl4.class);
        if (hs2Var.b(nl4.class) == null) {
            return new FirebaseMessaging(cl4Var, hs2Var.e(nf3.class), hs2Var.e(nj5.class), (ll4) hs2Var.b(ll4.class), hs2Var.i(t59Var), (ckb) hs2Var.b(ckb.class));
        }
        rkc.c();
        return null;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<wr2> getComponents() {
        t59 t59Var = new t59(bbc.class, dbc.class);
        vr2 b = wr2.b(FirebaseMessaging.class);
        b.a = LIBRARY_NAME;
        b.a(qg3.b(cl4.class));
        b.a(new qg3(0, 0, nl4.class));
        b.a(new qg3(0, 1, nf3.class));
        b.a(new qg3(0, 1, nj5.class));
        b.a(qg3.b(ll4.class));
        b.a(new qg3(t59Var, 0, 1));
        b.a(qg3.b(ckb.class));
        b.f = new fd3(t59Var, (byte) 1);
        b.c(1);
        return Arrays.asList(b.b(), eze.a(LIBRARY_NAME, "25.1.3"));
    }
}
