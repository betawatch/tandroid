// default package

import android.media.MediaFormat;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class aa4 implements gef, pq8 {
    public gef a;
    public aa4 b;

    @Override // gef
    public final void a(long j, long j2, et4 et4Var, MediaFormat mediaFormat) {
        gef gefVar = this.a;
        if (gefVar != null) {
            gefVar.a(j, j2, et4Var, mediaFormat);
        }
    }

    public final void b() {
        aa4 aa4Var = this.b;
        if (aa4Var != null) {
            aa4Var.b();
        }
    }

    public final void c() {
        aa4 aa4Var = this.b;
        if (aa4Var != null) {
            aa4Var.c();
        }
    }

    @Override // pq8
    public final void d(int i, Object obj) {
        if (i == 7) {
            this.a = (gef) obj;
            return;
        }
        if (i == 8) {
            this.b = (aa4) obj;
        } else {
            if (i != 10000 || obj == null) {
                return;
            }
            cze.e();
        }
    }
}
