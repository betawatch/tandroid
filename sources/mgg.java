// default package

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class mgg {
    public static final jr6 i = new jr6("ClientCastAnalytics", null);
    public static final boolean j = true;
    public final qra a;
    public final hof b;
    public final chf c;
    public Long e;
    public f8e g;
    public byte h = 1;
    public final String d = UUID.randomUUID().toString();
    public final ExecutorService f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public mgg(Context context, zi4 zi4Var, qra qraVar, hof hofVar, chf chfVar) {
        this.a = qraVar;
        this.b = hofVar;
        this.c = chfVar;
    }

    public final void a(final deh dehVar, final int i2) {
        this.f.execute(new Runnable() { // from class: f9g
            /* JADX WARN: Removed duplicated region for block: B:13:0x0075  */
            /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                hc0 hc0Var;
                f8e f8eVar;
                beh n = deh.n(dehVar);
                mgg mggVar = mgg.this;
                String str = mggVar.d;
                n.c();
                deh.v((deh) n.b, str);
                n.c();
                deh.w((deh) n.b, str);
                Long l = mggVar.e;
                if (l != null) {
                    int longValue = (int) l.longValue();
                    n.c();
                    deh.x((deh) n.b, longValue);
                }
                deh dehVar2 = (deh) n.a();
                byte b = mggVar.h;
                int i3 = b - 1;
                hc0 hc0Var2 = null;
                if (b == 0) {
                    throw null;
                }
                short s = i2;
                if (i3 != 0) {
                    if (i3 == 1) {
                        hc0Var = new hc0(Integer.valueOf(s - 1), dehVar2, q29.a, null);
                    }
                    mgg.i.b("analytics event: %s", hc0Var2);
                    t2h.h(hc0Var2);
                    f8eVar = mggVar.g;
                    if (f8eVar == null) {
                        f8eVar.a(hc0Var2, new mvd((byte) 8));
                        return;
                    }
                    return;
                }
                hc0Var = new hc0(Integer.valueOf(s - 1), dehVar2, q29.b, null);
                hc0Var2 = hc0Var;
                mgg.i.b("analytics event: %s", hc0Var2);
                t2h.h(hc0Var2);
                f8eVar = mggVar.g;
                if (f8eVar == null) {
                }
            }
        });
    }
}
