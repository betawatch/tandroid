package com.google.firebase.datatransport;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ hac lambda$getComponents$0(tr2 tr2Var) {
        kac.b((Context) tr2Var.a(Context.class));
        return kac.a().c(c61.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ hac lambda$getComponents$1(tr2 tr2Var) {
        kac.b((Context) tr2Var.a(Context.class));
        return kac.a().c(c61.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ hac lambda$getComponents$2(tr2 tr2Var) {
        kac.b((Context) tr2Var.a(Context.class));
        return kac.a().c(c61.e);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<ir2> getComponents() {
        hr2 b = ir2.b(hac.class);
        b.a = LIBRARY_NAME;
        b.a(wf3.b(Context.class));
        b.f = new qmb((byte) 22);
        ir2 b2 = b.b();
        hr2 a = ir2.a(new a59(s56.class, hac.class));
        a.a(wf3.b(Context.class));
        a.f = new qmb((byte) 23);
        ir2 b3 = a.b();
        hr2 a2 = ir2.a(new a59(fac.class, hac.class));
        a2.a(wf3.b(Context.class));
        a2.f = new qmb((byte) 24);
        return Arrays.asList(b2, b3, a2.b(), gye.a(LIBRARY_NAME, "19.0.0"));
    }
}
