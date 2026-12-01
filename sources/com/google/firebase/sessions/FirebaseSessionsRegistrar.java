package com.google.firebase.sessions;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class FirebaseSessionsRegistrar implements ComponentRegistrar {

    @Deprecated
    public static final String LIBRARY_NAME = "fire-sessions";
    private static final nl4 Companion = new nl4();
    private static final c59 appContext = c59.a(Context.class);
    private static final c59 firebaseApp = c59.a(ik4.class);
    private static final c59 firebaseInstallationsApi = c59.a(rk4.class);
    private static final c59 backgroundDispatcher = new c59(yd0.class, ty2.class);
    private static final c59 blockingDispatcher = new c59(zk0.class, ty2.class);
    private static final c59 transportFactory = c59.a(kac.class);
    private static final c59 firebaseSessionsComponent = c59.a(il4.class);

    /* JADX INFO: Access modifiers changed from: private */
    public static final fl4 getComponents$lambda$0(tr2 tr2Var) {
        return (fl4) ((z63) ((il4) tr2Var.f(firebaseSessionsComponent))).p.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final il4 getComponents$lambda$1(tr2 tr2Var) {
        Object f = tr2Var.f(appContext);
        f.getClass();
        Object f2 = tr2Var.f(backgroundDispatcher);
        f2.getClass();
        Object f3 = tr2Var.f(blockingDispatcher);
        f3.getClass();
        Object f4 = tr2Var.f(firebaseApp);
        f4.getClass();
        Object f5 = tr2Var.f(firebaseInstallationsApi);
        f5.getClass();
        o19 e = tr2Var.e(transportFactory);
        e.getClass();
        z63 z63Var = new z63();
        z63Var.a = eo3.x((ik4) f4);
        eo3 x = eo3.x((Context) f);
        z63Var.b = x;
        z63Var.c = wq3.a(new li4((Object) x, (byte) 12));
        z63Var.d = wq3.a(ckd.a);
        z63Var.e = eo3.x((rk4) f5);
        byte b = 4;
        z63Var.f = wq3.a(new eo3(z63Var.a, b));
        eo3 x2 = eo3.x((qy2) f3);
        z63Var.g = x2;
        z63Var.h = wq3.a(new et8(z63Var.f, x2));
        z63Var.i = eo3.x((qy2) f2);
        z63Var.j = wq3.a(new jl4(z63Var.c, wq3.a(new dn2(z63Var.d, z63Var.e, z63Var.f, z63Var.h, wq3.a(new is9(z63Var.i, z63Var.d, wq3.a(new jl4(z63Var.b, z63Var.g, (byte) 0)), b)), (byte) 9)), (byte) 25));
        m19 a = wq3.a(dkd.a);
        z63Var.k = a;
        z63Var.l = wq3.a(new zo4((Object) z63Var.d, (Object) a, (byte) 26));
        z63Var.m = wq3.a(new dn2(z63Var.a, z63Var.e, z63Var.j, wq3.a(new sq3(eo3.x(e))), z63Var.i, (byte) 13));
        z63Var.n = wq3.a(new un3((Object) z63Var.b, (Object) z63Var.g, (Object) wq3.a(new ru8(z63Var.l, (byte) 11)), (byte) 3));
        m19 a2 = wq3.a(new et8(z63Var.b, z63Var.k));
        m19 m19Var = z63Var.j;
        m19 m19Var2 = z63Var.l;
        m19 m19Var3 = z63Var.m;
        m19 m19Var4 = z63Var.d;
        m19 m19Var5 = z63Var.n;
        eo3 eo3Var = z63Var.i;
        df4 df4Var = new df4();
        df4Var.a = m19Var;
        df4Var.b = m19Var2;
        df4Var.c = m19Var3;
        df4Var.d = m19Var4;
        df4Var.e = m19Var5;
        df4Var.f = a2;
        df4Var.h = eo3Var;
        m19 a3 = wq3.a(df4Var);
        z63Var.o = a3;
        z63Var.p = wq3.a(new e4d(z63Var.a, z63Var.j, z63Var.i, wq3.a(new xm8((Object) a3, (byte) 13)), (byte) 5));
        return z63Var;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<ir2> getComponents() {
        hr2 b = ir2.b(fl4.class);
        b.a = LIBRARY_NAME;
        b.a(wf3.a(firebaseSessionsComponent));
        b.f = new kk4((byte) 5);
        b.c(2);
        ir2 b2 = b.b();
        hr2 b3 = ir2.b(il4.class);
        b3.a = "fire-sessions-component";
        b3.a(wf3.a(appContext));
        b3.a(wf3.a(backgroundDispatcher));
        b3.a(wf3.a(blockingDispatcher));
        b3.a(wf3.a(firebaseApp));
        b3.a(wf3.a(firebaseInstallationsApi));
        b3.a(new wf3(transportFactory, 1, 1));
        b3.f = new kk4((byte) 6);
        return wm2.b(b2, b3.b(), hye.a(LIBRARY_NAME, "3.0.8"));
    }
}
