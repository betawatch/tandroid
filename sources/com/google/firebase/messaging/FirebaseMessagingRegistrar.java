package com.google.firebase.messaging;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ FirebaseMessaging lambda$getComponents$0(t59 t59Var, gs2 gs2Var) {
        cl4 cl4Var = (cl4) gs2Var.b(cl4.class);
        if (gs2Var.b(nl4.class) == null) {
            return new FirebaseMessaging(cl4Var, gs2Var.e(mf3.class), gs2Var.e(mj5.class), (ll4) gs2Var.b(ll4.class), gs2Var.i(t59Var), (ckb) gs2Var.b(ckb.class));
        }
        rkc.c();
        return null;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<vr2> getComponents() {
        t59 t59Var = new t59(bbc.class, dbc.class);
        ur2 b = vr2.b(FirebaseMessaging.class);
        b.a = LIBRARY_NAME;
        b.a(pg3.b(cl4.class));
        b.a(new pg3(0, 0, nl4.class));
        b.a(new pg3(0, 1, mf3.class));
        b.a(new pg3(0, 1, mj5.class));
        b.a(pg3.b(ll4.class));
        b.a(new pg3(t59Var, 0, 1));
        b.a(pg3.b(ckb.class));
        b.f = new ed3(t59Var, (byte) 1);
        b.c(1);
        return Arrays.asList(b.b(), fze.a(LIBRARY_NAME, "25.1.3"));
    }
}
