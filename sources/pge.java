// default package

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class pge {
    public static final ph6 i = new ph6("ClientCastAnalytics", null);
    public static final boolean j = true;
    public final yea a;
    public final iod b;
    public final ahd c;
    public Long e;
    public jac g;
    public byte h = 1;
    public final String d = UUID.randomUUID().toString();
    public final ExecutorService f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public pge(Context context, oc4 oc4Var, yea yeaVar, iod iodVar, ahd ahdVar) {
        this.a = yeaVar;
        this.b = iodVar;
        this.c = ahdVar;
    }

    public final void a(final gef gefVar, final int i2) {
        this.f.execute(new Runnable() { // from class: g9e
            /* JADX WARN: Removed duplicated region for block: B:13:0x0075  */
            /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                z90 z90Var;
                jac jacVar;
                eef n = gef.n(gefVar);
                pge pgeVar = pge.this;
                String str = pgeVar.d;
                n.c();
                gef.v((gef) n.b, str);
                n.c();
                gef.w((gef) n.b, str);
                Long l = pgeVar.e;
                if (l != null) {
                    int longValue = (int) l.longValue();
                    n.c();
                    gef.x((gef) n.b, longValue);
                }
                gef gefVar2 = (gef) n.a();
                byte b = pgeVar.h;
                int i3 = b - 1;
                z90 z90Var2 = null;
                if (b == 0) {
                    throw null;
                }
                short s = i2;
                if (i3 != 0) {
                    if (i3 == 1) {
                        z90Var = new z90(Integer.valueOf(s - 1), gefVar2, gr8.a, null);
                    }
                    pge.i.b("analytics event: %s", z90Var2);
                    w1f.h(z90Var2);
                    jacVar = pgeVar.g;
                    if (jacVar == null) {
                        jacVar.a(z90Var2, new qmb((byte) 21));
                        return;
                    }
                    return;
                }
                z90Var = new z90(Integer.valueOf(s - 1), gefVar2, gr8.b, null);
                z90Var2 = z90Var;
                pge.i.b("analytics event: %s", z90Var2);
                w1f.h(z90Var2);
                jacVar = pgeVar.g;
                if (jacVar == null) {
                }
            }
        });
    }
}
