package com.google.firebase.datatransport;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ p9e lambda$getComponents$0(bv2 bv2Var) {
        s9e.b((Context) bv2Var.a(Context.class));
        return s9e.a().c(n81.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ p9e lambda$getComponents$1(bv2 bv2Var) {
        s9e.b((Context) bv2Var.a(Context.class));
        return s9e.a().c(n81.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ p9e lambda$getComponents$2(bv2 bv2Var) {
        s9e.b((Context) bv2Var.a(Context.class));
        return s9e.a().c(n81.e);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<qu2> getComponents() {
        pu2 b = qu2.b(p9e.class);
        b.a = LIBRARY_NAME;
        b.a(xk3.b(Context.class));
        b.f = new zwd((byte) 9);
        qu2 b2 = b.b();
        pu2 a = qu2.a(new yh9(mf6.class, p9e.class));
        a.a(xk3.b(Context.class));
        a.f = new zwd((byte) 10);
        qu2 b3 = a.b();
        pu2 a2 = qu2.a(new yh9(n9e.class, p9e.class));
        a2.a(xk3.b(Context.class));
        a2.f = new zwd((byte) 11);
        return Arrays.asList(b2, b3, a2.b(), g0h.a(LIBRARY_NAME, "19.0.0"));
    }
}
