package com.google.firebase.sessions;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class FirebaseSessionsRegistrar implements ComponentRegistrar {

    @Deprecated
    public static final String LIBRARY_NAME = "fire-sessions";
    private static final mn4 Companion = new mn4();
    private static final m99 appContext = m99.a(Context.class);
    private static final m99 firebaseApp = m99.a(im4.class);
    private static final m99 firebaseInstallationsApi = m99.a(rm4.class);
    private static final m99 backgroundDispatcher = new m99(xe0.class, g03.class);
    private static final m99 blockingDispatcher = new m99(yl0.class, g03.class);
    private static final m99 transportFactory = m99.a(lfc.class);
    private static final m99 firebaseSessionsComponent = m99.a(in4.class);

    /* JADX INFO: Access modifiers changed from: private */
    public static final fn4 getComponents$lambda$0(bt2 bt2Var) {
        return (fn4) ((o83) ((in4) bt2Var.l(firebaseSessionsComponent))).p.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final in4 getComponents$lambda$1(bt2 bt2Var) {
        Object l = bt2Var.l(appContext);
        l.getClass();
        Object l2 = bt2Var.l(backgroundDispatcher);
        l2.getClass();
        Object l3 = bt2Var.l(blockingDispatcher);
        l3.getClass();
        Object l4 = bt2Var.l(firebaseApp);
        l4.getClass();
        Object l5 = bt2Var.l(firebaseInstallationsApi);
        l5.getClass();
        a69 i = bt2Var.i(transportFactory);
        i.getClass();
        o83 o83Var = new o83();
        o83Var.a = xw5.a((im4) l4);
        xw5 a = xw5.a((Context) l);
        o83Var.b = a;
        o83Var.c = os3.a(new xl4((Object) a, (byte) 13));
        o83Var.d = os3.a(kpd.a);
        o83Var.e = xw5.a((rm4) l5);
        o83Var.f = os3.a(new pd3(o83Var.a, (byte) 6));
        xw5 a2 = xw5.a((d03) l3);
        o83Var.g = a2;
        byte b = 24;
        o83Var.h = os3.a(new xt4(o83Var.f, a2, b));
        o83Var.i = xw5.a((d03) l2);
        o83Var.j = os3.a(new xt4((Object) o83Var.c, (Object) os3.a(new mo2(o83Var.d, o83Var.e, o83Var.f, o83Var.h, os3.a(new bn9(o83Var.i, o83Var.d, os3.a(new vj2((Object) o83Var.b, (Object) o83Var.g, (byte) 29)), false, (byte) 6)), (byte) 9)), (byte) 28));
        y59 a3 = os3.a(lpd.a);
        o83Var.k = a3;
        o83Var.l = os3.a(new qq4(o83Var.d, a3, b));
        o83Var.m = os3.a(new mo2(o83Var.a, o83Var.e, o83Var.j, os3.a(new pv2(xw5.a(i))), o83Var.i, (byte) 13));
        o83Var.n = os3.a(new lp3((Object) o83Var.b, (Object) o83Var.g, (Object) os3.a(new zz8(o83Var.l, (byte) 11)), (byte) 3));
        y59 a4 = os3.a(new qq4(o83Var.b, o83Var.k, (byte) 17));
        y59 y59Var = o83Var.j;
        y59 y59Var2 = o83Var.l;
        y59 y59Var3 = o83Var.m;
        y59 y59Var4 = o83Var.d;
        y59 y59Var5 = o83Var.n;
        xw5 xw5Var = o83Var.i;
        gh4 gh4Var = new gh4();
        gh4Var.a = y59Var;
        gh4Var.b = y59Var2;
        gh4Var.c = y59Var3;
        gh4Var.d = y59Var4;
        gh4Var.e = y59Var5;
        gh4Var.f = a4;
        gh4Var.h = xw5Var;
        y59 a5 = os3.a(gh4Var);
        o83Var.o = a5;
        o83Var.p = os3.a(new o9d(o83Var.a, o83Var.j, o83Var.i, os3.a(new r89((Object) a5, (byte) 9))));
        return o83Var;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<qs2> getComponents() {
        ps2 b = qs2.b(fn4.class);
        b.a = LIBRARY_NAME;
        b.a(lh3.a(firebaseSessionsComponent));
        b.f = new km4((byte) 5);
        b.c(2);
        qs2 b2 = b.b();
        ps2 b3 = qs2.b(in4.class);
        b3.a = "fire-sessions-component";
        b3.a(lh3.a(appContext));
        b3.a(lh3.a(backgroundDispatcher));
        b3.a(lh3.a(blockingDispatcher));
        b3.a(lh3.a(firebaseApp));
        b3.a(lh3.a(firebaseInstallationsApi));
        b3.a(new lh3(transportFactory, 1, 1));
        b3.f = new km4((byte) 6);
        return fo2.b(b2, b3.b(), p3f.a(LIBRARY_NAME, "3.0.8"));
    }
}
