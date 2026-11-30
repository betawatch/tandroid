package com.google.firebase.datatransport;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ c9c lambda$getComponents$0(ar2 ar2Var) {
        f9c.b((Context) ar2Var.a(Context.class));
        return f9c.a().c(r51.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ c9c lambda$getComponents$1(ar2 ar2Var) {
        f9c.b((Context) ar2Var.a(Context.class));
        return f9c.a().c(r51.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ c9c lambda$getComponents$2(ar2 ar2Var) {
        f9c.b((Context) ar2Var.a(Context.class));
        return f9c.a().c(r51.e);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<pq2> getComponents() {
        oq2 b = pq2.b(c9c.class);
        b.a = LIBRARY_NAME;
        b.a(cf3.b(Context.class));
        b.f = new llb((byte) 22);
        pq2 b2 = b.b();
        oq2 a = pq2.a(new y39(u46.class, c9c.class));
        a.a(cf3.b(Context.class));
        a.f = new llb((byte) 23);
        pq2 b3 = a.b();
        oq2 a2 = pq2.a(new y39(a9c.class, c9c.class));
        a2.a(cf3.b(Context.class));
        a2.f = new llb((byte) 24);
        return Arrays.asList(b2, b3, a2.b(), axe.a(LIBRARY_NAME, "19.0.0"));
    }
}
