package com.google.firebase.sessions;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class FirebaseSessionsRegistrar implements ComponentRegistrar {

    @Deprecated
    public static final String LIBRARY_NAME = "fire-sessions";
    private static final ho4 Companion = new ho4();
    private static final z89 appContext = z89.a(Context.class);
    private static final z89 firebaseApp = z89.a(dn4.class);
    private static final z89 firebaseInstallationsApi = z89.a(mn4.class);
    private static final z89 backgroundDispatcher = new z89(mf0.class, kz2.class);
    private static final z89 blockingDispatcher = new z89(pm0.class, kz2.class);
    private static final z89 transportFactory = z89.a(m0f.class);
    private static final z89 firebaseSessionsComponent = z89.a(do4.class);

    /* JADX INFO: Access modifiers changed from: private */
    public static final ao4 getComponents$lambda$0(ms2 ms2Var) {
        return (ao4) ((t73) ((do4) ms2Var.i(firebaseSessionsComponent))).p.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final do4 getComponents$lambda$1(ms2 ms2Var) {
        Object i = ms2Var.i(appContext);
        i.getClass();
        Object i2 = ms2Var.i(backgroundDispatcher);
        i2.getClass();
        Object i3 = ms2Var.i(blockingDispatcher);
        i3.getClass();
        Object i4 = ms2Var.i(firebaseApp);
        i4.getClass();
        Object i5 = ms2Var.i(firebaseInstallationsApi);
        i5.getClass();
        n59 h = ms2Var.h(transportFactory);
        h.getClass();
        t73 t73Var = new t73();
        t73Var.a = yd3.p0((dn4) i4);
        yd3 p0 = yd3.p0((Context) i);
        t73Var.b = p0;
        t73Var.c = et3.a(new bf3((Object) p0, (byte) 17));
        t73Var.d = et3.a(acg.a);
        t73Var.e = yd3.p0((mn4) i5);
        t73Var.f = et3.a(new e84(t73Var.a, (byte) 1));
        yd3 p02 = yd3.p0((hz2) i3);
        t73Var.g = p02;
        t73Var.h = et3.a(new xw8(t73Var.f, p02));
        t73Var.i = yd3.p0((hz2) i2);
        t73Var.j = et3.a(new cj9(t73Var.c, et3.a(new un2(t73Var.d, t73Var.e, t73Var.f, t73Var.h, et3.a(new wa7((Object) t73Var.i, (Object) t73Var.d, (Object) et3.a(new dy3((Object) t73Var.b, (Object) t73Var.g, (byte) 6)), (byte) 14)), (byte) 12)), false, (byte) 5));
        l59 a = et3.a(fcg.a);
        t73Var.k = a;
        t73Var.l = et3.a(new ck9(t73Var.d, a, 0 == true ? 1 : 0, (byte) 4));
        t73Var.m = et3.a(new un2(t73Var.a, t73Var.e, t73Var.j, et3.a(new e84(yd3.p0(h), 0 == true ? 1 : 0)), t73Var.i, (byte) 17));
        t73Var.n = et3.a(new bl2((Object) t73Var.b, (Object) t73Var.g, (Object) et3.a(new q19(t73Var.l, (byte) 13)), (byte) 11));
        l59 a2 = et3.a(new xw8(t73Var.b, t73Var.k));
        l59 l59Var = t73Var.j;
        l59 l59Var2 = t73Var.l;
        l59 l59Var3 = t73Var.m;
        l59 l59Var4 = t73Var.d;
        l59 l59Var5 = t73Var.n;
        yd3 yd3Var = t73Var.i;
        ai4 ai4Var = new ai4();
        ai4Var.a = l59Var;
        ai4Var.b = l59Var2;
        ai4Var.c = l59Var3;
        ai4Var.d = l59Var4;
        ai4Var.e = l59Var5;
        ai4Var.f = a2;
        ai4Var.h = yd3Var;
        l59 a3 = et3.a(ai4Var);
        t73Var.o = a3;
        t73Var.p = et3.a(new fha(t73Var.a, t73Var.j, t73Var.i, et3.a(new ph8((Object) a3, (byte) 16)), (byte) 6));
        return t73Var;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<bs2> getComponents() {
        as2 b = bs2.b(ao4.class);
        b.a = LIBRARY_NAME;
        b.a(bi3.a(firebaseSessionsComponent));
        b.f = new fn4((byte) 10);
        b.c(2);
        bs2 b2 = b.b();
        as2 b3 = bs2.b(do4.class);
        b3.a = "fire-sessions-component";
        b3.a(bi3.a(appContext));
        b3.a(bi3.a(backgroundDispatcher));
        b3.a(bi3.a(blockingDispatcher));
        b3.a(bi3.a(firebaseApp));
        b3.a(bi3.a(firebaseInstallationsApi));
        b3.a(new bi3(transportFactory, 1, 1));
        b3.f = new fn4((byte) 11);
        return nn2.b(b2, b3.b(), tqh.a(LIBRARY_NAME, "3.0.8"));
    }
}
