// default package

import android.media.MediaFormat;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class od4 implements zje, hx8 {
    public zje a;
    public od4 b;

    @Override // zje
    public final void a(long j, long j2, cx4 cx4Var, MediaFormat mediaFormat) {
        zje zjeVar = this.a;
        if (zjeVar != null) {
            zjeVar.a(j, j2, cx4Var, mediaFormat);
        }
    }

    public final void b() {
        od4 od4Var = this.b;
        if (od4Var != null) {
            od4Var.b();
        }
    }

    public final void c() {
        od4 od4Var = this.b;
        if (od4Var != null) {
            od4Var.c();
        }
    }

    @Override // hx8
    public final void d(int i, Object obj) {
        if (i == 7) {
            this.a = (zje) obj;
            return;
        }
        if (i == 8) {
            this.b = (od4) obj;
        } else {
            if (i != 10000 || obj == null) {
                return;
            }
            zwd.f();
        }
    }
}
