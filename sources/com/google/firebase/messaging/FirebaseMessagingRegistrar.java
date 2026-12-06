package com.google.firebase.messaging;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ FirebaseMessaging lambda$getComponents$0(l79 l79Var, ls2 ls2Var) {
        ol4 ol4Var = (ol4) ls2Var.b(ol4.class);
        if (ls2Var.b(zl4.class) == null) {
            return new FirebaseMessaging(ol4Var, ls2Var.e(sf3.class), ls2Var.e(bk5.class), (xl4) ls2Var.b(xl4.class), ls2Var.i(l79Var), (xlb) ls2Var.b(xlb.class));
        }
        lec.d();
        return null;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<as2> getComponents() {
        l79 l79Var = new l79(vcc.class, xcc.class);
        zr2 b = as2.b(FirebaseMessaging.class);
        b.a = LIBRARY_NAME;
        b.a(vg3.b(ol4.class));
        b.a(new vg3(0, 0, zl4.class));
        b.a(new vg3(0, 1, sf3.class));
        b.a(new vg3(0, 1, bk5.class));
        b.a(vg3.b(xl4.class));
        b.a(new vg3(l79Var, 0, 1));
        b.a(vg3.b(xlb.class));
        b.f = new kd3(l79Var, (byte) 1);
        b.c(1);
        return Arrays.asList(b.b(), z0f.a(LIBRARY_NAME, "25.1.3"));
    }
}
