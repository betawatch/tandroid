package com.google.firebase.datatransport;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ nfc lambda$getComponents$0(bt2 bt2Var) {
        rfc.b((Context) bt2Var.a(Context.class));
        return rfc.a().c(c71.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ nfc lambda$getComponents$1(bt2 bt2Var) {
        rfc.b((Context) bt2Var.a(Context.class));
        return rfc.a().c(c71.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ nfc lambda$getComponents$2(bt2 bt2Var) {
        rfc.b((Context) bt2Var.a(Context.class));
        return rfc.a().c(c71.e);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<qs2> getComponents() {
        ps2 b = qs2.b(nfc.class);
        b.a = LIBRARY_NAME;
        b.a(lh3.b(Context.class));
        b.f = new pfc((byte) 1);
        qs2 b2 = b.b();
        ps2 a = qs2.a(new n99(f96.class, nfc.class));
        a.a(lh3.b(Context.class));
        a.f = new pfc((byte) 2);
        qs2 b3 = a.b();
        ps2 a2 = qs2.a(new n99(lfc.class, nfc.class));
        a2.a(lh3.b(Context.class));
        a2.f = new pfc((byte) 3);
        return Arrays.asList(b2, b3, a2.b(), r3f.a(LIBRARY_NAME, "19.0.0"));
    }
}
