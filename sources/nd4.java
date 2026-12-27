// default package

import android.media.MediaFormat;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class nd4 implements kie, hw8 {
    public kie a;
    public nd4 b;

    @Override // kie
    public final void a(long j, long j2, bx4 bx4Var, MediaFormat mediaFormat) {
        kie kieVar = this.a;
        if (kieVar != null) {
            kieVar.a(j, j2, bx4Var, mediaFormat);
        }
    }

    public final void b() {
        nd4 nd4Var = this.b;
        if (nd4Var != null) {
            nd4Var.b();
        }
    }

    public final void c() {
        nd4 nd4Var = this.b;
        if (nd4Var != null) {
            nd4Var.c();
        }
    }

    @Override // hw8
    public final void d(int i, Object obj) {
        if (i == 7) {
            this.a = (kie) obj;
            return;
        }
        if (i == 8) {
            this.b = (nd4) obj;
        } else {
            if (i != 10000 || obj == null) {
                return;
            }
            mvd.f();
        }
    }
}
