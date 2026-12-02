// default package

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class phe {
    public static final ji6 i = new ji6("ClientCastAnalytics", null);
    public static final boolean j = true;
    public final ofa a;
    public final jpd b;
    public final aid c;
    public Long e;
    public fbc g;
    public byte h = 1;
    public final String d = UUID.randomUUID().toString();
    public final ExecutorService f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public phe(Context context, jd4 jd4Var, ofa ofaVar, jpd jpdVar, aid aidVar) {
        this.a = ofaVar;
        this.b = jpdVar;
        this.c = aidVar;
    }

    public final void a(final hff hffVar, final int i2) {
        this.f.execute(new Runnable() { // from class: gae
            /* JADX WARN: Removed duplicated region for block: B:13:0x0075  */
            /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                ma0 ma0Var;
                fbc fbcVar;
                fff n = hff.n(hffVar);
                phe pheVar = phe.this;
                String str = pheVar.d;
                n.c();
                hff.v((hff) n.b, str);
                n.c();
                hff.w((hff) n.b, str);
                Long l = pheVar.e;
                if (l != null) {
                    int longValue = (int) l.longValue();
                    n.c();
                    hff.x((hff) n.b, longValue);
                }
                hff hffVar2 = (hff) n.a();
                byte b = pheVar.h;
                int i3 = b - 1;
                ma0 ma0Var2 = null;
                if (b == 0) {
                    throw null;
                }
                short s = i2;
                if (i3 != 0) {
                    if (i3 == 1) {
                        ma0Var = new ma0(Integer.valueOf(s - 1), hffVar2, wr8.a, null);
                    }
                    phe.i.b("analytics event: %s", ma0Var2);
                    v2f.h(ma0Var2);
                    fbcVar = pheVar.g;
                    if (fbcVar == null) {
                        fbcVar.a(ma0Var2, new knb((byte) 20));
                        return;
                    }
                    return;
                }
                ma0Var = new ma0(Integer.valueOf(s - 1), hffVar2, wr8.b, null);
                ma0Var2 = ma0Var;
                phe.i.b("analytics event: %s", ma0Var2);
                v2f.h(ma0Var2);
                fbcVar = pheVar.g;
                if (fbcVar == null) {
                }
            }
        });
    }
}
