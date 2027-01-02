package com.google.firebase.sessions;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class FirebaseSessionsRegistrar implements ComponentRegistrar {

    @Deprecated
    public static final String LIBRARY_NAME = "fire-sessions";
    private static final ck4 Companion = new ck4();
    private static final y19 appContext = y19.a(Context.class);
    private static final y19 firebaseApp = y19.a(xi4.class);
    private static final y19 firebaseInstallationsApi = y19.a(gj4.class);
    private static final y19 backgroundDispatcher = new y19(ff0.class, xw2.class);
    private static final y19 blockingDispatcher = new y19(gm0.class, xw2.class);
    private static final y19 transportFactory = y19.a(mcf.class);
    private static final y19 firebaseSessionsComponent = y19.a(xj4.class);

    /* JADX INFO: Access modifiers changed from: private */
    public static final uj4 getComponents$lambda$0(bq2 bq2Var) {
        return (uj4) ((a53) ((xj4) bq2Var.h(firebaseSessionsComponent))).p.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final xj4 getComponents$lambda$1(bq2 bq2Var) {
        Object h = bq2Var.h(appContext);
        h.getClass();
        Object h2 = bq2Var.h(backgroundDispatcher);
        h2.getClass();
        Object h3 = bq2Var.h(blockingDispatcher);
        h3.getClass();
        Object h4 = bq2Var.h(firebaseApp);
        h4.getClass();
        Object h5 = bq2Var.h(firebaseInstallationsApi);
        h5.getClass();
        oy8 g = bq2Var.g(transportFactory);
        g.getClass();
        a53 a53Var = new a53();
        a53Var.a = v9.a((xi4) h4);
        v9 a = v9.a((Context) h);
        a53Var.b = a;
        a53Var.c = fq3.a(new yj4(a, (byte) 1));
        a53Var.d = fq3.a(umg.a);
        a53Var.e = v9.a((gj4) h5);
        a53Var.f = fq3.a(new yj4(a53Var.a, (byte) 0));
        v9 a2 = v9.a((uw2) h3);
        a53Var.g = a2;
        a53Var.h = fq3.a(new u38(a53Var.f, a2, 0 == true ? 1 : 0, (byte) 10));
        a53Var.i = v9.a((uw2) h2);
        byte b = 9;
        a53Var.j = fq3.a(new u38(a53Var.c, fq3.a(new ll2(a53Var.d, a53Var.e, a53Var.f, a53Var.h, fq3.a(new lu6(a53Var.i, a53Var.d, fq3.a(new nf3(a53Var.b, a53Var.g, 0 == true ? 1 : 0, b)), false, (byte) 20)), (byte) 13)), 0 == true ? 1 : 0, (byte) 16));
        my8 a3 = fq3.a(dng.a);
        a53Var.k = a3;
        a53Var.l = fq3.a(new lq8(a53Var.d, a3, 0 == true ? 1 : 0, b));
        a53Var.m = fq3.a(new ll2(a53Var.a, a53Var.e, a53Var.j, fq3.a(new se3((Object) v9.a(g), (byte) 5)), a53Var.i, (byte) 18));
        a53Var.n = fq3.a(new qg2((Object) a53Var.b, (Object) a53Var.g, (Object) fq3.a(new mq6((Object) a53Var.l, (byte) 26)), (byte) 15));
        my8 a4 = fq3.a(new lq8(a53Var.b, a53Var.k, 0 == true ? 1 : 0));
        my8 my8Var = a53Var.j;
        my8 my8Var2 = a53Var.l;
        my8 my8Var3 = a53Var.m;
        my8 my8Var4 = a53Var.d;
        my8 my8Var5 = a53Var.n;
        v9 v9Var = a53Var.i;
        ee4 ee4Var = new ee4();
        ee4Var.a = my8Var;
        ee4Var.b = my8Var2;
        ee4Var.c = my8Var3;
        ee4Var.d = my8Var4;
        ee4Var.e = my8Var5;
        ee4Var.f = a4;
        ee4Var.h = v9Var;
        my8 a5 = fq3.a(ee4Var);
        a53Var.o = a5;
        a53Var.p = fq3.a(new m7g(a53Var.a, a53Var.j, a53Var.i, fq3.a(new dk8(a5, (byte) 19)), (byte) 6));
        return a53Var;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<qp2> getComponents() {
        pp2 b = qp2.b(uj4.class);
        b.a = LIBRARY_NAME;
        b.a(hf3.a(firebaseSessionsComponent));
        b.f = new zi4((byte) 9);
        b.c(2);
        qp2 b2 = b.b();
        pp2 b3 = qp2.b(xj4.class);
        b3.a = "fire-sessions-component";
        b3.a(hf3.a(appContext));
        b3.a(hf3.a(backgroundDispatcher));
        b3.a(hf3.a(blockingDispatcher));
        b3.a(hf3.a(firebaseApp));
        b3.a(hf3.a(firebaseInstallationsApi));
        b3.a(new hf3(transportFactory, 1, 1));
        b3.f = new zi4((byte) 10);
        return el2.b(b2, b3.b(), t2i.a(LIBRARY_NAME, "3.0.8"));
    }
}
