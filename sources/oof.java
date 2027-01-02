// default package

import android.content.Context;
import android.media.MediaCodec;
import android.media.metrics.LogSessionId;
import j$.util.Objects;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class oof extends ns9 {
    public final nof e;
    public final emf f;
    public final d93 g;
    public volatile long h;
    public long i;
    public boolean j;

    public oof(Context context, wo4 wo4Var, o9f o9fVar, kfi kfiVar, List list, final ae3 ae3Var, ak2 ak2Var, el7 el7Var, d4b d4bVar, ll2 ll2Var, long j, boolean z, da9 da9Var, LogSessionId logSessionId) {
        super(wo4Var, el7Var);
        nl2 nl2Var;
        this.h = -9223372036854775807L;
        this.i = -9223372036854775807L;
        nl2 nl2Var2 = wo4Var.L;
        nl2Var2.getClass();
        if (Objects.equals(wo4Var.t, "image/jpeg_r") && nl2Var2.c == 2) {
            nl2Var = new nl2(6, 1, 7, null, -1, -1);
        } else {
            int i = nl2Var2.c;
            nl2Var = (i == 2 || i == 10) ? nl2.h : nl2Var2;
        }
        vo4 a = wo4Var.a();
        a.K = nl2Var;
        emf emfVar = new emf(ak2Var, new wo4(a), da9Var, ((oq5) el7Var.b.b).a(2), o9fVar, ll2Var, logSessionId);
        this.f = emfVar;
        this.g = new d93(0, 0);
        if (emfVar.h == 2 && nl2.h(nl2Var2)) {
            nl2Var = nl2.h;
        }
        try {
            nof nofVar = new nof(this, context, z ? new hk7(ae3Var) : new bnf(ae3Var) { // from class: androidx.media3.effect.SingleInputVideoGraph$Factory
                public final rmf a;

                {
                    this.a = ae3Var;
                }

                @Override // bnf
                public final dnf a(Context context2, nl2 nl2Var3, cnf cnfVar, Executor executor, long j2, boolean z2) {
                    return new pka(context2, this.a, nl2Var3, cnfVar, executor, z2);
                }
            }, nl2Var, kfiVar, list, d4bVar, j, true);
            this.e = nofVar;
            nofVar.a.f();
        } catch (kmf e) {
            throw j74.e(e);
        }
    }

    @Override // ns9
    public final t85 j(iv3 iv3Var, wo4 wo4Var, int i) {
        try {
            nof nofVar = this.e;
            dnf dnfVar = nofVar.a;
            dnfVar.j(i);
            return new cmf(dnfVar, i, nofVar.e);
        } catch (kmf e) {
            throw j74.e(e);
        }
    }

    @Override // ns9
    public final d93 k() {
        d93 d93Var = this.g;
        emf emfVar = this.f;
        MediaCodec.BufferInfo bufferInfo = null;
        d93Var.c = emfVar.k != null ? emfVar.k.d() : null;
        if (this.g.c == null) {
            return null;
        }
        emf emfVar2 = this.f;
        if (emfVar2.k != null) {
            ba3 ba3Var = emfVar2.k;
            if (ba3Var.g(false)) {
                bufferInfo = ba3Var.a;
            }
        }
        bufferInfo.getClass();
        if (bufferInfo.presentationTimeUs == 0 && this.e.a.p() == this.j && this.h != -9223372036854775807L && bufferInfo.size > 0) {
            bufferInfo.presentationTimeUs = this.h;
        }
        d93 d93Var2 = this.g;
        d93Var2.e = bufferInfo.presentationTimeUs;
        d93Var2.setFlags(bufferInfo.flags);
        this.i = bufferInfo.presentationTimeUs;
        return this.g;
    }

    @Override // ns9
    public final wo4 l() {
        emf emfVar = this.f;
        if (emfVar.k == null) {
            return null;
        }
        ba3 ba3Var = emfVar.k;
        ba3Var.g(false);
        wo4 wo4Var = ba3Var.j;
        if (wo4Var == null || emfVar.l == 0) {
            return wo4Var;
        }
        vo4 a = wo4Var.a();
        a.F = emfVar.l;
        return new wo4(a);
    }

    @Override // ns9
    public final boolean m() {
        boolean z;
        emf emfVar = this.f;
        if (emfVar.k == null || !emfVar.k.e()) {
            nof nofVar = this.e;
            if (nofVar.d) {
                z = false;
            } else {
                boolean z2 = nofVar.h.h != -9223372036854775807L;
                synchronized (nofVar.b) {
                    z = nofVar.f == 0 && z2;
                }
            }
            if (!z) {
                return false;
            }
        }
        return true;
    }

    @Override // ns9
    public final void o() {
        this.e.a.release();
        emf emfVar = this.f;
        if (emfVar.k != null) {
            emfVar.k.i();
        }
        emfVar.m = true;
    }

    @Override // ns9
    public final void p() {
        if (this.i == 0) {
            this.j = true;
        }
        emf emfVar = this.f;
        if (emfVar.k != null) {
            emfVar.k.j();
        }
        nof nofVar = this.e;
        if (nofVar.d) {
            return;
        }
        synchronized (nofVar.b) {
            d7i.q(nofVar.f > 0);
            nofVar.f--;
        }
        nofVar.b();
    }
}
