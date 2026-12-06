package com.google.firebase.sessions;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class FirebaseSessionsRegistrar implements ComponentRegistrar {

    @Deprecated
    public static final String LIBRARY_NAME = "fire-sessions";
    private static final tm4 Companion = new tm4();
    private static final l79 appContext = l79.a(Context.class);
    private static final l79 firebaseApp = l79.a(ol4.class);
    private static final l79 firebaseInstallationsApi = l79.a(xl4.class);
    private static final l79 backgroundDispatcher = new l79(re0.class, rz2.class);
    private static final l79 blockingDispatcher = new l79(sl0.class, rz2.class);
    private static final l79 transportFactory = l79.a(xcc.class);
    private static final l79 firebaseSessionsComponent = l79.a(om4.class);

    /* JADX INFO: Access modifiers changed from: private */
    public static final lm4 getComponents$lambda$0(ls2 ls2Var) {
        return (lm4) ((w73) ((om4) ls2Var.j(firebaseSessionsComponent))).p.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final om4 getComponents$lambda$1(ls2 ls2Var) {
        Object j = ls2Var.j(appContext);
        j.getClass();
        Object j2 = ls2Var.j(backgroundDispatcher);
        j2.getClass();
        Object j3 = ls2Var.j(blockingDispatcher);
        j3.getClass();
        Object j4 = ls2Var.j(firebaseApp);
        j4.getClass();
        Object j5 = ls2Var.j(firebaseInstallationsApi);
        j5.getClass();
        v39 i = ls2Var.i(transportFactory);
        i.getClass();
        w73 w73Var = new w73();
        w73Var.a = u9.a((ol4) j4);
        u9 a = u9.a((Context) j);
        w73Var.b = a;
        w73Var.c = wr3.a(new xu4((Object) a, (byte) 9));
        w73Var.d = wr3.a(wmd.a);
        w73Var.e = u9.a((xl4) j5);
        w73Var.f = wr3.a(new pm4(w73Var.a));
        u9 a2 = u9.a((oz2) j3);
        w73Var.g = a2;
        byte b = 24;
        w73Var.h = wr3.a(new et4(w73Var.f, a2, b));
        w73Var.i = u9.a((oz2) j2);
        byte b2 = 4;
        w73Var.j = wr3.a(new et4((Object) w73Var.c, (Object) wr3.a(new vn2(w73Var.d, w73Var.e, w73Var.f, w73Var.h, wr3.a(new ou9(w73Var.i, w73Var.d, wr3.a(new fj2((Object) w73Var.b, (Object) w73Var.g, (byte) 29)), b2)), (byte) 9)), (byte) 28));
        t39 a3 = wr3.a(xmd.a);
        w73Var.k = a3;
        w73Var.l = wr3.a(new xp4(w73Var.d, a3, b));
        w73Var.m = wr3.a(new vn2(w73Var.a, w73Var.e, w73Var.j, wr3.a(new ad3(u9.a(i), b2)), w73Var.i, (byte) 13));
        w73Var.n = wr3.a(new uo3((Object) w73Var.b, (Object) w73Var.g, (Object) wr3.a(new he9(w73Var.l, (byte) 8)), (byte) 3));
        t39 a4 = wr3.a(new xp4(w73Var.b, w73Var.k, (byte) 17));
        t39 t39Var = w73Var.j;
        t39 t39Var2 = w73Var.l;
        t39 t39Var3 = w73Var.m;
        t39 t39Var4 = w73Var.d;
        t39 t39Var5 = w73Var.n;
        u9 u9Var = w73Var.i;
        ng4 ng4Var = new ng4();
        ng4Var.a = t39Var;
        ng4Var.b = t39Var2;
        ng4Var.c = t39Var3;
        ng4Var.d = t39Var4;
        ng4Var.e = t39Var5;
        ng4Var.f = a4;
        ng4Var.h = u9Var;
        t39 a5 = wr3.a(ng4Var);
        w73Var.o = a5;
        w73Var.p = wr3.a(new z6d(w73Var.a, w73Var.j, w73Var.i, wr3.a(new sg9((Object) a5, (byte) 7)), (byte) 5));
        return w73Var;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<as2> getComponents() {
        zr2 b = as2.b(lm4.class);
        b.a = LIBRARY_NAME;
        b.a(vg3.a(firebaseSessionsComponent));
        b.f = new ql4((byte) 5);
        b.c(2);
        as2 b2 = b.b();
        zr2 b3 = as2.b(om4.class);
        b3.a = "fire-sessions-component";
        b3.a(vg3.a(appContext));
        b3.a(vg3.a(backgroundDispatcher));
        b3.a(vg3.a(blockingDispatcher));
        b3.a(vg3.a(firebaseApp));
        b3.a(vg3.a(firebaseInstallationsApi));
        b3.a(new vg3(transportFactory, 1, 1));
        b3.f = new ql4((byte) 6);
        return on2.b(b2, b3.b(), z0f.a(LIBRARY_NAME, "3.0.8"));
    }
}
