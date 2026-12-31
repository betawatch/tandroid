package com.google.firebase.pnv.internal;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class FirebasePhoneNumberVerificationRegistrar implements ComponentRegistrar {
    /* JADX INFO: Access modifiers changed from: private */
    public static final hl4 getComponents$lambda$0(xq2 xq2Var) {
        rk4 rk4Var = (rk4) xq2Var.b(rk4.class);
        rk4Var.a();
        Context context = rk4Var.a;
        context.getClass();
        rk4Var.a();
        Context context2 = rk4Var.a;
        context2.getClass();
        wcg wcgVar = new wcg(context2, qdg.a, lp.g, y45.c);
        rk4Var.a();
        Context context3 = rk4Var.a;
        context3.getClass();
        wk0 wk0Var = new wk0(context3, (byte) 1);
        udg udgVar = new udg();
        rk4Var.a();
        String str = rk4Var.c.b;
        str.getClass();
        rk4Var.a();
        String str2 = rk4Var.c.a;
        str2.getClass();
        return new beg(context, wcgVar, wk0Var, udgVar, str, str2);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<mq2> getComponents() {
        lq2 b = mq2.b(hl4.class);
        b.a(kg3.b(rk4.class));
        b.f = new tk4((byte) 7);
        return am2.a(b.b());
    }
}
