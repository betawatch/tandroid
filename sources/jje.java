// default package

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class jje {
    public static final zi6 i = new zi6("ClientCastAnalytics", null);
    public static final boolean j = true;
    public final gha a;
    public final drd b;
    public final ujd c;
    public Long e;
    public zcc g;
    public byte h = 1;
    public final String d = UUID.randomUUID().toString();
    public final ExecutorService f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public jje(Context context, wd4 wd4Var, gha ghaVar, drd drdVar, ujd ujdVar) {
        this.a = ghaVar;
        this.b = drdVar;
        this.c = ujdVar;
    }

    public final void a(final chf chfVar, final int i2) {
        this.f.execute(new Runnable() { // from class: ace
            /* JADX WARN: Removed duplicated region for block: B:13:0x0075  */
            /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                sa0 sa0Var;
                zcc zccVar;
                ahf n = chf.n(chfVar);
                jje jjeVar = jje.this;
                String str = jjeVar.d;
                n.c();
                chf.v((chf) n.b, str);
                n.c();
                chf.w((chf) n.b, str);
                Long l = jjeVar.e;
                if (l != null) {
                    int longValue = (int) l.longValue();
                    n.c();
                    chf.x((chf) n.b, longValue);
                }
                chf chfVar2 = (chf) n.a();
                byte b = jjeVar.h;
                int i3 = b - 1;
                sa0 sa0Var2 = null;
                if (b == 0) {
                    throw null;
                }
                short s = i2;
                if (i3 != 0) {
                    if (i3 == 1) {
                        sa0Var = new sa0(Integer.valueOf(s - 1), chfVar2, mt8.a, null);
                    }
                    jje.i.b("analytics event: %s", sa0Var2);
                    r4f.h(sa0Var2);
                    zccVar = jjeVar.g;
                    if (zccVar == null) {
                        zccVar.a(sa0Var2, new fpb((byte) 26));
                        return;
                    }
                    return;
                }
                sa0Var = new sa0(Integer.valueOf(s - 1), chfVar2, mt8.b, null);
                sa0Var2 = sa0Var;
                jje.i.b("analytics event: %s", sa0Var2);
                r4f.h(sa0Var2);
                zccVar = jjeVar.g;
                if (zccVar == null) {
                }
            }
        });
    }
}
