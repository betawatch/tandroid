package com.google.firebase.pnv.internal;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class FirebasePhoneNumberVerificationRegistrar implements ComponentRegistrar {
    /* JADX INFO: Access modifiers changed from: private */
    public static final tm4 getComponents$lambda$0(zs2 zs2Var) {
        dm4 dm4Var = (dm4) zs2Var.b(dm4.class);
        dm4Var.a();
        Context context = dm4Var.a;
        context.getClass();
        dm4Var.a();
        Context context2 = dm4Var.a;
        context2.getClass();
        gid gidVar = new gid(context2, ajd.a, xo.g, m65.c);
        dm4Var.a();
        Context context3 = dm4Var.a;
        context3.getClass();
        x43 x43Var = new x43(context3, (byte) 0);
        ejd ejdVar = new ejd();
        dm4Var.a();
        String str = dm4Var.c.b;
        str.getClass();
        dm4Var.a();
        String str2 = dm4Var.c.a;
        str2.getClass();
        return new ljd(context, gidVar, x43Var, ejdVar, str, str2);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<os2> getComponents() {
        ns2 b = os2.b(tm4.class);
        b.a(ih3.b(dm4.class));
        b.f = new nm4((byte) 2);
        return do2.a(b.b());
    }
}
