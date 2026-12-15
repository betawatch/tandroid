package com.google.firebase.pnv.internal;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class FirebasePhoneNumberVerificationRegistrar implements ComponentRegistrar {
    /* JADX INFO: Access modifiers changed from: private */
    public static final wm4 getComponents$lambda$0(bt2 bt2Var) {
        gm4 gm4Var = (gm4) bt2Var.a(gm4.class);
        gm4Var.a();
        Context context = gm4Var.a;
        context.getClass();
        gm4Var.a();
        Context context2 = gm4Var.a;
        context2.getClass();
        jed jedVar = new jed(context2, dfd.a, xo.g, z55.c);
        gm4Var.a();
        Context context3 = gm4Var.a;
        context3.getClass();
        b53 b53Var = new b53(context3, (byte) 0);
        hfd hfdVar = new hfd();
        gm4Var.a();
        String str = gm4Var.c.b;
        str.getClass();
        gm4Var.a();
        String str2 = gm4Var.c.a;
        str2.getClass();
        return new ofd(context, jedVar, b53Var, hfdVar, str, str2);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<qs2> getComponents() {
        ps2 b = qs2.b(wm4.class);
        b.a(lh3.b(gm4.class));
        b.f = new im4((byte) 3);
        return fo2.a(b.b());
    }
}
