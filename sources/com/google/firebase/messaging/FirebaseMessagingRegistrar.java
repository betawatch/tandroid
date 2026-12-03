package com.google.firebase.messaging;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ FirebaseMessaging lambda$getComponents$0(s59 s59Var, gs2 gs2Var) {
        bl4 bl4Var = (bl4) gs2Var.b(bl4.class);
        if (gs2Var.b(ml4.class) == null) {
            return new FirebaseMessaging(bl4Var, gs2Var.e(mf3.class), gs2Var.e(lj5.class), (kl4) gs2Var.b(kl4.class), gs2Var.i(s59Var), (bkb) gs2Var.b(bkb.class));
        }
        qkc.c();
        return null;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<vr2> getComponents() {
        s59 s59Var = new s59(abc.class, cbc.class);
        ur2 b = vr2.b(FirebaseMessaging.class);
        b.a = LIBRARY_NAME;
        b.a(pg3.b(bl4.class));
        b.a(new pg3(0, 0, ml4.class));
        b.a(new pg3(0, 1, mf3.class));
        b.a(new pg3(0, 1, lj5.class));
        b.a(pg3.b(kl4.class));
        b.a(new pg3(s59Var, 0, 1));
        b.a(pg3.b(bkb.class));
        b.f = new ed3(s59Var, (byte) 1);
        b.c(1);
        return Arrays.asList(b.b(), eze.a(LIBRARY_NAME, "25.1.3"));
    }
}
