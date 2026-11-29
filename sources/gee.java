// default package

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class gee {
    public static final hg6 i = new hg6("ClientCastAnalytics", null);
    public static final boolean j = true;
    public final uca a;
    public final yld b;
    public final red c;
    public Long e;
    public h8c g;
    public byte h = 1;
    public final String d = UUID.randomUUID().toString();
    public final ExecutorService f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public gee(Context context, tb4 tb4Var, uca ucaVar, yld yldVar, red redVar) {
        this.a = ucaVar;
        this.b = yldVar;
        this.c = redVar;
    }

    public final void a(final ybf ybfVar, final int i2) {
        this.f.execute(new Runnable() { // from class: y6e
            /* JADX WARN: Removed duplicated region for block: B:13:0x0075  */
            /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                pa0 pa0Var;
                h8c h8cVar;
                wbf n = ybf.n(ybfVar);
                gee geeVar = gee.this;
                String str = geeVar.d;
                n.c();
                ybf.v((ybf) n.b, str);
                n.c();
                ybf.w((ybf) n.b, str);
                Long l = geeVar.e;
                if (l != null) {
                    int longValue = (int) l.longValue();
                    n.c();
                    ybf.x((ybf) n.b, longValue);
                }
                ybf ybfVar2 = (ybf) n.a();
                byte b = geeVar.h;
                int i3 = b - 1;
                pa0 pa0Var2 = null;
                if (b == 0) {
                    throw null;
                }
                short s = i2;
                if (i3 != 0) {
                    if (i3 == 1) {
                        pa0Var = new pa0(Integer.valueOf(s - 1), ybfVar2, dp8.a, null);
                    }
                    gee.i.b("analytics event: %s", pa0Var2);
                    hze.h(pa0Var2);
                    h8cVar = geeVar.g;
                    if (h8cVar == null) {
                        h8cVar.a(pa0Var2, new okb((byte) 19));
                        return;
                    }
                    return;
                }
                pa0Var = new pa0(Integer.valueOf(s - 1), ybfVar2, dp8.b, null);
                pa0Var2 = pa0Var;
                gee.i.b("analytics event: %s", pa0Var2);
                hze.h(pa0Var2);
                h8cVar = geeVar.g;
                if (h8cVar == null) {
                }
            }
        });
    }
}
