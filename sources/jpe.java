// default package

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class jpe {
    public static final ql6 i = new ql6("ClientCastAnalytics", null);
    public static final boolean j = true;
    public final fla a;
    public final dxd b;
    public final upd c;
    public Long e;
    public hic g;
    public byte h = 1;
    public final String d = UUID.randomUUID().toString();
    public final ExecutorService f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public jpe(Context context, ne4 ne4Var, fla flaVar, dxd dxdVar, upd updVar) {
        this.a = flaVar;
        this.b = dxdVar;
        this.c = updVar;
    }

    public final void a(final bnf bnfVar, final int i2) {
        this.f.execute(new Runnable() { // from class: bie
            /* JADX WARN: Removed duplicated region for block: B:13:0x0075  */
            /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                ya0 ya0Var;
                hic hicVar;
                zmf n = bnf.n(bnfVar);
                jpe jpeVar = jpe.this;
                String str = jpeVar.d;
                n.c();
                bnf.v((bnf) n.b, str);
                n.c();
                bnf.w((bnf) n.b, str);
                Long l = jpeVar.e;
                if (l != null) {
                    int longValue = (int) l.longValue();
                    n.c();
                    bnf.x((bnf) n.b, longValue);
                }
                bnf bnfVar2 = (bnf) n.a();
                byte b = jpeVar.h;
                int i3 = b - 1;
                ya0 ya0Var2 = null;
                if (b == 0) {
                    throw null;
                }
                short s = i2;
                if (i3 != 0) {
                    if (i3 == 1) {
                        ya0Var = new ya0(Integer.valueOf(s - 1), bnfVar2, fx8.a, null);
                    }
                    jpe.i.b("analytics event: %s", ya0Var2);
                    raf.h(ya0Var2);
                    hicVar = jpeVar.g;
                    if (hicVar == null) {
                        hicVar.a(ya0Var2, new gic((byte) 0));
                        return;
                    }
                    return;
                }
                ya0Var = new ya0(Integer.valueOf(s - 1), bnfVar2, fx8.b, null);
                ya0Var2 = ya0Var;
                jpe.i.b("analytics event: %s", ya0Var2);
                raf.h(ya0Var2);
                hicVar = jpeVar.g;
                if (hicVar == null) {
                }
            }
        });
    }
}
