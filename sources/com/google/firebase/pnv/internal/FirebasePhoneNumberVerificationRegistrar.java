package com.google.firebase.pnv.internal;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class FirebasePhoneNumberVerificationRegistrar implements ComponentRegistrar {
    /* JADX INFO: Access modifiers changed from: private */
    public static final nj4 getComponents$lambda$0(bq2 bq2Var) {
        xi4 xi4Var = (xi4) bq2Var.b(xi4.class);
        xi4Var.a();
        Context context = xi4Var.a;
        context.getClass();
        xi4Var.a();
        Context context2 = xi4Var.a;
        context2.getClass();
        scg scgVar = new scg(context2, mdg.a, lp.g, c35.c);
        xi4Var.a();
        Context context3 = xi4Var.a;
        context3.getClass();
        m13 m13Var = new m13(context3);
        qdg qdgVar = new qdg();
        xi4Var.a();
        String str = xi4Var.c.b;
        str.getClass();
        xi4Var.a();
        String str2 = xi4Var.c.a;
        str2.getClass();
        return new xdg(context, scgVar, m13Var, qdgVar, str, str2);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<qp2> getComponents() {
        pp2 b = qp2.b(nj4.class);
        b.a(hf3.b(xi4.class));
        b.f = new zi4((byte) 7);
        return el2.a(b.b());
    }
}
