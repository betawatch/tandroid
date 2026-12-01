package com.google.firebase.pnv.internal;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
        l9d l9dVar = new l9d(context2, fad.a, vn.g, w25.c);
        ik4Var.a();
        Context context3 = ik4Var.a;
        context3.getClass();
        m33 m33Var = new m33(context3, (byte) 0);
        jad jadVar = new jad();
        ik4Var.a();
        String str = ik4Var.c.b;
        str.getClass();
        ik4Var.a();
        String str2 = ik4Var.c.a;
        str2.getClass();
        return new qad(context, l9dVar, m33Var, jadVar, str, str2);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<ir2> getComponents() {
        hr2 b = ir2.b(yk4.class);
        b.a(wf3.b(ik4.class));
        b.f = new kk4((byte) 3);
        return wm2.a(b.b());
    }
}
