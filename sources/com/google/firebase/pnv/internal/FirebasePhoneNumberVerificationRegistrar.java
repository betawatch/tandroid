package com.google.firebase.pnv.internal;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class FirebasePhoneNumberVerificationRegistrar implements ComponentRegistrar {
    /* JADX INFO: Access modifiers changed from: private */
    public static final vr4 getComponents$lambda$0(hv2 hv2Var) {
        fr4 fr4Var = (fr4) hv2Var.a(fr4.class);
        fr4Var.a();
        Context context = fr4Var.a;
        context.getClass();
        fr4Var.a();
        Context context2 = fr4Var.a;
        context2.getClass();
        nqd nqdVar = new nqd(context2, hrd.a, yp.g, xb5.c);
        fr4Var.a();
        Context context3 = fr4Var.a;
        context3.getClass();
        h73 h73Var = new h73(context3, (byte) 0);
        lrd lrdVar = new lrd();
        fr4Var.a();
        String str = fr4Var.c.b;
        str.getClass();
        fr4Var.a();
        String str2 = fr4Var.c.a;
        str2.getClass();
        return new srd(context, nqdVar, h73Var, lrdVar, str, str2);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<wu2> getComponents() {
        vu2 b = wu2.b(vr4.class);
        b.a(dl3.b(fr4.class));
        b.f = new hr4((byte) 8);
        return iq2.a(b.b());
    }
}
