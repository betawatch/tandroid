package com.google.firebase.messaging;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ FirebaseMessaging lambda$getComponents$0(j99 j99Var, bt2 bt2Var) {
        gm4 gm4Var = (gm4) bt2Var.a(gm4.class);
        if (bt2Var.a(rm4.class) == null) {
            return new FirebaseMessaging(gm4Var, bt2Var.e(ig3.class), bt2Var.e(zl5.class), (pm4) bt2Var.a(pm4.class), bt2Var.j(j99Var), (aob) bt2Var.a(aob.class));
        }
        gfc.e();
        return null;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<qs2> getComponents() {
        j99 j99Var = new j99(cfc.class, efc.class);
        ps2 b = qs2.b(FirebaseMessaging.class);
        b.a = LIBRARY_NAME;
        b.a(lh3.b(gm4.class));
        b.a(new lh3(0, 0, rm4.class));
        b.a(new lh3(0, 1, ig3.class));
        b.a(new lh3(0, 1, zl5.class));
        b.a(lh3.b(pm4.class));
        b.a(new lh3(j99Var, 0, 1));
        b.a(lh3.b(aob.class));
        b.f = new be3(j99Var, (byte) 1);
        b.c(1);
        return Arrays.asList(b.b(), f3f.a(LIBRARY_NAME, "25.1.3"));
    }
}
