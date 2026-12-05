package com.google.firebase.datatransport;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ rcc lambda$getComponents$0(hs2 hs2Var) {
        vcc.b((Context) hs2Var.a(Context.class));
        return vcc.a().c(p61.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ rcc lambda$getComponents$1(hs2 hs2Var) {
        vcc.b((Context) hs2Var.a(Context.class));
        return vcc.a().c(p61.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ rcc lambda$getComponents$2(hs2 hs2Var) {
        vcc.b((Context) hs2Var.a(Context.class));
        return vcc.a().c(p61.e);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<wr2> getComponents() {
        vr2 b = wr2.b(rcc.class);
        b.a = LIBRARY_NAME;
        b.a(pg3.b(Context.class));
        b.f = new xob((byte) 28);
        wr2 b2 = b.b();
        vr2 a = wr2.a(new c79(w66.class, rcc.class));
        a.a(pg3.b(Context.class));
        a.f = new xob((byte) 29);
        wr2 b3 = a.b();
        vr2 a2 = wr2.a(new c79(pcc.class, rcc.class));
        a2.a(pg3.b(Context.class));
        a2.f = new ucc((byte) 0);
        return Arrays.asList(b2, b3, a2.b(), v0f.a(LIBRARY_NAME, "19.0.0"));
    }
}
