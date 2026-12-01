package com.google.firebase.sessions;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class FirebaseSessionsRegistrar implements ComponentRegistrar {

    @Deprecated
    public static final String LIBRARY_NAME = "fire-sessions";
    private static final nl4 Companion = new nl4();
    private static final a59 appContext = a59.a(Context.class);
    private static final a59 firebaseApp = a59.a(ik4.class);
    private static final a59 firebaseInstallationsApi = a59.a(rk4.class);
    private static final a59 backgroundDispatcher = new a59(yd0.class, ty2.class);
    private static final a59 blockingDispatcher = new a59(zk0.class, ty2.class);
    private static final a59 transportFactory = a59.a(hac.class);
    private static final a59 firebaseSessionsComponent = a59.a(il4.class);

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
        n19 e = tr2Var.e(transportFactory);
        e.getClass();
        z63 z63Var = new z63();
        z63Var.a = fo3.x((ik4) f4);
        fo3 x = fo3.x((Context) f);
        z63Var.b = x;
        z63Var.c = xq3.a(new mi4((Object) x, (byte) 12));
        z63Var.d = xq3.a(bkd.a);
        z63Var.e = fo3.x((rk4) f5);
        byte b = 4;
        z63Var.f = xq3.a(new fo3(z63Var.a, b));
        fo3 x2 = fo3.x((qy2) f3);
        z63Var.g = x2;
        z63Var.h = xq3.a(new dt8(z63Var.f, x2));
        z63Var.i = fo3.x((qy2) f2);
        z63Var.j = xq3.a(new jl4(z63Var.c, xq3.a(new dn2(z63Var.d, z63Var.e, z63Var.f, z63Var.h, xq3.a(new gs9(z63Var.i, z63Var.d, xq3.a(new jl4(z63Var.b, z63Var.g, (byte) 0)), b)), (byte) 9)), (byte) 25));
        l19 a = xq3.a(ckd.a);
        z63Var.k = a;
        z63Var.l = xq3.a(new ap4((Object) z63Var.d, (Object) a, (byte) 26));
        z63Var.m = xq3.a(new dn2(z63Var.a, z63Var.e, z63Var.j, xq3.a(new tq3(fo3.x(e))), z63Var.i, (byte) 13));
        z63Var.n = xq3.a(new vn3((Object) z63Var.b, (Object) z63Var.g, (Object) xq3.a(new qu8(z63Var.l, (byte) 11)), (byte) 3));
        l19 a2 = xq3.a(new dt8(z63Var.b, z63Var.k));
        l19 l19Var = z63Var.j;
        l19 l19Var2 = z63Var.l;
        l19 l19Var3 = z63Var.m;
        l19 l19Var4 = z63Var.d;
        l19 l19Var5 = z63Var.n;
        fo3 fo3Var = z63Var.i;
        ef4 ef4Var = new ef4();
        ef4Var.a = l19Var;
        ef4Var.b = l19Var2;
        ef4Var.c = l19Var3;
        ef4Var.d = l19Var4;
        ef4Var.e = l19Var5;
        ef4Var.f = a2;
        ef4Var.h = fo3Var;
        l19 a3 = xq3.a(ef4Var);
        z63Var.o = a3;
        z63Var.p = xq3.a(new d4d(z63Var.a, z63Var.j, z63Var.i, xq3.a(new wm8((Object) a3, (byte) 13)), (byte) 5));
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
        return wm2.b(b2, b3.b(), gye.a(LIBRARY_NAME, "3.0.8"));
    }
}
