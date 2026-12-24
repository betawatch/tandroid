package com.google.firebase.datatransport;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ lqc lambda$getComponents$0(jv2 jv2Var) {
        oqc.b((Context) jv2Var.a(Context.class));
        return oqc.a().c(t81.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ lqc lambda$getComponents$1(jv2 jv2Var) {
        oqc.b((Context) jv2Var.a(Context.class));
        return oqc.a().c(t81.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ lqc lambda$getComponents$2(jv2 jv2Var) {
        oqc.b((Context) jv2Var.a(Context.class));
        return oqc.a().c(t81.e);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<yu2> getComponents() {
        xu2 b = yu2.b(lqc.class);
        b.a = LIBRARY_NAME;
        b.a(fl3.b(Context.class));
        b.f = new w5c((byte) 13);
        yu2 b2 = b.b();
        xu2 a = yu2.a(new ei9(uf6.class, lqc.class));
        a.a(fl3.b(Context.class));
        a.f = new w5c((byte) 14);
        yu2 b3 = a.b();
        xu2 a2 = yu2.a(new ei9(jqc.class, lqc.class));
        a2.a(fl3.b(Context.class));
        a2.f = new w5c((byte) 15);
        return Arrays.asList(b2, b3, a2.b(), xgf.a(LIBRARY_NAME, "19.0.0"));
    }
}
