package com.google.firebase.datatransport;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ xcc lambda$getComponents$0(ls2 ls2Var) {
        adc.b((Context) ls2Var.b(Context.class));
        return adc.a().c(u61.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ xcc lambda$getComponents$1(ls2 ls2Var) {
        adc.b((Context) ls2Var.b(Context.class));
        return adc.a().c(u61.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ xcc lambda$getComponents$2(ls2 ls2Var) {
        adc.b((Context) ls2Var.b(Context.class));
        return adc.a().c(u61.e);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<as2> getComponents() {
        zr2 b = as2.b(xcc.class);
        b.a = LIBRARY_NAME;
        b.a(vg3.b(Context.class));
        b.f = new fpb((byte) 27);
        as2 b2 = b.b();
        zr2 a = as2.a(new l79(b76.class, xcc.class));
        a.a(vg3.b(Context.class));
        a.f = new fpb((byte) 28);
        as2 b3 = a.b();
        zr2 a2 = as2.a(new l79(vcc.class, xcc.class));
        a2.a(vg3.b(Context.class));
        a2.f = new fpb((byte) 29);
        return Arrays.asList(b2, b3, a2.b(), z0f.a(LIBRARY_NAME, "19.0.0"));
    }
}
