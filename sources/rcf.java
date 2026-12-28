// default package

import android.content.Context;
import android.media.MediaCodec;
import android.media.metrics.LogSessionId;
import j$.util.Objects;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class rcf extends a1a {
    public final qcf e;
    public final gaf f;
    public final wb3 g;
    public volatile long h;
    public long i;
    public boolean j;

    public rcf(Context context, dt4 dt4Var, aye ayeVar, k4i k4iVar, List list, final ug3 ug3Var, im2 im2Var, tq7 tq7Var, uce uceVar, un2 un2Var, long j, boolean z, oh9 oh9Var, LogSessionId logSessionId) {
        super(dt4Var, tq7Var);
        wn2 wn2Var;
        this.h = -9223372036854775807L;
        this.i = -9223372036854775807L;
        wn2 wn2Var2 = dt4Var.L;
        wn2Var2.getClass();
        if (Objects.equals(dt4Var.t, "image/jpeg_r") && wn2Var2.c == 2) {
            wn2Var = new wn2(6, 1, 7, null, -1, -1);
        } else {
            int i = wn2Var2.c;
            wn2Var = (i == 2 || i == 10) ? wn2.h : wn2Var2;
        }
        ct4 a = dt4Var.a();
        a.K = wn2Var;
        gaf gafVar = new gaf(im2Var, new dt4(a), oh9Var, ((uv5) tq7Var.b.b).a(2), ayeVar, un2Var, logSessionId);
        this.f = gafVar;
        this.g = new wb3(0, 0);
        if (gafVar.h == 2 && wn2.h(wn2Var2)) {
            wn2Var = wn2.h;
        }
        try {
            qcf qcfVar = new qcf(this, context, z ? new wp7(ug3Var) : new cbf(ug3Var) { // from class: androidx.media3.effect.SingleInputVideoGraph$Factory
                public final saf a;

                {
                    this.a = ug3Var;
                }

                @Override // cbf
                public final ebf a(Context context2, wn2 wn2Var3, dbf dbfVar, Executor executor, long j2, boolean z2) {
                    return new jua(context2, this.a, wn2Var3, dbfVar, executor, z2);
                }
            }, wn2Var, k4iVar, list, uceVar, j, true);
            this.e = qcfVar;
            qcfVar.a.e();
        } catch (laf e) {
            throw bb4.e(e);
        }
    }

    @Override // a1a
    public final hd5 j(jy3 jy3Var, dt4 dt4Var, int i) {
        try {
            qcf qcfVar = this.e;
            ebf ebfVar = qcfVar.a;
            ebfVar.i(i);
            return new eaf(ebfVar, i, qcfVar.e);
        } catch (laf e) {
            throw bb4.e(e);
        }
    }

    @Override // a1a
    public final wb3 k() {
        wb3 wb3Var = this.g;
        gaf gafVar = this.f;
        MediaCodec.BufferInfo bufferInfo = null;
        wb3Var.c = gafVar.k != null ? gafVar.k.d() : null;
        if (this.g.c == null) {
            return null;
        }
        gaf gafVar2 = this.f;
        if (gafVar2.k != null) {
            uc3 uc3Var = gafVar2.k;
            if (uc3Var.g(false)) {
                bufferInfo = uc3Var.a;
            }
        }
        bufferInfo.getClass();
        if (bufferInfo.presentationTimeUs == 0 && this.e.a.o() == this.j && this.h != -9223372036854775807L && bufferInfo.size > 0) {
            bufferInfo.presentationTimeUs = this.h;
        }
        wb3 wb3Var2 = this.g;
        wb3Var2.e = bufferInfo.presentationTimeUs;
        wb3Var2.setFlags(bufferInfo.flags);
        this.i = bufferInfo.presentationTimeUs;
        return this.g;
    }

    @Override // a1a
    public final dt4 l() {
        gaf gafVar = this.f;
        if (gafVar.k == null) {
            return null;
        }
        uc3 uc3Var = gafVar.k;
        uc3Var.g(false);
        dt4 dt4Var = uc3Var.j;
        if (dt4Var == null || gafVar.l == 0) {
            return dt4Var;
        }
        ct4 a = dt4Var.a();
        a.F = gafVar.l;
        return new dt4(a);
    }

    @Override // a1a
    public final boolean m() {
        boolean z;
        gaf gafVar = this.f;
        if (gafVar.k == null || !gafVar.k.e()) {
            qcf qcfVar = this.e;
            if (qcfVar.d) {
                z = false;
            } else {
                boolean z2 = qcfVar.h.h != -9223372036854775807L;
                synchronized (qcfVar.b) {
                    z = qcfVar.f == 0 && z2;
                }
            }
            if (!z) {
                return false;
            }
        }
        return true;
    }

    @Override // a1a
    public final void o() {
        this.e.a.release();
        gaf gafVar = this.f;
        if (gafVar.k != null) {
            gafVar.k.i();
        }
        gafVar.m = true;
    }

    @Override // a1a
    public final void p() {
        if (this.i == 0) {
            this.j = true;
        }
        gaf gafVar = this.f;
        if (gafVar.k != null) {
            gafVar.k.j();
        }
        qcf qcfVar = this.e;
        if (qcfVar.d) {
            return;
        }
        synchronized (qcfVar.b) {
            evh.q(qcfVar.f > 0);
            qcfVar.f--;
        }
        qcfVar.b();
    }
}
