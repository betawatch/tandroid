// default package

import android.media.MediaCodec;
import android.media.metrics.LogSessionId;
import j$.util.Objects;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class t50 extends a1a {
    public final uc3 e;
    public final m40 f;
    public final wb3 g;
    public final wb3 h;
    public final e20 i;
    public final g20 j;
    public final dt4 k;
    public boolean l;
    public long m;
    public wb3 n;

    public t50(dt4 dt4Var, dt4 dt4Var2, aye ayeVar, jy3 jy3Var, dv5 dv5Var, chi chiVar, im2 im2Var, tq7 tq7Var, un2 un2Var, LogSessionId logSessionId) {
        super(dt4Var, tq7Var);
        g20 g20Var;
        iwa iwaVar = new iwa(false);
        bv5 bv5Var = new bv5(4);
        bv5Var.d(dv5Var);
        bv5Var.c(iwaVar);
        e20 e20Var = new e20(chiVar, bv5Var.g());
        this.i = e20Var;
        this.k = dt4Var2;
        g20 c = e20Var.c(jy3Var, dt4Var2);
        l40 l40Var = e20Var.c;
        m40 m40Var = l40Var.d;
        boolean equals = m40Var.equals(m40.e);
        int i = m40Var.a;
        evh.q(!equals);
        ct4 ct4Var = new ct4();
        aye ayeVar2 = ayeVar;
        String str = ayeVar2.b;
        if (str == null) {
            str = dt4Var.t;
            str.getClass();
        }
        ct4Var.s = sm7.n(str);
        ct4Var.O = i;
        ct4Var.M = m40Var.b;
        ct4Var.P = m40Var.c;
        dt4 dt4Var3 = new dt4(ct4Var);
        ct4 a = dt4Var3.a();
        a.s = sm7.n(a1a.i(dt4Var3, ((uv5) tq7Var.b.b).a(1)));
        uc3 b = im2Var.b(new dt4(a), logSessionId);
        dt4 dt4Var4 = b.c;
        this.e = b;
        try {
            int i2 = new m40(uc3.a(b.d.getInputFormat(), b.g, dt4Var4.m)).a;
            if (i2 != i) {
                e20Var.d();
                evh.f(i2 == -1 || i2 > 0);
                iwaVar.c = i2;
                g20Var = e20Var.c(jy3Var, dt4Var2);
                m40Var = l40Var.d;
            } else {
                g20Var = c;
            }
            this.j = g20Var;
            this.f = m40Var;
            this.g = new wb3(0, 0);
            this.h = new wb3(0, 0);
            if (!Objects.equals(dt4Var3.t, dt4Var4.t)) {
                ur a2 = ayeVar2.a();
                String n = sm7.n(dt4Var4.t);
                evh.h(n == null || sm7.i(n), "Not an audio MIME type: %s", n);
                a2.c = n;
                ayeVar2 = a2.e();
            }
            un2Var.E(ayeVar2);
        } catch (RuntimeException e) {
            cdg.c("DefaultCodec", "MediaCodec error", e);
            throw b.b(e);
        }
    }

    @Override // a1a
    public final hd5 j(jy3 jy3Var, dt4 dt4Var, int i) {
        if (this.l) {
            return this.i.c(jy3Var, dt4Var);
        }
        this.l = true;
        evh.q(dt4Var.equals(this.k));
        return this.j;
    }

    @Override // a1a
    public final wb3 k() {
        uc3 uc3Var = this.e;
        ByteBuffer d = uc3Var.d();
        wb3 wb3Var = this.h;
        wb3Var.c = d;
        if (d == null) {
            return null;
        }
        MediaCodec.BufferInfo bufferInfo = uc3Var.g(false) ? uc3Var.a : null;
        bufferInfo.getClass();
        wb3Var.e = bufferInfo.presentationTimeUs;
        wb3Var.setFlags(1);
        return wb3Var;
    }

    @Override // a1a
    public final dt4 l() {
        uc3 uc3Var = this.e;
        uc3Var.g(false);
        return uc3Var.j;
    }

    @Override // a1a
    public final boolean m() {
        return this.e.e();
    }

    @Override // a1a
    public final boolean n() {
        boolean z;
        wb3 wb3Var = this.n;
        wb3 wb3Var2 = this.g;
        uc3 uc3Var = this.e;
        if (wb3Var == null && !uc3Var.f(wb3Var2)) {
            return false;
        }
        if (!this.i.b()) {
            return q();
        }
        if (this.n != null) {
            q();
        }
        mb3.c();
        if (this.n == null) {
            ByteBuffer byteBuffer = wb3Var2.c;
            byteBuffer.getClass();
            if (byteBuffer.position() == 0) {
                z = true;
                evh.q(z);
                long j = this.m;
                m40 m40Var = this.f;
                wb3Var2.e = ((j / m40Var.d) * 1000000) / m40Var.a;
                wb3Var2.addFlag(4);
                wb3Var2.c();
                uc3Var.h(wb3Var2);
                return false;
            }
        }
        z = false;
        evh.q(z);
        long j2 = this.m;
        m40 m40Var2 = this.f;
        wb3Var2.e = ((j2 / m40Var2.d) * 1000000) / m40Var2.a;
        wb3Var2.addFlag(4);
        wb3Var2.c();
        uc3Var.h(wb3Var2);
        return false;
    }

    @Override // a1a
    public final void o() {
        this.i.d();
        this.e.i();
    }

    @Override // a1a
    public final void p() {
        this.e.j();
    }

    public final boolean q() {
        e20 e20Var;
        wb3 wb3Var = this.n;
        if (wb3Var == null) {
            wb3Var = this.g;
        }
        ByteBuffer byteBuffer = wb3Var.c;
        byteBuffer.getClass();
        while (true) {
            e20Var = this.i;
            if (e20Var.b() || !e20Var.a().hasRemaining() || byteBuffer.remaining() <= 0) {
                break;
            }
            ByteBuffer a = e20Var.a();
            int min = Math.min(a.remaining(), byteBuffer.remaining());
            int limit = a.limit();
            a.limit(a.position() + min);
            byteBuffer.put(a);
            a.limit(limit);
        }
        if (byteBuffer.remaining() != 0 && !e20Var.b()) {
            this.n = wb3Var;
            return false;
        }
        long j = this.m;
        m40 m40Var = this.f;
        wb3Var.e = ((j / m40Var.d) * 1000000) / m40Var.a;
        this.m = j + byteBuffer.position();
        wb3Var.setFlags(0);
        wb3Var.c();
        this.e.h(wb3Var);
        this.n = null;
        return true;
    }
}
