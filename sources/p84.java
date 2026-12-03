// default package

import android.media.MediaFormat;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class p84 implements ukc, rl8 {
    public ukc a;
    public p84 b;

    public final void a() {
        p84 p84Var = this.b;
        if (p84Var != null) {
            p84Var.a();
        }
    }

    @Override // ukc
    public final void b(long j, long j2, dr4 dr4Var, MediaFormat mediaFormat) {
        ukc ukcVar = this.a;
        if (ukcVar != null) {
            ukcVar.b(j, j2, dr4Var, mediaFormat);
        }
    }

    public final void c() {
        p84 p84Var = this.b;
        if (p84Var != null) {
            p84Var.c();
        }
    }

    @Override // rl8
    public final void d(int i, Object obj) {
        if (i == 7) {
            this.a = (ukc) obj;
            return;
        }
        if (i == 8) {
            this.b = (p84) obj;
        } else {
            if (i != 10000 || obj == null) {
                return;
            }
            rkc.c();
        }
    }
}
