package com.google.firebase.datatransport;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ m0f lambda$getComponents$0(ms2 ms2Var) {
        p0f.b((Context) ms2Var.b(Context.class));
        return p0f.a().c(j71.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ m0f lambda$getComponents$1(ms2 ms2Var) {
        p0f.b((Context) ms2Var.b(Context.class));
        return p0f.a().c(j71.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ m0f lambda$getComponents$2(ms2 ms2Var) {
        p0f.b((Context) ms2Var.b(Context.class));
        return p0f.a().c(j71.e);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<bs2> getComponents() {
        as2 b = bs2.b(m0f.class);
        b.a = LIBRARY_NAME;
        b.a(bi3.b(Context.class));
        b.f = new wte((byte) 8);
        bs2 b2 = b.b();
        as2 a = bs2.a(new z89(k96.class, m0f.class));
        a.a(bi3.b(Context.class));
        a.f = new wte((byte) 9);
        bs2 b3 = a.b();
        as2 a2 = bs2.a(new z89(k0f.class, m0f.class));
        a2.a(bi3.b(Context.class));
        a2.f = new wte((byte) 10);
        return Arrays.asList(b2, b3, a2.b(), tqh.a(LIBRARY_NAME, "19.0.0"));
    }
}
