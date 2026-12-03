// default package

import android.media.MediaFormat;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class p84 implements tkc, ql8 {
    public tkc a;
    public p84 b;

    public final void a() {
        p84 p84Var = this.b;
        if (p84Var != null) {
            p84Var.a();
        }
    }

    @Override // tkc
    public final void b(long j, long j2, cr4 cr4Var, MediaFormat mediaFormat) {
        tkc tkcVar = this.a;
        if (tkcVar != null) {
            tkcVar.b(j, j2, cr4Var, mediaFormat);
        }
    }

    public final void c() {
        p84 p84Var = this.b;
        if (p84Var != null) {
            p84Var.c();
        }
    }

    @Override // ql8
    public final void d(int i, Object obj) {
        if (i == 7) {
            this.a = (tkc) obj;
            return;
        }
        if (i == 8) {
            this.b = (p84) obj;
        } else {
            if (i != 10000 || obj == null) {
                return;
            }
            qkc.c();
        }
    }
}
