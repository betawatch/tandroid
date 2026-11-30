// default package

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class mfe {
    public static final rg6 i = new rg6("ClientCastAnalytics", null);
    public static final boolean j = true;
    public final uda a;
    public final end b;
    public final xfd c;
    public Long e;
    public e9c g;
    public byte h = 1;
    public final String d = UUID.randomUUID().toString();
    public final ExecutorService f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public mfe(Context context, sb4 sb4Var, uda udaVar, end endVar, xfd xfdVar) {
        this.a = udaVar;
        this.b = endVar;
        this.c = xfdVar;
    }

    public final void a(final edf edfVar, final int i2) {
        this.f.execute(new Runnable() { // from class: e8e
            /* JADX WARN: Removed duplicated region for block: B:13:0x0075  */
            /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                p90 p90Var;
                e9c e9cVar;
                cdf n = edf.n(edfVar);
                mfe mfeVar = mfe.this;
                String str = mfeVar.d;
                n.c();
                edf.v((edf) n.b, str);
                n.c();
                edf.w((edf) n.b, str);
                Long l = mfeVar.e;
                if (l != null) {
                    int longValue = (int) l.longValue();
                    n.c();
                    edf.x((edf) n.b, longValue);
                }
                edf edfVar2 = (edf) n.a();
                byte b = mfeVar.h;
                int i3 = b - 1;
                p90 p90Var2 = null;
                if (b == 0) {
                    throw null;
                }
                short s = i2;
                if (i3 != 0) {
                    if (i3 == 1) {
                        p90Var = new p90(Integer.valueOf(s - 1), edfVar2, cq8.a, null);
                    }
                    mfe.i.b("analytics event: %s", p90Var2);
                    r0f.h(p90Var2);
                    e9cVar = mfeVar.g;
                    if (e9cVar == null) {
                        e9cVar.a(p90Var2, new llb((byte) 21));
                        return;
                    }
                    return;
                }
                p90Var = new p90(Integer.valueOf(s - 1), edfVar2, cq8.b, null);
                p90Var2 = p90Var;
                mfe.i.b("analytics event: %s", p90Var2);
                r0f.h(p90Var2);
                e9cVar = mfeVar.g;
                if (e9cVar == null) {
                }
            }
        });
    }
}
