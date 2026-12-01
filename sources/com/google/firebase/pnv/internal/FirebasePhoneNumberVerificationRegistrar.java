package com.google.firebase.pnv.internal;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class FirebasePhoneNumberVerificationRegistrar implements ComponentRegistrar {
    /* JADX INFO: Access modifiers changed from: private */
    public static final yk4 getComponents$lambda$0(tr2 tr2Var) {
        ik4 ik4Var = (ik4) tr2Var.a(ik4.class);
        ik4Var.a();
        Context context = ik4Var.a;
        context.getClass();
        ik4Var.a();
        Context context2 = ik4Var.a;
        context2.getClass();
        m9d m9dVar = new m9d(context2, gad.a, vn.g, v25.c);
        ik4Var.a();
        Context context3 = ik4Var.a;
        context3.getClass();
        m33 m33Var = new m33(context3, (byte) 0);
        kad kadVar = new kad();
        ik4Var.a();
        String str = ik4Var.c.b;
        str.getClass();
        ik4Var.a();
        String str2 = ik4Var.c.a;
        str2.getClass();
        return new rad(context, m9dVar, m33Var, kadVar, str, str2);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<ir2> getComponents() {
        hr2 b = ir2.b(yk4.class);
        b.a(wf3.b(ik4.class));
        b.f = new kk4((byte) 3);
        return wm2.a(b.b());
    }
}
