package com.google.firebase.sessions;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class FirebaseSessionsRegistrar implements ComponentRegistrar {

    @Deprecated
    public static final String LIBRARY_NAME = "fire-sessions";
    private static final nn4 Companion = new nn4();
    private static final n99 appContext = n99.a(Context.class);
    private static final n99 firebaseApp = n99.a(jm4.class);
    private static final n99 firebaseInstallationsApi = n99.a(sm4.class);
    private static final n99 backgroundDispatcher = new n99(xe0.class, g03.class);
    private static final n99 blockingDispatcher = new n99(yl0.class, g03.class);
    private static final n99 transportFactory = n99.a(nfc.class);
    private static final n99 firebaseSessionsComponent = n99.a(jn4.class);

    /* JADX INFO: Access modifiers changed from: private */
    public static final gn4 getComponents$lambda$0(bt2 bt2Var) {
        return (gn4) ((o83) ((jn4) bt2Var.l(firebaseSessionsComponent))).p.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final jn4 getComponents$lambda$1(bt2 bt2Var) {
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
        b69 i = bt2Var.i(transportFactory);
        i.getClass();
        o83 o83Var = new o83();
        o83Var.a = yw5.a((jm4) l4);
        yw5 a = yw5.a((Context) l);
        o83Var.b = a;
        o83Var.c = ps3.a(new yl4((Object) a, (byte) 13));
        o83Var.d = ps3.a(mpd.a);
        o83Var.e = yw5.a((sm4) l5);
        o83Var.f = ps3.a(new pd3(o83Var.a, (byte) 6));
        yw5 a2 = yw5.a((d03) l3);
        o83Var.g = a2;
        byte b = 24;
        o83Var.h = ps3.a(new yt4(o83Var.f, a2, b));
        o83Var.i = yw5.a((d03) l2);
        o83Var.j = ps3.a(new yt4((Object) o83Var.c, (Object) ps3.a(new mo2(o83Var.d, o83Var.e, o83Var.f, o83Var.h, ps3.a(new cn9(o83Var.i, o83Var.d, ps3.a(new vj2((Object) o83Var.b, (Object) o83Var.g, (byte) 29)), false, (byte) 6)), (byte) 9)), (byte) 28));
        z59 a3 = ps3.a(npd.a);
        o83Var.k = a3;
        o83Var.l = ps3.a(new rq4(o83Var.d, a3, b));
        o83Var.m = ps3.a(new mo2(o83Var.a, o83Var.e, o83Var.j, ps3.a(new pv2(yw5.a(i))), o83Var.i, (byte) 13));
        o83Var.n = ps3.a(new lp3((Object) o83Var.b, (Object) o83Var.g, (Object) ps3.a(new a09(o83Var.l, (byte) 11)), (byte) 3));
        z59 a4 = ps3.a(new rq4(o83Var.b, o83Var.k, (byte) 17));
        z59 z59Var = o83Var.j;
        z59 z59Var2 = o83Var.l;
        z59 z59Var3 = o83Var.m;
        z59 z59Var4 = o83Var.d;
        z59 z59Var5 = o83Var.n;
        yw5 yw5Var = o83Var.i;
        hh4 hh4Var = new hh4();
        hh4Var.a = z59Var;
        hh4Var.b = z59Var2;
        hh4Var.c = z59Var3;
        hh4Var.d = z59Var4;
        hh4Var.e = z59Var5;
        hh4Var.f = a4;
        hh4Var.h = yw5Var;
        z59 a5 = ps3.a(hh4Var);
        o83Var.o = a5;
        o83Var.p = ps3.a(new q9d(o83Var.a, o83Var.j, o83Var.i, ps3.a(new s89((Object) a5, (byte) 9))));
        return o83Var;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<qs2> getComponents() {
        ps2 b = qs2.b(gn4.class);
        b.a = LIBRARY_NAME;
        b.a(lh3.a(firebaseSessionsComponent));
        b.f = new lm4((byte) 5);
        b.c(2);
        qs2 b2 = b.b();
        ps2 b3 = qs2.b(jn4.class);
        b3.a = "fire-sessions-component";
        b3.a(lh3.a(appContext));
        b3.a(lh3.a(backgroundDispatcher));
        b3.a(lh3.a(blockingDispatcher));
        b3.a(lh3.a(firebaseApp));
        b3.a(lh3.a(firebaseInstallationsApi));
        b3.a(new lh3(transportFactory, 1, 1));
        b3.f = new lm4((byte) 6);
        return fo2.b(b2, b3.b(), r3f.a(LIBRARY_NAME, "3.0.8"));
    }
}
