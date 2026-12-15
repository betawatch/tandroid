// default package

import android.media.MediaFormat;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class m94 implements bpc, fp8 {
    public bpc a;
    public m94 b;

    public final void a() {
        m94 m94Var = this.b;
        if (m94Var != null) {
            m94Var.a();
        }
    }

    @Override // bpc
    public final void b(long j, long j2, hs4 hs4Var, MediaFormat mediaFormat) {
        bpc bpcVar = this.a;
        if (bpcVar != null) {
            bpcVar.b(j, j2, hs4Var, mediaFormat);
        }
    }

    public final void c() {
        m94 m94Var = this.b;
        if (m94Var != null) {
            m94Var.c();
        }
    }

    @Override // fp8
    public final void d(int i, Object obj) {
        if (i == 7) {
            this.a = (bpc) obj;
            return;
        }
        if (i == 8) {
            this.b = (m94) obj;
        } else {
            if (i != 10000 || obj == null) {
                return;
            }
            nfc.e();
        }
    }
}
