package com.google.firebase.datatransport;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ dbc lambda$getComponents$0(gs2 gs2Var) {
        gbc.b((Context) gs2Var.b(Context.class));
        return gbc.a().c(o61.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ dbc lambda$getComponents$1(gs2 gs2Var) {
        gbc.b((Context) gs2Var.b(Context.class));
        return gbc.a().c(o61.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ dbc lambda$getComponents$2(gs2 gs2Var) {
        gbc.b((Context) gs2Var.b(Context.class));
        return gbc.a().c(o61.e);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<vr2> getComponents() {
        ur2 b = vr2.b(dbc.class);
        b.a = LIBRARY_NAME;
        b.a(pg3.b(Context.class));
        b.f = new knb((byte) 21);
        vr2 b2 = b.b();
        ur2 a = vr2.a(new t59(m66.class, dbc.class));
        a.a(pg3.b(Context.class));
        a.f = new knb((byte) 22);
        vr2 b3 = a.b();
        ur2 a2 = vr2.a(new t59(bbc.class, dbc.class));
        a2.a(pg3.b(Context.class));
        a2.f = new knb((byte) 23);
        return Arrays.asList(b2, b3, a2.b(), fze.a(LIBRARY_NAME, "19.0.0"));
    }
}
