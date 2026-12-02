// default package

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class qge {
    public static final oh6 i = new oh6("ClientCastAnalytics", null);
    public static final boolean j = true;
    public final zea a;
    public final jod b;
    public final bhd c;
    public Long e;
    public mac g;
    public byte h = 1;
    public final String d = UUID.randomUUID().toString();
    public final ExecutorService f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public qge(Context context, nc4 nc4Var, zea zeaVar, jod jodVar, bhd bhdVar) {
        this.a = zeaVar;
        this.b = jodVar;
        this.c = bhdVar;
    }

    public final void a(final hef hefVar, final int i2) {
        this.f.execute(new Runnable() { // from class: h9e
            /* JADX WARN: Removed duplicated region for block: B:13:0x0075  */
            /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                z90 z90Var;
                mac macVar;
                fef n = hef.n(hefVar);
                qge qgeVar = qge.this;
                String str = qgeVar.d;
                n.c();
                hef.v((hef) n.b, str);
                n.c();
                hef.w((hef) n.b, str);
                Long l = qgeVar.e;
                if (l != null) {
                    int longValue = (int) l.longValue();
                    n.c();
                    hef.x((hef) n.b, longValue);
                }
                hef hefVar2 = (hef) n.a();
                byte b = qgeVar.h;
                int i3 = b - 1;
                z90 z90Var2 = null;
                if (b == 0) {
                    throw null;
                }
                short s = i2;
                if (i3 != 0) {
                    if (i3 == 1) {
                        z90Var = new z90(Integer.valueOf(s - 1), hefVar2, hr8.a, null);
                    }
                    qge.i.b("analytics event: %s", z90Var2);
                    x1f.h(z90Var2);
                    macVar = qgeVar.g;
                    if (macVar == null) {
                        macVar.a(z90Var2, new rmb((byte) 21));
                        return;
                    }
                    return;
                }
                z90Var = new z90(Integer.valueOf(s - 1), hefVar2, hr8.b, null);
                z90Var2 = z90Var;
                qge.i.b("analytics event: %s", z90Var2);
                x1f.h(z90Var2);
                macVar = qgeVar.g;
                if (macVar == null) {
                }
            }
        });
    }
}
