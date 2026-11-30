package com.google.firebase.sessions;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class FirebaseSessionsRegistrar implements ComponentRegistrar {

    @Deprecated
    public static final String LIBRARY_NAME = "fire-sessions";
    private static final qk4 Companion = new qk4();
    private static final y39 appContext = y39.a(Context.class);
    private static final y39 firebaseApp = y39.a(mj4.class);
    private static final y39 firebaseInstallationsApi = y39.a(vj4.class);
    private static final y39 backgroundDispatcher = new y39(od0.class, ay2.class);
    private static final y39 blockingDispatcher = new y39(ok0.class, ay2.class);
    private static final y39 transportFactory = y39.a(c9c.class);
    private static final y39 firebaseSessionsComponent = y39.a(mk4.class);

    /* JADX INFO: Access modifiers changed from: private */
    public static final jk4 getComponents$lambda$0(ar2 ar2Var) {
        return (jk4) ((e63) ((mk4) ar2Var.h(firebaseSessionsComponent))).p.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final mk4 getComponents$lambda$1(ar2 ar2Var) {
        Object h = ar2Var.h(appContext);
        h.getClass();
        Object h2 = ar2Var.h(backgroundDispatcher);
        h2.getClass();
        Object h3 = ar2Var.h(blockingDispatcher);
        h3.getClass();
        Object h4 = ar2Var.h(firebaseApp);
        h4.getClass();
        Object h5 = ar2Var.h(firebaseInstallationsApi);
        h5.getClass();
        k09 g = ar2Var.g(transportFactory);
        g.getClass();
        e63 e63Var = new e63();
        e63Var.a = h44.H((mj4) h4);
        h44 H = h44.H((Context) h);
        e63Var.b = H;
        e63Var.c = cq3.a(new yj3((Object) H, (byte) 15));
        e63Var.d = cq3.a(yid.a);
        e63Var.e = h44.H((vj4) h5);
        e63Var.f = cq3.a(new zh4((Object) e63Var.a, (byte) 1));
        h44 H2 = h44.H((xx2) h3);
        e63Var.g = H2;
        e63Var.h = cq3.a(new zr8(e63Var.f, H2));
        e63Var.i = h44.H((xx2) h2);
        byte b = 28;
        e63Var.j = cq3.a(new ao4(e63Var.c, cq3.a(new km2(e63Var.d, e63Var.e, e63Var.f, e63Var.h, cq3.a(new er9((Object) e63Var.i, (Object) e63Var.d, (Object) cq3.a(new vz6(e63Var.b, e63Var.g, false, b)), (byte) 4)), (byte) 9)), (byte) 23));
        i09 a = cq3.a(zid.a);
        e63Var.k = a;
        e63Var.l = cq3.a(new wn4((Object) e63Var.d, (Object) a, (byte) 27));
        e63Var.m = cq3.a(new km2(e63Var.a, e63Var.e, e63Var.j, cq3.a(new al6(h44.H(g), b)), e63Var.i, (byte) 13));
        e63Var.n = cq3.a(new cn3((Object) e63Var.b, (Object) e63Var.g, (Object) cq3.a(new d39(e63Var.l, (byte) 9)), (byte) 3));
        i09 a2 = cq3.a(new zr8(e63Var.b, e63Var.k));
        i09 i09Var = e63Var.j;
        i09 i09Var2 = e63Var.l;
        i09 i09Var3 = e63Var.m;
        i09 i09Var4 = e63Var.d;
        i09 i09Var5 = e63Var.n;
        h44 h44Var = e63Var.i;
        ie4 ie4Var = new ie4();
        ie4Var.a = i09Var;
        ie4Var.b = i09Var2;
        ie4Var.c = i09Var3;
        ie4Var.d = i09Var4;
        ie4Var.e = i09Var5;
        ie4Var.f = a2;
        ie4Var.h = h44Var;
        i09 a3 = cq3.a(ie4Var);
        e63Var.o = a3;
        e63Var.p = cq3.a(new a3d(e63Var.a, e63Var.j, e63Var.i, cq3.a(new du8((Object) a3, (byte) 11)), (byte) 5));
        return e63Var;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<pq2> getComponents() {
        oq2 b = pq2.b(jk4.class);
        b.a = LIBRARY_NAME;
        b.a(cf3.a(firebaseSessionsComponent));
        b.f = new oj4((byte) 5);
        b.c(2);
        pq2 b2 = b.b();
        oq2 b3 = pq2.b(mk4.class);
        b3.a = "fire-sessions-component";
        b3.a(cf3.a(appContext));
        b3.a(cf3.a(backgroundDispatcher));
        b3.a(cf3.a(blockingDispatcher));
        b3.a(cf3.a(firebaseApp));
        b3.a(cf3.a(firebaseInstallationsApi));
        b3.a(new cf3(transportFactory, 1, 1));
        b3.f = new oj4((byte) 6);
        return dm2.b(b2, b3.b(), axe.a(LIBRARY_NAME, "3.0.8"));
    }
}
