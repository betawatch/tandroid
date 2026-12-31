package com.google.firebase.sessions;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class FirebaseSessionsRegistrar implements ComponentRegistrar {

    @Deprecated
    public static final String LIBRARY_NAME = "fire-sessions";
    private static final vl4 Companion = new vl4();
    private static final k59 appContext = k59.a(Context.class);
    private static final k59 firebaseApp = k59.a(rk4.class);
    private static final k59 firebaseInstallationsApi = k59.a(al4.class);
    private static final k59 backgroundDispatcher = new k59(gf0.class, xx2.class);
    private static final k59 blockingDispatcher = new k59(jm0.class, xx2.class);
    private static final k59 transportFactory = k59.a(lcf.class);
    private static final k59 firebaseSessionsComponent = k59.a(rl4.class);

    /* JADX INFO: Access modifiers changed from: private */
    public static final ol4 getComponents$lambda$0(xq2 xq2Var) {
        return (ol4) ((e63) ((rl4) xq2Var.l(firebaseSessionsComponent))).p.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final rl4 getComponents$lambda$1(xq2 xq2Var) {
        Object l = xq2Var.l(appContext);
        l.getClass();
        Object l2 = xq2Var.l(backgroundDispatcher);
        l2.getClass();
        Object l3 = xq2Var.l(blockingDispatcher);
        l3.getClass();
        Object l4 = xq2Var.l(firebaseApp);
        l4.getClass();
        Object l5 = xq2Var.l(firebaseInstallationsApi);
        l5.getClass();
        x19 j = xq2Var.j(transportFactory);
        j.getClass();
        e63 e63Var = new e63();
        e63Var.a = v9.a((rk4) l4);
        v9 a = v9.a((Context) l);
        e63Var.b = a;
        e63Var.c = pr3.a(new e64(a, (byte) 1));
        e63Var.d = pr3.a(ing.a);
        e63Var.e = v9.a((al4) l5);
        e63Var.f = pr3.a(new bn3((Object) e63Var.a, (byte) 5));
        v9 a2 = v9.a((ux2) l3);
        e63Var.g = a2;
        e63Var.h = pr3.a(new ot8(e63Var.f, a2));
        e63Var.i = v9.a((ux2) l2);
        byte b = 8;
        e63Var.j = pr3.a(new k49(e63Var.c, pr3.a(new hm2(e63Var.d, e63Var.e, e63Var.f, e63Var.h, pr3.a(new c27(e63Var.i, e63Var.d, pr3.a(new oj3(e63Var.b, e63Var.g, false, b)), false, (byte) 18)), (byte) 13)), b));
        v19 a3 = pr3.a(jng.a);
        e63Var.k = a3;
        e63Var.l = pr3.a(new xc9(e63Var.d, a3, (byte) 7));
        e63Var.m = pr3.a(new hm2(e63Var.a, e63Var.e, e63Var.j, pr3.a(new e64(v9.a(j), 0 == true ? 1 : 0)), e63Var.i, (byte) 18));
        e63Var.n = pr3.a(new oh2((Object) e63Var.b, (Object) e63Var.g, (Object) pr3.a(new m59(e63Var.l, (byte) 11)), (byte) 14));
        v19 a4 = pr3.a(new ot8(e63Var.b, e63Var.k));
        v19 v19Var = e63Var.j;
        v19 v19Var2 = e63Var.l;
        v19 v19Var3 = e63Var.m;
        v19 v19Var4 = e63Var.d;
        v19 v19Var5 = e63Var.n;
        v9 v9Var = e63Var.i;
        xf4 xf4Var = new xf4();
        xf4Var.a = v19Var;
        xf4Var.b = v19Var2;
        xf4Var.c = v19Var3;
        xf4Var.d = v19Var4;
        xf4Var.e = v19Var5;
        xf4Var.f = a4;
        xf4Var.h = v9Var;
        v19 a5 = pr3.a(xf4Var);
        e63Var.o = a5;
        e63Var.p = pr3.a(new sca(e63Var.a, e63Var.j, e63Var.i, pr3.a(new g88(a5, (byte) 24)), (byte) 6));
        return e63Var;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<mq2> getComponents() {
        lq2 b = mq2.b(ol4.class);
        b.a = LIBRARY_NAME;
        b.a(kg3.a(firebaseSessionsComponent));
        b.f = new tk4((byte) 9);
        b.c(2);
        mq2 b2 = b.b();
        lq2 b3 = mq2.b(rl4.class);
        b3.a = "fire-sessions-component";
        b3.a(kg3.a(appContext));
        b3.a(kg3.a(backgroundDispatcher));
        b3.a(kg3.a(blockingDispatcher));
        b3.a(kg3.a(firebaseApp));
        b3.a(kg3.a(firebaseInstallationsApi));
        b3.a(new kg3(transportFactory, 1, 1));
        b3.f = new tk4((byte) 10);
        return am2.b(b2, b3.b(), n2i.a(LIBRARY_NAME, "3.0.8"));
    }
}
