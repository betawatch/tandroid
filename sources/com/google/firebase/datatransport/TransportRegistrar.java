package com.google.firebase.datatransport;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ mcf lambda$getComponents$0(bq2 bq2Var) {
        pcf.b((Context) bq2Var.b(Context.class));
        return pcf.a().c(s61.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ mcf lambda$getComponents$1(bq2 bq2Var) {
        pcf.b((Context) bq2Var.b(Context.class));
        return pcf.a().c(s61.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ mcf lambda$getComponents$2(bq2 bq2Var) {
        pcf.b((Context) bq2Var.b(Context.class));
        return pcf.a().c(s61.e);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<qp2> getComponents() {
        pp2 b = qp2.b(mcf.class);
        b.a = LIBRARY_NAME;
        b.a(hf3.b(Context.class));
        b.f = new o7f((byte) 11);
        qp2 b2 = b.b();
        pp2 a = qp2.a(new y19(y36.class, mcf.class));
        a.a(hf3.b(Context.class));
        a.f = new o7f((byte) 12);
        qp2 b3 = a.b();
        pp2 a2 = qp2.a(new y19(kcf.class, mcf.class));
        a2.a(hf3.b(Context.class));
        a2.f = new o7f((byte) 13);
        return Arrays.asList(b2, b3, a2.b(), t2i.a(LIBRARY_NAME, "19.0.0"));
    }
}
