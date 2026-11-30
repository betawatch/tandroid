// default package

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class tde {
    public static final mf6 i = new mf6("ClientCastAnalytics", null);
    public static final boolean j = true;
    public final oca a;
    public final mld b;
    public final fed c;
    public Long e;
    public x7c g;
    public byte h = 1;
    public final String d = UUID.randomUUID().toString();
    public final ExecutorService f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public tde(Context context, mb4 mb4Var, oca ocaVar, mld mldVar, fed fedVar) {
        this.a = ocaVar;
        this.b = mldVar;
        this.c = fedVar;
    }

    public final void a(final mbf mbfVar, final int i2) {
        this.f.execute(new Runnable() { // from class: k6e
            /* JADX WARN: Removed duplicated region for block: B:13:0x0075  */
            /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                p90 p90Var;
                x7c x7cVar;
                kbf n = mbf.n(mbfVar);
                tde tdeVar = tde.this;
                String str = tdeVar.d;
                n.c();
                mbf.v((mbf) n.b, str);
                n.c();
                mbf.w((mbf) n.b, str);
                Long l = tdeVar.e;
                if (l != null) {
                    int longValue = (int) l.longValue();
                    n.c();
                    mbf.x((mbf) n.b, longValue);
                }
                mbf mbfVar2 = (mbf) n.a();
                byte b = tdeVar.h;
                int i3 = b - 1;
                p90 p90Var2 = null;
                if (b == 0) {
                    throw null;
                }
                short s = i2;
                if (i3 != 0) {
                    if (i3 == 1) {
                        p90Var = new p90(Integer.valueOf(s - 1), mbfVar2, uo8.a, null);
                    }
                    tde.i.b("analytics event: %s", p90Var2);
                    vye.h(p90Var2);
                    x7cVar = tdeVar.g;
                    if (x7cVar == null) {
                        x7cVar.a(p90Var2, new wtb((byte) 10));
                        return;
                    }
                    return;
                }
                p90Var = new p90(Integer.valueOf(s - 1), mbfVar2, uo8.b, null);
                p90Var2 = p90Var;
                tde.i.b("analytics event: %s", p90Var2);
                vye.h(p90Var2);
                x7cVar = tdeVar.g;
                if (x7cVar == null) {
                }
            }
        });
    }
}
