package com.google.firebase.datatransport;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ d8e lambda$getComponents$0(av2 av2Var) {
        g8e.b((Context) av2Var.a(Context.class));
        return g8e.a().c(m81.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ d8e lambda$getComponents$1(av2 av2Var) {
        g8e.b((Context) av2Var.a(Context.class));
        return g8e.a().c(m81.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ d8e lambda$getComponents$2(av2 av2Var) {
        g8e.b((Context) av2Var.a(Context.class));
        return g8e.a().c(m81.e);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<pu2> getComponents() {
        ou2 b = pu2.b(d8e.class);
        b.a = LIBRARY_NAME;
        b.a(wk3.b(Context.class));
        b.f = new mvd((byte) 9);
        pu2 b2 = b.b();
        ou2 a = pu2.a(new zg9(kf6.class, d8e.class));
        a.a(wk3.b(Context.class));
        a.f = new mvd((byte) 10);
        pu2 b3 = a.b();
        ou2 a2 = pu2.a(new zg9(b8e.class, d8e.class));
        a2.a(wk3.b(Context.class));
        a2.f = new mvd((byte) 11);
        return Arrays.asList(b2, b3, a2.b(), syg.a(LIBRARY_NAME, "19.0.0"));
    }
}
