// default package

import android.media.MediaFormat;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class r74 implements uhc, wi8 {
    public uhc a;
    public r74 b;

    public final void a() {
        r74 r74Var = this.b;
        if (r74Var != null) {
            r74Var.a();
        }
    }

    @Override // uhc
    public final void b(long j, long j2, np4 np4Var, MediaFormat mediaFormat) {
        uhc uhcVar = this.a;
        if (uhcVar != null) {
            uhcVar.b(j, j2, np4Var, mediaFormat);
        }
    }

    public final void c() {
        r74 r74Var = this.b;
        if (r74Var != null) {
            r74Var.c();
        }
    }

    @Override // wi8
    public final void d(int i, Object obj) {
        if (i == 7) {
            this.a = (uhc) obj;
            return;
        }
        if (i == 8) {
            this.b = (r74) obj;
        } else {
            if (i != 10000 || obj == null) {
                return;
            }
            xjc.d();
        }
    }
}
