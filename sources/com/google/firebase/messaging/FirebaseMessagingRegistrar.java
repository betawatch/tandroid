package com.google.firebase.messaging;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ FirebaseMessaging lambda$getComponents$0(eh9 eh9Var, hv2 hv2Var) {
        fr4 fr4Var = (fr4) hv2Var.a(fr4.class);
        if (hv2Var.a(qr4.class) == null) {
            return new FirebaseMessaging(fr4Var, hv2Var.c(jj3.class), hv2Var.c(zr5.class), (or4) hv2Var.a(or4.class), hv2Var.f(eh9Var), (ixb) hv2Var.a(ixb.class));
        }
        qac.n();
        return null;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<wu2> getComponents() {
        eh9 eh9Var = new eh9(apc.class, cpc.class);
        vu2 b = wu2.b(FirebaseMessaging.class);
        b.a = LIBRARY_NAME;
        b.a(dl3.b(fr4.class));
        b.a(new dl3(0, 0, qr4.class));
        b.a(new dl3(0, 1, jj3.class));
        b.a(new dl3(0, 1, zr5.class));
        b.a(dl3.b(or4.class));
        b.a(new dl3(eh9Var, 0, 1));
        b.a(dl3.b(ixb.class));
        b.f = new yg3(eh9Var, (byte) 1);
        b.c(1);
        return Arrays.asList(b.b(), rff.a(LIBRARY_NAME, "25.1.3"));
    }
}
