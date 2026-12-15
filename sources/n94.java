// default package

import android.media.MediaFormat;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class n94 implements dpc, gp8 {
    public dpc a;
    public n94 b;

    public final void a() {
        n94 n94Var = this.b;
        if (n94Var != null) {
            n94Var.a();
        }
    }

    @Override // dpc
    public final void b(long j, long j2, is4 is4Var, MediaFormat mediaFormat) {
        dpc dpcVar = this.a;
        if (dpcVar != null) {
            dpcVar.b(j, j2, is4Var, mediaFormat);
        }
    }

    public final void c() {
        n94 n94Var = this.b;
        if (n94Var != null) {
            n94Var.c();
        }
    }

    @Override // gp8
    public final void d(int i, Object obj) {
        if (i == 7) {
            this.a = (dpc) obj;
            return;
        }
        if (i == 8) {
            this.b = (n94) obj;
        } else {
            if (i != 10000 || obj == null) {
                return;
            }
            pfc.e();
        }
    }
}
