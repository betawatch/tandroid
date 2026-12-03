package com.google.firebase.datatransport;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ dbc lambda$getComponents$0(hs2 hs2Var) {
        gbc.b((Context) hs2Var.b(Context.class));
        return gbc.a().c(p61.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ dbc lambda$getComponents$1(hs2 hs2Var) {
        gbc.b((Context) hs2Var.b(Context.class));
        return gbc.a().c(p61.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ dbc lambda$getComponents$2(hs2 hs2Var) {
        gbc.b((Context) hs2Var.b(Context.class));
        return gbc.a().c(p61.e);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<wr2> getComponents() {
        vr2 b = wr2.b(dbc.class);
        b.a = LIBRARY_NAME;
        b.a(qg3.b(Context.class));
        b.f = new knb((byte) 21);
        wr2 b2 = b.b();
        vr2 a = wr2.a(new t59(n66.class, dbc.class));
        a.a(qg3.b(Context.class));
        a.f = new knb((byte) 22);
        wr2 b3 = a.b();
        vr2 a2 = wr2.a(new t59(bbc.class, dbc.class));
        a2.a(qg3.b(Context.class));
        a2.f = new knb((byte) 23);
        return Arrays.asList(b2, b3, a2.b(), eze.a(LIBRARY_NAME, "19.0.0"));
    }
}
