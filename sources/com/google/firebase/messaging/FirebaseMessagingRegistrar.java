package com.google.firebase.messaging;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ FirebaseMessaging lambda$getComponents$0(m99 m99Var, bt2 bt2Var) {
        im4 im4Var = (im4) bt2Var.a(im4.class);
        if (bt2Var.a(tm4.class) == null) {
            return new FirebaseMessaging(im4Var, bt2Var.e(ig3.class), bt2Var.e(bm5.class), (rm4) bt2Var.a(rm4.class), bt2Var.i(m99Var), (hob) bt2Var.a(hob.class));
        }
        nfc.e();
        return null;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<qs2> getComponents() {
        m99 m99Var = new m99(jfc.class, lfc.class);
        ps2 b = qs2.b(FirebaseMessaging.class);
        b.a = LIBRARY_NAME;
        b.a(lh3.b(im4.class));
        b.a(new lh3(0, 0, tm4.class));
        b.a(new lh3(0, 1, ig3.class));
        b.a(new lh3(0, 1, bm5.class));
        b.a(lh3.b(rm4.class));
        b.a(new lh3(m99Var, 0, 1));
        b.a(lh3.b(hob.class));
        b.f = new be3(m99Var, (byte) 1);
        b.c(1);
        return Arrays.asList(b.b(), p3f.a(LIBRARY_NAME, "25.1.3"));
    }
}
