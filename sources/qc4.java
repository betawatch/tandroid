// default package

import android.media.MediaFormat;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class qc4 implements jyc, zv8 {
    public jyc a;
    public qc4 b;

    @Override // jyc
    public final void a(long j, long j2, ew4 ew4Var, MediaFormat mediaFormat) {
        jyc jycVar = this.a;
        if (jycVar != null) {
            jycVar.a(j, j2, ew4Var, mediaFormat);
        }
    }

    public final void b() {
        qc4 qc4Var = this.b;
        if (qc4Var != null) {
            qc4Var.b();
        }
    }

    public final void c() {
        qc4 qc4Var = this.b;
        if (qc4Var != null) {
            qc4Var.c();
        }
    }

    @Override // zv8
    public final void d(int i, Object obj) {
        if (i == 7) {
            this.a = (jyc) obj;
            return;
        }
        if (i == 8) {
            this.b = (qc4) obj;
        } else {
            if (i != 10000 || obj == null) {
                return;
            }
            nhc.g();
        }
    }
}
