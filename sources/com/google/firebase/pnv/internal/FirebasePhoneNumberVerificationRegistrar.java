package com.google.firebase.pnv.internal;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class FirebasePhoneNumberVerificationRegistrar implements ComponentRegistrar {
    /* JADX INFO: Access modifiers changed from: private */
    public static final tn4 getComponents$lambda$0(ms2 ms2Var) {
        dn4 dn4Var = (dn4) ms2Var.b(dn4.class);
        dn4Var.a();
        Context context = dn4Var.a;
        context.getClass();
        dn4Var.a();
        Context context2 = dn4Var.a;
        context2.getClass();
        m1g m1gVar = new m1g(context2, g2g.a, jp.g, s75.c);
        dn4Var.a();
        Context context3 = dn4Var.a;
        context3.getClass();
        d43 d43Var = new d43(context3);
        k2g k2gVar = new k2g();
        dn4Var.a();
        String str = dn4Var.c.b;
        str.getClass();
        dn4Var.a();
        String str2 = dn4Var.c.a;
        str2.getClass();
        return new r2g(context, m1gVar, d43Var, k2gVar, str, str2);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<bs2> getComponents() {
        as2 b = bs2.b(tn4.class);
        b.a(bi3.b(dn4.class));
        b.f = new fn4((byte) 8);
        return nn2.a(b.b());
    }
}
