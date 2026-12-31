// default package

import android.content.Context;
import android.media.MediaCodec;
import android.media.metrics.LogSessionId;
import j$.util.Objects;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class pof extends vw9 {
    public final oof e;
    public final emf f;
    public final ia3 g;
    public volatile long h;
    public long i;
    public boolean j;

    public pof(Context context, qq4 qq4Var, n9f n9fVar, rfi rfiVar, List list, final ef3 ef3Var, wk2 wk2Var, tn7 tn7Var, i9b i9bVar, hm2 hm2Var, long j, boolean z, wd9 wd9Var, LogSessionId logSessionId) {
        super(qq4Var, tn7Var);
        jm2 jm2Var;
        this.h = -9223372036854775807L;
        this.i = -9223372036854775807L;
        jm2 jm2Var2 = qq4Var.L;
        jm2Var2.getClass();
        if (Objects.equals(qq4Var.t, "image/jpeg_r") && jm2Var2.c == 2) {
            jm2Var = new jm2(6, 1, 7, null, -1, -1);
        } else {
            int i = jm2Var2.c;
            jm2Var = (i == 2 || i == 10) ? jm2.h : jm2Var2;
        }
        pq4 a = qq4Var.a();
        a.K = jm2Var;
        emf emfVar = new emf(wk2Var, new qq4(a), wd9Var, ((ms5) tn7Var.b.a).a(2), n9fVar, hm2Var, logSessionId);
        this.f = emfVar;
        this.g = new ia3(0, 0);
        if (emfVar.h == 2 && jm2.h(jm2Var2)) {
            jm2Var = jm2.h;
        }
        try {
            oof oofVar = new oof(this, context, z ? new wm7(ef3Var) : new bnf(ef3Var) { // from class: androidx.media3.effect.SingleInputVideoGraph$Factory
                public final rmf a;

                {
                    this.a = ef3Var;
                }

                @Override // bnf
                public final dnf a(Context context2, jm2 jm2Var3, cnf cnfVar, Executor executor, long j2, boolean z2) {
                    return new mpa(context2, this.a, jm2Var3, cnfVar, executor, z2);
                }
            }, jm2Var, rfiVar, list, i9bVar, j, true);
            this.e = oofVar;
            oofVar.a.f();
        } catch (kmf e) {
            throw b94.e(e);
        }
    }

    @Override // vw9
    public final pa5 j(tw3 tw3Var, qq4 qq4Var, int i) {
        try {
            oof oofVar = this.e;
            dnf dnfVar = oofVar.a;
            dnfVar.j(i);
            return new cmf(dnfVar, i, oofVar.e);
        } catch (kmf e) {
            throw b94.e(e);
        }
    }

    @Override // vw9
    public final ia3 k() {
        ia3 ia3Var = this.g;
        emf emfVar = this.f;
        MediaCodec.BufferInfo bufferInfo = null;
        ia3Var.c = emfVar.k != null ? emfVar.k.d() : null;
        if (this.g.c == null) {
            return null;
        }
        emf emfVar2 = this.f;
        if (emfVar2.k != null) {
            gb3 gb3Var = emfVar2.k;
            if (gb3Var.g(false)) {
                bufferInfo = gb3Var.a;
            }
        }
        bufferInfo.getClass();
        if (bufferInfo.presentationTimeUs == 0 && this.e.a.p() == this.j && this.h != -9223372036854775807L && bufferInfo.size > 0) {
            bufferInfo.presentationTimeUs = this.h;
        }
        ia3 ia3Var2 = this.g;
        ia3Var2.e = bufferInfo.presentationTimeUs;
        ia3Var2.setFlags(bufferInfo.flags);
        this.i = bufferInfo.presentationTimeUs;
        return this.g;
    }

    @Override // vw9
    public final qq4 l() {
        emf emfVar = this.f;
        if (emfVar.k == null) {
            return null;
        }
        gb3 gb3Var = emfVar.k;
        gb3Var.g(false);
        qq4 qq4Var = gb3Var.j;
        if (qq4Var == null || emfVar.l == 0) {
            return qq4Var;
        }
        pq4 a = qq4Var.a();
        a.F = emfVar.l;
        return new qq4(a);
    }

    @Override // vw9
    public final boolean m() {
        boolean z;
        emf emfVar = this.f;
        if (emfVar.k == null || !emfVar.k.e()) {
            oof oofVar = this.e;
            if (oofVar.d) {
                z = false;
            } else {
                boolean z2 = oofVar.h.h != -9223372036854775807L;
                synchronized (oofVar.b) {
                    z = oofVar.f == 0 && z2;
                }
            }
            if (!z) {
                return false;
            }
        }
        return true;
    }

    @Override // vw9
    public final void o() {
        this.e.a.release();
        emf emfVar = this.f;
        if (emfVar.k != null) {
            emfVar.k.i();
        }
        emfVar.m = true;
    }

    @Override // vw9
    public final void p() {
        if (this.i == 0) {
            this.j = true;
        }
        emf emfVar = this.f;
        if (emfVar.k != null) {
            emfVar.k.j();
        }
        oof oofVar = this.e;
        if (oofVar.d) {
            return;
        }
        synchronized (oofVar.b) {
            a7i.q(oofVar.f > 0);
            oofVar.f--;
        }
        oofVar.b();
    }
}
