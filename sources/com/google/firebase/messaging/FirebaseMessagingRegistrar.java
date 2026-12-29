package com.google.firebase.messaging;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ FirebaseMessaging lambda$getComponents$0(sa9 sa9Var, ns2 ns2Var) {
        en4 en4Var = (en4) ns2Var.b(en4.class);
        if (ns2Var.b(pn4.class) == null) {
            return new FirebaseMessaging(en4Var, ns2Var.e(ig3.class), ns2Var.e(hm5.class), (nn4) ns2Var.b(nn4.class), ns2Var.h(sa9Var), (tob) ns2Var.b(tob.class));
        }
        cze.e();
        return null;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<cs2> getComponents() {
        sa9 sa9Var = new sa9(c4f.class, e4f.class);
        bs2 b = cs2.b(FirebaseMessaging.class);
        b.a = LIBRARY_NAME;
        b.a(ci3.b(en4.class));
        b.a(new ci3(0, 0, pn4.class));
        b.a(new ci3(0, 1, ig3.class));
        b.a(new ci3(0, 1, hm5.class));
        b.a(ci3.b(nn4.class));
        b.a(new ci3(sa9Var, 0, 1));
        b.a(ci3.b(tob.class));
        b.f = new wd3(sa9Var, (byte) 1);
        b.c(1);
        return Arrays.asList(b.b(), muh.a(LIBRARY_NAME, "25.1.3"));
    }
}
