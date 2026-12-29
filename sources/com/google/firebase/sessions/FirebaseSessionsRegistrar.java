package com.google.firebase.sessions;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class FirebaseSessionsRegistrar implements ComponentRegistrar {

    @Deprecated
    public static final String LIBRARY_NAME = "fire-sessions";
    private static final io4 Companion = new io4();
    private static final sa9 appContext = sa9.a(Context.class);
    private static final sa9 firebaseApp = sa9.a(en4.class);
    private static final sa9 firebaseInstallationsApi = sa9.a(nn4.class);
    private static final sa9 backgroundDispatcher = new sa9(mf0.class, mz2.class);
    private static final sa9 blockingDispatcher = new sa9(pm0.class, mz2.class);
    private static final sa9 transportFactory = sa9.a(e4f.class);
    private static final sa9 firebaseSessionsComponent = sa9.a(eo4.class);

    /* JADX INFO: Access modifiers changed from: private */
    public static final bo4 getComponents$lambda$0(ns2 ns2Var) {
        return (bo4) ((u73) ((eo4) ns2Var.i(firebaseSessionsComponent))).p.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final eo4 getComponents$lambda$1(ns2 ns2Var) {
        Object i = ns2Var.i(appContext);
        i.getClass();
        Object i2 = ns2Var.i(backgroundDispatcher);
        i2.getClass();
        Object i3 = ns2Var.i(blockingDispatcher);
        i3.getClass();
        Object i4 = ns2Var.i(firebaseApp);
        i4.getClass();
        Object i5 = ns2Var.i(firebaseInstallationsApi);
        i5.getClass();
        f79 h = ns2Var.h(transportFactory);
        h.getClass();
        u73 u73Var = new u73();
        u73Var.a = zd3.p0((en4) i4);
        zd3 p0 = zd3.p0((Context) i);
        u73Var.b = p0;
        u73Var.c = ft3.a(new cf3((Object) p0, (byte) 17));
        u73Var.d = ft3.a(tfg.a);
        u73Var.e = zd3.p0((nn4) i5);
        u73Var.f = ft3.a(new f84(u73Var.a, (byte) 1));
        zd3 p02 = zd3.p0((jz2) i3);
        u73Var.g = p02;
        u73Var.h = ft3.a(new oy8(u73Var.f, p02));
        u73Var.i = zd3.p0((jz2) i2);
        u73Var.j = ft3.a(new uk9(u73Var.c, ft3.a(new vn2(u73Var.d, u73Var.e, u73Var.f, u73Var.h, ft3.a(new cc7((Object) u73Var.i, (Object) u73Var.d, (Object) ft3.a(new ey3((Object) u73Var.b, (Object) u73Var.g, (byte) 6)), (byte) 14)), (byte) 12)), false, (byte) 5));
        d79 a = ft3.a(ufg.a);
        u73Var.k = a;
        u73Var.l = ft3.a(new ul9(u73Var.d, a, 0 == true ? 1 : 0, (byte) 4));
        u73Var.m = ft3.a(new vn2(u73Var.a, u73Var.e, u73Var.j, ft3.a(new f84(zd3.p0(h), 0 == true ? 1 : 0)), u73Var.i, (byte) 17));
        u73Var.n = ft3.a(new cl2((Object) u73Var.b, (Object) u73Var.g, (Object) ft3.a(new h39(u73Var.l, (byte) 13)), (byte) 11));
        d79 a2 = ft3.a(new oy8(u73Var.b, u73Var.k));
        d79 d79Var = u73Var.j;
        d79 d79Var2 = u73Var.l;
        d79 d79Var3 = u73Var.m;
        d79 d79Var4 = u73Var.d;
        d79 d79Var5 = u73Var.n;
        zd3 zd3Var = u73Var.i;
        bi4 bi4Var = new bi4();
        bi4Var.a = d79Var;
        bi4Var.b = d79Var2;
        bi4Var.c = d79Var3;
        bi4Var.d = d79Var4;
        bi4Var.e = d79Var5;
        bi4Var.f = a2;
        bi4Var.h = zd3Var;
        d79 a3 = ft3.a(bi4Var);
        u73Var.o = a3;
        u73Var.p = ft3.a(new zia(u73Var.a, u73Var.j, u73Var.i, ft3.a(new hj8((Object) a3, (byte) 16)), (byte) 6));
        return u73Var;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<cs2> getComponents() {
        bs2 b = cs2.b(bo4.class);
        b.a = LIBRARY_NAME;
        b.a(ci3.a(firebaseSessionsComponent));
        b.f = new gn4((byte) 9);
        b.c(2);
        cs2 b2 = b.b();
        bs2 b3 = cs2.b(eo4.class);
        b3.a = "fire-sessions-component";
        b3.a(ci3.a(appContext));
        b3.a(ci3.a(backgroundDispatcher));
        b3.a(ci3.a(blockingDispatcher));
        b3.a(ci3.a(firebaseApp));
        b3.a(ci3.a(firebaseInstallationsApi));
        b3.a(new ci3(transportFactory, 1, 1));
        b3.f = new gn4((byte) 10);
        return on2.b(b2, b3.b(), muh.a(LIBRARY_NAME, "3.0.8"));
    }
}
