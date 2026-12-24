package com.google.firebase.messaging;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ FirebaseMessaging lambda$getComponents$0(ei9 ei9Var, jv2 jv2Var) {
        hr4 hr4Var = (hr4) jv2Var.a(hr4.class);
        if (jv2Var.a(sr4.class) == null) {
            return new FirebaseMessaging(hr4Var, jv2Var.c(lj3.class), jv2Var.c(ds5.class), (qr4) jv2Var.a(qr4.class), jv2Var.f(ei9Var), (nyb) jv2Var.a(nyb.class));
        }
        w5c.o();
        return null;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<yu2> getComponents() {
        ei9 ei9Var = new ei9(jqc.class, lqc.class);
        xu2 b = yu2.b(FirebaseMessaging.class);
        b.a = LIBRARY_NAME;
        b.a(fl3.b(hr4.class));
        b.a(new fl3(0, 0, sr4.class));
        b.a(new fl3(0, 1, lj3.class));
        b.a(new fl3(0, 1, ds5.class));
        b.a(fl3.b(qr4.class));
        b.a(new fl3(ei9Var, 0, 1));
        b.a(fl3.b(nyb.class));
        b.f = new ah3(ei9Var, (byte) 1);
        b.c(1);
        return Arrays.asList(b.b(), xgf.a(LIBRARY_NAME, "25.1.3"));
    }
}
