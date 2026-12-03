package com.google.firebase.pnv.internal;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class FirebasePhoneNumberVerificationRegistrar implements ComponentRegistrar {
    /* JADX INFO: Access modifiers changed from: private */
    public static final rl4 getComponents$lambda$0(gs2 gs2Var) {
        bl4 bl4Var = (bl4) gs2Var.b(bl4.class);
        bl4Var.a();
        Context context = bl4Var.a;
        context.getClass();
        bl4Var.a();
        Context context2 = bl4Var.a;
        context2.getClass();
        kad kadVar = new kad(context2, ebd.a, jo.g, p35.c);
        bl4Var.a();
        Context context3 = bl4Var.a;
        context3.getClass();
        f43 f43Var = new f43(context3, (byte) 0);
        ibd ibdVar = new ibd();
        bl4Var.a();
        String str = bl4Var.c.b;
        str.getClass();
        bl4Var.a();
        String str2 = bl4Var.c.a;
        str2.getClass();
        return new pbd(context, kadVar, f43Var, ibdVar, str, str2);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<vr2> getComponents() {
        ur2 b = vr2.b(rl4.class);
        b.a(pg3.b(bl4.class));
        b.f = new dl4((byte) 3);
        return kn2.a(b.b());
    }
}
