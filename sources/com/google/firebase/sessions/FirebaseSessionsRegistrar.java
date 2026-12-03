package com.google.firebase.sessions;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class FirebaseSessionsRegistrar implements ComponentRegistrar {

    @Deprecated
    public static final String LIBRARY_NAME = "fire-sessions";
    private static final hm4 Companion = new hm4();
    private static final s59 appContext = s59.a(Context.class);
    private static final s59 firebaseApp = s59.a(bl4.class);
    private static final s59 firebaseInstallationsApi = s59.a(kl4.class);
    private static final s59 backgroundDispatcher = new s59(le0.class, mz2.class);
    private static final s59 blockingDispatcher = new s59(ll0.class, mz2.class);
    private static final s59 transportFactory = s59.a(cbc.class);
    private static final s59 firebaseSessionsComponent = s59.a(cm4.class);

    /* JADX INFO: Access modifiers changed from: private */
    public static final zl4 getComponents$lambda$0(gs2 gs2Var) {
        return (zl4) ((s73) ((cm4) gs2Var.j(firebaseSessionsComponent))).p.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final cm4 getComponents$lambda$1(gs2 gs2Var) {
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
        e29 i = gs2Var.i(transportFactory);
        i.getClass();
        s73 s73Var = new s73();
        s73Var.a = iu5.a((bl4) j4);
        iu5 a = iu5.a((Context) j);
        s73Var.b = a;
        s73Var.c = qr3.a(new fj4((Object) a, (byte) 12));
        s73Var.d = qr3.a(bld.a);
        s73Var.e = iu5.a((kl4) j5);
        byte b = 3;
        s73Var.f = qr3.a(new zo3(s73Var.a, b));
        iu5 a2 = iu5.a((jz2) j3);
        s73Var.g = a2;
        s73Var.h = qr3.a(new st8(s73Var.f, a2));
        s73Var.i = iu5.a((jz2) j2);
        s73Var.j = qr3.a(new dm4(s73Var.c, qr3.a(new rn2(s73Var.d, s73Var.e, s73Var.f, s73Var.h, qr3.a(new xs9((Object) s73Var.i, (Object) s73Var.d, (Object) qr3.a(new dm4(s73Var.b, s73Var.g, (byte) 0)), (byte) 4)), (byte) 9)), (byte) 25));
        c29 a3 = qr3.a(cld.a);
        s73Var.k = a3;
        s73Var.l = qr3.a(new sp4((Object) s73Var.d, (Object) a3, (byte) 26));
        s73Var.m = qr3.a(new rn2(s73Var.a, s73Var.e, s73Var.j, qr3.a(new nz3((Object) iu5.a(i), (byte) 1)), s73Var.i, (byte) 13));
        s73Var.n = qr3.a(new no3(s73Var.b, s73Var.g, qr3.a(new u59(s73Var.l, (byte) 8)), b));
        c29 a4 = qr3.a(new st8(s73Var.b, s73Var.k));
        c29 c29Var = s73Var.j;
        c29 c29Var2 = s73Var.l;
        c29 c29Var3 = s73Var.m;
        c29 c29Var4 = s73Var.d;
        c29 c29Var5 = s73Var.n;
        iu5 iu5Var = s73Var.i;
        yf4 yf4Var = new yf4();
        yf4Var.a = c29Var;
        yf4Var.b = c29Var2;
        yf4Var.c = c29Var3;
        yf4Var.d = c29Var4;
        yf4Var.e = c29Var5;
        yf4Var.f = a4;
        yf4Var.h = iu5Var;
        c29 a5 = qr3.a(yf4Var);
        s73Var.o = a5;
        s73Var.p = qr3.a(new c5d(s73Var.a, s73Var.j, s73Var.i, qr3.a(new xc9((Object) a5, (byte) 7)), (byte) 5));
        return s73Var;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<vr2> getComponents() {
        ur2 b = vr2.b(zl4.class);
        b.a = LIBRARY_NAME;
        b.a(pg3.a(firebaseSessionsComponent));
        b.f = new dl4((byte) 5);
        b.c(2);
        vr2 b2 = b.b();
        ur2 b3 = vr2.b(cm4.class);
        b3.a = "fire-sessions-component";
        b3.a(pg3.a(appContext));
        b3.a(pg3.a(backgroundDispatcher));
        b3.a(pg3.a(blockingDispatcher));
        b3.a(pg3.a(firebaseApp));
        b3.a(pg3.a(firebaseInstallationsApi));
        b3.a(new pg3(transportFactory, 1, 1));
        b3.f = new dl4((byte) 6);
        return kn2.b(b2, b3.b(), eze.a(LIBRARY_NAME, "3.0.8"));
    }
}
