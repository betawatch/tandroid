package com.google.firebase.pnv.internal;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class FirebasePhoneNumberVerificationRegistrar implements ComponentRegistrar {
    /* JADX INFO: Access modifiers changed from: private */
    public static final im4 getComponents$lambda$0(qs2 qs2Var) {
        sl4 sl4Var = (sl4) qs2Var.a(sl4.class);
        sl4Var.a();
        Context context = sl4Var.a;
        context.getClass();
        sl4Var.a();
        Context context2 = sl4Var.a;
        context2.getClass();
        ycd ycdVar = new ycd(context2, sdd.a, wo.g, j55.c);
        sl4Var.a();
        Context context3 = sl4Var.a;
        context3.getClass();
        nk0 nk0Var = new nk0(context3, (byte) 1);
        wdd wddVar = new wdd();
        sl4Var.a();
        String str = sl4Var.c.b;
        str.getClass();
        sl4Var.a();
        String str2 = sl4Var.c.a;
        str2.getClass();
        return new ded(context, ycdVar, nk0Var, wddVar, str, str2);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<fs2> getComponents() {
        es2 b = fs2.b(im4.class);
        b.a(ah3.b(sl4.class));
        b.f = new ul4((byte) 3);
        return tn2.a(b.b());
    }
}
