package com.google.firebase.sessions;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class FirebaseSessionsRegistrar implements ComponentRegistrar {

    @Deprecated
    public static final String LIBRARY_NAME = "fire-sessions";
    private static final im4 Companion = new im4();
    private static final t59 appContext = t59.a(Context.class);
    private static final t59 firebaseApp = t59.a(cl4.class);
    private static final t59 firebaseInstallationsApi = t59.a(ll4.class);
    private static final t59 backgroundDispatcher = new t59(me0.class, nz2.class);
    private static final t59 blockingDispatcher = new t59(ml0.class, nz2.class);
    private static final t59 transportFactory = t59.a(dbc.class);
    private static final t59 firebaseSessionsComponent = t59.a(dm4.class);

    /* JADX INFO: Access modifiers changed from: private */
    public static final am4 getComponents$lambda$0(hs2 hs2Var) {
        return (am4) ((t73) ((dm4) hs2Var.j(firebaseSessionsComponent))).p.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final dm4 getComponents$lambda$1(hs2 hs2Var) {
        Object j = hs2Var.j(appContext);
        j.getClass();
        Object j2 = hs2Var.j(backgroundDispatcher);
        j2.getClass();
        Object j3 = hs2Var.j(blockingDispatcher);
        j3.getClass();
        Object j4 = hs2Var.j(firebaseApp);
        j4.getClass();
        Object j5 = hs2Var.j(firebaseInstallationsApi);
        j5.getClass();
        f29 i = hs2Var.i(transportFactory);
        i.getClass();
        t73 t73Var = new t73();
        t73Var.a = ku5.a((cl4) j4);
        ku5 a = ku5.a((Context) j);
        t73Var.b = a;
        t73Var.c = rr3.a(new gj4((Object) a, (byte) 12));
        t73Var.d = rr3.a(bld.a);
        t73Var.e = ku5.a((ll4) j5);
        byte b = 3;
        t73Var.f = rr3.a(new ap3(t73Var.a, b));
        ku5 a2 = ku5.a((kz2) j3);
        t73Var.g = a2;
        t73Var.h = rr3.a(new tt8(t73Var.f, a2));
        t73Var.i = ku5.a((kz2) j2);
        t73Var.j = rr3.a(new em4(t73Var.c, rr3.a(new sn2(t73Var.d, t73Var.e, t73Var.f, t73Var.h, rr3.a(new ys9((Object) t73Var.i, (Object) t73Var.d, (Object) rr3.a(new em4(t73Var.b, t73Var.g, (byte) 0)), (byte) 4)), (byte) 9)), (byte) 25));
        d29 a3 = rr3.a(cld.a);
        t73Var.k = a3;
        t73Var.l = rr3.a(new up4((Object) t73Var.d, (Object) a3, (byte) 26));
        t73Var.m = rr3.a(new sn2(t73Var.a, t73Var.e, t73Var.j, rr3.a(new oz3((Object) ku5.a(i), (byte) 1)), t73Var.i, (byte) 13));
        t73Var.n = rr3.a(new oo3(t73Var.b, t73Var.g, rr3.a(new v59(t73Var.l, (byte) 8)), b));
        d29 a4 = rr3.a(new tt8(t73Var.b, t73Var.k));
        d29 d29Var = t73Var.j;
        d29 d29Var2 = t73Var.l;
        d29 d29Var3 = t73Var.m;
        d29 d29Var4 = t73Var.d;
        d29 d29Var5 = t73Var.n;
        ku5 ku5Var = t73Var.i;
        ag4 ag4Var = new ag4();
        ag4Var.a = d29Var;
        ag4Var.b = d29Var2;
        ag4Var.c = d29Var3;
        ag4Var.d = d29Var4;
        ag4Var.e = d29Var5;
        ag4Var.f = a4;
        ag4Var.h = ku5Var;
        d29 a5 = rr3.a(ag4Var);
        t73Var.o = a5;
        t73Var.p = rr3.a(new d5d(t73Var.a, t73Var.j, t73Var.i, rr3.a(new yc9((Object) a5, (byte) 7)), (byte) 5));
        return t73Var;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<wr2> getComponents() {
        vr2 b = wr2.b(am4.class);
        b.a = LIBRARY_NAME;
        b.a(qg3.a(firebaseSessionsComponent));
        b.f = new el4((byte) 5);
        b.c(2);
        wr2 b2 = b.b();
        vr2 b3 = wr2.b(dm4.class);
        b3.a = "fire-sessions-component";
        b3.a(qg3.a(appContext));
        b3.a(qg3.a(backgroundDispatcher));
        b3.a(qg3.a(blockingDispatcher));
        b3.a(qg3.a(firebaseApp));
        b3.a(qg3.a(firebaseInstallationsApi));
        b3.a(new qg3(transportFactory, 1, 1));
        b3.f = new el4((byte) 6);
        return ln2.b(b2, b3.b(), eze.a(LIBRARY_NAME, "3.0.8"));
    }
}
