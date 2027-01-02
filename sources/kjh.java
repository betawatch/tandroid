// default package

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class kjh {
    public static final dg6 i = new dg6("ClientCastAnalytics", null);
    public static final boolean j = true;
    public final g9a a;
    public final grg b;
    public final bkg c;
    public Long e;
    public ocf g;
    public byte h = 1;
    public final String d = UUID.randomUUID().toString();
    public final ExecutorService f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public kjh(Context context, mb4 mb4Var, g9a g9aVar, grg grgVar, bkg bkgVar) {
        this.a = g9aVar;
        this.b = grgVar;
        this.c = bkgVar;
    }

    public final void a(final ahi ahiVar, final int i2) {
        this.f.execute(new Runnable() { // from class: cch
            /* JADX WARN: Removed duplicated region for block: B:13:0x0075  */
            /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                lb0 lb0Var;
                ocf ocfVar;
                ygi n = ahi.n(ahiVar);
                kjh kjhVar = kjh.this;
                String str = kjhVar.d;
                n.c();
                ahi.v((ahi) n.b, str);
                n.c();
                ahi.w((ahi) n.b, str);
                Long l = kjhVar.e;
                if (l != null) {
                    int longValue = (int) l.longValue();
                    n.c();
                    ahi.x((ahi) n.b, longValue);
                }
                ahi ahiVar2 = (ahi) n.a();
                byte b = kjhVar.h;
                int i3 = b - 1;
                lb0 lb0Var2 = null;
                if (b == 0) {
                    throw null;
                }
                short s = i2;
                if (i3 != 0) {
                    if (i3 == 1) {
                        lb0Var = new lb0(Integer.valueOf(s - 1), ahiVar2, uo8.a, null);
                    }
                    kjh.i.b("analytics event: %s", lb0Var2);
                    c7i.h(lb0Var2);
                    ocfVar = kjhVar.g;
                    if (ocfVar == null) {
                        ocfVar.a(lb0Var2, new o7f((byte) 10));
                        return;
                    }
                    return;
                }
                lb0Var = new lb0(Integer.valueOf(s - 1), ahiVar2, uo8.b, null);
                lb0Var2 = lb0Var;
                kjh.i.b("analytics event: %s", lb0Var2);
                c7i.h(lb0Var2);
                ocfVar = kjhVar.g;
                if (ocfVar == null) {
                }
            }
        });
    }
}
