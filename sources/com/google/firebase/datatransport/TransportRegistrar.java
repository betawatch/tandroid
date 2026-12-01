package com.google.firebase.datatransport;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ kac lambda$getComponents$0(tr2 tr2Var) {
        nac.b((Context) tr2Var.a(Context.class));
        return nac.a().c(c61.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ kac lambda$getComponents$1(tr2 tr2Var) {
        nac.b((Context) tr2Var.a(Context.class));
        return nac.a().c(c61.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ kac lambda$getComponents$2(tr2 tr2Var) {
        nac.b((Context) tr2Var.a(Context.class));
        return nac.a().c(c61.e);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<ir2> getComponents() {
        hr2 b = ir2.b(kac.class);
        b.a = LIBRARY_NAME;
        b.a(wf3.b(Context.class));
        b.f = new rmb((byte) 22);
        ir2 b2 = b.b();
        hr2 a = ir2.a(new c59(r56.class, kac.class));
        a.a(wf3.b(Context.class));
        a.f = new rmb((byte) 23);
        ir2 b3 = a.b();
        hr2 a2 = ir2.a(new c59(iac.class, kac.class));
        a2.a(wf3.b(Context.class));
        a2.f = new rmb((byte) 24);
        return Arrays.asList(b2, b3, a2.b(), hye.a(LIBRARY_NAME, "19.0.0"));
    }
}
