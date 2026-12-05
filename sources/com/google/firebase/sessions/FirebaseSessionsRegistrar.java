package com.google.firebase.sessions;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class FirebaseSessionsRegistrar implements ComponentRegistrar {

    @Deprecated
    public static final String LIBRARY_NAME = "fire-sessions";
    private static final rm4 Companion = new rm4();
    private static final c79 appContext = c79.a(Context.class);
    private static final c79 firebaseApp = c79.a(ml4.class);
    private static final c79 firebaseInstallationsApi = c79.a(vl4.class);
    private static final c79 backgroundDispatcher = new c79(me0.class, mz2.class);
    private static final c79 blockingDispatcher = new c79(ml0.class, mz2.class);
    private static final c79 transportFactory = c79.a(rcc.class);
    private static final c79 firebaseSessionsComponent = c79.a(mm4.class);

    /* JADX INFO: Access modifiers changed from: private */
    public static final jm4 getComponents$lambda$0(hs2 hs2Var) {
        return (jm4) ((s73) ((mm4) hs2Var.f(firebaseSessionsComponent))).p.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final mm4 getComponents$lambda$1(hs2 hs2Var) {
        Object f = hs2Var.f(appContext);
        f.getClass();
        Object f2 = hs2Var.f(backgroundDispatcher);
        f2.getClass();
        Object f3 = hs2Var.f(blockingDispatcher);
        f3.getClass();
        Object f4 = hs2Var.f(firebaseApp);
        f4.getClass();
        Object f5 = hs2Var.f(firebaseInstallationsApi);
        f5.getClass();
        m39 e = hs2Var.e(transportFactory);
        e.getClass();
        s73 s73Var = new s73();
        s73Var.a = ru5.a((ml4) f4);
        ru5 a = ru5.a((Context) f);
        s73Var.b = a;
        byte b = 12;
        s73Var.c = sr3.a(new qj4(a, b));
        s73Var.d = sr3.a(rmd.a);
        s73Var.e = ru5.a((vl4) f5);
        s73Var.f = sr3.a(new ap3(s73Var.a));
        ru5 a2 = ru5.a((jz2) f3);
        s73Var.g = a2;
        s73Var.h = sr3.a(new cv8(s73Var.f, a2));
        s73Var.i = ru5.a((jz2) f2);
        s73Var.j = sr3.a(new nm4(s73Var.c, sr3.a(new rn2(s73Var.d, s73Var.e, s73Var.f, s73Var.h, sr3.a(new du9((Object) s73Var.i, (Object) s73Var.d, (Object) sr3.a(new nm4(s73Var.b, s73Var.g, (byte) 0)), (byte) 4)), (byte) 9)), (byte) 25));
        k39 a3 = sr3.a(smd.a);
        s73Var.k = a3;
        s73Var.l = sr3.a(new cq4((Object) s73Var.d, (Object) a3, (byte) 26));
        s73Var.m = sr3.a(new rn2(s73Var.a, s73Var.e, s73Var.j, sr3.a(new or3(ru5.a(e))), s73Var.i, (byte) 13));
        s73Var.n = sr3.a(new oo3((Object) s73Var.b, (Object) s73Var.g, (Object) sr3.a(new ct8(s73Var.l, b)), (byte) 3));
        k39 a4 = sr3.a(new cv8(s73Var.b, s73Var.k));
        k39 k39Var = s73Var.j;
        k39 k39Var2 = s73Var.l;
        k39 k39Var3 = s73Var.m;
        k39 k39Var4 = s73Var.d;
        k39 k39Var5 = s73Var.n;
        ru5 ru5Var = s73Var.i;
        jg4 jg4Var = new jg4();
        jg4Var.a = k39Var;
        jg4Var.b = k39Var2;
        jg4Var.c = k39Var3;
        jg4Var.d = k39Var4;
        jg4Var.e = k39Var5;
        jg4Var.f = a4;
        jg4Var.h = ru5Var;
        k39 a5 = sr3.a(jg4Var);
        s73Var.o = a5;
        s73Var.p = sr3.a(new s6d(s73Var.a, s73Var.j, s73Var.i, sr3.a(new mc9((Object) a5, (byte) 8)), (byte) 5));
        return s73Var;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<wr2> getComponents() {
        vr2 b = wr2.b(jm4.class);
        b.a = LIBRARY_NAME;
        b.a(pg3.a(firebaseSessionsComponent));
        b.f = new ol4((byte) 5);
        b.c(2);
        wr2 b2 = b.b();
        vr2 b3 = wr2.b(mm4.class);
        b3.a = "fire-sessions-component";
        b3.a(pg3.a(appContext));
        b3.a(pg3.a(backgroundDispatcher));
        b3.a(pg3.a(blockingDispatcher));
        b3.a(pg3.a(firebaseApp));
        b3.a(pg3.a(firebaseInstallationsApi));
        b3.a(new pg3(transportFactory, 1, 1));
        b3.f = new ol4((byte) 6);
        return kn2.b(b2, b3.b(), v0f.a(LIBRARY_NAME, "3.0.8"));
    }
}
