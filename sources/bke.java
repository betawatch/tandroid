// default package

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class bke {
    public static final ek6 i = new ek6("ClientCastAnalytics", null);
    public static final boolean j = true;
    public final bia a;
    public final vrd b;
    public final nkd c;
    public Long e;
    public tdc g;
    public byte h = 1;
    public final String d = UUID.randomUUID().toString();
    public final ExecutorService f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public bke(Context context, ae4 ae4Var, bia biaVar, vrd vrdVar, nkd nkdVar) {
        this.a = biaVar;
        this.b = vrdVar;
        this.c = nkdVar;
    }

    public final void a(final vhf vhfVar, final int i2) {
        this.f.execute(new Runnable() { // from class: tce
            /* JADX WARN: Removed duplicated region for block: B:13:0x0075  */
            /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                xa0 xa0Var;
                tdc tdcVar;
                thf n = vhf.n(vhfVar);
                bke bkeVar = bke.this;
                String str = bkeVar.d;
                n.c();
                vhf.v((vhf) n.b, str);
                n.c();
                vhf.w((vhf) n.b, str);
                Long l = bkeVar.e;
                if (l != null) {
                    int longValue = (int) l.longValue();
                    n.c();
                    vhf.x((vhf) n.b, longValue);
                }
                vhf vhfVar2 = (vhf) n.a();
                byte b = bkeVar.h;
                int i3 = b - 1;
                xa0 xa0Var2 = null;
                if (b == 0) {
                    throw null;
                }
                short s = i2;
                if (i3 != 0) {
                    if (i3 == 1) {
                        xa0Var = new xa0(Integer.valueOf(s - 1), vhfVar2, su8.a, null);
                    }
                    bke.i.b("analytics event: %s", xa0Var2);
                    o5f.h(xa0Var2);
                    tdcVar = bkeVar.g;
                    if (tdcVar == null) {
                        tdcVar.a(xa0Var2, new bqb((byte) 26));
                        return;
                    }
                    return;
                }
                xa0Var = new xa0(Integer.valueOf(s - 1), vhfVar2, su8.b, null);
                xa0Var2 = xa0Var;
                bke.i.b("analytics event: %s", xa0Var2);
                o5f.h(xa0Var2);
                tdcVar = bkeVar.g;
                if (tdcVar == null) {
                }
            }
        });
    }
}
