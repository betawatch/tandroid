package com.google.firebase.sessions;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class FirebaseSessionsRegistrar implements ComponentRegistrar {

    @Deprecated
    public static final String LIBRARY_NAME = "fire-sessions";
    private static final im4 Companion = new im4();
    private static final t59 appContext = t59.a(Context.class);
    private static final t59 firebaseApp = t59.a(cl4.class);
    private static final t59 firebaseInstallationsApi = t59.a(ll4.class);
    private static final t59 backgroundDispatcher = new t59(le0.class, mz2.class);
    private static final t59 blockingDispatcher = new t59(ll0.class, mz2.class);
    private static final t59 transportFactory = t59.a(dbc.class);
    private static final t59 firebaseSessionsComponent = t59.a(dm4.class);

    /* JADX INFO: Access modifiers changed from: private */
    public static final am4 getComponents$lambda$0(gs2 gs2Var) {
        return (am4) ((s73) ((dm4) gs2Var.j(firebaseSessionsComponent))).p.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final dm4 getComponents$lambda$1(gs2 gs2Var) {
        Object j = gs2Var.j(appContext);
        j.getClass();
        Object j2 = gs2Var.j(backgroundDispatcher);
        j2.getClass();
        Object j3 = gs2Var.j(blockingDispatcher);
        j3.getClass();
        Object j4 = gs2Var.j(firebaseApp);
        j4.getClass();
        Object j5 = gs2Var.j(firebaseInstallationsApi);
        j5.getClass();
        f29 i = gs2Var.i(transportFactory);
        i.getClass();
        s73 s73Var = new s73();
        s73Var.a = ju5.a((cl4) j4);
        ju5 a = ju5.a((Context) j);
        s73Var.b = a;
        s73Var.c = qr3.a(new gj4((Object) a, (byte) 12));
        s73Var.d = qr3.a(cld.a);
        s73Var.e = ju5.a((ll4) j5);
        byte b = 3;
        s73Var.f = qr3.a(new zo3(s73Var.a, b));
        ju5 a2 = ju5.a((jz2) j3);
        s73Var.g = a2;
        s73Var.h = qr3.a(new tt8(s73Var.f, a2));
        s73Var.i = ju5.a((jz2) j2);
        s73Var.j = qr3.a(new em4(s73Var.c, qr3.a(new rn2(s73Var.d, s73Var.e, s73Var.f, s73Var.h, qr3.a(new ys9((Object) s73Var.i, (Object) s73Var.d, (Object) qr3.a(new em4(s73Var.b, s73Var.g, (byte) 0)), (byte) 4)), (byte) 9)), (byte) 25));
        d29 a3 = qr3.a(dld.a);
        s73Var.k = a3;
        s73Var.l = qr3.a(new tp4((Object) s73Var.d, (Object) a3, (byte) 26));
        s73Var.m = qr3.a(new rn2(s73Var.a, s73Var.e, s73Var.j, qr3.a(new nz3((Object) ju5.a(i), (byte) 1)), s73Var.i, (byte) 13));
        s73Var.n = qr3.a(new no3(s73Var.b, s73Var.g, qr3.a(new v59(s73Var.l, (byte) 8)), b));
        d29 a4 = qr3.a(new tt8(s73Var.b, s73Var.k));
        d29 d29Var = s73Var.j;
        d29 d29Var2 = s73Var.l;
        d29 d29Var3 = s73Var.m;
        d29 d29Var4 = s73Var.d;
        d29 d29Var5 = s73Var.n;
        ju5 ju5Var = s73Var.i;
        zf4 zf4Var = new zf4();
        zf4Var.a = d29Var;
        zf4Var.b = d29Var2;
        zf4Var.c = d29Var3;
        zf4Var.d = d29Var4;
        zf4Var.e = d29Var5;
        zf4Var.f = a4;
        zf4Var.h = ju5Var;
        d29 a5 = qr3.a(zf4Var);
        s73Var.o = a5;
        s73Var.p = qr3.a(new d5d(s73Var.a, s73Var.j, s73Var.i, qr3.a(new yc9((Object) a5, (byte) 7)), (byte) 5));
        return s73Var;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<vr2> getComponents() {
        ur2 b = vr2.b(am4.class);
        b.a = LIBRARY_NAME;
        b.a(pg3.a(firebaseSessionsComponent));
        b.f = new el4((byte) 5);
        b.c(2);
        vr2 b2 = b.b();
        ur2 b3 = vr2.b(dm4.class);
        b3.a = "fire-sessions-component";
        b3.a(pg3.a(appContext));
        b3.a(pg3.a(backgroundDispatcher));
        b3.a(pg3.a(blockingDispatcher));
        b3.a(pg3.a(firebaseApp));
        b3.a(pg3.a(firebaseInstallationsApi));
        b3.a(new pg3(transportFactory, 1, 1));
        b3.f = new el4((byte) 6);
        return kn2.b(b2, b3.b(), fze.a(LIBRARY_NAME, "3.0.8"));
    }
}
