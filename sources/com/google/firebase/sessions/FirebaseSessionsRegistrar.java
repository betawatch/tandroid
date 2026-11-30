package com.google.firebase.sessions;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class FirebaseSessionsRegistrar implements ComponentRegistrar {

    @Deprecated
    public static final String LIBRARY_NAME = "fire-sessions";
    private static final lk4 Companion = new lk4();
    private static final q29 appContext = q29.a(Context.class);
    private static final q29 firebaseApp = q29.a(gj4.class);
    private static final q29 firebaseInstallationsApi = q29.a(oj4.class);
    private static final q29 backgroundDispatcher = new q29(od0.class, yx2.class);
    private static final q29 blockingDispatcher = new q29(ok0.class, yx2.class);
    private static final q29 transportFactory = q29.a(v7c.class);
    private static final q29 firebaseSessionsComponent = q29.a(gk4.class);

    /* JADX INFO: Access modifiers changed from: private */
    public static final dk4 getComponents$lambda$0(zq2 zq2Var) {
        return (dk4) ((c63) ((gk4) zq2Var.g(firebaseSessionsComponent))).p.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final gk4 getComponents$lambda$1(zq2 zq2Var) {
        Object g = zq2Var.g(appContext);
        g.getClass();
        Object g2 = zq2Var.g(backgroundDispatcher);
        g2.getClass();
        Object g3 = zq2Var.g(blockingDispatcher);
        g3.getClass();
        Object g4 = zq2Var.g(firebaseApp);
        g4.getClass();
        Object g5 = zq2Var.g(firebaseInstallationsApi);
        g5.getClass();
        bz8 f = zq2Var.f(transportFactory);
        f.getClass();
        c63 c63Var = new c63();
        c63Var.a = jj3.Q((gj4) g4);
        jj3 Q = jj3.Q((Context) g);
        c63Var.b = Q;
        c63Var.c = zp3.a(new h54(Q, (byte) 1));
        c63Var.d = zp3.a(ghd.a);
        c63Var.e = jj3.Q((oj4) g5);
        c63Var.f = zp3.a(new hk4((Object) c63Var.a, (byte) 0));
        jj3 Q2 = jj3.Q((vx2) g3);
        c63Var.g = Q2;
        c63Var.h = zp3.a(new rq8(c63Var.f, Q2));
        c63Var.i = jj3.Q((vx2) g2);
        byte b = 3;
        c63Var.j = zp3.a(new vn4(c63Var.c, zp3.a(new jm2(c63Var.d, c63Var.e, c63Var.f, c63Var.h, zp3.a(new uq9(c63Var.i, c63Var.d, zp3.a(new uy6(c63Var.b, c63Var.g, 0 == true ? 1 : 0, (byte) 28)), b)), (byte) 9)), (byte) 23));
        zy8 a = zp3.a(hhd.a);
        c63Var.k = a;
        c63Var.l = zp3.a(new rn4((Object) c63Var.d, (Object) a, (byte) 27));
        c63Var.m = zp3.a(new jm2(c63Var.a, c63Var.e, c63Var.j, zp3.a(new h54(jj3.Q(f), 0 == true ? 1 : 0)), c63Var.i, (byte) 13));
        c63Var.n = zp3.a(new zm3(c63Var.b, c63Var.g, zp3.a(new t29(c63Var.l, (byte) 8)), b));
        zy8 a2 = zp3.a(new rq8(c63Var.b, c63Var.k));
        zy8 zy8Var = c63Var.j;
        zy8 zy8Var2 = c63Var.l;
        zy8 zy8Var3 = c63Var.m;
        zy8 zy8Var4 = c63Var.d;
        zy8 zy8Var5 = c63Var.n;
        jj3 jj3Var = c63Var.i;
        f0c f0cVar = new f0c();
        f0cVar.a = zy8Var;
        f0cVar.b = zy8Var2;
        f0cVar.c = zy8Var3;
        f0cVar.d = zy8Var4;
        f0cVar.e = zy8Var5;
        f0cVar.f = a2;
        f0cVar.h = jj3Var;
        zy8 a3 = zp3.a(f0cVar);
        c63Var.o = a3;
        c63Var.p = zp3.a(new i1d(c63Var.a, c63Var.j, c63Var.i, zp3.a(new us8((Object) a3, (byte) 13)), (byte) 5));
        return c63Var;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<oq2> getComponents() {
        nq2 b = oq2.b(dk4.class);
        b.a = LIBRARY_NAME;
        b.a(ze3.a(firebaseSessionsComponent));
        b.f = new uj4((byte) 3);
        b.c(2);
        oq2 b2 = b.b();
        nq2 b3 = oq2.b(gk4.class);
        b3.a = "fire-sessions-component";
        b3.a(ze3.a(appContext));
        b3.a(ze3.a(backgroundDispatcher));
        b3.a(ze3.a(blockingDispatcher));
        b3.a(ze3.a(firebaseApp));
        b3.a(ze3.a(firebaseInstallationsApi));
        b3.a(new ze3(transportFactory, 1, 1));
        b3.f = new uj4((byte) 4);
        return cm2.b(b2, b3.b(), fve.a(LIBRARY_NAME, "3.0.8"));
    }
}
