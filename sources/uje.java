// default package

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class uje {
    public static final dk6 i = new dk6("ClientCastAnalytics", null);
    public static final boolean j = true;
    public final tha a;
    public final prd b;
    public final fkd c;
    public Long e;
    public ndc g;
    public byte h = 1;
    public final String d = UUID.randomUUID().toString();
    public final ExecutorService f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public uje(Context context, zd4 zd4Var, tha thaVar, prd prdVar, fkd fkdVar) {
        this.a = thaVar;
        this.b = prdVar;
        this.c = fkdVar;
    }

    public final void a(final nhf nhfVar, final int i2) {
        this.f.execute(new Runnable() { // from class: mce
            /* JADX WARN: Removed duplicated region for block: B:13:0x0075  */
            /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                xa0 xa0Var;
                ndc ndcVar;
                lhf n = nhf.n(nhfVar);
                uje ujeVar = uje.this;
                String str = ujeVar.d;
                n.c();
                nhf.v((nhf) n.b, str);
                n.c();
                nhf.w((nhf) n.b, str);
                Long l = ujeVar.e;
                if (l != null) {
                    int longValue = (int) l.longValue();
                    n.c();
                    nhf.x((nhf) n.b, longValue);
                }
                nhf nhfVar2 = (nhf) n.a();
                byte b = ujeVar.h;
                int i3 = b - 1;
                xa0 xa0Var2 = null;
                if (b == 0) {
                    throw null;
                }
                short s = i2;
                if (i3 != 0) {
                    if (i3 == 1) {
                        xa0Var = new xa0(Integer.valueOf(s - 1), nhfVar2, ju8.a, null);
                    }
                    uje.i.b("analytics event: %s", xa0Var2);
                    f5f.h(xa0Var2);
                    ndcVar = ujeVar.g;
                    if (ndcVar == null) {
                        ndcVar.a(xa0Var2, new xpb((byte) 27));
                        return;
                    }
                    return;
                }
                xa0Var = new xa0(Integer.valueOf(s - 1), nhfVar2, ju8.b, null);
                xa0Var2 = xa0Var;
                uje.i.b("analytics event: %s", xa0Var2);
                f5f.h(xa0Var2);
                ndcVar = ujeVar.g;
                if (ndcVar == null) {
                }
            }
        });
    }
}
