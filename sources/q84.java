// default package

import android.media.MediaFormat;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class q84 implements ukc, rl8 {
    public ukc a;
    public q84 b;

    public final void a() {
        q84 q84Var = this.b;
        if (q84Var != null) {
            q84Var.a();
        }
    }

    @Override // ukc
    public final void b(long j, long j2, er4 er4Var, MediaFormat mediaFormat) {
        ukc ukcVar = this.a;
        if (ukcVar != null) {
            ukcVar.b(j, j2, er4Var, mediaFormat);
        }
    }

    public final void c() {
        q84 q84Var = this.b;
        if (q84Var != null) {
            q84Var.c();
        }
    }

    @Override // rl8
    public final void d(int i, Object obj) {
        if (i == 7) {
            this.a = (ukc) obj;
            return;
        }
        if (i == 8) {
            this.b = (q84) obj;
        } else {
            if (i != 10000 || obj == null) {
                return;
            }
            rkc.c();
        }
    }
}
