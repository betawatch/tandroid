package com.google.firebase.messaging;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ FirebaseMessaging lambda$getComponents$0(k59 k59Var, xq2 xq2Var) {
        rk4 rk4Var = (rk4) xq2Var.b(rk4.class);
        if (xq2Var.b(cl4.class) == null) {
            return new FirebaseMessaging(rk4Var, xq2Var.d(re3.class), xq2Var.d(dj5.class), (al4) xq2Var.b(al4.class), xq2Var.j(k59Var), (ihb) xq2Var.b(ihb.class));
        }
        v8f.e();
        return null;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<mq2> getComponents() {
        k59 k59Var = new k59(jcf.class, lcf.class);
        lq2 b = mq2.b(FirebaseMessaging.class);
        b.a = LIBRARY_NAME;
        b.a(kg3.b(rk4.class));
        b.a(new kg3(0, 0, cl4.class));
        b.a(new kg3(0, 1, re3.class));
        b.a(new kg3(0, 1, dj5.class));
        b.a(kg3.b(al4.class));
        b.a(new kg3(k59Var, 0, 1));
        b.a(kg3.b(ihb.class));
        b.f = new hc3(k59Var, (byte) 1);
        b.c(1);
        return Arrays.asList(b.b(), n2i.a(LIBRARY_NAME, "25.1.3"));
    }
}
