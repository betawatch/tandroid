package com.google.firebase.sessions;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class FirebaseSessionsRegistrar implements ComponentRegistrar {

    @Deprecated
    public static final String LIBRARY_NAME = "fire-sessions";
    private static final ds4 Companion = new ds4();
    private static final yh9 appContext = yh9.a(Context.class);
    private static final yh9 firebaseApp = yh9.a(yq4.class);
    private static final yh9 firebaseInstallationsApi = yh9.a(hr4.class);
    private static final yh9 backgroundDispatcher = new yh9(fg0.class, f23.class);
    private static final yh9 blockingDispatcher = new yh9(ln0.class, f23.class);
    private static final yh9 transportFactory = yh9.a(p9e.class);
    private static final yh9 firebaseSessionsComponent = yh9.a(yr4.class);

    /* JADX INFO: Access modifiers changed from: private */
    public static final vr4 getComponents$lambda$0(bv2 bv2Var) {
        return (vr4) ((pa3) ((yr4) bv2Var.g(firebaseSessionsComponent))).p.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final yr4 getComponents$lambda$1(bv2 bv2Var) {
        Object g = bv2Var.g(appContext);
        g.getClass();
        Object g2 = bv2Var.g(backgroundDispatcher);
        g2.getClass();
        Object g3 = bv2Var.g(blockingDispatcher);
        g3.getClass();
        Object g4 = bv2Var.g(firebaseApp);
        g4.getClass();
        Object g5 = bv2Var.g(firebaseInstallationsApi);
        g5.getClass();
        ke9 f = bv2Var.f(transportFactory);
        f.getClass();
        pa3 pa3Var = new pa3();
        pa3Var.a = zo4.D((yq4) g4);
        zo4 D = zo4.D((Context) g);
        pa3Var.b = D;
        pa3Var.c = gw3.a(new zr4(D, (byte) 1));
        pa3Var.d = gw3.a(rlf.a);
        pa3Var.e = zo4.D((hr4) g5);
        pa3Var.f = gw3.a(new zr4(pa3Var.a, (byte) 0));
        zo4 D2 = zo4.D((c23) g3);
        pa3Var.g = D2;
        pa3Var.h = gw3.a(new l59(pa3Var.f, D2));
        pa3Var.i = zo4.D((c23) g2);
        pa3Var.j = gw3.a(new us4(pa3Var.c, gw3.a(new jq2(pa3Var.d, pa3Var.e, pa3Var.f, pa3Var.h, gw3.a(new sh8(pa3Var.i, pa3Var.d, gw3.a(new ti4(pa3Var.b, pa3Var.g, (byte) 2)), false, (byte) 10)), (byte) 11)), (byte) 29));
        ie9 a = gw3.a(slf.a);
        pa3Var.k = a;
        pa3Var.l = gw3.a(new ti4(pa3Var.d, a, (byte) 28));
        pa3Var.m = gw3.a(new jq2(pa3Var.a, pa3Var.e, pa3Var.j, gw3.a(new hk3((Object) zo4.D(f), (byte) 5)), pa3Var.i, (byte) 15));
        pa3Var.n = gw3.a(new t63((Object) pa3Var.b, (Object) pa3Var.g, (Object) gw3.a(new zl8(pa3Var.l, (byte) 19)), (byte) 8));
        ie9 a2 = gw3.a(new l59(pa3Var.b, pa3Var.k));
        ie9 ie9Var = pa3Var.j;
        ie9 ie9Var2 = pa3Var.l;
        ie9 ie9Var3 = pa3Var.m;
        ie9 ie9Var4 = pa3Var.d;
        ie9 ie9Var5 = pa3Var.n;
        zo4 zo4Var = pa3Var.i;
        tl4 tl4Var = new tl4();
        tl4Var.a = ie9Var;
        tl4Var.b = ie9Var2;
        tl4Var.c = ie9Var3;
        tl4Var.d = ie9Var4;
        tl4Var.e = ie9Var5;
        tl4Var.f = a2;
        tl4Var.h = zo4Var;
        ie9 a3 = gw3.a(tl4Var);
        pa3Var.o = a3;
        pa3Var.p = gw3.a(new t5f(pa3Var.a, pa3Var.j, pa3Var.i, gw3.a(new qs8((Object) a3, (byte) 13)), (byte) 5));
        return pa3Var;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<qu2> getComponents() {
        pu2 b = qu2.b(vr4.class);
        b.a = LIBRARY_NAME;
        b.a(xk3.a(firebaseSessionsComponent));
        b.f = new ar4((byte) 9);
        b.c(2);
        qu2 b2 = b.b();
        pu2 b3 = qu2.b(yr4.class);
        b3.a = "fire-sessions-component";
        b3.a(xk3.a(appContext));
        b3.a(xk3.a(backgroundDispatcher));
        b3.a(xk3.a(blockingDispatcher));
        b3.a(xk3.a(firebaseApp));
        b3.a(xk3.a(firebaseInstallationsApi));
        b3.a(new xk3(transportFactory, 1, 1));
        b3.f = new ar4((byte) 10);
        return cq2.b(b2, b3.b(), g0h.a(LIBRARY_NAME, "3.0.8"));
    }
}
