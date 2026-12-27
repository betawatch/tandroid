// default package

import android.os.Handler;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class bw8 implements m4e {
    public final t9a a;
    public final si4 b = new si4((byte) 5, false);
    public final at7 c = new at7();
    public long d = -9223372036854775807L;
    public final /* synthetic */ cw8 e;

    public bw8(cw8 cw8Var, s63 s63Var) {
        this.e = cw8Var;
        this.a = new t9a(s63Var, null, null);
    }

    @Override // m4e
    public final void a(long j, int i, int i2, int i3, l4e l4eVar) {
        long j2;
        long j3;
        this.a.a(j, i, i2, i3, l4eVar);
        while (this.a.A(false)) {
            at7 at7Var = this.c;
            at7Var.clear();
            if (this.a.F(this.b, at7Var, 0, false) == -4) {
                at7Var.c();
            } else {
                at7Var = null;
            }
            if (at7Var != null) {
                long j4 = at7Var.e;
                ys7 a = this.e.c.a(at7Var);
                if (a != null) {
                    zb4 zb4Var = (zb4) a.a[0];
                    String str = zb4Var.a;
                    String str2 = zb4Var.b;
                    if ("urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || "2".equals(str2) || "3".equals(str2))) {
                        try {
                            j3 = ufe.a0(ufe.t(zb4Var.e));
                        } catch (wd8 unused) {
                            j3 = -9223372036854775807L;
                        }
                        if (j3 != -9223372036854775807L) {
                            aw8 aw8Var = new aw8(j4, j3);
                            Handler handler = this.e.d;
                            handler.sendMessage(handler.obtainMessage(1, aw8Var));
                        }
                    }
                }
            }
        }
        t9a t9aVar = this.a;
        o9a o9aVar = t9aVar.a;
        synchronized (t9aVar) {
            int i4 = t9aVar.s;
            j2 = i4 == 0 ? -1L : t9aVar.j(i4);
        }
        o9aVar.b(j2);
    }

    @Override // m4e
    public final void b(td8 td8Var, int i, int i2) {
        this.a.b(td8Var, i, 0);
    }

    @Override // m4e
    public final int c(vb3 vb3Var, int i, boolean z) {
        return this.a.c(vb3Var, i, z);
    }

    @Override // m4e
    public final void e(int i, td8 td8Var) {
        b(td8Var, i, 0);
    }

    @Override // m4e
    public final int f(vb3 vb3Var, int i, boolean z) {
        return c(vb3Var, i, z);
    }

    @Override // m4e
    public final void g(bx4 bx4Var) {
        this.a.g(bx4Var);
    }

    @Override // m4e
    public final void d(long j) {
    }
}
