package com.google.firebase.pnv.internal;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class FirebasePhoneNumberVerificationRegistrar implements ComponentRegistrar {
    /* JADX INFO: Access modifiers changed from: private */
    public static final wj4 getComponents$lambda$0(zq2 zq2Var) {
        gj4 gj4Var = (gj4) zq2Var.a(gj4.class);
        gj4Var.a();
        Context context = gj4Var.a;
        context.getClass();
        gj4Var.a();
        Context context2 = gj4Var.a;
        context2.getClass();
        q6d q6dVar = new q6d(context2, k7d.a, vn.g, d15.c);
        gj4Var.a();
        Context context3 = gj4Var.a;
        context3.getClass();
        vj0 vj0Var = new vj0(context3, (byte) 1);
        o7d o7dVar = new o7d();
        gj4Var.a();
        String str = gj4Var.c.b;
        str.getClass();
        gj4Var.a();
        String str2 = gj4Var.c.a;
        str2.getClass();
        return new v7d(context, q6dVar, vj0Var, o7dVar, str, str2);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<oq2> getComponents() {
        nq2 b = oq2.b(wj4.class);
        b.a(ze3.b(gj4.class));
        b.f = new uj4((byte) 1);
        return cm2.a(b.b());
    }
}
