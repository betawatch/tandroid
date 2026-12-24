package com.google.firebase.datatransport;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ fic lambda$getComponents$0(zs2 zs2Var) {
        iic.b((Context) zs2Var.b(Context.class));
        return iic.a().c(z61.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ fic lambda$getComponents$1(zs2 zs2Var) {
        iic.b((Context) zs2Var.b(Context.class));
        return iic.a().c(z61.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ fic lambda$getComponents$2(zs2 zs2Var) {
        iic.b((Context) zs2Var.b(Context.class));
        return iic.a().c(z61.e);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<os2> getComponents() {
        ns2 b = os2.b(fic.class);
        b.a = LIBRARY_NAME;
        b.a(ih3.b(Context.class));
        b.f = new xhc((byte) 2);
        os2 b2 = b.b();
        ns2 a = os2.a(new kb9(t96.class, fic.class));
        a.a(ih3.b(Context.class));
        a.f = new xhc((byte) 3);
        os2 b3 = a.b();
        ns2 a2 = os2.a(new kb9(dic.class, fic.class));
        a2.a(ih3.b(Context.class));
        a2.f = new xhc((byte) 4);
        return Arrays.asList(b2, b3, a2.b(), a7f.a(LIBRARY_NAME, "19.0.0"));
    }
}
