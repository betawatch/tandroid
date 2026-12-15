package com.google.firebase.pnv.internal;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
        wed wedVar = new wed(context2, qfd.a, xo.g, e65.c);
        jm4Var.a();
        Context context3 = jm4Var.a;
        context3.getClass();
        b53 b53Var = new b53(context3, (byte) 0);
        ufd ufdVar = new ufd();
        jm4Var.a();
        String str = jm4Var.c.b;
        str.getClass();
        jm4Var.a();
        String str2 = jm4Var.c.a;
        str2.getClass();
        return new bgd(context, wedVar, b53Var, ufdVar, str, str2);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<qs2> getComponents() {
        ps2 b = qs2.b(zm4.class);
        b.a(lh3.b(jm4.class));
        b.f = new lm4((byte) 3);
        return fo2.a(b.b());
    }
}
