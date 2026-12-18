package com.google.firebase.sessions;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class FirebaseSessionsRegistrar implements ComponentRegistrar {

    @Deprecated
    public static final String LIBRARY_NAME = "fire-sessions";
    private static final fr4 Companion = new fr4();
    private static final kg9 appContext = kg9.a(Context.class);
    private static final kg9 firebaseApp = kg9.a(aq4.class);
    private static final kg9 firebaseInstallationsApi = kg9.a(jq4.class);
    private static final kg9 backgroundDispatcher = new kg9(if0.class, l13.class);
    private static final kg9 blockingDispatcher = new kg9(om0.class, l13.class);
    private static final kg9 transportFactory = kg9.a(foc.class);
    private static final kg9 firebaseSessionsComponent = kg9.a(ar4.class);

    /* JADX INFO: Access modifiers changed from: private */
    public static final xq4 getComponents$lambda$0(gu2 gu2Var) {
        return (xq4) ((u93) ((ar4) gu2Var.i(firebaseSessionsComponent))).p.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ar4 getComponents$lambda$1(gu2 gu2Var) {
        Object i = gu2Var.i(appContext);
        i.getClass();
        Object i2 = gu2Var.i(backgroundDispatcher);
        i2.getClass();
        Object i3 = gu2Var.i(blockingDispatcher);
        i3.getClass();
        Object i4 = gu2Var.i(firebaseApp);
        i4.getClass();
        Object i5 = gu2Var.i(firebaseInstallationsApi);
        i5.getClass();
        vc9 g = gu2Var.g(transportFactory);
        g.getClass();
        u93 u93Var = new u93();
        u93Var.a = x16.a((aq4) i4);
        x16 a = x16.a((Context) i);
        u93Var.b = a;
        byte b = 1;
        u93Var.c = fv3.a(new ta4(a, b));
        u93Var.d = fv3.a(nzd.a);
        u93Var.e = x16.a((jq4) i5);
        byte b2 = 0;
        u93Var.f = fv3.a(new br4(u93Var.a, b2));
        x16 a2 = x16.a((i13) i3);
        u93Var.g = a2;
        u93Var.h = fv3.a(new lu4((Object) u93Var.f, (Object) a2, (byte) 27));
        u93Var.i = x16.a((i13) i2);
        u93Var.j = fv3.a(new hsa(u93Var.c, fv3.a(new pp2(u93Var.d, u93Var.e, u93Var.f, u93Var.h, fv3.a(new e29(u93Var.i, u93Var.d, fv3.a(new bb4(u93Var.b, u93Var.g, (byte) 3)), false, (byte) 9)), (byte) 11)), b2));
        tc9 a3 = fv3.a(wzd.a);
        u93Var.k = a3;
        u93Var.l = fv3.a(new iga(u93Var.d, a3, b));
        u93Var.m = fv3.a(new pp2(u93Var.a, u93Var.e, u93Var.j, fv3.a(new ta4(x16.a(g), b2)), u93Var.i, (byte) 15));
        u93Var.n = fv3.a(new re3((Object) u93Var.b, (Object) u93Var.g, (Object) fv3.a(new d99((Object) u93Var.l, (byte) 10)), (byte) 7));
        tc9 a4 = fv3.a(new bb4(u93Var.b, u93Var.k, (byte) 22));
        tc9 tc9Var = u93Var.j;
        tc9 tc9Var2 = u93Var.l;
        tc9 tc9Var3 = u93Var.m;
        tc9 tc9Var4 = u93Var.d;
        tc9 tc9Var5 = u93Var.n;
        x16 x16Var = u93Var.i;
        wk4 wk4Var = new wk4();
        wk4Var.a = tc9Var;
        wk4Var.b = tc9Var2;
        wk4Var.c = tc9Var3;
        wk4Var.d = tc9Var4;
        wk4Var.e = tc9Var5;
        wk4Var.f = a4;
        wk4Var.h = x16Var;
        tc9 a5 = fv3.a(wk4Var);
        u93Var.o = a5;
        u93Var.p = fv3.a(new zjd(u93Var.a, u93Var.j, u93Var.i, fv3.a(new pf9((Object) a5, (byte) 9)), (byte) 5));
        return u93Var;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<vt2> getComponents() {
        ut2 b = vt2.b(xq4.class);
        b.a = LIBRARY_NAME;
        b.a(ak3.a(firebaseSessionsComponent));
        b.f = new cq4((byte) 9);
        b.c(2);
        vt2 b2 = b.b();
        ut2 b3 = vt2.b(ar4.class);
        b3.a = "fire-sessions-component";
        b3.a(ak3.a(appContext));
        b3.a(ak3.a(backgroundDispatcher));
        b3.a(ak3.a(blockingDispatcher));
        b3.a(ak3.a(firebaseApp));
        b3.a(ak3.a(firebaseInstallationsApi));
        b3.a(new ak3(transportFactory, 1, 1));
        b3.f = new cq4((byte) 10);
        return ip2.b(b2, b3.b(), kef.a(LIBRARY_NAME, "3.0.8"));
    }
}
