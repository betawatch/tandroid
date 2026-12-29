// default package

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class dch {
    public static final zl6 i = new zl6("ClientCastAnalytics", null);
    public static final boolean j = true;
    public final bka a;
    public final xjg b;
    public final scg c;
    public Long e;
    public g4f g;
    public byte h = 1;
    public final String d = UUID.randomUUID().toString();
    public final ExecutorService f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public dch(Context context, if4 if4Var, bka bkaVar, xjg xjgVar, scg scgVar) {
        this.a = bkaVar;
        this.b = xjgVar;
        this.c = scgVar;
    }

    public final void a(final u9i u9iVar, final int i2) {
        this.f.execute(new Runnable() { // from class: v4h
            /* JADX WARN: Removed duplicated region for block: B:13:0x0075  */
            /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                rb0 rb0Var;
                g4f g4fVar;
                s9i n = u9i.n(u9iVar);
                dch dchVar = dch.this;
                String str = dchVar.d;
                n.c();
                u9i.v((u9i) n.b, str);
                n.c();
                u9i.w((u9i) n.b, str);
                Long l = dchVar.e;
                if (l != null) {
                    int longValue = (int) l.longValue();
                    n.c();
                    u9i.x((u9i) n.b, longValue);
                }
                u9i u9iVar2 = (u9i) n.a();
                byte b = dchVar.h;
                int i3 = b - 1;
                rb0 rb0Var2 = null;
                if (b == 0) {
                    throw null;
                }
                short s = i2;
                if (i3 != 0) {
                    if (i3 == 1) {
                        rb0Var = new rb0(Integer.valueOf(s - 1), u9iVar2, ww8.a, null);
                    }
                    dch.i.b("analytics event: %s", rb0Var2);
                    ryh.h(rb0Var2);
                    g4fVar = dchVar.g;
                    if (g4fVar == null) {
                        g4fVar.a(rb0Var2, new cze((byte) 10));
                        return;
                    }
                    return;
                }
                rb0Var = new rb0(Integer.valueOf(s - 1), u9iVar2, ww8.b, null);
                rb0Var2 = rb0Var;
                dch.i.b("analytics event: %s", rb0Var2);
                ryh.h(rb0Var2);
                g4fVar = dchVar.g;
                if (g4fVar == null) {
                }
            }
        });
    }
}
