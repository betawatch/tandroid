package com.google.firebase.messaging;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ FirebaseMessaging lambda$getComponents$0(r89 r89Var, qs2 qs2Var) {
        sl4 sl4Var = (sl4) qs2Var.a(sl4.class);
        if (qs2Var.a(dm4.class) == null) {
            return new FirebaseMessaging(sl4Var, qs2Var.c(wf3.class), qs2Var.c(fl5.class), (bm4) qs2Var.a(bm4.class), qs2Var.e(r89Var), (tmb) qs2Var.a(tmb.class));
        }
        ffc.d();
        return null;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<fs2> getComponents() {
        r89 r89Var = new r89(pdc.class, rdc.class);
        es2 b = fs2.b(FirebaseMessaging.class);
        b.a = LIBRARY_NAME;
        b.a(ah3.b(sl4.class));
        b.a(new ah3(0, 0, dm4.class));
        b.a(new ah3(0, 1, wf3.class));
        b.a(new ah3(0, 1, fl5.class));
        b.a(ah3.b(bm4.class));
        b.a(new ah3(r89Var, 0, 1));
        b.a(ah3.b(tmb.class));
        b.f = new pd3(r89Var, (byte) 1);
        b.c(1);
        return Arrays.asList(b.b(), u1f.a(LIBRARY_NAME, "25.1.3"));
    }
}
