package com.google.firebase.messaging;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ FirebaseMessaging lambda$getComponents$0(z89 z89Var, ms2 ms2Var) {
        dn4 dn4Var = (dn4) ms2Var.b(dn4.class);
        if (ms2Var.b(on4.class) == null) {
            return new FirebaseMessaging(dn4Var, ms2Var.e(hg3.class), ms2Var.e(fm5.class), (mn4) ms2Var.b(mn4.class), ms2Var.h(z89Var), (lmb) ms2Var.b(lmb.class));
        }
        wte.g();
        return null;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<bs2> getComponents() {
        z89 z89Var = new z89(k0f.class, m0f.class);
        as2 b = bs2.b(FirebaseMessaging.class);
        b.a = LIBRARY_NAME;
        b.a(bi3.b(dn4.class));
        b.a(new bi3(0, 0, on4.class));
        b.a(new bi3(0, 1, hg3.class));
        b.a(new bi3(0, 1, fm5.class));
        b.a(bi3.b(mn4.class));
        b.a(new bi3(z89Var, 0, 1));
        b.a(bi3.b(lmb.class));
        b.f = new vd3(z89Var, (byte) 1);
        b.c(1);
        return Arrays.asList(b.b(), tqh.a(LIBRARY_NAME, "25.1.3"));
    }
}
