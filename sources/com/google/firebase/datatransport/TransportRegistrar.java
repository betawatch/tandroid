package com.google.firebase.datatransport;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ f8c lambda$getComponents$0(wr2 wr2Var) {
        i8c.b((Context) wr2Var.a(Context.class));
        return i8c.a().c(q61.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ f8c lambda$getComponents$1(wr2 wr2Var) {
        i8c.b((Context) wr2Var.a(Context.class));
        return i8c.a().c(q61.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ f8c lambda$getComponents$2(wr2 wr2Var) {
        i8c.b((Context) wr2Var.a(Context.class));
        return i8c.a().c(q61.e);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<lr2> getComponents() {
        kr2 b = lr2.b(f8c.class);
        b.a = LIBRARY_NAME;
        b.a(zf3.b(Context.class));
        b.f = new okb((byte) 20);
        lr2 b2 = b.b();
        kr2 a = lr2.a(new z29(m46.class, f8c.class));
        a.a(zf3.b(Context.class));
        a.f = new okb((byte) 21);
        lr2 b3 = a.b();
        kr2 a2 = lr2.a(new z29(d8c.class, f8c.class));
        a2.a(zf3.b(Context.class));
        a2.f = new okb((byte) 22);
        return Arrays.asList(b2, b3, a2.b(), sve.a(LIBRARY_NAME, "19.0.0"));
    }
}
