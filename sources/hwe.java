// default package

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class hwe {
    public static final jq6 i = new jq6("ClientCastAnalytics", null);
    public static final boolean j = true;
    public final gra a;
    public final a4e b;
    public final wwd c;
    public Long e;
    public hoc g;
    public byte h = 1;
    public final String d = UUID.randomUUID().toString();
    public final ExecutorService f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public hwe(Context context, di4 di4Var, gra graVar, a4e a4eVar, wwd wwdVar) {
        this.a = graVar;
        this.b = a4eVar;
        this.c = wwdVar;
    }

    public final void a(final ztf ztfVar, final int i2) {
        this.f.execute(new Runnable() { // from class: yoe
            /* JADX WARN: Removed duplicated region for block: B:13:0x0075  */
            /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                jb0 jb0Var;
                hoc hocVar;
                xtf n = ztf.n(ztfVar);
                hwe hweVar = hwe.this;
                String str = hweVar.d;
                n.c();
                ztf.v((ztf) n.b, str);
                n.c();
                ztf.w((ztf) n.b, str);
                Long l = hweVar.e;
                if (l != null) {
                    int longValue = (int) l.longValue();
                    n.c();
                    ztf.x((ztf) n.b, longValue);
                }
                ztf ztfVar2 = (ztf) n.a();
                byte b = hweVar.h;
                int i3 = b - 1;
                jb0 jb0Var2 = null;
                if (b == 0) {
                    throw null;
                }
                short s = i2;
                if (i3 != 0) {
                    if (i3 == 1) {
                        jb0Var = new jb0(Integer.valueOf(s - 1), ztfVar2, i29.a, null);
                    }
                    hwe.i.b("analytics event: %s", jb0Var2);
                    mif.h(jb0Var2);
                    hocVar = hweVar.g;
                    if (hocVar == null) {
                        hocVar.a(jb0Var2, new nhc((byte) 7));
                        return;
                    }
                    return;
                }
                jb0Var = new jb0(Integer.valueOf(s - 1), ztfVar2, i29.b, null);
                jb0Var2 = jb0Var;
                hwe.i.b("analytics event: %s", jb0Var2);
                mif.h(jb0Var2);
                hocVar = hweVar.g;
                if (hocVar == null) {
                }
            }
        });
    }
}
