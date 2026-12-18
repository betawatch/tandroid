package com.google.firebase.pnv.internal;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class FirebasePhoneNumberVerificationRegistrar implements ComponentRegistrar {
    /* JADX INFO: Access modifiers changed from: private */
    public static final qq4 getComponents$lambda$0(gu2 gu2Var) {
        aq4 aq4Var = (aq4) gu2Var.b(aq4.class);
        aq4Var.a();
        Context context = aq4Var.a;
        context.getClass();
        aq4Var.a();
        Context context2 = aq4Var.a;
        context2.getClass();
        ipd ipdVar = new ipd(context2, cqd.a, yo.g, sa5.c);
        aq4Var.a();
        Context context3 = aq4Var.a;
        context3.getClass();
        f63 f63Var = new f63(context3, (byte) 0);
        gqd gqdVar = new gqd();
        aq4Var.a();
        String str = aq4Var.c.b;
        str.getClass();
        aq4Var.a();
        String str2 = aq4Var.c.a;
        str2.getClass();
        return new nqd(context, ipdVar, f63Var, gqdVar, str, str2);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<vt2> getComponents() {
        ut2 b = vt2.b(qq4.class);
        b.a(ak3.b(aq4.class));
        b.f = new cq4((byte) 7);
        return ip2.a(b.b());
    }
}
