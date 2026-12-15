// default package

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class nle {
    public static final zk6 i = new zk6("ClientCastAnalytics", null);
    public static final boolean j = true;
    public final dja a;
    public final gtd b;
    public final zld c;
    public Long e;
    public hfc g;
    public byte h = 1;
    public final String d = UUID.randomUUID().toString();
    public final ExecutorService f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public nle(Context context, ne4 ne4Var, dja djaVar, gtd gtdVar, zld zldVar) {
        this.a = djaVar;
        this.b = gtdVar;
        this.c = zldVar;
    }

    public final void a(final fjf fjfVar, final int i2) {
        this.f.execute(new Runnable() { // from class: eee
            /* JADX WARN: Removed duplicated region for block: B:13:0x0075  */
            /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                ya0 ya0Var;
                hfc hfcVar;
                djf n = fjf.n(fjfVar);
                nle nleVar = nle.this;
                String str = nleVar.d;
                n.c();
                fjf.v((fjf) n.b, str);
                n.c();
                fjf.w((fjf) n.b, str);
                Long l = nleVar.e;
                if (l != null) {
                    int longValue = (int) l.longValue();
                    n.c();
                    fjf.x((fjf) n.b, longValue);
                }
                fjf fjfVar2 = (fjf) n.a();
                byte b = nleVar.h;
                int i3 = b - 1;
                ya0 ya0Var2 = null;
                if (b == 0) {
                    throw null;
                }
                short s = i2;
                if (i3 != 0) {
                    if (i3 == 1) {
                        ya0Var = new ya0(Integer.valueOf(s - 1), fjfVar2, jv8.a, null);
                    }
                    nle.i.b("analytics event: %s", ya0Var2);
                    z6f.h(ya0Var2);
                    hfcVar = nleVar.g;
                    if (hfcVar == null) {
                        hfcVar.a(ya0Var2, new gfc((byte) 0));
                        return;
                    }
                    return;
                }
                ya0Var = new ya0(Integer.valueOf(s - 1), fjfVar2, jv8.b, null);
                ya0Var2 = ya0Var;
                nle.i.b("analytics event: %s", ya0Var2);
                z6f.h(ya0Var2);
                hfcVar = nleVar.g;
                if (hfcVar == null) {
                }
            }
        });
    }
}
