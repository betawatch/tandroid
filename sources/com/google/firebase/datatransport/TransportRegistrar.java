package com.google.firebase.datatransport;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ foc lambda$getComponents$0(gu2 gu2Var) {
        ioc.b((Context) gu2Var.b(Context.class));
        return ioc.a().c(t71.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ foc lambda$getComponents$1(gu2 gu2Var) {
        ioc.b((Context) gu2Var.b(Context.class));
        return ioc.a().c(t71.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ foc lambda$getComponents$2(gu2 gu2Var) {
        ioc.b((Context) gu2Var.b(Context.class));
        return ioc.a().c(t71.e);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<vt2> getComponents() {
        ut2 b = vt2.b(foc.class);
        b.a = LIBRARY_NAME;
        b.a(ak3.b(Context.class));
        b.f = new nhc((byte) 8);
        vt2 b2 = b.b();
        ut2 a = vt2.a(new kg9(le6.class, foc.class));
        a.a(ak3.b(Context.class));
        a.f = new nhc((byte) 9);
        vt2 b3 = a.b();
        ut2 a2 = vt2.a(new kg9(doc.class, foc.class));
        a2.a(ak3.b(Context.class));
        a2.f = new nhc((byte) 10);
        return Arrays.asList(b2, b3, a2.b(), kef.a(LIBRARY_NAME, "19.0.0"));
    }
}
