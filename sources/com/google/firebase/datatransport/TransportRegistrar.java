package com.google.firebase.datatransport;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ v7c lambda$getComponents$0(zq2 zq2Var) {
        y7c.b((Context) zq2Var.a(Context.class));
        return y7c.a().c(r51.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ v7c lambda$getComponents$1(zq2 zq2Var) {
        y7c.b((Context) zq2Var.a(Context.class));
        return y7c.a().c(r51.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ v7c lambda$getComponents$2(zq2 zq2Var) {
        y7c.b((Context) zq2Var.a(Context.class));
        return y7c.a().c(r51.e);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<oq2> getComponents() {
        nq2 b = oq2.b(v7c.class);
        b.a = LIBRARY_NAME;
        b.a(ze3.b(Context.class));
        b.f = new wtb((byte) 11);
        oq2 b2 = b.b();
        nq2 a = oq2.a(new q29(r36.class, v7c.class));
        a.a(ze3.b(Context.class));
        a.f = new wtb((byte) 12);
        oq2 b3 = a.b();
        nq2 a2 = oq2.a(new q29(t7c.class, v7c.class));
        a2.a(ze3.b(Context.class));
        a2.f = new wtb((byte) 13);
        return Arrays.asList(b2, b3, a2.b(), fve.a(LIBRARY_NAME, "19.0.0"));
    }
}
