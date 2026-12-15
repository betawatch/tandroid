package com.google.firebase.messaging;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ FirebaseMessaging lambda$getComponents$0(n99 n99Var, bt2 bt2Var) {
        jm4 jm4Var = (jm4) bt2Var.a(jm4.class);
        if (bt2Var.a(um4.class) == null) {
            return new FirebaseMessaging(jm4Var, bt2Var.e(ig3.class), bt2Var.e(cm5.class), (sm4) bt2Var.a(sm4.class), bt2Var.i(n99Var), (kob) bt2Var.a(kob.class));
        }
        pfc.e();
        return null;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<qs2> getComponents() {
        n99 n99Var = new n99(lfc.class, nfc.class);
        ps2 b = qs2.b(FirebaseMessaging.class);
        b.a = LIBRARY_NAME;
        b.a(lh3.b(jm4.class));
        b.a(new lh3(0, 0, um4.class));
        b.a(new lh3(0, 1, ig3.class));
        b.a(new lh3(0, 1, cm5.class));
        b.a(lh3.b(sm4.class));
        b.a(new lh3(n99Var, 0, 1));
        b.a(lh3.b(kob.class));
        b.f = new be3(n99Var, (byte) 1);
        b.c(1);
        return Arrays.asList(b.b(), r3f.a(LIBRARY_NAME, "25.1.3"));
    }
}
