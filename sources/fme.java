// default package

import android.content.Context;
import android.media.MediaCodec;
import android.media.metrics.LogSessionId;
import j$.util.Objects;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class fme extends paa {
    public final eme e;
    public final vje f;
    public final te3 g;
    public volatile long h;
    public long i;
    public boolean j;

    public fme(Context context, cx4 cx4Var, y6e y6eVar, ceh cehVar, List list, final pj3 pj3Var, xo2 xo2Var, xx7 xx7Var, ryb rybVar, jq2 jq2Var, long j, boolean z, tq9 tq9Var, LogSessionId logSessionId) {
        super(cx4Var, xx7Var);
        lq2 lq2Var;
        this.h = -9223372036854775807L;
        this.i = -9223372036854775807L;
        lq2 lq2Var2 = cx4Var.L;
        lq2Var2.getClass();
        if (Objects.equals(cx4Var.t, "image/jpeg_r") && lq2Var2.c == 2) {
            lq2Var = new lq2(6, 1, 7, null, -1, -1);
        } else {
            int i = lq2Var2.c;
            lq2Var = (i == 2 || i == 10) ? lq2.h : lq2Var2;
        }
        bx4 a = cx4Var.a();
        a.K = lq2Var;
        vje vjeVar = new vje(xo2Var, new cx4(a), tq9Var, ((k16) xx7Var.b.a).a(2), y6eVar, jq2Var, logSessionId);
        this.f = vjeVar;
        this.g = new te3(0, 0);
        if (vjeVar.h == 2 && lq2.h(lq2Var2)) {
            lq2Var = lq2.h;
        }
        try {
            eme emeVar = new eme(this, context, z ? new ax7(pj3Var) : new rke(pj3Var) { // from class: androidx.media3.effect.SingleInputVideoGraph$Factory
                public final hke a;

                {
                    this.a = pj3Var;
                }

                @Override // rke
                public final tke a(Context context2, lq2 lq2Var3, ske skeVar, Executor executor, long j2, boolean z2) {
                    return new k5b(context2, this.a, lq2Var3, skeVar, executor, z2);
                }
            }, lq2Var, cehVar, list, rybVar, j, true);
            this.e = emeVar;
            emeVar.a.e();
        } catch (ake e) {
            throw qe4.e(e);
        }
    }

    @Override // paa
    public final lh5 j(l14 l14Var, cx4 cx4Var, int i) {
        try {
            eme emeVar = this.e;
            tke tkeVar = emeVar.a;
            tkeVar.i(i);
            return new tje(tkeVar, i, emeVar.e);
        } catch (ake e) {
            throw qe4.e(e);
        }
    }

    @Override // paa
    public final te3 k() {
        te3 te3Var = this.g;
        vje vjeVar = this.f;
        MediaCodec.BufferInfo bufferInfo = null;
        te3Var.c = vjeVar.k != null ? vjeVar.k.d() : null;
        if (this.g.c == null) {
            return null;
        }
        vje vjeVar2 = this.f;
        if (vjeVar2.k != null) {
            rf3 rf3Var = vjeVar2.k;
            if (rf3Var.g(false)) {
                bufferInfo = rf3Var.a;
            }
        }
        bufferInfo.getClass();
        if (bufferInfo.presentationTimeUs == 0 && this.e.a.o() == this.j && this.h != -9223372036854775807L && bufferInfo.size > 0) {
            bufferInfo.presentationTimeUs = this.h;
        }
        te3 te3Var2 = this.g;
        te3Var2.e = bufferInfo.presentationTimeUs;
        te3Var2.setFlags(bufferInfo.flags);
        this.i = bufferInfo.presentationTimeUs;
        return this.g;
    }

    @Override // paa
    public final cx4 l() {
        vje vjeVar = this.f;
        if (vjeVar.k == null) {
            return null;
        }
        rf3 rf3Var = vjeVar.k;
        rf3Var.g(false);
        cx4 cx4Var = rf3Var.j;
        if (cx4Var == null || vjeVar.l == 0) {
            return cx4Var;
        }
        bx4 a = cx4Var.a();
        a.F = vjeVar.l;
        return new cx4(a);
    }

    @Override // paa
    public final boolean m() {
        boolean z;
        vje vjeVar = this.f;
        if (vjeVar.k == null || !vjeVar.k.e()) {
            eme emeVar = this.e;
            if (emeVar.d) {
                z = false;
            } else {
                boolean z2 = emeVar.h.h != -9223372036854775807L;
                synchronized (emeVar.b) {
                    z = emeVar.f == 0 && z2;
                }
            }
            if (!z) {
                return false;
            }
        }
        return true;
    }

    @Override // paa
    public final void o() {
        this.e.a.release();
        vje vjeVar = this.f;
        if (vjeVar.k != null) {
            vjeVar.k.i();
        }
        vjeVar.m = true;
    }

    @Override // paa
    public final void p() {
        if (this.i == 0) {
            this.j = true;
        }
        vje vjeVar = this.f;
        if (vjeVar.k != null) {
            vjeVar.k.j();
        }
        eme emeVar = this.e;
        if (emeVar.d) {
            return;
        }
        synchronized (emeVar.b) {
            i4h.q(emeVar.f > 0);
            emeVar.f--;
        }
        emeVar.b();
    }
}
