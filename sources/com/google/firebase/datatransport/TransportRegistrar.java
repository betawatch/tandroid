package com.google.firebase.datatransport;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ldc lambda$getComponents$0(ps2 ps2Var) {
        pdc.b((Context) ps2Var.a(Context.class));
        return pdc.a().c(z61.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ldc lambda$getComponents$1(ps2 ps2Var) {
        pdc.b((Context) ps2Var.a(Context.class));
        return pdc.a().c(z61.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ldc lambda$getComponents$2(ps2 ps2Var) {
        pdc.b((Context) ps2Var.a(Context.class));
        return pdc.a().c(z61.e);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<es2> getComponents() {
        ds2 b = es2.b(ldc.class);
        b.a = LIBRARY_NAME;
        b.a(zg3.b(Context.class));
        b.f = new xpb((byte) 28);
        es2 b2 = b.b();
        ds2 a = es2.a(new i89(g86.class, ldc.class));
        a.a(zg3.b(Context.class));
        a.f = new xpb((byte) 29);
        es2 b3 = a.b();
        ds2 a2 = es2.a(new i89(jdc.class, ldc.class));
        a2.a(zg3.b(Context.class));
        a2.f = new odc((byte) 0);
        return Arrays.asList(b2, b3, a2.b(), l1f.a(LIBRARY_NAME, "19.0.0"));
    }
}
