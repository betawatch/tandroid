// default package

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class rjh {
    public static final ii6 i = new ii6("ClientCastAnalytics", null);
    public static final boolean j = true;
    public final tda a;
    public final nrg b;
    public final hkg c;
    public Long e;
    public ncf g;
    public byte h = 1;
    public final String d = UUID.randomUUID().toString();
    public final ExecutorService f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public rjh(Context context, fd4 fd4Var, tda tdaVar, nrg nrgVar, hkg hkgVar) {
        this.a = tdaVar;
        this.b = nrgVar;
        this.c = hkgVar;
    }

    public final void a(final ghi ghiVar, final int i2) {
        this.f.execute(new Runnable() { // from class: jch
            /* JADX WARN: Removed duplicated region for block: B:13:0x0075  */
            /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                mb0 mb0Var;
                ncf ncfVar;
                ehi n = ghi.n(ghiVar);
                rjh rjhVar = rjh.this;
                String str = rjhVar.d;
                n.c();
                ghi.v((ghi) n.b, str);
                n.c();
                ghi.w((ghi) n.b, str);
                Long l = rjhVar.e;
                if (l != null) {
                    int longValue = (int) l.longValue();
                    n.c();
                    ghi.x((ghi) n.b, longValue);
                }
                ghi ghiVar2 = (ghi) n.a();
                byte b = rjhVar.h;
                int i3 = b - 1;
                mb0 mb0Var2 = null;
                if (b == 0) {
                    throw null;
                }
                short s = i2;
                if (i3 != 0) {
                    if (i3 == 1) {
                        mb0Var = new mb0(Integer.valueOf(s - 1), ghiVar2, xr8.a, null);
                    }
                    rjh.i.b("analytics event: %s", mb0Var2);
                    z6i.h(mb0Var2);
                    ncfVar = rjhVar.g;
                    if (ncfVar == null) {
                        ncfVar.a(mb0Var2, new v8f((byte) 8));
                        return;
                    }
                    return;
                }
                mb0Var = new mb0(Integer.valueOf(s - 1), ghiVar2, xr8.b, null);
                mb0Var2 = mb0Var;
                rjh.i.b("analytics event: %s", mb0Var2);
                z6i.h(mb0Var2);
                ncfVar = rjhVar.g;
                if (ncfVar == null) {
                }
            }
        });
    }
}
