package com.google.firebase.sessions;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class FirebaseSessionsRegistrar implements ComponentRegistrar {

    @Deprecated
    public static final String LIBRARY_NAME = "fire-sessions";
    private static final cs4 Companion = new cs4();
    private static final zg9 appContext = zg9.a(Context.class);
    private static final zg9 firebaseApp = zg9.a(xq4.class);
    private static final zg9 firebaseInstallationsApi = zg9.a(gr4.class);
    private static final zg9 backgroundDispatcher = new zg9(fg0.class, e23.class);
    private static final zg9 blockingDispatcher = new zg9(ln0.class, e23.class);
    private static final zg9 transportFactory = zg9.a(d8e.class);
    private static final zg9 firebaseSessionsComponent = zg9.a(xr4.class);

    /* JADX INFO: Access modifiers changed from: private */
    public static final ur4 getComponents$lambda$0(av2 av2Var) {
        return (ur4) ((oa3) ((xr4) av2Var.g(firebaseSessionsComponent))).p.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final xr4 getComponents$lambda$1(av2 av2Var) {
        Object g = av2Var.g(appContext);
        g.getClass();
        Object g2 = av2Var.g(backgroundDispatcher);
        g2.getClass();
        Object g3 = av2Var.g(blockingDispatcher);
        g3.getClass();
        Object g4 = av2Var.g(firebaseApp);
        g4.getClass();
        Object g5 = av2Var.g(firebaseInstallationsApi);
        g5.getClass();
        kd9 f = av2Var.f(transportFactory);
        f.getClass();
        oa3 oa3Var = new oa3();
        oa3Var.a = yo4.D((xq4) g4);
        yo4 D = yo4.D((Context) g);
        oa3Var.b = D;
        oa3Var.c = fw3.a(new yr4(D, (byte) 1));
        oa3Var.d = fw3.a(dkf.a);
        oa3Var.e = yo4.D((gr4) g5);
        oa3Var.f = fw3.a(new yr4(oa3Var.a, (byte) 0));
        yo4 D2 = yo4.D((b23) g3);
        oa3Var.g = D2;
        oa3Var.h = fw3.a(new m49(oa3Var.f, D2));
        oa3Var.i = yo4.D((b23) g2);
        oa3Var.j = fw3.a(new ts4(oa3Var.c, fw3.a(new iq2(oa3Var.d, oa3Var.e, oa3Var.f, oa3Var.h, fw3.a(new sg8(oa3Var.i, oa3Var.d, fw3.a(new si4(oa3Var.b, oa3Var.g, (byte) 2)), false, (byte) 10)), (byte) 11)), (byte) 29));
        id9 a = fw3.a(ikf.a);
        oa3Var.k = a;
        oa3Var.l = fw3.a(new si4(oa3Var.d, a, (byte) 28));
        oa3Var.m = fw3.a(new iq2(oa3Var.a, oa3Var.e, oa3Var.j, fw3.a(new gk3((Object) yo4.D(f), (byte) 5)), oa3Var.i, (byte) 15));
        oa3Var.n = fw3.a(new s63((Object) oa3Var.b, (Object) oa3Var.g, (Object) fw3.a(new zk8(oa3Var.l, (byte) 19)), (byte) 8));
        id9 a2 = fw3.a(new m49(oa3Var.b, oa3Var.k));
        id9 id9Var = oa3Var.j;
        id9 id9Var2 = oa3Var.l;
        id9 id9Var3 = oa3Var.m;
        id9 id9Var4 = oa3Var.d;
        id9 id9Var5 = oa3Var.n;
        yo4 yo4Var = oa3Var.i;
        sl4 sl4Var = new sl4();
        sl4Var.a = id9Var;
        sl4Var.b = id9Var2;
        sl4Var.c = id9Var3;
        sl4Var.d = id9Var4;
        sl4Var.e = id9Var5;
        sl4Var.f = a2;
        sl4Var.h = yo4Var;
        id9 a3 = fw3.a(sl4Var);
        oa3Var.o = a3;
        oa3Var.p = fw3.a(new e4f(oa3Var.a, oa3Var.j, oa3Var.i, fw3.a(new qr8((Object) a3, (byte) 13)), (byte) 5));
        return oa3Var;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<pu2> getComponents() {
        ou2 b = pu2.b(ur4.class);
        b.a = LIBRARY_NAME;
        b.a(wk3.a(firebaseSessionsComponent));
        b.f = new zq4((byte) 10);
        b.c(2);
        pu2 b2 = b.b();
        ou2 b3 = pu2.b(xr4.class);
        b3.a = "fire-sessions-component";
        b3.a(wk3.a(appContext));
        b3.a(wk3.a(backgroundDispatcher));
        b3.a(wk3.a(blockingDispatcher));
        b3.a(wk3.a(firebaseApp));
        b3.a(wk3.a(firebaseInstallationsApi));
        b3.a(new wk3(transportFactory, 1, 1));
        b3.f = new zq4((byte) 11);
        return bq2.b(b2, b3.b(), syg.a(LIBRARY_NAME, "3.0.8"));
    }
}
