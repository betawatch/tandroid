// default package

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class mxe {
    public static final pr6 i = new pr6("ClientCastAnalytics", null);
    public static final boolean j = true;
    public final xra a;
    public final g5e b;
    public final byd c;
    public Long e;
    public epc g;
    public byte h = 1;
    public final String d = UUID.randomUUID().toString();
    public final ExecutorService f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public mxe(Context context, fj4 fj4Var, xra xraVar, g5e g5eVar, byd bydVar) {
        this.a = xraVar;
        this.b = g5eVar;
        this.c = bydVar;
    }

    public final void a(final dvf dvfVar, final int i2) {
        this.f.execute(new Runnable() { // from class: eqe
            /* JADX WARN: Removed duplicated region for block: B:13:0x0075  */
            /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                jc0 jc0Var;
                epc epcVar;
                bvf n = dvf.n(dvfVar);
                mxe mxeVar = mxe.this;
                String str = mxeVar.d;
                n.c();
                dvf.v((dvf) n.b, str);
                n.c();
                dvf.w((dvf) n.b, str);
                Long l = mxeVar.e;
                if (l != null) {
                    int longValue = (int) l.longValue();
                    n.c();
                    dvf.x((dvf) n.b, longValue);
                }
                dvf dvfVar2 = (dvf) n.a();
                byte b = mxeVar.h;
                int i3 = b - 1;
                jc0 jc0Var2 = null;
                if (b == 0) {
                    throw null;
                }
                short s = i2;
                if (i3 != 0) {
                    if (i3 == 1) {
                        jc0Var = new jc0(Integer.valueOf(s - 1), dvfVar2, v29.a, null);
                    }
                    mxe.i.b("analytics event: %s", jc0Var2);
                    rjf.h(jc0Var2);
                    epcVar = mxeVar.g;
                    if (epcVar == null) {
                        epcVar.a(jc0Var2, new qac((byte) 10));
                        return;
                    }
                    return;
                }
                jc0Var = new jc0(Integer.valueOf(s - 1), dvfVar2, v29.b, null);
                jc0Var2 = jc0Var;
                mxe.i.b("analytics event: %s", jc0Var2);
                rjf.h(jc0Var2);
                epcVar = mxeVar.g;
                if (epcVar == null) {
                }
            }
        });
    }
}
