package com.google.firebase.messaging;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ FirebaseMessaging lambda$getComponents$0(kb9 kb9Var, zs2 zs2Var) {
        dm4 dm4Var = (dm4) zs2Var.b(dm4.class);
        if (zs2Var.b(om4.class) == null) {
            return new FirebaseMessaging(dm4Var, zs2Var.d(fg3.class), zs2Var.d(pm5.class), (lm4) zs2Var.b(lm4.class), zs2Var.i(kb9Var), (tqb) zs2Var.b(tqb.class));
        }
        xhc.e();
        return null;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<os2> getComponents() {
        kb9 kb9Var = new kb9(dic.class, fic.class);
        ns2 b = os2.b(FirebaseMessaging.class);
        b.a = LIBRARY_NAME;
        b.a(ih3.b(dm4.class));
        b.a(new ih3(0, 0, om4.class));
        b.a(new ih3(0, 1, fg3.class));
        b.a(new ih3(0, 1, pm5.class));
        b.a(ih3.b(lm4.class));
        b.a(new ih3(kb9Var, 0, 1));
        b.a(ih3.b(tqb.class));
        b.f = new vd3(kb9Var, (byte) 1);
        b.c(1);
        return Arrays.asList(b.b(), a7f.a(LIBRARY_NAME, "25.1.3"));
    }
}
