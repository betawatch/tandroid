package com.google.firebase.pnv.internal;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class FirebasePhoneNumberVerificationRegistrar implements ComponentRegistrar {
    /* JADX INFO: Access modifiers changed from: private */
    public static final nr4 getComponents$lambda$0(av2 av2Var) {
        xq4 xq4Var = (xq4) av2Var.a(xq4.class);
        xq4Var.a();
        Context context = xq4Var.a;
        context.getClass();
        xq4Var.a();
        Context context2 = xq4Var.a;
        context2.getClass();
        n9f n9fVar = new n9f(context2, haf.a, wp.g, tb5.c);
        xq4Var.a();
        Context context3 = xq4Var.a;
        context3.getClass();
        om0 om0Var = new om0(context3, (byte) 1);
        laf lafVar = new laf();
        xq4Var.a();
        String str = xq4Var.c.b;
        str.getClass();
        xq4Var.a();
        String str2 = xq4Var.c.a;
        str2.getClass();
        return new saf(context, n9fVar, om0Var, lafVar, str, str2);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<pu2> getComponents() {
        ou2 b = pu2.b(nr4.class);
        b.a(wk3.b(xq4.class));
        b.f = new zq4((byte) 8);
        return bq2.a(b.b());
    }
}
