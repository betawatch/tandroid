// default package

import android.content.Context;
import android.media.metrics.LogSessionId;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ng3 {
    public final Context a;
    public final uv2 b;
    public final m5e c;
    public final tfh d;
    public final oj3 e;
    public final kg3 f;
    public final up9 g;
    public final qr8 h;
    public final iq2 i;
    public final tzb j;
    public final LogSessionId k;
    public final boolean l;
    public final jb5 m;
    public final String n;
    public final qe4 o = new qe4();
    public final jb5 p = new jb5(this);
    public u5e q;

    public ng3(Context context, uv2 uv2Var, m5e m5eVar, tfh tfhVar, oj3 oj3Var, kg3 kg3Var, up9 up9Var, qr8 qr8Var, iq2 iq2Var, tzb tzbVar, LogSessionId logSessionId, boolean z, jb5 jb5Var, String str) {
        this.a = context;
        this.b = uv2Var;
        this.c = m5eVar;
        this.d = tfhVar;
        this.e = oj3Var;
        this.f = kg3Var;
        this.g = up9Var;
        this.h = qr8Var;
        this.i = iq2Var;
        this.j = tzbVar;
        this.k = logSessionId;
        this.m = jb5Var;
        this.n = str;
        this.l = z;
    }

    public final void a() {
        u5e u5eVar = this.q;
        if (u5eVar != null) {
            synchronized (u5eVar.s) {
                if (u5eVar.B) {
                    return;
                }
                u5eVar.e();
                u5eVar.i.d(null, 4, 1, 0).b();
                u5eVar.o.b();
                u5eVar.o.d();
                RuntimeException runtimeException = u5eVar.y;
                if (runtimeException != null) {
                    throw runtimeException;
                }
            }
        }
    }

    public final int b(x50 x50Var) {
        int i;
        u5e u5eVar = this.q;
        if (u5eVar == null) {
            return 0;
        }
        synchronized (u5eVar.q) {
            i = u5eVar.z;
            if (i == 2) {
                x50Var.a = u5eVar.A;
            }
        }
        return i;
    }
}
