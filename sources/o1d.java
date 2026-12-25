// default package

import android.content.Context;
import android.media.MediaCodec;
import android.media.metrics.LogSessionId;
import j$.util.Objects;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class o1d extends x9a {
    public final n1d e;
    public final ezc f;
    public final ze3 g;
    public volatile long h;
    public long i;
    public boolean j;

    public o1d(Context context, gx4 gx4Var, mmc mmcVar, ntf ntfVar, List list, final wj3 wj3Var, dp2 dp2Var, nx7 nx7Var, p0c p0cVar, pq2 pq2Var, long j, boolean z, zp9 zp9Var, LogSessionId logSessionId) {
        super(gx4Var, nx7Var);
        rq2 rq2Var;
        this.h = -9223372036854775807L;
        this.i = -9223372036854775807L;
        rq2 rq2Var2 = gx4Var.L;
        rq2Var2.getClass();
        if (Objects.equals(gx4Var.t, "image/jpeg_r") && rq2Var2.c == 2) {
            rq2Var = new rq2(6, 1, 7, null, -1, -1);
        } else {
            int i = rq2Var2.c;
            rq2Var = (i == 2 || i == 10) ? rq2.h : rq2Var2;
        }
        fx4 a = gx4Var.a();
        a.K = rq2Var;
        ezc ezcVar = new ezc(dp2Var, new gx4(a), zp9Var, ((o16) nx7Var.b.a).a(2), mmcVar, pq2Var, logSessionId);
        this.f = ezcVar;
        this.g = new ze3(0, 0);
        if (ezcVar.h == 2 && rq2.h(rq2Var2)) {
            rq2Var = rq2.h;
        }
        try {
            n1d n1dVar = new n1d(this, context, z ? new qw7(wj3Var) : new a0d(wj3Var) { // from class: androidx.media3.effect.SingleInputVideoGraph$Factory
                public final qzc a;

                {
                    this.a = wj3Var;
                }

                @Override // a0d
                public final c0d a(Context context2, rq2 rq2Var3, b0d b0dVar, Executor executor, long j2, boolean z2) {
                    return new s4b(context2, this.a, rq2Var3, b0dVar, executor, z2);
                }
            }, rq2Var, ntfVar, list, p0cVar, j, true);
            this.e = n1dVar;
            n1dVar.a.e();
        } catch (jzc e) {
            throw ve4.e(e);
        }
    }

    @Override // x9a
    public final qh5 j(o14 o14Var, gx4 gx4Var, int i) {
        try {
            n1d n1dVar = this.e;
            c0d c0dVar = n1dVar.a;
            c0dVar.i(i);
            return new czc(c0dVar, i, n1dVar.e);
        } catch (jzc e) {
            throw ve4.e(e);
        }
    }

    @Override // x9a
    public final ze3 k() {
        ze3 ze3Var = this.g;
        ezc ezcVar = this.f;
        MediaCodec.BufferInfo bufferInfo = null;
        ze3Var.c = ezcVar.k != null ? ezcVar.k.d() : null;
        if (this.g.c == null) {
            return null;
        }
        ezc ezcVar2 = this.f;
        if (ezcVar2.k != null) {
            xf3 xf3Var = ezcVar2.k;
            if (xf3Var.g(false)) {
                bufferInfo = xf3Var.a;
            }
        }
        bufferInfo.getClass();
        if (bufferInfo.presentationTimeUs == 0 && this.e.a.o() == this.j && this.h != -9223372036854775807L && bufferInfo.size > 0) {
            bufferInfo.presentationTimeUs = this.h;
        }
        ze3 ze3Var2 = this.g;
        ze3Var2.e = bufferInfo.presentationTimeUs;
        ze3Var2.setFlags(bufferInfo.flags);
        this.i = bufferInfo.presentationTimeUs;
        return this.g;
    }

    @Override // x9a
    public final gx4 l() {
        ezc ezcVar = this.f;
        if (ezcVar.k == null) {
            return null;
        }
        xf3 xf3Var = ezcVar.k;
        xf3Var.g(false);
        gx4 gx4Var = xf3Var.j;
        if (gx4Var == null || ezcVar.l == 0) {
            return gx4Var;
        }
        fx4 a = gx4Var.a();
        a.F = ezcVar.l;
        return new gx4(a);
    }

    @Override // x9a
    public final boolean m() {
        boolean z;
        ezc ezcVar = this.f;
        if (ezcVar.k == null || !ezcVar.k.e()) {
            n1d n1dVar = this.e;
            if (n1dVar.d) {
                z = false;
            } else {
                boolean z2 = n1dVar.h.h != -9223372036854775807L;
                synchronized (n1dVar.b) {
                    z = n1dVar.f == 0 && z2;
                }
            }
            if (!z) {
                return false;
            }
        }
        return true;
    }

    @Override // x9a
    public final void o() {
        this.e.a.release();
        ezc ezcVar = this.f;
        if (ezcVar.k != null) {
            ezcVar.k.i();
        }
        ezcVar.m = true;
    }

    @Override // x9a
    public final void p() {
        if (this.i == 0) {
            this.j = true;
        }
        ezc ezcVar = this.f;
        if (ezcVar.k != null) {
            ezcVar.k.j();
        }
        n1d n1dVar = this.e;
        if (n1dVar.d) {
            return;
        }
        synchronized (n1dVar.b) {
            tjf.q(n1dVar.f > 0);
            n1dVar.f--;
        }
        n1dVar.b();
    }
}
