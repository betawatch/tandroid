package com.google.firebase.sessions;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class FirebaseSessionsRegistrar implements ComponentRegistrar {

    @Deprecated
    public static final String LIBRARY_NAME = "fire-sessions";
    private static final js4 Companion = new js4();
    private static final eh9 appContext = eh9.a(Context.class);
    private static final eh9 firebaseApp = eh9.a(fr4.class);
    private static final eh9 firebaseInstallationsApi = eh9.a(or4.class);
    private static final eh9 backgroundDispatcher = new eh9(ig0.class, l23.class);
    private static final eh9 blockingDispatcher = new eh9(on0.class, l23.class);
    private static final eh9 transportFactory = eh9.a(cpc.class);
    private static final eh9 firebaseSessionsComponent = eh9.a(fs4.class);

    /* JADX INFO: Access modifiers changed from: private */
    public static final cs4 getComponents$lambda$0(hv2 hv2Var) {
        return (cs4) ((wa3) ((fs4) hv2Var.g(firebaseSessionsComponent))).p.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final fs4 getComponents$lambda$1(hv2 hv2Var) {
        Object g = hv2Var.g(appContext);
        g.getClass();
        Object g2 = hv2Var.g(backgroundDispatcher);
        g2.getClass();
        Object g3 = hv2Var.g(blockingDispatcher);
        g3.getClass();
        Object g4 = hv2Var.g(firebaseApp);
        g4.getClass();
        Object g5 = hv2Var.g(firebaseInstallationsApi);
        g5.getClass();
        od9 f = hv2Var.f(transportFactory);
        f.getClass();
        wa3 wa3Var = new wa3();
        wa3Var.a = sp4.y((fr4) g4);
        sp4 y = sp4.y((Context) g);
        wa3Var.b = y;
        byte b = 1;
        wa3Var.c = kw3.a(new yb4(y, b));
        wa3Var.d = kw3.a(b1e.a);
        wa3Var.e = sp4.y((or4) g5);
        wa3Var.f = kw3.a(new sp4(wa3Var.a, b));
        sp4 y2 = sp4.y((i23) g3);
        wa3Var.g = y2;
        wa3Var.h = kw3.a(new r49(wa3Var.f, y2));
        wa3Var.i = sp4.y((i23) g2);
        wa3Var.j = kw3.a(new at4(wa3Var.c, kw3.a(new pq2(wa3Var.d, wa3Var.e, wa3Var.f, wa3Var.h, kw3.a(new xg8(wa3Var.i, wa3Var.d, kw3.a(new yi4(wa3Var.b, wa3Var.g, (byte) 2)), false, (byte) 10)), (byte) 11)), (byte) 29));
        md9 a = kw3.a(c1e.a);
        wa3Var.k = a;
        wa3Var.l = kw3.a(new yi4(wa3Var.d, a, (byte) 28));
        wa3Var.m = kw3.a(new pq2(wa3Var.a, wa3Var.e, wa3Var.j, kw3.a(new yb4(sp4.y(f), (byte) 0)), wa3Var.i, (byte) 15));
        wa3Var.n = kw3.a(new z63((Object) wa3Var.b, (Object) wa3Var.g, (Object) kw3.a(new r29((Object) wa3Var.l, (byte) 12)), (byte) 8));
        md9 a2 = kw3.a(new r49(wa3Var.b, wa3Var.k));
        md9 md9Var = wa3Var.j;
        md9 md9Var2 = wa3Var.l;
        md9 md9Var3 = wa3Var.m;
        md9 md9Var4 = wa3Var.d;
        md9 md9Var5 = wa3Var.n;
        sp4 sp4Var = wa3Var.i;
        yl4 yl4Var = new yl4();
        yl4Var.a = md9Var;
        yl4Var.b = md9Var2;
        yl4Var.c = md9Var3;
        yl4Var.d = md9Var4;
        yl4Var.e = md9Var5;
        yl4Var.f = a2;
        yl4Var.h = sp4Var;
        md9 a3 = kw3.a(yl4Var);
        wa3Var.o = a3;
        wa3Var.p = kw3.a(new fld(wa3Var.a, wa3Var.j, wa3Var.i, kw3.a(new ap8(a3, (byte) 18)), (byte) 5));
        return wa3Var;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<wu2> getComponents() {
        vu2 b = wu2.b(cs4.class);
        b.a = LIBRARY_NAME;
        b.a(dl3.a(firebaseSessionsComponent));
        b.f = new hr4((byte) 10);
        b.c(2);
        wu2 b2 = b.b();
        vu2 b3 = wu2.b(fs4.class);
        b3.a = "fire-sessions-component";
        b3.a(dl3.a(appContext));
        b3.a(dl3.a(backgroundDispatcher));
        b3.a(dl3.a(blockingDispatcher));
        b3.a(dl3.a(firebaseApp));
        b3.a(dl3.a(firebaseInstallationsApi));
        b3.a(new dl3(transportFactory, 1, 1));
        b3.f = new hr4((byte) 11);
        return iq2.b(b2, b3.b(), rff.a(LIBRARY_NAME, "3.0.8"));
    }
}
