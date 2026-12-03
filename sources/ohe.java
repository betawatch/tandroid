// default package

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class ohe {
    public static final ki6 i = new ki6("ClientCastAnalytics", null);
    public static final boolean j = true;
    public final ofa a;
    public final ipd b;
    public final zhd c;
    public Long e;
    public fbc g;
    public byte h = 1;
    public final String d = UUID.randomUUID().toString();
    public final ExecutorService f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public ohe(Context context, jd4 jd4Var, ofa ofaVar, ipd ipdVar, zhd zhdVar) {
        this.a = ofaVar;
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
                na0 na0Var;
                fbc fbcVar;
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
                na0 na0Var2 = null;
                if (b == 0) {
                    throw null;
                }
                short s = i2;
                if (i3 != 0) {
                    if (i3 == 1) {
                        na0Var = new na0(Integer.valueOf(s - 1), gffVar2, wr8.a, null);
                    }
                    ohe.i.b("analytics event: %s", na0Var2);
                    u2f.h(na0Var2);
                    fbcVar = oheVar.g;
                    if (fbcVar == null) {
                        fbcVar.a(na0Var2, new knb((byte) 20));
                        return;
                    }
                    return;
                }
                na0Var = new na0(Integer.valueOf(s - 1), gffVar2, wr8.b, null);
                na0Var2 = na0Var;
                ohe.i.b("analytics event: %s", na0Var2);
                u2f.h(na0Var2);
                fbcVar = oheVar.g;
                if (fbcVar == null) {
                }
            }
        });
    }
}
