package com.google.firebase.pnv.internal;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class FirebasePhoneNumberVerificationRegistrar implements ComponentRegistrar {
    /* JADX INFO: Access modifiers changed from: private */
    public static final ck4 getComponents$lambda$0(ar2 ar2Var) {
        mj4 mj4Var = (mj4) ar2Var.a(mj4.class);
        mj4Var.a();
        Context context = mj4Var.a;
        context.getClass();
        mj4Var.a();
        Context context2 = mj4Var.a;
        context2.getClass();
        i8d i8dVar = new i8d(context2, c9d.a, wn.g, x15.c);
        mj4Var.a();
        Context context3 = mj4Var.a;
        context3.getClass();
        vj0 vj0Var = new vj0(context3, (byte) 1);
        g9d g9dVar = new g9d();
        mj4Var.a();
        String str = mj4Var.c.b;
        str.getClass();
        mj4Var.a();
        String str2 = mj4Var.c.a;
        str2.getClass();
        return new n9d(context, i8dVar, vj0Var, g9dVar, str, str2);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<pq2> getComponents() {
        oq2 b = pq2.b(ck4.class);
        b.a(cf3.b(mj4.class));
        b.f = new oj4((byte) 3);
        return dm2.a(b.b());
    }
}
