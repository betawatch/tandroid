// default package

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class dje {
    public static final ui6 i = new ui6("ClientCastAnalytics", null);
    public static final boolean j = true;
    public final vga a;
    public final yqd b;
    public final ojd c;
    public Long e;
    public tcc g;
    public byte h = 1;
    public final String d = UUID.randomUUID().toString();
    public final ExecutorService f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public dje(Context context, sd4 sd4Var, vga vgaVar, yqd yqdVar, ojd ojdVar) {
        this.a = vgaVar;
        this.b = yqdVar;
        this.c = ojdVar;
    }

    public final void a(final wgf wgfVar, final int i2) {
        this.f.execute(new Runnable() { // from class: vbe
            /* JADX WARN: Removed duplicated region for block: B:13:0x0075  */
            /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                na0 na0Var;
                tcc tccVar;
                ugf n = wgf.n(wgfVar);
                dje djeVar = dje.this;
                String str = djeVar.d;
                n.c();
                wgf.v((wgf) n.b, str);
                n.c();
                wgf.w((wgf) n.b, str);
                Long l = djeVar.e;
                if (l != null) {
                    int longValue = (int) l.longValue();
                    n.c();
                    wgf.x((wgf) n.b, longValue);
                }
                wgf wgfVar2 = (wgf) n.a();
                byte b = djeVar.h;
                int i3 = b - 1;
                na0 na0Var2 = null;
                if (b == 0) {
                    throw null;
                }
                short s = i2;
                if (i3 != 0) {
                    if (i3 == 1) {
                        na0Var = new na0(Integer.valueOf(s - 1), wgfVar2, gt8.a, null);
                    }
                    dje.i.b("analytics event: %s", na0Var2);
                    n4f.h(na0Var2);
                    tccVar = djeVar.g;
                    if (tccVar == null) {
                        tccVar.a(na0Var2, new xob((byte) 27));
                        return;
                    }
                    return;
                }
                na0Var = new na0(Integer.valueOf(s - 1), wgfVar2, gt8.b, null);
                na0Var2 = na0Var;
                dje.i.b("analytics event: %s", na0Var2);
                n4f.h(na0Var2);
                tccVar = djeVar.g;
                if (tccVar == null) {
                }
            }
        });
    }
}
