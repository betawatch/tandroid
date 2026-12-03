package com.google.firebase.pnv.internal;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class FirebasePhoneNumberVerificationRegistrar implements ComponentRegistrar {
    /* JADX INFO: Access modifiers changed from: private */
    public static final sl4 getComponents$lambda$0(hs2 hs2Var) {
        cl4 cl4Var = (cl4) hs2Var.b(cl4.class);
        cl4Var.a();
        Context context = cl4Var.a;
        context.getClass();
        cl4Var.a();
        Context context2 = cl4Var.a;
        context2.getClass();
        kad kadVar = new kad(context2, ebd.a, ko.g, r35.c);
        cl4Var.a();
        Context context3 = cl4Var.a;
        context3.getClass();
        g43 g43Var = new g43(context3, (byte) 0);
        ibd ibdVar = new ibd();
        cl4Var.a();
        String str = cl4Var.c.b;
        str.getClass();
        cl4Var.a();
        String str2 = cl4Var.c.a;
        str2.getClass();
        return new pbd(context, kadVar, g43Var, ibdVar, str, str2);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<wr2> getComponents() {
        vr2 b = wr2.b(sl4.class);
        b.a(qg3.b(cl4.class));
        b.f = new el4((byte) 3);
        return ln2.a(b.b());
    }
}
