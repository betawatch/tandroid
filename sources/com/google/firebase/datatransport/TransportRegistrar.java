package com.google.firebase.datatransport;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ eic lambda$getComponents$0(zs2 zs2Var) {
        iic.b((Context) zs2Var.b(Context.class));
        return iic.a().c(z61.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ eic lambda$getComponents$1(zs2 zs2Var) {
        iic.b((Context) zs2Var.b(Context.class));
        return iic.a().c(z61.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ eic lambda$getComponents$2(zs2 zs2Var) {
        iic.b((Context) zs2Var.b(Context.class));
        return iic.a().c(z61.e);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<os2> getComponents() {
        ns2 b = os2.b(eic.class);
        b.a = LIBRARY_NAME;
        b.a(ih3.b(Context.class));
        b.f = new gic((byte) 1);
        os2 b2 = b.b();
        ns2 a = os2.a(new kb9(t96.class, eic.class));
        a.a(ih3.b(Context.class));
        a.f = new gic((byte) 2);
        os2 b3 = a.b();
        ns2 a2 = os2.a(new kb9(cic.class, eic.class));
        a2.a(ih3.b(Context.class));
        a2.f = new gic((byte) 3);
        return Arrays.asList(b2, b3, a2.b(), z6f.a(LIBRARY_NAME, "19.0.0"));
    }
}
