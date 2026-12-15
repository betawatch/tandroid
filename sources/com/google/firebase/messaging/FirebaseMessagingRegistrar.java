package com.google.firebase.messaging;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ FirebaseMessaging lambda$getComponents$0(p99 p99Var, bt2 bt2Var) {
        jm4 jm4Var = (jm4) bt2Var.a(jm4.class);
        if (bt2Var.a(um4.class) == null) {
            return new FirebaseMessaging(jm4Var, bt2Var.e(ig3.class), bt2Var.e(em5.class), (sm4) bt2Var.a(sm4.class), bt2Var.i(p99Var), (mob) bt2Var.a(mob.class));
        }
        rfc.e();
        return null;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<qs2> getComponents() {
        p99 p99Var = new p99(nfc.class, pfc.class);
        ps2 b = qs2.b(FirebaseMessaging.class);
        b.a = LIBRARY_NAME;
        b.a(lh3.b(jm4.class));
        b.a(new lh3(0, 0, um4.class));
        b.a(new lh3(0, 1, ig3.class));
        b.a(new lh3(0, 1, em5.class));
        b.a(lh3.b(sm4.class));
        b.a(new lh3(p99Var, 0, 1));
        b.a(lh3.b(mob.class));
        b.f = new be3(p99Var, (byte) 1);
        b.c(1);
        return Arrays.asList(b.b(), t3f.a(LIBRARY_NAME, "25.1.3"));
    }
}
