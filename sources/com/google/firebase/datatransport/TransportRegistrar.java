package com.google.firebase.datatransport;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ lcf lambda$getComponents$0(xq2 xq2Var) {
        ocf.b((Context) xq2Var.b(Context.class));
        return ocf.a().c(y61.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ lcf lambda$getComponents$1(xq2 xq2Var) {
        ocf.b((Context) xq2Var.b(Context.class));
        return ocf.a().c(y61.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ lcf lambda$getComponents$2(xq2 xq2Var) {
        ocf.b((Context) xq2Var.b(Context.class));
        return ocf.a().c(y61.e);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<mq2> getComponents() {
        lq2 b = mq2.b(lcf.class);
        b.a = LIBRARY_NAME;
        b.a(kg3.b(Context.class));
        b.f = new v8f((byte) 9);
        mq2 b2 = b.b();
        lq2 a = mq2.a(new k59(d66.class, lcf.class));
        a.a(kg3.b(Context.class));
        a.f = new v8f((byte) 10);
        mq2 b3 = a.b();
        lq2 a2 = mq2.a(new k59(jcf.class, lcf.class));
        a2.a(kg3.b(Context.class));
        a2.f = new v8f((byte) 11);
        return Arrays.asList(b2, b3, a2.b(), n2i.a(LIBRARY_NAME, "19.0.0"));
    }
}
