package com.google.firebase.datatransport;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ cbc lambda$getComponents$0(gs2 gs2Var) {
        fbc.b((Context) gs2Var.b(Context.class));
        return fbc.a().c(o61.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ cbc lambda$getComponents$1(gs2 gs2Var) {
        fbc.b((Context) gs2Var.b(Context.class));
        return fbc.a().c(o61.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ cbc lambda$getComponents$2(gs2 gs2Var) {
        fbc.b((Context) gs2Var.b(Context.class));
        return fbc.a().c(o61.e);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<vr2> getComponents() {
        ur2 b = vr2.b(cbc.class);
        b.a = LIBRARY_NAME;
        b.a(pg3.b(Context.class));
        b.f = new jnb((byte) 21);
        vr2 b2 = b.b();
        ur2 a = vr2.a(new s59(l66.class, cbc.class));
        a.a(pg3.b(Context.class));
        a.f = new jnb((byte) 22);
        vr2 b3 = a.b();
        ur2 a2 = vr2.a(new s59(abc.class, cbc.class));
        a2.a(pg3.b(Context.class));
        a2.f = new jnb((byte) 23);
        return Arrays.asList(b2, b3, a2.b(), eze.a(LIBRARY_NAME, "19.0.0"));
    }
}
