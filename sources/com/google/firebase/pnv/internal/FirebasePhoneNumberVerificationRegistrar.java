package com.google.firebase.pnv.internal;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class FirebasePhoneNumberVerificationRegistrar implements ComponentRegistrar {
    /* JADX INFO: Access modifiers changed from: private */
    public static final cm4 getComponents$lambda$0(hs2 hs2Var) {
        ml4 ml4Var = (ml4) hs2Var.a(ml4.class);
        ml4Var.a();
        Context context = ml4Var.a;
        context.getClass();
        ml4Var.a();
        Context context2 = ml4Var.a;
        context2.getClass();
        zbd zbdVar = new zbd(context2, tcd.a, ko.g, z35.c);
        ml4Var.a();
        Context context3 = ml4Var.a;
        context3.getClass();
        g43 g43Var = new g43(context3, (byte) 0);
        xcd xcdVar = new xcd();
        ml4Var.a();
        String str = ml4Var.c.b;
        str.getClass();
        ml4Var.a();
        String str2 = ml4Var.c.a;
        str2.getClass();
        return new edd(context, zbdVar, g43Var, xcdVar, str, str2);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<wr2> getComponents() {
        vr2 b = wr2.b(cm4.class);
        b.a(pg3.b(ml4.class));
        b.f = new ol4((byte) 3);
        return kn2.a(b.b());
    }
}
