package com.google.firebase.pnv.internal;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class FirebasePhoneNumberVerificationRegistrar implements ComponentRegistrar {
    /* JADX INFO: Access modifiers changed from: private */
    public static final ek4 getComponents$lambda$0(wr2 wr2Var) {
        oj4 oj4Var = (oj4) wr2Var.a(oj4.class);
        oj4Var.a();
        Context context = oj4Var.a;
        context.getClass();
        oj4Var.a();
        Context context2 = oj4Var.a;
        context2.getClass();
        c7d c7dVar = new c7d(context2, w7d.a, xo.g, y15.c);
        oj4Var.a();
        Context context3 = oj4Var.a;
        context3.getClass();
        vk0 vk0Var = new vk0(context3, (byte) 1);
        a8d a8dVar = new a8d();
        oj4Var.a();
        String str = oj4Var.c.b;
        str.getClass();
        oj4Var.a();
        String str2 = oj4Var.c.a;
        str2.getClass();
        return new h8d(context, c7dVar, vk0Var, a8dVar, str, str2);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<lr2> getComponents() {
        kr2 b = lr2.b(ek4.class);
        b.a(zf3.b(oj4.class));
        b.f = new qj4((byte) 3);
        return an2.a(b.b());
    }
}
