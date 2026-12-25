// default package

import android.media.MediaFormat;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class td4 implements izc, mw8 {
    public izc a;
    public td4 b;

    @Override // izc
    public final void a(long j, long j2, gx4 gx4Var, MediaFormat mediaFormat) {
        izc izcVar = this.a;
        if (izcVar != null) {
            izcVar.a(j, j2, gx4Var, mediaFormat);
        }
    }

    public final void b() {
        td4 td4Var = this.b;
        if (td4Var != null) {
            td4Var.b();
        }
    }

    public final void c() {
        td4 td4Var = this.b;
        if (td4Var != null) {
            td4Var.c();
        }
    }

    @Override // mw8
    public final void d(int i, Object obj) {
        if (i == 7) {
            this.a = (izc) obj;
            return;
        }
        if (i == 8) {
            this.b = (td4) obj;
        } else {
            if (i != 10000 || obj == null) {
                return;
            }
            qac.n();
        }
    }
}
