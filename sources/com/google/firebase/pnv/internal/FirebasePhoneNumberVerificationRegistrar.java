package com.google.firebase.pnv.internal;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class FirebasePhoneNumberVerificationRegistrar implements ComponentRegistrar {
    /* JADX INFO: Access modifiers changed from: private */
    public static final em4 getComponents$lambda$0(ls2 ls2Var) {
        ol4 ol4Var = (ol4) ls2Var.b(ol4.class);
        ol4Var.a();
        Context context = ol4Var.a;
        context.getClass();
        ol4Var.a();
        Context context2 = ol4Var.a;
        context2.getClass();
        fcd fcdVar = new fcd(context2, zcd.a, po.g, f45.c);
        ol4Var.a();
        Context context3 = ol4Var.a;
        context3.getClass();
        ik0 ik0Var = new ik0(context3, (byte) 1);
        ddd dddVar = new ddd();
        ol4Var.a();
        String str = ol4Var.c.b;
        str.getClass();
        ol4Var.a();
        String str2 = ol4Var.c.a;
        str2.getClass();
        return new kdd(context, fcdVar, ik0Var, dddVar, str, str2);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<as2> getComponents() {
        zr2 b = as2.b(em4.class);
        b.a(vg3.b(ol4.class));
        b.f = new ql4((byte) 3);
        return on2.a(b.b());
    }
}
