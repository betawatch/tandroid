// default package

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class bme {
    public static final el6 i = new el6("ClientCastAnalytics", null);
    public static final boolean j = true;
    public final jja a;
    public final utd b;
    public final mmd c;
    public Long e;
    public sfc g;
    public byte h = 1;
    public final String d = UUID.randomUUID().toString();
    public final ExecutorService f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public bme(Context context, qe4 qe4Var, jja jjaVar, utd utdVar, mmd mmdVar) {
        this.a = jjaVar;
        this.b = utdVar;
        this.c = mmdVar;
    }

    public final void a(final tjf tjfVar, final int i2) {
        this.f.execute(new Runnable() { // from class: see
            /* JADX WARN: Removed duplicated region for block: B:13:0x0075  */
            /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                ya0 ya0Var;
                sfc sfcVar;
                rjf n = tjf.n(tjfVar);
                bme bmeVar = bme.this;
                String str = bmeVar.d;
                n.c();
                tjf.v((tjf) n.b, str);
                n.c();
                tjf.w((tjf) n.b, str);
                Long l = bmeVar.e;
                if (l != null) {
                    int longValue = (int) l.longValue();
                    n.c();
                    tjf.x((tjf) n.b, longValue);
                }
                tjf tjfVar2 = (tjf) n.a();
                byte b = bmeVar.h;
                int i3 = b - 1;
                ya0 ya0Var2 = null;
                if (b == 0) {
                    throw null;
                }
                short s = i2;
                if (i3 != 0) {
                    if (i3 == 1) {
                        ya0Var = new ya0(Integer.valueOf(s - 1), tjfVar2, pv8.a, null);
                    }
                    bme.i.b("analytics event: %s", ya0Var2);
                    n7f.h(ya0Var2);
                    sfcVar = bmeVar.g;
                    if (sfcVar == null) {
                        sfcVar.a(ya0Var2, new rfc((byte) 0));
                        return;
                    }
                    return;
                }
                ya0Var = new ya0(Integer.valueOf(s - 1), tjfVar2, pv8.b, null);
                ya0Var2 = ya0Var;
                bme.i.b("analytics event: %s", ya0Var2);
                n7f.h(ya0Var2);
                sfcVar = bmeVar.g;
                if (sfcVar == null) {
                }
            }
        });
    }
}
