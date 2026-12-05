package com.google.firebase.messaging;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ FirebaseMessaging lambda$getComponents$0(c79 c79Var, hs2 hs2Var) {
        ml4 ml4Var = (ml4) hs2Var.a(ml4.class);
        if (hs2Var.a(xl4.class) == null) {
            return new FirebaseMessaging(ml4Var, hs2Var.c(mf3.class), hs2Var.c(vj5.class), (vl4) hs2Var.a(vl4.class), hs2Var.e(c79Var), (plb) hs2Var.a(plb.class));
        }
        ucc.d();
        return null;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<wr2> getComponents() {
        c79 c79Var = new c79(pcc.class, rcc.class);
        vr2 b = wr2.b(FirebaseMessaging.class);
        b.a = LIBRARY_NAME;
        b.a(pg3.b(ml4.class));
        b.a(new pg3(0, 0, xl4.class));
        b.a(new pg3(0, 1, mf3.class));
        b.a(new pg3(0, 1, vj5.class));
        b.a(pg3.b(vl4.class));
        b.a(new pg3(c79Var, 0, 1));
        b.a(pg3.b(plb.class));
        b.f = new ed3(c79Var, (byte) 1);
        b.c(1);
        return Arrays.asList(b.b(), v0f.a(LIBRARY_NAME, "25.1.3"));
    }
}
