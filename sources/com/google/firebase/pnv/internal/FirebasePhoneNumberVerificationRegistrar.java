package com.google.firebase.pnv.internal;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class FirebasePhoneNumberVerificationRegistrar implements ComponentRegistrar {
    /* JADX INFO: Access modifiers changed from: private */
    public static final zm4 getComponents$lambda$0(bt2 bt2Var) {
        jm4 jm4Var = (jm4) bt2Var.a(jm4.class);
        jm4Var.a();
        Context context = jm4Var.a;
        context.getClass();
        jm4Var.a();
        Context context2 = jm4Var.a;
        context2.getClass();
        ued uedVar = new ued(context2, ofd.a, xo.g, c65.c);
        jm4Var.a();
        Context context3 = jm4Var.a;
        context3.getClass();
        b53 b53Var = new b53(context3, (byte) 0);
        sfd sfdVar = new sfd();
        jm4Var.a();
        String str = jm4Var.c.b;
        str.getClass();
        jm4Var.a();
        String str2 = jm4Var.c.a;
        str2.getClass();
        return new zfd(context, uedVar, b53Var, sfdVar, str, str2);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<qs2> getComponents() {
        ps2 b = qs2.b(zm4.class);
        b.a(lh3.b(jm4.class));
        b.f = new lm4((byte) 3);
        return fo2.a(b.b());
    }
}
