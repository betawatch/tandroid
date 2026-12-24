package com.google.firebase.sessions;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class FirebaseSessionsRegistrar implements ComponentRegistrar {

    @Deprecated
    public static final String LIBRARY_NAME = "fire-sessions";
    private static final jn4 Companion = new jn4();
    private static final kb9 appContext = kb9.a(Context.class);
    private static final kb9 firebaseApp = kb9.a(dm4.class);
    private static final kb9 firebaseInstallationsApi = kb9.a(lm4.class);
    private static final kb9 backgroundDispatcher = new kb9(xe0.class, d03.class);
    private static final kb9 blockingDispatcher = new kb9(xl0.class, d03.class);
    private static final kb9 transportFactory = kb9.a(eic.class);
    private static final kb9 firebaseSessionsComponent = kb9.a(dn4.class);

    /* JADX INFO: Access modifiers changed from: private */
    public static final an4 getComponents$lambda$0(zs2 zs2Var) {
        return (an4) ((j83) ((dn4) zs2Var.j(firebaseSessionsComponent))).p.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final dn4 getComponents$lambda$1(zs2 zs2Var) {
        Object j = zs2Var.j(appContext);
        j.getClass();
        Object j2 = zs2Var.j(backgroundDispatcher);
        j2.getClass();
        Object j3 = zs2Var.j(blockingDispatcher);
        j3.getClass();
        Object j4 = zs2Var.j(firebaseApp);
        j4.getClass();
        Object j5 = zs2Var.j(firebaseInstallationsApi);
        j5.getClass();
        x79 i = zs2Var.i(transportFactory);
        i.getClass();
        j83 j83Var = new j83();
        j83Var.a = kx5.a((dm4) j4);
        kx5 a = kx5.a((Context) j);
        j83Var.b = a;
        j83Var.c = ss3.a(new gm3((Object) a, (byte) 16));
        j83Var.d = ss3.a(nsd.a);
        j83Var.e = kx5.a((lm4) j5);
        byte b = 0;
        j83Var.f = ss3.a(new en4(j83Var.a, b));
        kx5 a2 = kx5.a((a03) j3);
        j83Var.g = a2;
        j83Var.h = ss3.a(new yy8(j83Var.f, a2));
        j83Var.i = kx5.a((a03) j2);
        j83Var.j = ss3.a(new fn4(j83Var.c, ss3.a(new ko2(j83Var.d, j83Var.e, j83Var.f, j83Var.h, ss3.a(new on9((Object) j83Var.i, (Object) j83Var.d, (Object) ss3.a(new fn4(j83Var.b, j83Var.g, b)), (byte) 7)), (byte) 8)), (byte) 25));
        v79 a3 = ss3.a(wsd.a);
        j83Var.k = a3;
        j83Var.l = ss3.a(new xq4((Object) j83Var.d, (Object) a3, (byte) 26));
        j83Var.m = ss3.a(new ko2(j83Var.a, j83Var.e, j83Var.j, ss3.a(new cq6(kx5.a(i), (byte) 27)), j83Var.i, (byte) 12));
        j83Var.n = ss3.a(new ue3((Object) j83Var.b, (Object) j83Var.g, (Object) ss3.a(new oq9((Object) j83Var.l, (byte) 5)), (byte) 4));
        v79 a4 = ss3.a(new yy8(j83Var.b, j83Var.k));
        v79 v79Var = j83Var.j;
        v79 v79Var2 = j83Var.l;
        v79 v79Var3 = j83Var.m;
        v79 v79Var4 = j83Var.d;
        v79 v79Var5 = j83Var.n;
        kx5 kx5Var = j83Var.i;
        eh4 eh4Var = new eh4();
        eh4Var.a = v79Var;
        eh4Var.b = v79Var2;
        eh4Var.c = v79Var3;
        eh4Var.d = v79Var4;
        eh4Var.e = v79Var5;
        eh4Var.f = a4;
        eh4Var.h = kx5Var;
        v79 a5 = ss3.a(eh4Var);
        j83Var.o = a5;
        j83Var.p = ss3.a(new xcd(j83Var.a, j83Var.j, j83Var.i, ss3.a(new k59((Object) a5, (byte) 10))));
        return j83Var;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<os2> getComponents() {
        ns2 b = os2.b(an4.class);
        b.a = LIBRARY_NAME;
        b.a(ih3.a(firebaseSessionsComponent));
        b.f = new nm4((byte) 4);
        b.c(2);
        os2 b2 = b.b();
        ns2 b3 = os2.b(dn4.class);
        b3.a = "fire-sessions-component";
        b3.a(ih3.a(appContext));
        b3.a(ih3.a(backgroundDispatcher));
        b3.a(ih3.a(blockingDispatcher));
        b3.a(ih3.a(firebaseApp));
        b3.a(ih3.a(firebaseInstallationsApi));
        b3.a(new ih3(transportFactory, 1, 1));
        b3.f = new nm4((byte) 5);
        return do2.b(b2, b3.b(), z6f.a(LIBRARY_NAME, "3.0.8"));
    }
}
