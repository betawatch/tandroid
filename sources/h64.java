// default package

import android.media.MediaFormat;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class h64 implements jmf, bj8 {
    public jmf a;
    public h64 b;

    public final void a() {
        h64 h64Var = this.b;
        if (h64Var != null) {
            h64Var.a();
        }
    }

    @Override // jmf
    public final void b(long j, long j2, wo4 wo4Var, MediaFormat mediaFormat) {
        jmf jmfVar = this.a;
        if (jmfVar != null) {
            jmfVar.b(j, j2, wo4Var, mediaFormat);
        }
    }

    @Override // bj8
    public final void c(int i, Object obj) {
        if (i == 7) {
            this.a = (jmf) obj;
            return;
        }
        if (i == 8) {
            this.b = (h64) obj;
        } else {
            if (i != 10000 || obj == null) {
                return;
            }
            o7f.e();
        }
    }

    public final void d() {
        h64 h64Var = this.b;
        if (h64Var != null) {
            h64Var.d();
        }
    }
}
