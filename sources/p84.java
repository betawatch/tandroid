// default package

import android.media.MediaFormat;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
