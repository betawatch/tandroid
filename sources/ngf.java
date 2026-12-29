// default package

import android.content.Context;
import android.media.MediaCodec;
import android.media.metrics.LogSessionId;
import j$.util.Objects;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ngf extends t2a {
    public final mgf e;
    public final bef f;
    public final xb3 g;
    public volatile long h;
    public long i;
    public boolean j;

    public ngf(Context context, et4 et4Var, d1f d1fVar, d8i d8iVar, List list, final vg3 vg3Var, jm2 jm2Var, yr7 yr7Var, tlb tlbVar, vn2 vn2Var, long j, boolean z, gj9 gj9Var, LogSessionId logSessionId) {
        super(et4Var, yr7Var);
        xn2 xn2Var;
        this.h = -9223372036854775807L;
        this.i = -9223372036854775807L;
        xn2 xn2Var2 = et4Var.L;
        xn2Var2.getClass();
        if (Objects.equals(et4Var.t, "image/jpeg_r") && xn2Var2.c == 2) {
            xn2Var = new xn2(6, 1, 7, null, -1, -1);
        } else {
            int i = xn2Var2.c;
            xn2Var = (i == 2 || i == 10) ? xn2.h : xn2Var2;
        }
        dt4 a = et4Var.a();
        a.K = xn2Var;
        bef befVar = new bef(jm2Var, new et4(a), gj9Var, ((wv5) yr7Var.b.b).a(2), d1fVar, vn2Var, logSessionId);
        this.f = befVar;
        this.g = new xb3(0, 0);
        if (befVar.h == 2 && xn2.h(xn2Var2)) {
            xn2Var = xn2.h;
        }
        try {
            mgf mgfVar = new mgf(this, context, z ? new br7(vg3Var) : new yef(vg3Var) { // from class: androidx.media3.effect.SingleInputVideoGraph$Factory
                public final oef a;

                {
                    this.a = vg3Var;
                }

                @Override // yef
                public final aff a(Context context2, xn2 xn2Var3, zef zefVar, Executor executor, long j2, boolean z2) {
                    return new dwa(context2, this.a, xn2Var3, zefVar, executor, z2);
                }
            }, xn2Var, d8iVar, list, tlbVar, j, true);
            this.e = mgfVar;
            mgfVar.a.e();
        } catch (hef e) {
            throw cb4.e(e);
        }
    }

    @Override // t2a
    public final jd5 j(ky3 ky3Var, et4 et4Var, int i) {
        try {
            mgf mgfVar = this.e;
            aff affVar = mgfVar.a;
            affVar.i(i);
            return new zdf(affVar, i, mgfVar.e);
        } catch (hef e) {
            throw cb4.e(e);
        }
    }

    @Override // t2a
    public final xb3 k() {
        xb3 xb3Var = this.g;
        bef befVar = this.f;
        MediaCodec.BufferInfo bufferInfo = null;
        xb3Var.c = befVar.k != null ? befVar.k.d() : null;
        if (this.g.c == null) {
            return null;
        }
        bef befVar2 = this.f;
        if (befVar2.k != null) {
            vc3 vc3Var = befVar2.k;
            if (vc3Var.g(false)) {
                bufferInfo = vc3Var.a;
            }
        }
        bufferInfo.getClass();
        if (bufferInfo.presentationTimeUs == 0 && this.e.a.o() == this.j && this.h != -9223372036854775807L && bufferInfo.size > 0) {
            bufferInfo.presentationTimeUs = this.h;
        }
        xb3 xb3Var2 = this.g;
        xb3Var2.e = bufferInfo.presentationTimeUs;
        xb3Var2.setFlags(bufferInfo.flags);
        this.i = bufferInfo.presentationTimeUs;
        return this.g;
    }

    @Override // t2a
    public final et4 l() {
        bef befVar = this.f;
        if (befVar.k == null) {
            return null;
        }
        vc3 vc3Var = befVar.k;
        vc3Var.g(false);
        et4 et4Var = vc3Var.j;
        if (et4Var == null || befVar.l == 0) {
            return et4Var;
        }
        dt4 a = et4Var.a();
        a.F = befVar.l;
        return new et4(a);
    }

    @Override // t2a
    public final boolean m() {
        boolean z;
        bef befVar = this.f;
        if (befVar.k == null || !befVar.k.e()) {
            mgf mgfVar = this.e;
            if (mgfVar.d) {
                z = false;
            } else {
                boolean z2 = mgfVar.h.h != -9223372036854775807L;
                synchronized (mgfVar.b) {
                    z = mgfVar.f == 0 && z2;
                }
            }
            if (!z) {
                return false;
            }
        }
        return true;
    }

    @Override // t2a
    public final void o() {
        this.e.a.release();
        bef befVar = this.f;
        if (befVar.k != null) {
            befVar.k.i();
        }
        befVar.m = true;
    }

    @Override // t2a
    public final void p() {
        if (this.i == 0) {
            this.j = true;
        }
        bef befVar = this.f;
        if (befVar.k != null) {
            befVar.k.j();
        }
        mgf mgfVar = this.e;
        if (mgfVar.d) {
            return;
        }
        synchronized (mgfVar.b) {
            wyh.q(mgfVar.f > 0);
            mgfVar.f--;
        }
        mgfVar.b();
    }
}
