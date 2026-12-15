package com.google.firebase.sessions;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class FirebaseSessionsRegistrar implements ComponentRegistrar {

    @Deprecated
    public static final String LIBRARY_NAME = "fire-sessions";
    private static final kn4 Companion = new kn4();
    private static final j99 appContext = j99.a(Context.class);
    private static final j99 firebaseApp = j99.a(gm4.class);
    private static final j99 firebaseInstallationsApi = j99.a(pm4.class);
    private static final j99 backgroundDispatcher = new j99(xe0.class, g03.class);
    private static final j99 blockingDispatcher = new j99(yl0.class, g03.class);
    private static final j99 transportFactory = j99.a(efc.class);
    private static final j99 firebaseSessionsComponent = j99.a(gn4.class);

    /* JADX INFO: Access modifiers changed from: private */
    public static final dn4 getComponents$lambda$0(bt2 bt2Var) {
        return (dn4) ((o83) ((gn4) bt2Var.m(firebaseSessionsComponent))).p.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final gn4 getComponents$lambda$1(bt2 bt2Var) {
        Object m = bt2Var.m(appContext);
        m.getClass();
        Object m2 = bt2Var.m(backgroundDispatcher);
        m2.getClass();
        Object m3 = bt2Var.m(blockingDispatcher);
        m3.getClass();
        Object m4 = bt2Var.m(firebaseApp);
        m4.getClass();
        Object m5 = bt2Var.m(firebaseInstallationsApi);
        m5.getClass();
        x59 j = bt2Var.j(transportFactory);
        j.getClass();
        o83 o83Var = new o83();
        o83Var.a = vw5.a((gm4) m4);
        vw5 a = vw5.a((Context) m);
        o83Var.b = a;
        o83Var.c = ms3.a(new vl4((Object) a, (byte) 13));
        o83Var.d = ms3.a(apd.a);
        o83Var.e = vw5.a((pm4) m5);
        o83Var.f = ms3.a(new pd3(o83Var.a, (byte) 6));
        vw5 a2 = vw5.a((d03) m3);
        o83Var.g = a2;
        byte b = 24;
        o83Var.h = ms3.a(new vt4(o83Var.f, a2, b));
        o83Var.i = vw5.a((d03) m2);
        o83Var.j = ms3.a(new vt4((Object) o83Var.c, (Object) ms3.a(new mo2(o83Var.d, o83Var.e, o83Var.f, o83Var.h, ms3.a(new ym9(o83Var.i, o83Var.d, ms3.a(new vj2((Object) o83Var.b, (Object) o83Var.g, (byte) 29)), false, (byte) 6)), (byte) 9)), (byte) 28));
        v59 a3 = ms3.a(bpd.a);
        o83Var.k = a3;
        o83Var.l = ms3.a(new oq4(o83Var.d, a3, b));
        o83Var.m = ms3.a(new mo2(o83Var.a, o83Var.e, o83Var.j, ms3.a(new pv2(vw5.a(j))), o83Var.i, (byte) 13));
        o83Var.n = ms3.a(new jp3((Object) o83Var.b, (Object) o83Var.g, (Object) ms3.a(new uz8(o83Var.l, (byte) 11)), (byte) 3));
        v59 a4 = ms3.a(new oq4(o83Var.b, o83Var.k, (byte) 17));
        v59 v59Var = o83Var.j;
        v59 v59Var2 = o83Var.l;
        v59 v59Var3 = o83Var.m;
        v59 v59Var4 = o83Var.d;
        v59 v59Var5 = o83Var.n;
        vw5 vw5Var = o83Var.i;
        eh4 eh4Var = new eh4();
        eh4Var.a = v59Var;
        eh4Var.b = v59Var2;
        eh4Var.c = v59Var3;
        eh4Var.d = v59Var4;
        eh4Var.e = v59Var5;
        eh4Var.f = a4;
        eh4Var.h = vw5Var;
        v59 a5 = ms3.a(eh4Var);
        o83Var.o = a5;
        o83Var.p = ms3.a(new f9d(o83Var.a, o83Var.j, o83Var.i, ms3.a(new o89((Object) a5, (byte) 9))));
        return o83Var;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<qs2> getComponents() {
        ps2 b = qs2.b(dn4.class);
        b.a = LIBRARY_NAME;
        b.a(lh3.a(firebaseSessionsComponent));
        b.f = new im4((byte) 5);
        b.c(2);
        qs2 b2 = b.b();
        ps2 b3 = qs2.b(gn4.class);
        b3.a = "fire-sessions-component";
        b3.a(lh3.a(appContext));
        b3.a(lh3.a(backgroundDispatcher));
        b3.a(lh3.a(blockingDispatcher));
        b3.a(lh3.a(firebaseApp));
        b3.a(lh3.a(firebaseInstallationsApi));
        b3.a(new lh3(transportFactory, 1, 1));
        b3.f = new im4((byte) 6);
        return fo2.b(b2, b3.b(), f3f.a(LIBRARY_NAME, "3.0.8"));
    }
}
