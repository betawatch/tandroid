package com.google.firebase.messaging;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ FirebaseMessaging lambda$getComponents$0(y19 y19Var, bq2 bq2Var) {
        xi4 xi4Var = (xi4) bq2Var.b(xi4.class);
        if (bq2Var.b(ij4.class) == null) {
            return new FirebaseMessaging(xi4Var, bq2Var.e(nd3.class), bq2Var.e(hh5.class), (gj4) bq2Var.b(gj4.class), bq2Var.g(y19Var), (acb) bq2Var.b(acb.class));
        }
        o7f.e();
        return null;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<qp2> getComponents() {
        y19 y19Var = new y19(kcf.class, mcf.class);
        pp2 b = qp2.b(FirebaseMessaging.class);
        b.a = LIBRARY_NAME;
        b.a(hf3.b(xi4.class));
        b.a(new hf3(0, 0, ij4.class));
        b.a(new hf3(0, 1, nd3.class));
        b.a(new hf3(0, 1, hh5.class));
        b.a(hf3.b(gj4.class));
        b.a(new hf3(y19Var, 0, 1));
        b.a(hf3.b(acb.class));
        b.f = new db3(y19Var, (byte) 1);
        b.c(1);
        return Arrays.asList(b.b(), t2i.a(LIBRARY_NAME, "25.1.3"));
    }
}
