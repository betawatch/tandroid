package com.google.firebase.datatransport;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ rdc lambda$getComponents$0(qs2 qs2Var) {
        udc.b((Context) qs2Var.a(Context.class));
        return udc.a().c(z61.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ rdc lambda$getComponents$1(qs2 qs2Var) {
        udc.b((Context) qs2Var.a(Context.class));
        return udc.a().c(z61.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ rdc lambda$getComponents$2(qs2 qs2Var) {
        udc.b((Context) qs2Var.a(Context.class));
        return udc.a().c(z61.e);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<fs2> getComponents() {
        es2 b = fs2.b(rdc.class);
        b.a = LIBRARY_NAME;
        b.a(ah3.b(Context.class));
        b.f = new bqb((byte) 27);
        fs2 b2 = b.b();
        es2 a = fs2.a(new r89(i86.class, rdc.class));
        a.a(ah3.b(Context.class));
        a.f = new bqb((byte) 28);
        fs2 b3 = a.b();
        es2 a2 = fs2.a(new r89(pdc.class, rdc.class));
        a2.a(ah3.b(Context.class));
        a2.f = new bqb((byte) 29);
        return Arrays.asList(b2, b3, a2.b(), u1f.a(LIBRARY_NAME, "19.0.0"));
    }
}
