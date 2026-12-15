package com.google.firebase.datatransport;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ pfc lambda$getComponents$0(bt2 bt2Var) {
        tfc.b((Context) bt2Var.a(Context.class));
        return tfc.a().c(c71.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ pfc lambda$getComponents$1(bt2 bt2Var) {
        tfc.b((Context) bt2Var.a(Context.class));
        return tfc.a().c(c71.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ pfc lambda$getComponents$2(bt2 bt2Var) {
        tfc.b((Context) bt2Var.a(Context.class));
        return tfc.a().c(c71.e);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<qs2> getComponents() {
        ps2 b = qs2.b(pfc.class);
        b.a = LIBRARY_NAME;
        b.a(lh3.b(Context.class));
        b.f = new rfc((byte) 1);
        qs2 b2 = b.b();
        ps2 a = qs2.a(new p99(h96.class, pfc.class));
        a.a(lh3.b(Context.class));
        a.f = new rfc((byte) 2);
        qs2 b3 = a.b();
        ps2 a2 = qs2.a(new p99(nfc.class, pfc.class));
        a2.a(lh3.b(Context.class));
        a2.f = new rfc((byte) 3);
        return Arrays.asList(b2, b3, a2.b(), t3f.a(LIBRARY_NAME, "19.0.0"));
    }
}
