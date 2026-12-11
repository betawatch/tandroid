package com.google.firebase.messaging;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ FirebaseMessaging lambda$getComponents$0(i89 i89Var, ps2 ps2Var) {
        sl4 sl4Var = (sl4) ps2Var.a(sl4.class);
        if (ps2Var.a(dm4.class) == null) {
            return new FirebaseMessaging(sl4Var, ps2Var.c(vf3.class), ps2Var.c(el5.class), (bm4) ps2Var.a(bm4.class), ps2Var.e(i89Var), (omb) ps2Var.a(omb.class));
        }
        odc.d();
        return null;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<es2> getComponents() {
        i89 i89Var = new i89(jdc.class, ldc.class);
        ds2 b = es2.b(FirebaseMessaging.class);
        b.a = LIBRARY_NAME;
        b.a(zg3.b(sl4.class));
        b.a(new zg3(0, 0, dm4.class));
        b.a(new zg3(0, 1, vf3.class));
        b.a(new zg3(0, 1, el5.class));
        b.a(zg3.b(bm4.class));
        b.a(new zg3(i89Var, 0, 1));
        b.a(zg3.b(omb.class));
        b.f = new nd3(i89Var, (byte) 1);
        b.c(1);
        return Arrays.asList(b.b(), l1f.a(LIBRARY_NAME, "25.1.3"));
    }
}
