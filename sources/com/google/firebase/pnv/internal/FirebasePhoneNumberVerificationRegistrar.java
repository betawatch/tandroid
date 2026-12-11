package com.google.firebase.pnv.internal;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class FirebasePhoneNumberVerificationRegistrar implements ComponentRegistrar {
    /* JADX INFO: Access modifiers changed from: private */
    public static final im4 getComponents$lambda$0(ps2 ps2Var) {
        sl4 sl4Var = (sl4) ps2Var.a(sl4.class);
        sl4Var.a();
        Context context = sl4Var.a;
        context.getClass();
        sl4Var.a();
        Context context2 = sl4Var.a;
        context2.getClass();
        rcd rcdVar = new rcd(context2, ldd.a, wo.g, j55.c);
        sl4Var.a();
        Context context3 = sl4Var.a;
        context3.getClass();
        ok0 ok0Var = new ok0(context3, (byte) 1);
        pdd pddVar = new pdd();
        sl4Var.a();
        String str = sl4Var.c.b;
        str.getClass();
        sl4Var.a();
        String str2 = sl4Var.c.a;
        str2.getClass();
        return new wdd(context, rcdVar, ok0Var, pddVar, str, str2);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<es2> getComponents() {
        ds2 b = es2.b(im4.class);
        b.a(zg3.b(sl4.class));
        b.f = new ul4((byte) 3);
        return tn2.a(b.b());
    }
}
