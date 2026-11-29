package com.google.firebase.messaging;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ FirebaseMessaging lambda$getComponents$0(z29 z29Var, wr2 wr2Var) {
        oj4 oj4Var = (oj4) wr2Var.a(oj4.class);
        if (wr2Var.a(zj4.class) == null) {
            return new FirebaseMessaging(oj4Var, wr2Var.d(ve3.class), wr2Var.d(lh5.class), (xj4) wr2Var.a(xj4.class), wr2Var.f(z29Var), (ghb) wr2Var.a(ghb.class));
        }
        xjc.d();
        return null;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<lr2> getComponents() {
        z29 z29Var = new z29(d8c.class, f8c.class);
        kr2 b = lr2.b(FirebaseMessaging.class);
        b.a = LIBRARY_NAME;
        b.a(zf3.b(oj4.class));
        b.a(new zf3(0, 0, zj4.class));
        b.a(new zf3(0, 1, ve3.class));
        b.a(new zf3(0, 1, lh5.class));
        b.a(zf3.b(xj4.class));
        b.a(new zf3(z29Var, 0, 1));
        b.a(zf3.b(ghb.class));
        b.f = new nc3(z29Var, (byte) 1);
        b.c(1);
        return Arrays.asList(b.b(), sve.a(LIBRARY_NAME, "25.1.3"));
    }
}
