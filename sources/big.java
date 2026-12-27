// default package

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class big {
    public static final lr6 i = new lr6("ClientCastAnalytics", null);
    public static final boolean j = true;
    public final psa a;
    public final wpf b;
    public final rif c;
    public Long e;
    public r9e g;
    public byte h = 1;
    public final String d = UUID.randomUUID().toString();
    public final ExecutorService f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public big(Context context, aj4 aj4Var, psa psaVar, wpf wpfVar, rif rifVar) {
        this.a = psaVar;
        this.b = wpfVar;
        this.c = rifVar;
    }

    public final void a(final sfh sfhVar, final int i2) {
        this.f.execute(new Runnable() { // from class: tag
            /* JADX WARN: Removed duplicated region for block: B:13:0x0075  */
            /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                hc0 hc0Var;
                r9e r9eVar;
                qfh n = sfh.n(sfhVar);
                big bigVar = big.this;
                String str = bigVar.d;
                n.c();
                sfh.v((sfh) n.b, str);
                n.c();
                sfh.w((sfh) n.b, str);
                Long l = bigVar.e;
                if (l != null) {
                    int longValue = (int) l.longValue();
                    n.c();
                    sfh.x((sfh) n.b, longValue);
                }
                sfh sfhVar2 = (sfh) n.a();
                byte b = bigVar.h;
                int i3 = b - 1;
                hc0 hc0Var2 = null;
                if (b == 0) {
                    throw null;
                }
                short s = i2;
                if (i3 != 0) {
                    if (i3 == 1) {
                        hc0Var = new hc0(Integer.valueOf(s - 1), sfhVar2, q39.a, null);
                    }
                    big.i.b("analytics event: %s", hc0Var2);
                    g4h.h(hc0Var2);
                    r9eVar = bigVar.g;
                    if (r9eVar == null) {
                        r9eVar.a(hc0Var2, new zwd((byte) 8));
                        return;
                    }
                    return;
                }
                hc0Var = new hc0(Integer.valueOf(s - 1), sfhVar2, q39.b, null);
                hc0Var2 = hc0Var;
                big.i.b("analytics event: %s", hc0Var2);
                g4h.h(hc0Var2);
                r9eVar = bigVar.g;
                if (r9eVar == null) {
                }
            }
        });
    }
}
