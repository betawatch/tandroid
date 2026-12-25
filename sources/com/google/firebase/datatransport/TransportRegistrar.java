package com.google.firebase.datatransport;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ cpc lambda$getComponents$0(hv2 hv2Var) {
        fpc.b((Context) hv2Var.a(Context.class));
        return fpc.a().c(r81.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ cpc lambda$getComponents$1(hv2 hv2Var) {
        fpc.b((Context) hv2Var.a(Context.class));
        return fpc.a().c(r81.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ cpc lambda$getComponents$2(hv2 hv2Var) {
        fpc.b((Context) hv2Var.a(Context.class));
        return fpc.a().c(r81.e);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<wu2> getComponents() {
        vu2 b = wu2.b(cpc.class);
        b.a = LIBRARY_NAME;
        b.a(dl3.b(Context.class));
        b.f = new qac((byte) 11);
        wu2 b2 = b.b();
        vu2 a = wu2.a(new eh9(rf6.class, cpc.class));
        a.a(dl3.b(Context.class));
        a.f = new qac((byte) 12);
        wu2 b3 = a.b();
        vu2 a2 = wu2.a(new eh9(apc.class, cpc.class));
        a2.a(dl3.b(Context.class));
        a2.f = new qac((byte) 13);
        return Arrays.asList(b2, b3, a2.b(), rff.a(LIBRARY_NAME, "19.0.0"));
    }
}
