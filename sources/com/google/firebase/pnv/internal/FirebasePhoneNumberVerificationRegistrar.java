package com.google.firebase.pnv.internal;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class FirebasePhoneNumberVerificationRegistrar implements ComponentRegistrar {
    /* JADX INFO: Access modifiers changed from: private */
    public static final un4 getComponents$lambda$0(ns2 ns2Var) {
        en4 en4Var = (en4) ns2Var.b(en4.class);
        en4Var.a();
        Context context = en4Var.a;
        context.getClass();
        en4Var.a();
        Context context2 = en4Var.a;
        context2.getClass();
        g5g g5gVar = new g5g(context2, a6g.a, jp.g, t75.c);
        en4Var.a();
        Context context3 = en4Var.a;
        context3.getClass();
        e43 e43Var = new e43(context3);
        e6g e6gVar = new e6g();
        en4Var.a();
        String str = en4Var.c.b;
        str.getClass();
        en4Var.a();
        String str2 = en4Var.c.a;
        str2.getClass();
        return new l6g(context, g5gVar, e43Var, e6gVar, str, str2);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<cs2> getComponents() {
        bs2 b = cs2.b(un4.class);
        b.a(ci3.b(en4.class));
        b.f = new gn4((byte) 7);
        return on2.a(b.b());
    }
}
