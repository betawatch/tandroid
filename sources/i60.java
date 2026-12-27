// default package

import android.media.MediaCodec;
import android.media.metrics.LogSessionId;
import j$.util.Objects;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class i60 extends q9a {
    public final qf3 e;
    public final b50 f;
    public final se3 g;
    public final se3 h;
    public final t20 i;
    public final v20 j;
    public final bx4 k;
    public boolean l;
    public long m;
    public se3 n;

    public i60(bx4 bx4Var, bx4 bx4Var2, m5e m5eVar, k14 k14Var, r06 r06Var, tfh tfhVar, wo2 wo2Var, jx7 jx7Var, iq2 iq2Var, LogSessionId logSessionId) {
        super(bx4Var, jx7Var);
        v20 v20Var;
        l6b l6bVar = new l6b(false);
        p06 p06Var = new p06(4);
        p06Var.d(r06Var);
        p06Var.c(l6bVar);
        t20 t20Var = new t20(tfhVar, p06Var.g());
        this.i = t20Var;
        this.k = bx4Var2;
        v20 c = t20Var.c(k14Var, bx4Var2);
        a50 a50Var = t20Var.c;
        b50 b50Var = a50Var.d;
        boolean equals = b50Var.equals(b50.e);
        int i = b50Var.a;
        v2h.q(!equals);
        ax4 ax4Var = new ax4();
        m5e m5eVar2 = m5eVar;
        String str = m5eVar2.b;
        if (str == null) {
            str = bx4Var.t;
            str.getClass();
        }
        ax4Var.s = ht7.n(str);
        ax4Var.O = i;
        ax4Var.M = b50Var.b;
        ax4Var.P = b50Var.c;
        bx4 bx4Var3 = new bx4(ax4Var);
        ax4 a = bx4Var3.a();
        a.s = ht7.n(q9a.i(bx4Var3, ((i16) jx7Var.b.a).a(1)));
        qf3 a2 = wo2Var.a(new bx4(a), logSessionId);
        bx4 bx4Var4 = a2.c;
        this.e = a2;
        try {
            int i2 = new b50(qf3.a(a2.d.getInputFormat(), a2.g, bx4Var4.m)).a;
            if (i2 != i) {
                t20Var.d();
                v2h.f(i2 == -1 || i2 > 0);
                l6bVar.c = i2;
                v20Var = t20Var.c(k14Var, bx4Var2);
                b50Var = a50Var.d;
            } else {
                v20Var = c;
            }
            this.j = v20Var;
            this.f = b50Var;
            this.g = new se3(0, 0);
            this.h = new se3(0, 0);
            if (!Objects.equals(bx4Var3.t, bx4Var4.t)) {
                hs a3 = m5eVar2.a();
                String n = ht7.n(bx4Var4.t);
                v2h.h(n == null || ht7.i(n), "Not an audio MIME type: %s", n);
                a3.c = n;
                m5eVar2 = a3.e();
            }
            iq2Var.A(m5eVar2);
        } catch (RuntimeException e) {
            flf.c("DefaultCodec", "MediaCodec error", e);
            throw a2.b(e);
        }
    }

    @Override // q9a
    public final jh5 j(k14 k14Var, bx4 bx4Var, int i) {
        if (this.l) {
            return this.i.c(k14Var, bx4Var);
        }
        this.l = true;
        v2h.q(bx4Var.equals(this.k));
        return this.j;
    }

    @Override // q9a
    public final se3 k() {
        qf3 qf3Var = this.e;
        ByteBuffer d = qf3Var.d();
        se3 se3Var = this.h;
        se3Var.c = d;
        if (d == null) {
            return null;
        }
        MediaCodec.BufferInfo bufferInfo = qf3Var.g(false) ? qf3Var.a : null;
        bufferInfo.getClass();
        se3Var.e = bufferInfo.presentationTimeUs;
        se3Var.setFlags(1);
        return se3Var;
    }

    @Override // q9a
    public final bx4 l() {
        qf3 qf3Var = this.e;
        qf3Var.g(false);
        return qf3Var.j;
    }

    @Override // q9a
    public final boolean m() {
        return this.e.e();
    }

    @Override // q9a
    public final boolean n() {
        boolean z;
        se3 se3Var = this.n;
        se3 se3Var2 = this.g;
        qf3 qf3Var = this.e;
        if (se3Var == null && !qf3Var.f(se3Var2)) {
            return false;
        }
        if (!this.i.b()) {
            return q();
        }
        if (this.n != null) {
            q();
        }
        ie3.c();
        if (this.n == null) {
            ByteBuffer byteBuffer = se3Var2.c;
            byteBuffer.getClass();
            if (byteBuffer.position() == 0) {
                z = true;
                v2h.q(z);
                long j = this.m;
                b50 b50Var = this.f;
                se3Var2.e = ((j / b50Var.d) * 1000000) / b50Var.a;
                se3Var2.addFlag(4);
                se3Var2.c();
                qf3Var.h(se3Var2);
                return false;
            }
        }
        z = false;
        v2h.q(z);
        long j2 = this.m;
        b50 b50Var2 = this.f;
        se3Var2.e = ((j2 / b50Var2.d) * 1000000) / b50Var2.a;
        se3Var2.addFlag(4);
        se3Var2.c();
        qf3Var.h(se3Var2);
        return false;
    }

    @Override // q9a
    public final void o() {
        this.i.d();
        this.e.i();
    }

    @Override // q9a
    public final void p() {
        this.e.j();
    }

    public final boolean q() {
        t20 t20Var;
        se3 se3Var = this.n;
        if (se3Var == null) {
            se3Var = this.g;
        }
        ByteBuffer byteBuffer = se3Var.c;
        byteBuffer.getClass();
        while (true) {
            t20Var = this.i;
            if (t20Var.b() || !t20Var.a().hasRemaining() || byteBuffer.remaining() <= 0) {
                break;
            }
            ByteBuffer a = t20Var.a();
            int min = Math.min(a.remaining(), byteBuffer.remaining());
            int limit = a.limit();
            a.limit(a.position() + min);
            byteBuffer.put(a);
            a.limit(limit);
        }
        if (byteBuffer.remaining() != 0 && !t20Var.b()) {
            this.n = se3Var;
            return false;
        }
        long j = this.m;
        b50 b50Var = this.f;
        se3Var.e = ((j / b50Var.d) * 1000000) / b50Var.a;
        this.m = j + byteBuffer.position();
        se3Var.setFlags(0);
        se3Var.c();
        this.e.h(se3Var);
        this.n = null;
        return true;
    }
}
