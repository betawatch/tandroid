package com.google.firebase.pnv.internal;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class FirebasePhoneNumberVerificationRegistrar implements ComponentRegistrar {
    /* JADX INFO: Access modifiers changed from: private */
    public static final xr4 getComponents$lambda$0(jv2 jv2Var) {
        hr4 hr4Var = (hr4) jv2Var.a(hr4.class);
        hr4Var.a();
        Context context = hr4Var.a;
        context.getClass();
        hr4Var.a();
        Context context2 = hr4Var.a;
        context2.getClass();
        wrd wrdVar = new wrd(context2, qsd.a, yp.g, ac5.c);
        hr4Var.a();
        Context context3 = hr4Var.a;
        context3.getClass();
        j73 j73Var = new j73(context3, (byte) 0);
        usd usdVar = new usd();
        hr4Var.a();
        String str = hr4Var.c.b;
        str.getClass();
        hr4Var.a();
        String str2 = hr4Var.c.a;
        str2.getClass();
        return new btd(context, wrdVar, j73Var, usdVar, str, str2);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<yu2> getComponents() {
        xu2 b = yu2.b(xr4.class);
        b.a(fl3.b(hr4.class));
        b.f = new jr4((byte) 7);
        return kq2.a(b.b());
    }
}
