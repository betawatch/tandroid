package com.google.firebase.pnv.internal;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class FirebasePhoneNumberVerificationRegistrar implements ComponentRegistrar {
    /* JADX INFO: Access modifiers changed from: private */
    public static final or4 getComponents$lambda$0(bv2 bv2Var) {
        yq4 yq4Var = (yq4) bv2Var.a(yq4.class);
        yq4Var.a();
        Context context = yq4Var.a;
        context.getClass();
        yq4Var.a();
        Context context2 = yq4Var.a;
        context2.getClass();
        cbf cbfVar = new cbf(context2, wbf.a, wp.g, ub5.c);
        yq4Var.a();
        Context context3 = yq4Var.a;
        context3.getClass();
        om0 om0Var = new om0(context3, (byte) 1);
        acf acfVar = new acf();
        yq4Var.a();
        String str = yq4Var.c.b;
        str.getClass();
        yq4Var.a();
        String str2 = yq4Var.c.a;
        str2.getClass();
        return new hcf(context, cbfVar, om0Var, acfVar, str, str2);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<qu2> getComponents() {
        pu2 b = qu2.b(or4.class);
        b.a(xk3.b(yq4.class));
        b.f = new ar4((byte) 7);
        return cq2.a(b.b());
    }
}
