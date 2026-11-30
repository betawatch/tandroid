package com.google.firebase.messaging;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ FirebaseMessaging lambda$getComponents$0(y39 y39Var, ar2 ar2Var) {
        mj4 mj4Var = (mj4) ar2Var.a(mj4.class);
        if (ar2Var.a(xj4.class) == null) {
            return new FirebaseMessaging(mj4Var, ar2Var.d(yd3.class), ar2Var.d(uh5.class), (vj4) ar2Var.a(vj4.class), ar2Var.g(y39Var), (dib) ar2Var.a(dib.class));
        }
        fhc.d();
        return null;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<pq2> getComponents() {
        y39 y39Var = new y39(a9c.class, c9c.class);
        oq2 b = pq2.b(FirebaseMessaging.class);
        b.a = LIBRARY_NAME;
        b.a(cf3.b(mj4.class));
        b.a(new cf3(0, 0, xj4.class));
        b.a(new cf3(0, 1, yd3.class));
        b.a(new cf3(0, 1, uh5.class));
        b.a(cf3.b(vj4.class));
        b.a(new cf3(y39Var, 0, 1));
        b.a(cf3.b(dib.class));
        b.f = new rb3(y39Var, (byte) 1);
        b.c(1);
        return Arrays.asList(b.b(), axe.a(LIBRARY_NAME, "25.1.3"));
    }
}
