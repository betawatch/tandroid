package com.google.firebase.sessions;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class FirebaseSessionsRegistrar implements ComponentRegistrar {

    @Deprecated
    public static final String LIBRARY_NAME = "fire-sessions";
    private static final tk4 Companion = new tk4();
    private static final z29 appContext = z29.a(Context.class);
    private static final z29 firebaseApp = z29.a(oj4.class);
    private static final z29 firebaseInstallationsApi = z29.a(xj4.class);
    private static final z29 backgroundDispatcher = new z29(oe0.class, vy2.class);
    private static final z29 blockingDispatcher = new z29(ol0.class, vy2.class);
    private static final z29 transportFactory = z29.a(f8c.class);
    private static final z29 firebaseSessionsComponent = z29.a(ok4.class);

    /* JADX INFO: Access modifiers changed from: private */
    public static final lk4 getComponents$lambda$0(wr2 wr2Var) {
        return (lk4) ((a73) ((ok4) wr2Var.g(firebaseSessionsComponent))).p.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ok4 getComponents$lambda$1(wr2 wr2Var) {
        Object g = wr2Var.g(appContext);
        g.getClass();
        Object g2 = wr2Var.g(backgroundDispatcher);
        g2.getClass();
        Object g3 = wr2Var.g(blockingDispatcher);
        g3.getClass();
        Object g4 = wr2Var.g(firebaseApp);
        g4.getClass();
        Object g5 = wr2Var.g(firebaseInstallationsApi);
        g5.getClass();
        kz8 f = wr2Var.f(transportFactory);
        f.getClass();
        a73 a73Var = new a73();
        a73Var.a = a54.H((oj4) g4);
        a54 H = a54.H((Context) g);
        a73Var.b = H;
        a73Var.c = wq3.a(new tk3((Object) H, (byte) 15));
        a73Var.d = wq3.a(shd.a);
        a73Var.e = a54.H((xj4) g5);
        a73Var.f = wq3.a(new ci4((Object) a73Var.a, (byte) 1));
        a54 H2 = a54.H((sy2) g3);
        a73Var.g = H2;
        a73Var.h = wq3.a(new yq8(a73Var.f, H2));
        a73Var.i = a54.H((sy2) g2);
        a73Var.j = wq3.a(new pk4(a73Var.c, wq3.a(new hn2(a73Var.d, a73Var.e, a73Var.f, a73Var.h, wq3.a(new gq9((Object) a73Var.i, (Object) a73Var.d, (Object) wq3.a(new pk4(a73Var.b, a73Var.g, (byte) 0)), (byte) 4)), (byte) 10)), (byte) 25));
        iz8 a = wq3.a(thd.a);
        a73Var.k = a;
        a73Var.l = wq3.a(new do4((Object) a73Var.d, (Object) a, (byte) 26));
        a73Var.m = wq3.a(new hn2(a73Var.a, a73Var.e, a73Var.j, wq3.a(new rk6(a54.H(f), (byte) 28)), a73Var.i, (byte) 14));
        a73Var.n = wq3.a(new wn3((Object) a73Var.b, (Object) a73Var.g, (Object) wq3.a(new e29(a73Var.l, (byte) 9)), (byte) 3));
        iz8 a2 = wq3.a(new yq8(a73Var.b, a73Var.k));
        iz8 iz8Var = a73Var.j;
        iz8 iz8Var2 = a73Var.l;
        iz8 iz8Var3 = a73Var.m;
        iz8 iz8Var4 = a73Var.d;
        iz8 iz8Var5 = a73Var.n;
        a54 a54Var = a73Var.i;
        q0c q0cVar = new q0c();
        q0cVar.a = iz8Var;
        q0cVar.b = iz8Var2;
        q0cVar.c = iz8Var3;
        q0cVar.d = iz8Var4;
        q0cVar.e = iz8Var5;
        q0cVar.f = a2;
        q0cVar.h = a54Var;
        iz8 a3 = wq3.a(q0cVar);
        a73Var.o = a3;
        a73Var.p = wq3.a(new t1d(a73Var.a, a73Var.j, a73Var.i, wq3.a(new et8((Object) a3, (byte) 11)), (byte) 5));
        return a73Var;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<lr2> getComponents() {
        kr2 b = lr2.b(lk4.class);
        b.a = LIBRARY_NAME;
        b.a(zf3.a(firebaseSessionsComponent));
        b.f = new qj4((byte) 5);
        b.c(2);
        lr2 b2 = b.b();
        kr2 b3 = lr2.b(ok4.class);
        b3.a = "fire-sessions-component";
        b3.a(zf3.a(appContext));
        b3.a(zf3.a(backgroundDispatcher));
        b3.a(zf3.a(blockingDispatcher));
        b3.a(zf3.a(firebaseApp));
        b3.a(zf3.a(firebaseInstallationsApi));
        b3.a(new zf3(transportFactory, 1, 1));
        b3.f = new qj4((byte) 6);
        return an2.b(b2, b3.b(), sve.a(LIBRARY_NAME, "3.0.8"));
    }
}
