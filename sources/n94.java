// default package

import android.media.MediaFormat;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class n94 implements fpc, ip8 {
    public fpc a;
    public n94 b;

    public final void a() {
        n94 n94Var = this.b;
        if (n94Var != null) {
            n94Var.a();
        }
    }

    @Override // fpc
    public final void b(long j, long j2, is4 is4Var, MediaFormat mediaFormat) {
        fpc fpcVar = this.a;
        if (fpcVar != null) {
            fpcVar.b(j, j2, is4Var, mediaFormat);
        }
    }

    public final void c() {
        n94 n94Var = this.b;
        if (n94Var != null) {
            n94Var.c();
        }
    }

    @Override // ip8
    public final void d(int i, Object obj) {
        if (i == 7) {
            this.a = (fpc) obj;
            return;
        }
        if (i == 8) {
            this.b = (n94) obj;
        } else {
            if (i != 10000 || obj == null) {
                return;
            }
            rfc.e();
        }
    }
}
