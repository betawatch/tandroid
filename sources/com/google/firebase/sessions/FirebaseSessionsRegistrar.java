package com.google.firebase.sessions;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class FirebaseSessionsRegistrar implements ComponentRegistrar {

    @Deprecated
    public static final String LIBRARY_NAME = "fire-sessions";
    private static final xm4 Companion = new xm4();
    private static final r89 appContext = r89.a(Context.class);
    private static final r89 firebaseApp = r89.a(sl4.class);
    private static final r89 firebaseInstallationsApi = r89.a(bm4.class);
    private static final r89 backgroundDispatcher = new r89(we0.class, wz2.class);
    private static final r89 blockingDispatcher = new r89(xl0.class, wz2.class);
    private static final r89 transportFactory = r89.a(rdc.class);
    private static final r89 firebaseSessionsComponent = r89.a(sm4.class);

    /* JADX INFO: Access modifiers changed from: private */
    public static final pm4 getComponents$lambda$0(qs2 qs2Var) {
        return (pm4) ((c83) ((sm4) qs2Var.f(firebaseSessionsComponent))).p.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final sm4 getComponents$lambda$1(qs2 qs2Var) {
        Object f = qs2Var.f(appContext);
        f.getClass();
        Object f2 = qs2Var.f(backgroundDispatcher);
        f2.getClass();
        Object f3 = qs2Var.f(blockingDispatcher);
        f3.getClass();
        Object f4 = qs2Var.f(firebaseApp);
        f4.getClass();
        Object f5 = qs2Var.f(firebaseInstallationsApi);
        f5.getClass();
        g59 e = qs2Var.e(transportFactory);
        e.getClass();
        c83 c83Var = new c83();
        c83Var.a = bw5.a((sl4) f4);
        bw5 a = bw5.a((Context) f);
        c83Var.b = a;
        c83Var.c = as3.a(new so4((Object) a, (byte) 12));
        c83Var.d = as3.a(pnd.a);
        c83Var.e = bw5.a((bm4) f5);
        c83Var.f = as3.a(new tm4((Object) c83Var.a, (byte) 0));
        bw5 a2 = bw5.a((tz2) f3);
        c83Var.g = a2;
        byte b = 24;
        c83Var.h = as3.a(new kt4(c83Var.f, a2, b));
        c83Var.i = bw5.a((tz2) f2);
        c83Var.j = as3.a(new kt4((Object) c83Var.c, (Object) as3.a(new ao2(c83Var.d, c83Var.e, c83Var.f, c83Var.h, as3.a(new kv9((Object) c83Var.i, (Object) c83Var.d, (Object) as3.a(new jj2((Object) c83Var.b, (Object) c83Var.g, (byte) 29)), (byte) 4)), (byte) 9)), (byte) 28));
        e59 a3 = as3.a(qnd.a);
        c83Var.k = a3;
        c83Var.l = as3.a(new dq4(c83Var.d, a3, b));
        c83Var.m = as3.a(new ao2(c83Var.a, c83Var.e, c83Var.j, as3.a(new wr3((Object) bw5.a(e), (byte) 2)), c83Var.i, (byte) 13));
        c83Var.n = as3.a(new xo3((Object) c83Var.b, (Object) c83Var.g, (Object) as3.a(new n19(c83Var.l, (byte) 11)), (byte) 3));
        e59 a4 = as3.a(new dq4(c83Var.b, c83Var.k, (byte) 17));
        e59 e59Var = c83Var.j;
        e59 e59Var2 = c83Var.l;
        e59 e59Var3 = c83Var.m;
        e59 e59Var4 = c83Var.d;
        e59 e59Var5 = c83Var.n;
        bw5 bw5Var = c83Var.i;
        rg4 rg4Var = new rg4();
        rg4Var.a = e59Var;
        rg4Var.b = e59Var2;
        rg4Var.c = e59Var3;
        rg4Var.d = e59Var4;
        rg4Var.e = e59Var5;
        rg4Var.f = a4;
        rg4Var.h = bw5Var;
        e59 a5 = as3.a(rg4Var);
        c83Var.o = a5;
        c83Var.p = as3.a(new t7d(c83Var.a, c83Var.j, c83Var.i, as3.a(new dk9((Object) a5, (byte) 6))));
        return c83Var;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<fs2> getComponents() {
        es2 b = fs2.b(pm4.class);
        b.a = LIBRARY_NAME;
        b.a(ah3.a(firebaseSessionsComponent));
        b.f = new ul4((byte) 5);
        b.c(2);
        fs2 b2 = b.b();
        es2 b3 = fs2.b(sm4.class);
        b3.a = "fire-sessions-component";
        b3.a(ah3.a(appContext));
        b3.a(ah3.a(backgroundDispatcher));
        b3.a(ah3.a(blockingDispatcher));
        b3.a(ah3.a(firebaseApp));
        b3.a(ah3.a(firebaseInstallationsApi));
        b3.a(new ah3(transportFactory, 1, 1));
        b3.f = new ul4((byte) 6);
        return tn2.b(b2, b3.b(), u1f.a(LIBRARY_NAME, "3.0.8"));
    }
}
