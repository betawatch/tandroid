// default package

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ohe {
    public static final ii6 i = new ii6("ClientCastAnalytics", null);
    public static final boolean j = true;
    public final nfa a;
    public final ipd b;
    public final zhd c;
    public Long e;
    public ebc g;
    public byte h = 1;
    public final String d = UUID.randomUUID().toString();
    public final ExecutorService f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public ohe(Context context, id4 id4Var, nfa nfaVar, ipd ipdVar, zhd zhdVar) {
        this.a = nfaVar;
        this.b = ipdVar;
        this.c = zhdVar;
    }

    public final void a(final gff gffVar, final int i2) {
        this.f.execute(new Runnable() { // from class: fae
            /* JADX WARN: Removed duplicated region for block: B:13:0x0075  */
            /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                ma0 ma0Var;
                ebc ebcVar;
                eff n = gff.n(gffVar);
                ohe oheVar = ohe.this;
                String str = oheVar.d;
                n.c();
                gff.v((gff) n.b, str);
                n.c();
                gff.w((gff) n.b, str);
                Long l = oheVar.e;
                if (l != null) {
                    int longValue = (int) l.longValue();
                    n.c();
                    gff.x((gff) n.b, longValue);
                }
                gff gffVar2 = (gff) n.a();
                byte b = oheVar.h;
                int i3 = b - 1;
                ma0 ma0Var2 = null;
                if (b == 0) {
                    throw null;
                }
                short s = i2;
                if (i3 != 0) {
                    if (i3 == 1) {
                        ma0Var = new ma0(Integer.valueOf(s - 1), gffVar2, vr8.a, null);
                    }
                    ohe.i.b("analytics event: %s", ma0Var2);
                    u2f.h(ma0Var2);
                    ebcVar = oheVar.g;
                    if (ebcVar == null) {
                        ebcVar.a(ma0Var2, new jnb((byte) 20));
                        return;
                    }
                    return;
                }
                ma0Var = new ma0(Integer.valueOf(s - 1), gffVar2, vr8.b, null);
                ma0Var2 = ma0Var;
                ohe.i.b("analytics event: %s", ma0Var2);
                u2f.h(ma0Var2);
                ebcVar = oheVar.g;
                if (ebcVar == null) {
                }
            }
        });
    }
}
