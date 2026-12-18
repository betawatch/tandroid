package com.google.firebase.messaging;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ FirebaseMessaging lambda$getComponents$0(kg9 kg9Var, gu2 gu2Var) {
        aq4 aq4Var = (aq4) gu2Var.b(aq4.class);
        if (gu2Var.b(lq4.class) == null) {
            return new FirebaseMessaging(aq4Var, gu2Var.e(gi3.class), gu2Var.e(wq5.class), (jq4) gu2Var.b(jq4.class), gu2Var.g(kg9Var), (mwb) gu2Var.b(mwb.class));
        }
        nhc.g();
        return null;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<vt2> getComponents() {
        kg9 kg9Var = new kg9(doc.class, foc.class);
        ut2 b = vt2.b(FirebaseMessaging.class);
        b.a = LIBRARY_NAME;
        b.a(ak3.b(aq4.class));
        b.a(new ak3(0, 0, lq4.class));
        b.a(new ak3(0, 1, gi3.class));
        b.a(new ak3(0, 1, wq5.class));
        b.a(ak3.b(jq4.class));
        b.a(new ak3(kg9Var, 0, 1));
        b.a(ak3.b(mwb.class));
        b.f = new wf3(kg9Var, (byte) 1);
        b.c(1);
        return Arrays.asList(b.b(), kef.a(LIBRARY_NAME, "25.1.3"));
    }
}
