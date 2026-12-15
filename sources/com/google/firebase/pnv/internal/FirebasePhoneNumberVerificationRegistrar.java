package com.google.firebase.pnv.internal;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class FirebasePhoneNumberVerificationRegistrar implements ComponentRegistrar {
    /* JADX INFO: Access modifiers changed from: private */
    public static final ym4 getComponents$lambda$0(bt2 bt2Var) {
        im4 im4Var = (im4) bt2Var.a(im4.class);
        im4Var.a();
        Context context = im4Var.a;
        context.getClass();
        im4Var.a();
        Context context2 = im4Var.a;
        context2.getClass();
        sed sedVar = new sed(context2, mfd.a, xo.g, b65.c);
        im4Var.a();
        Context context3 = im4Var.a;
        context3.getClass();
        b53 b53Var = new b53(context3, (byte) 0);
        qfd qfdVar = new qfd();
        im4Var.a();
        String str = im4Var.c.b;
        str.getClass();
        im4Var.a();
        String str2 = im4Var.c.a;
        str2.getClass();
        return new xfd(context, sedVar, b53Var, qfdVar, str, str2);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<qs2> getComponents() {
        ps2 b = qs2.b(ym4.class);
        b.a(lh3.b(im4.class));
        b.f = new km4((byte) 3);
        return fo2.a(b.b());
    }
}
