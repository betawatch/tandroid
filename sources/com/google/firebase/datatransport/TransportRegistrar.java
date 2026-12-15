package com.google.firebase.datatransport;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ lfc lambda$getComponents$0(bt2 bt2Var) {
        pfc.b((Context) bt2Var.a(Context.class));
        return pfc.a().c(c71.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ lfc lambda$getComponents$1(bt2 bt2Var) {
        pfc.b((Context) bt2Var.a(Context.class));
        return pfc.a().c(c71.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ lfc lambda$getComponents$2(bt2 bt2Var) {
        pfc.b((Context) bt2Var.a(Context.class));
        return pfc.a().c(c71.e);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<qs2> getComponents() {
        ps2 b = qs2.b(lfc.class);
        b.a = LIBRARY_NAME;
        b.a(lh3.b(Context.class));
        b.f = new nfc((byte) 1);
        qs2 b2 = b.b();
        ps2 a = qs2.a(new m99(e96.class, lfc.class));
        a.a(lh3.b(Context.class));
        a.f = new nfc((byte) 2);
        qs2 b3 = a.b();
        ps2 a2 = qs2.a(new m99(jfc.class, lfc.class));
        a2.a(lh3.b(Context.class));
        a2.f = new nfc((byte) 3);
        return Arrays.asList(b2, b3, a2.b(), p3f.a(LIBRARY_NAME, "19.0.0"));
    }
}
