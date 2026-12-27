// default package

import android.content.Context;
import android.media.MediaCodec;
import android.media.metrics.LogSessionId;
import j$.util.Objects;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class qke extends q9a {
    public final pke e;
    public final gie f;
    public final se3 g;
    public volatile long h;
    public long i;
    public boolean j;

    public qke(Context context, bx4 bx4Var, m5e m5eVar, nch nchVar, List list, final oj3 oj3Var, wo2 wo2Var, jx7 jx7Var, tjd tjdVar, iq2 iq2Var, long j, boolean z, up9 up9Var, LogSessionId logSessionId) {
        super(bx4Var, jx7Var);
        kq2 kq2Var;
        this.h = -9223372036854775807L;
        this.i = -9223372036854775807L;
        kq2 kq2Var2 = bx4Var.L;
        kq2Var2.getClass();
        if (Objects.equals(bx4Var.t, "image/jpeg_r") && kq2Var2.c == 2) {
            kq2Var = new kq2(6, 1, 7, null, -1, -1);
        } else {
            int i = kq2Var2.c;
            kq2Var = (i == 2 || i == 10) ? kq2.h : kq2Var2;
        }
        ax4 a = bx4Var.a();
        a.K = kq2Var;
        gie gieVar = new gie(wo2Var, new bx4(a), up9Var, ((i16) jx7Var.b.a).a(2), m5eVar, iq2Var, logSessionId);
        this.f = gieVar;
        this.g = new se3(0, 0);
        if (gieVar.h == 2 && kq2.h(kq2Var2)) {
            kq2Var = kq2.h;
        }
        try {
            pke pkeVar = new pke(this, context, z ? new mw7(oj3Var) : new cje(oj3Var) { // from class: androidx.media3.effect.SingleInputVideoGraph$Factory
                public final sie a;

                {
                    this.a = oj3Var;
                }

                @Override // cje
                public final eje a(Context context2, kq2 kq2Var3, dje djeVar, Executor executor, long j2, boolean z2) {
                    return new l4b(context2, this.a, kq2Var3, djeVar, executor, z2);
                }
            }, kq2Var, nchVar, list, tjdVar, j, true);
            this.e = pkeVar;
            pkeVar.a.e();
        } catch (lie e) {
            throw pe4.e(e);
        }
    }

    @Override // q9a
    public final jh5 j(k14 k14Var, bx4 bx4Var, int i) {
        try {
            pke pkeVar = this.e;
            eje ejeVar = pkeVar.a;
            ejeVar.i(i);
            return new eie(ejeVar, i, pkeVar.e);
        } catch (lie e) {
            throw pe4.e(e);
        }
    }

    @Override // q9a
    public final se3 k() {
        se3 se3Var = this.g;
        gie gieVar = this.f;
        MediaCodec.BufferInfo bufferInfo = null;
        se3Var.c = gieVar.k != null ? gieVar.k.d() : null;
        if (this.g.c == null) {
            return null;
        }
        gie gieVar2 = this.f;
        if (gieVar2.k != null) {
            qf3 qf3Var = gieVar2.k;
            if (qf3Var.g(false)) {
                bufferInfo = qf3Var.a;
            }
        }
        bufferInfo.getClass();
        if (bufferInfo.presentationTimeUs == 0 && this.e.a.o() == this.j && this.h != -9223372036854775807L && bufferInfo.size > 0) {
            bufferInfo.presentationTimeUs = this.h;
        }
        se3 se3Var2 = this.g;
        se3Var2.e = bufferInfo.presentationTimeUs;
        se3Var2.setFlags(bufferInfo.flags);
        this.i = bufferInfo.presentationTimeUs;
        return this.g;
    }

    @Override // q9a
    public final bx4 l() {
        gie gieVar = this.f;
        if (gieVar.k == null) {
            return null;
        }
        qf3 qf3Var = gieVar.k;
        qf3Var.g(false);
        bx4 bx4Var = qf3Var.j;
        if (bx4Var == null || gieVar.l == 0) {
            return bx4Var;
        }
        ax4 a = bx4Var.a();
        a.F = gieVar.l;
        return new bx4(a);
    }

    @Override // q9a
    public final boolean m() {
        boolean z;
        gie gieVar = this.f;
        if (gieVar.k == null || !gieVar.k.e()) {
            pke pkeVar = this.e;
            if (pkeVar.d) {
                z = false;
            } else {
                boolean z2 = pkeVar.h.h != -9223372036854775807L;
                synchronized (pkeVar.b) {
                    z = pkeVar.f == 0 && z2;
                }
            }
            if (!z) {
                return false;
            }
        }
        return true;
    }

    @Override // q9a
    public final void o() {
        this.e.a.release();
        gie gieVar = this.f;
        if (gieVar.k != null) {
            gieVar.k.i();
        }
        gieVar.m = true;
    }

    @Override // q9a
    public final void p() {
        if (this.i == 0) {
            this.j = true;
        }
        gie gieVar = this.f;
        if (gieVar.k != null) {
            gieVar.k.j();
        }
        pke pkeVar = this.e;
        if (pkeVar.d) {
            return;
        }
        synchronized (pkeVar.b) {
            v2h.q(pkeVar.f > 0);
            pkeVar.f--;
        }
        pkeVar.b();
    }
}
