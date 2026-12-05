// default package

import android.media.MediaFormat;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class p84 implements imc, ym8 {
    public imc a;
    public p84 b;

    public final void a() {
        p84 p84Var = this.b;
        if (p84Var != null) {
            p84Var.a();
        }
    }

    @Override // imc
    public final void b(long j, long j2, mr4 mr4Var, MediaFormat mediaFormat) {
        imc imcVar = this.a;
        if (imcVar != null) {
            imcVar.b(j, j2, mr4Var, mediaFormat);
        }
    }

    public final void c() {
        p84 p84Var = this.b;
        if (p84Var != null) {
            p84Var.c();
        }
    }

    @Override // ym8
    public final void d(int i, Object obj) {
        if (i == 7) {
            this.a = (imc) obj;
            return;
        }
        if (i == 8) {
            this.b = (p84) obj;
        } else {
            if (i != 10000 || obj == null) {
                return;
            }
            ucc.d();
        }
    }
}
