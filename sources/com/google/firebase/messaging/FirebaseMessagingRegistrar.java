package com.google.firebase.messaging;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ FirebaseMessaging lambda$getComponents$0(q29 q29Var, zq2 zq2Var) {
        gj4 gj4Var = (gj4) zq2Var.a(gj4.class);
        if (zq2Var.a(qj4.class) == null) {
            return new FirebaseMessaging(gj4Var, zq2Var.d(vd3.class), zq2Var.d(qg5.class), (oj4) zq2Var.a(oj4.class), zq2Var.f(q29Var), (wgb) zq2Var.a(wgb.class));
        }
        wtb.o();
        return null;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<oq2> getComponents() {
        q29 q29Var = new q29(t7c.class, v7c.class);
        nq2 b = oq2.b(FirebaseMessaging.class);
        b.a = LIBRARY_NAME;
        b.a(ze3.b(gj4.class));
        b.a(new ze3(0, 0, qj4.class));
        b.a(new ze3(0, 1, vd3.class));
        b.a(new ze3(0, 1, qg5.class));
        b.a(ze3.b(oj4.class));
        b.a(new ze3(q29Var, 0, 1));
        b.a(ze3.b(wgb.class));
        b.f = new ob3(q29Var, (byte) 1);
        b.c(1);
        return Arrays.asList(b.b(), fve.a(LIBRARY_NAME, "25.1.3"));
    }
}
