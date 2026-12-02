package com.google.firebase.pnv.internal;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class FirebasePhoneNumberVerificationRegistrar implements ComponentRegistrar {
    /* JADX INFO: Access modifiers changed from: private */
    public static final sl4 getComponents$lambda$0(gs2 gs2Var) {
        cl4 cl4Var = (cl4) gs2Var.b(cl4.class);
        cl4Var.a();
        Context context = cl4Var.a;
        context.getClass();
        cl4Var.a();
        Context context2 = cl4Var.a;
        context2.getClass();
        lad ladVar = new lad(context2, fbd.a, jo.g, q35.c);
        cl4Var.a();
        Context context3 = cl4Var.a;
        context3.getClass();
        f43 f43Var = new f43(context3, (byte) 0);
        jbd jbdVar = new jbd();
        cl4Var.a();
        String str = cl4Var.c.b;
        str.getClass();
        cl4Var.a();
        String str2 = cl4Var.c.a;
        str2.getClass();
        return new qbd(context, ladVar, f43Var, jbdVar, str, str2);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<vr2> getComponents() {
        ur2 b = vr2.b(sl4.class);
        b.a(pg3.b(cl4.class));
        b.f = new el4((byte) 3);
        return kn2.a(b.b());
    }
}
