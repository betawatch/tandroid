package com.google.firebase.sessions;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class FirebaseSessionsRegistrar implements ComponentRegistrar {

    @Deprecated
    public static final String LIBRARY_NAME = "fire-sessions";
    private static final wm4 Companion = new wm4();
    private static final i89 appContext = i89.a(Context.class);
    private static final i89 firebaseApp = i89.a(sl4.class);
    private static final i89 firebaseInstallationsApi = i89.a(bm4.class);
    private static final i89 backgroundDispatcher = new i89(we0.class, tz2.class);
    private static final i89 blockingDispatcher = new i89(yl0.class, tz2.class);
    private static final i89 transportFactory = i89.a(ldc.class);
    private static final i89 firebaseSessionsComponent = i89.a(sm4.class);

    /* JADX INFO: Access modifiers changed from: private */
    public static final pm4 getComponents$lambda$0(ps2 ps2Var) {
        return (pm4) ((a83) ((sm4) ps2Var.f(firebaseSessionsComponent))).p.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final sm4 getComponents$lambda$1(ps2 ps2Var) {
        Object f = ps2Var.f(appContext);
        f.getClass();
        Object f2 = ps2Var.f(backgroundDispatcher);
        f2.getClass();
        Object f3 = ps2Var.f(blockingDispatcher);
        f3.getClass();
        Object f4 = ps2Var.f(firebaseApp);
        f4.getClass();
        Object f5 = ps2Var.f(firebaseInstallationsApi);
        f5.getClass();
        v49 e = ps2Var.e(transportFactory);
        e.getClass();
        a83 a83Var = new a83();
        a83Var.a = u9.a((sl4) f4);
        u9 a = u9.a((Context) f);
        a83Var.b = a;
        a83Var.c = yr3.a(new fj4((Object) a, (byte) 14));
        a83Var.d = yr3.a(ind.a);
        a83Var.e = u9.a((bm4) f5);
        byte b = 3;
        a83Var.f = yr3.a(new w64(a83Var.a, b));
        u9 a2 = u9.a((qz2) f3);
        a83Var.g = a2;
        byte b2 = 24;
        a83Var.h = yr3.a(new it4(a83Var.f, a2, b2));
        a83Var.i = u9.a((qz2) f2);
        a83Var.j = yr3.a(new it4((Object) a83Var.c, (Object) yr3.a(new ao2(a83Var.d, a83Var.e, a83Var.f, a83Var.h, yr3.a(new op9(a83Var.i, a83Var.d, yr3.a(new jj2((Object) a83Var.b, (Object) a83Var.g, (byte) 29)), false, (byte) 5)), (byte) 9)), (byte) 28));
        t49 a3 = yr3.a(jnd.a);
        a83Var.k = a3;
        a83Var.l = yr3.a(new bq4(a83Var.d, a3, b2));
        a83Var.m = yr3.a(new ao2(a83Var.a, a83Var.e, a83Var.j, yr3.a(new dd3((Object) u9.a(e), (byte) 4)), a83Var.i, (byte) 13));
        a83Var.n = yr3.a(new wo3(a83Var.b, a83Var.g, yr3.a(new fu8(a83Var.l, (byte) 13)), b));
        t49 a4 = yr3.a(new bq4(a83Var.b, a83Var.k, (byte) 17));
        t49 t49Var = a83Var.j;
        t49 t49Var2 = a83Var.l;
        t49 t49Var3 = a83Var.m;
        t49 t49Var4 = a83Var.d;
        t49 t49Var5 = a83Var.n;
        u9 u9Var = a83Var.i;
        qg4 qg4Var = new qg4();
        qg4Var.a = t49Var;
        qg4Var.b = t49Var2;
        qg4Var.c = t49Var3;
        qg4Var.d = t49Var4;
        qg4Var.e = t49Var5;
        qg4Var.f = a4;
        qg4Var.h = u9Var;
        t49 a5 = yr3.a(qg4Var);
        a83Var.o = a5;
        a83Var.p = yr3.a(new k7d(a83Var.a, a83Var.j, a83Var.i, yr3.a(new uj9((Object) a5, (byte) 6))));
        return a83Var;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<es2> getComponents() {
        ds2 b = es2.b(pm4.class);
        b.a = LIBRARY_NAME;
        b.a(zg3.a(firebaseSessionsComponent));
        b.f = new ul4((byte) 5);
        b.c(2);
        es2 b2 = b.b();
        ds2 b3 = es2.b(sm4.class);
        b3.a = "fire-sessions-component";
        b3.a(zg3.a(appContext));
        b3.a(zg3.a(backgroundDispatcher));
        b3.a(zg3.a(blockingDispatcher));
        b3.a(zg3.a(firebaseApp));
        b3.a(zg3.a(firebaseInstallationsApi));
        b3.a(new zg3(transportFactory, 1, 1));
        b3.f = new ul4((byte) 6);
        return tn2.b(b2, b3.b(), l1f.a(LIBRARY_NAME, "3.0.8"));
    }
}
