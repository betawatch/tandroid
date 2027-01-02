// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class tbi {
    public static r0h a(ybb ybbVar) {
        oug ougVar = (oug) ih7.c().a(oug.class);
        xzh xzhVar = (xzh) ougVar.a.d(ybbVar);
        Executor executor = (Executor) ougVar.b.a.get();
        qri b = yri.b();
        r0h r0hVar = new r0h(xzhVar, executor);
        s4f s4fVar = new s4f((byte) 4);
        s4fVar.d = xhi.b;
        ubg ubgVar = new ubg((byte) 16, false);
        ubgVar.c = ybbVar.a();
        ubgVar.b = oii.b;
        s4fVar.e = new wni(ubgVar);
        zlg.a(1, new zd1(b, new xy(s4fVar, 1), rii.R4, b.c(), (byte) 5));
        return r0hVar;
    }
}
