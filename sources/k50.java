// default package

import android.media.MediaCodec;
import android.media.metrics.LogSessionId;
import j$.util.Objects;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class k50 extends j9a {
    public final we3 e;
    public final c40 f;
    public final xd3 g;
    public final xd3 h;
    public final v10 i;
    public final x10 j;
    public final ew4 k;
    public boolean l;
    public long m;
    public xd3 n;

    public k50(ew4 ew4Var, ew4 ew4Var2, qlc qlcVar, j04 j04Var, uz5 uz5Var, pvf pvfVar, do2 do2Var, qw7 qw7Var, pp2 pp2Var, LogSessionId logSessionId) {
        super(ew4Var, qw7Var);
        x10 x10Var;
        v5b v5bVar = new v5b(false);
        sz5 sz5Var = new sz5(4);
        sz5Var.d(uz5Var);
        sz5Var.c(v5bVar);
        v10 v10Var = new v10(pvfVar, sz5Var.g());
        this.i = v10Var;
        this.k = ew4Var2;
        x10 c = v10Var.c(j04Var, ew4Var2);
        b40 b40Var = v10Var.c;
        c40 c40Var = b40Var.d;
        boolean equals = c40Var.equals(c40.e);
        int i = c40Var.a;
        nif.q(!equals);
        dw4 dw4Var = new dw4();
        qlc qlcVar2 = qlcVar;
        String str = qlcVar2.b;
        if (str == null) {
            str = ew4Var.t;
            str.getClass();
        }
        dw4Var.s = ns7.n(str);
        dw4Var.O = i;
        dw4Var.M = c40Var.b;
        dw4Var.P = c40Var.c;
        ew4 ew4Var3 = new ew4(dw4Var);
        dw4 a = ew4Var3.a();
        a.s = ns7.n(j9a.i(ew4Var3, ((l06) qw7Var.b.a).a(1)));
        we3 a2 = do2Var.a(new ew4(a), logSessionId);
        ew4 ew4Var4 = a2.c;
        this.e = a2;
        try {
            int i2 = new c40(we3.a(a2.d.getInputFormat(), a2.g, ew4Var4.m)).a;
            if (i2 != i) {
                v10Var.d();
                nif.f(i2 == -1 || i2 > 0);
                v5bVar.c = i2;
                x10Var = v10Var.c(j04Var, ew4Var2);
                c40Var = b40Var.d;
            } else {
                x10Var = c;
            }
            this.j = x10Var;
            this.f = c40Var;
            this.g = new xd3(0, 0);
            this.h = new xd3(0, 0);
            if (!Objects.equals(ew4Var3.t, ew4Var4.t)) {
                jr a3 = qlcVar2.a();
                String n = ns7.n(ew4Var4.t);
                nif.h(n == null || ns7.i(n), "Not an audio MIME type: %s", n);
                a3.c = n;
                qlcVar2 = a3.e();
            }
            pp2Var.C(qlcVar2);
        } catch (RuntimeException e) {
            v0e.c("DefaultCodec", "MediaCodec error", e);
            throw a2.b(e);
        }
    }

    @Override // j9a
    public final ng5 j(j04 j04Var, ew4 ew4Var, int i) {
        if (this.l) {
            return this.i.c(j04Var, ew4Var);
        }
        this.l = true;
        nif.q(ew4Var.equals(this.k));
        return this.j;
    }

    @Override // j9a
    public final xd3 k() {
        we3 we3Var = this.e;
        ByteBuffer d = we3Var.d();
        xd3 xd3Var = this.h;
        xd3Var.c = d;
        if (d == null) {
            return null;
        }
        MediaCodec.BufferInfo bufferInfo = we3Var.g(false) ? we3Var.a : null;
        bufferInfo.getClass();
        xd3Var.e = bufferInfo.presentationTimeUs;
        xd3Var.setFlags(1);
        return xd3Var;
    }

    @Override // j9a
    public final ew4 l() {
        we3 we3Var = this.e;
        we3Var.g(false);
        return we3Var.j;
    }

    @Override // j9a
    public final boolean m() {
        return this.e.e();
    }

    @Override // j9a
    public final boolean n() {
        boolean z;
        xd3 xd3Var = this.n;
        xd3 xd3Var2 = this.g;
        we3 we3Var = this.e;
        if (xd3Var == null && !we3Var.f(xd3Var2)) {
            return false;
        }
        if (!this.i.b()) {
            return q();
        }
        if (this.n != null) {
            q();
        }
        nd3.c();
        if (this.n == null) {
            ByteBuffer byteBuffer = xd3Var2.c;
            byteBuffer.getClass();
            if (byteBuffer.position() == 0) {
                z = true;
                nif.q(z);
                long j = this.m;
                c40 c40Var = this.f;
                xd3Var2.e = ((j / c40Var.d) * 1000000) / c40Var.a;
                xd3Var2.addFlag(4);
                xd3Var2.e();
                we3Var.h(xd3Var2);
                return false;
            }
        }
        z = false;
        nif.q(z);
        long j2 = this.m;
        c40 c40Var2 = this.f;
        xd3Var2.e = ((j2 / c40Var2.d) * 1000000) / c40Var2.a;
        xd3Var2.addFlag(4);
        xd3Var2.e();
        we3Var.h(xd3Var2);
        return false;
    }

    @Override // j9a
    public final void o() {
        this.i.d();
        this.e.i();
    }

    @Override // j9a
    public final void p() {
        this.e.j();
    }

    public final boolean q() {
        v10 v10Var;
        xd3 xd3Var = this.n;
        if (xd3Var == null) {
            xd3Var = this.g;
        }
        ByteBuffer byteBuffer = xd3Var.c;
        byteBuffer.getClass();
        while (true) {
            v10Var = this.i;
            if (v10Var.b() || !v10Var.a().hasRemaining() || byteBuffer.remaining() <= 0) {
                break;
            }
            ByteBuffer a = v10Var.a();
            int min = Math.min(a.remaining(), byteBuffer.remaining());
            int limit = a.limit();
            a.limit(a.position() + min);
            byteBuffer.put(a);
            a.limit(limit);
        }
        if (byteBuffer.remaining() != 0 && !v10Var.b()) {
            this.n = xd3Var;
            return false;
        }
        long j = this.m;
        c40 c40Var = this.f;
        xd3Var.e = ((j / c40Var.d) * 1000000) / c40Var.a;
        this.m = j + byteBuffer.position();
        xd3Var.setFlags(0);
        xd3Var.e();
        this.e.h(xd3Var);
        this.n = null;
        return true;
    }
}
