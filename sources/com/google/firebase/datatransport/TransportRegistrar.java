package com.google.firebase.datatransport;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ e4f lambda$getComponents$0(ns2 ns2Var) {
        h4f.b((Context) ns2Var.b(Context.class));
        return h4f.a().c(k71.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ e4f lambda$getComponents$1(ns2 ns2Var) {
        h4f.b((Context) ns2Var.b(Context.class));
        return h4f.a().c(k71.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ e4f lambda$getComponents$2(ns2 ns2Var) {
        h4f.b((Context) ns2Var.b(Context.class));
        return h4f.a().c(k71.e);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<cs2> getComponents() {
        bs2 b = cs2.b(e4f.class);
        b.a = LIBRARY_NAME;
        b.a(ci3.b(Context.class));
        b.f = new cze((byte) 11);
        cs2 b2 = b.b();
        bs2 a = cs2.a(new sa9(o96.class, e4f.class));
        a.a(ci3.b(Context.class));
        a.f = new cze((byte) 12);
        cs2 b3 = a.b();
        bs2 a2 = cs2.a(new sa9(c4f.class, e4f.class));
        a2.a(ci3.b(Context.class));
        a2.f = new cze((byte) 13);
        return Arrays.asList(b2, b3, a2.b(), muh.a(LIBRARY_NAME, "19.0.0"));
    }
}
