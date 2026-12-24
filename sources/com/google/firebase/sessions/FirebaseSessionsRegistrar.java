package com.google.firebase.sessions;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class FirebaseSessionsRegistrar implements ComponentRegistrar {

    @Deprecated
    public static final String LIBRARY_NAME = "fire-sessions";
    private static final ls4 Companion = new ls4();
    private static final ei9 appContext = ei9.a(Context.class);
    private static final ei9 firebaseApp = ei9.a(hr4.class);
    private static final ei9 firebaseInstallationsApi = ei9.a(qr4.class);
    private static final ei9 backgroundDispatcher = new ei9(ig0.class, n23.class);
    private static final ei9 blockingDispatcher = new ei9(pn0.class, n23.class);
    private static final ei9 transportFactory = ei9.a(lqc.class);
    private static final ei9 firebaseSessionsComponent = ei9.a(hs4.class);

    /* JADX INFO: Access modifiers changed from: private */
    public static final es4 getComponents$lambda$0(jv2 jv2Var) {
        return (es4) ((ya3) ((hs4) jv2Var.g(firebaseSessionsComponent))).p.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final hs4 getComponents$lambda$1(jv2 jv2Var) {
        Object g = jv2Var.g(appContext);
        g.getClass();
        Object g2 = jv2Var.g(backgroundDispatcher);
        g2.getClass();
        Object g3 = jv2Var.g(blockingDispatcher);
        g3.getClass();
        Object g4 = jv2Var.g(firebaseApp);
        g4.getClass();
        Object g5 = jv2Var.g(firebaseInstallationsApi);
        g5.getClass();
        ne9 f = jv2Var.f(transportFactory);
        f.getClass();
        ya3 ya3Var = new ya3();
        ya3Var.a = up4.y((hr4) g4);
        up4 y = up4.y((Context) g);
        ya3Var.b = y;
        byte b = 1;
        ya3Var.c = mw3.a(new ac4(y, b));
        ya3Var.d = mw3.a(b2e.a);
        ya3Var.e = up4.y((qr4) g5);
        ya3Var.f = mw3.a(new up4(ya3Var.a, b));
        up4 y2 = up4.y((k23) g3);
        ya3Var.g = y2;
        ya3Var.h = mw3.a(new q59(ya3Var.f, y2));
        ya3Var.i = up4.y((k23) g2);
        ya3Var.j = mw3.a(new ct4(ya3Var.c, mw3.a(new rq2(ya3Var.d, ya3Var.e, ya3Var.f, ya3Var.h, mw3.a(new xh8(ya3Var.i, ya3Var.d, mw3.a(new aj4(ya3Var.b, ya3Var.g, (byte) 2)), false, (byte) 10)), (byte) 11)), (byte) 29));
        le9 a = mw3.a(k2e.a);
        ya3Var.k = a;
        ya3Var.l = mw3.a(new aj4(ya3Var.d, a, (byte) 28));
        ya3Var.m = mw3.a(new rq2(ya3Var.a, ya3Var.e, ya3Var.j, mw3.a(new ac4(up4.y(f), (byte) 0)), ya3Var.i, (byte) 15));
        ya3Var.n = mw3.a(new b73((Object) ya3Var.b, (Object) ya3Var.g, (Object) mw3.a(new r39((Object) ya3Var.l, (byte) 12)), (byte) 8));
        le9 a2 = mw3.a(new q59(ya3Var.b, ya3Var.k));
        le9 le9Var = ya3Var.j;
        le9 le9Var2 = ya3Var.l;
        le9 le9Var3 = ya3Var.m;
        le9 le9Var4 = ya3Var.d;
        le9 le9Var5 = ya3Var.n;
        up4 up4Var = ya3Var.i;
        am4 am4Var = new am4();
        am4Var.a = le9Var;
        am4Var.b = le9Var2;
        am4Var.c = le9Var3;
        am4Var.d = le9Var4;
        am4Var.e = le9Var5;
        am4Var.f = a2;
        am4Var.h = up4Var;
        le9 a3 = mw3.a(am4Var);
        ya3Var.o = a3;
        ya3Var.p = mw3.a(new omd(ya3Var.a, ya3Var.j, ya3Var.i, mw3.a(new zp8(a3, (byte) 18)), (byte) 5));
        return ya3Var;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<yu2> getComponents() {
        xu2 b = yu2.b(es4.class);
        b.a = LIBRARY_NAME;
        b.a(fl3.a(firebaseSessionsComponent));
        b.f = new jr4((byte) 9);
        b.c(2);
        yu2 b2 = b.b();
        xu2 b3 = yu2.b(hs4.class);
        b3.a = "fire-sessions-component";
        b3.a(fl3.a(appContext));
        b3.a(fl3.a(backgroundDispatcher));
        b3.a(fl3.a(blockingDispatcher));
        b3.a(fl3.a(firebaseApp));
        b3.a(fl3.a(firebaseInstallationsApi));
        b3.a(new fl3(transportFactory, 1, 1));
        b3.f = new jr4((byte) 10);
        return kq2.b(b2, b3.b(), xgf.a(LIBRARY_NAME, "3.0.8"));
    }
}
