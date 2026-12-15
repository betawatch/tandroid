package com.google.firebase.datatransport;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ efc lambda$getComponents$0(bt2 bt2Var) {
        ifc.b((Context) bt2Var.a(Context.class));
        return ifc.a().c(c71.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ efc lambda$getComponents$1(bt2 bt2Var) {
        ifc.b((Context) bt2Var.a(Context.class));
        return ifc.a().c(c71.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ efc lambda$getComponents$2(bt2 bt2Var) {
        ifc.b((Context) bt2Var.a(Context.class));
        return ifc.a().c(c71.e);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<qs2> getComponents() {
        ps2 b = qs2.b(efc.class);
        b.a = LIBRARY_NAME;
        b.a(lh3.b(Context.class));
        b.f = new gfc((byte) 1);
        qs2 b2 = b.b();
        ps2 a = qs2.a(new j99(c96.class, efc.class));
        a.a(lh3.b(Context.class));
        a.f = new gfc((byte) 2);
        qs2 b3 = a.b();
        ps2 a2 = qs2.a(new j99(cfc.class, efc.class));
        a2.a(lh3.b(Context.class));
        a2.f = new gfc((byte) 3);
        return Arrays.asList(b2, b3, a2.b(), f3f.a(LIBRARY_NAME, "19.0.0"));
    }
}
