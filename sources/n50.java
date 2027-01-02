// default package

import android.media.MediaCodec;
import android.media.metrics.LogSessionId;
import j$.util.Objects;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class n50 extends ns9 {
    public final ba3 e;
    public final g40 f;
    public final d93 g;
    public final d93 h;
    public final y10 i;
    public final a20 j;
    public final wo4 k;
    public boolean l;
    public long m;
    public d93 n;

    public n50(wo4 wo4Var, wo4 wo4Var2, o9f o9fVar, iv3 iv3Var, xp5 xp5Var, asi asiVar, ak2 ak2Var, el7 el7Var, ll2 ll2Var, LogSessionId logSessionId) {
        super(wo4Var, el7Var);
        a20 a20Var;
        pma pmaVar = new pma(false);
        vp5 vp5Var = new vp5(4);
        vp5Var.d(xp5Var);
        vp5Var.c(pmaVar);
        y10 y10Var = new y10(asiVar, vp5Var.g());
        this.i = y10Var;
        this.k = wo4Var2;
        a20 c = y10Var.c(iv3Var, wo4Var2);
        f40 f40Var = y10Var.c;
        g40 g40Var = f40Var.d;
        boolean equals = g40Var.equals(g40.e);
        int i = g40Var.a;
        d7i.q(!equals);
        vo4 vo4Var = new vo4();
        o9f o9fVar2 = o9fVar;
        String str = o9fVar2.b;
        if (str == null) {
            str = wo4Var.t;
            str.getClass();
        }
        vo4Var.s = ch7.n(str);
        vo4Var.O = i;
        vo4Var.M = g40Var.b;
        vo4Var.P = g40Var.c;
        wo4 wo4Var3 = new wo4(vo4Var);
        vo4 a = wo4Var3.a();
        a.s = ch7.n(ns9.i(wo4Var3, ((oq5) el7Var.b.b).a(1)));
        ba3 a2 = ak2Var.a(new wo4(a), logSessionId);
        wo4 wo4Var4 = a2.c;
        this.e = a2;
        try {
            int i2 = new g40(ba3.a(a2.d.getInputFormat(), a2.g, wo4Var4.m)).a;
            if (i2 != i) {
                y10Var.d();
                d7i.f(i2 == -1 || i2 > 0);
                pmaVar.c = i2;
                a20Var = y10Var.c(iv3Var, wo4Var2);
                g40Var = f40Var.d;
            } else {
                a20Var = c;
            }
            this.j = a20Var;
            this.f = g40Var;
            this.g = new d93(0, 0);
            this.h = new d93(0, 0);
            if (!Objects.equals(wo4Var3.t, wo4Var4.t)) {
                wr a3 = o9fVar2.a();
                String n = ch7.n(wo4Var4.t);
                d7i.h(n == null || ch7.i(n), "Not an audio MIME type: %s", n);
                a3.c = n;
                o9fVar2 = a3.e();
            }
            ll2Var.F(o9fVar2);
        } catch (RuntimeException e) {
            dog.c("DefaultCodec", "MediaCodec error", e);
            throw a2.b(e);
        }
    }

    @Override // ns9
    public final t85 j(iv3 iv3Var, wo4 wo4Var, int i) {
        if (this.l) {
            return this.i.c(iv3Var, wo4Var);
        }
        this.l = true;
        d7i.q(wo4Var.equals(this.k));
        return this.j;
    }

    @Override // ns9
    public final d93 k() {
        ba3 ba3Var = this.e;
        ByteBuffer d = ba3Var.d();
        d93 d93Var = this.h;
        d93Var.c = d;
        if (d == null) {
            return null;
        }
        MediaCodec.BufferInfo bufferInfo = ba3Var.g(false) ? ba3Var.a : null;
        bufferInfo.getClass();
        d93Var.e = bufferInfo.presentationTimeUs;
        d93Var.setFlags(1);
        return d93Var;
    }

    @Override // ns9
    public final wo4 l() {
        ba3 ba3Var = this.e;
        ba3Var.g(false);
        return ba3Var.j;
    }

    @Override // ns9
    public final boolean m() {
        return this.e.e();
    }

    @Override // ns9
    public final boolean n() {
        boolean z;
        d93 d93Var = this.n;
        d93 d93Var2 = this.g;
        ba3 ba3Var = this.e;
        if (d93Var == null && !ba3Var.f(d93Var2)) {
            return false;
        }
        if (!this.i.b()) {
            return q();
        }
        if (this.n != null) {
            q();
        }
        t83.c();
        if (this.n == null) {
            ByteBuffer byteBuffer = d93Var2.c;
            byteBuffer.getClass();
            if (byteBuffer.position() == 0) {
                z = true;
                d7i.q(z);
                long j = this.m;
                g40 g40Var = this.f;
                d93Var2.e = ((j / g40Var.d) * 1000000) / g40Var.a;
                d93Var2.addFlag(4);
                d93Var2.d();
                ba3Var.h(d93Var2);
                return false;
            }
        }
        z = false;
        d7i.q(z);
        long j2 = this.m;
        g40 g40Var2 = this.f;
        d93Var2.e = ((j2 / g40Var2.d) * 1000000) / g40Var2.a;
        d93Var2.addFlag(4);
        d93Var2.d();
        ba3Var.h(d93Var2);
        return false;
    }

    @Override // ns9
    public final void o() {
        this.i.d();
        this.e.i();
    }

    @Override // ns9
    public final void p() {
        this.e.j();
    }

    public final boolean q() {
        y10 y10Var;
        d93 d93Var = this.n;
        if (d93Var == null) {
            d93Var = this.g;
        }
        ByteBuffer byteBuffer = d93Var.c;
        byteBuffer.getClass();
        while (true) {
            y10Var = this.i;
            if (y10Var.b() || !y10Var.a().hasRemaining() || byteBuffer.remaining() <= 0) {
                break;
            }
            ByteBuffer a = y10Var.a();
            int min = Math.min(a.remaining(), byteBuffer.remaining());
            int limit = a.limit();
            a.limit(a.position() + min);
            byteBuffer.put(a);
            a.limit(limit);
        }
        if (byteBuffer.remaining() != 0 && !y10Var.b()) {
            this.n = d93Var;
            return false;
        }
        long j = this.m;
        g40 g40Var = this.f;
        d93Var.e = ((j / g40Var.d) * 1000000) / g40Var.a;
        this.m = j + byteBuffer.position();
        d93Var.setFlags(0);
        d93Var.d();
        this.e.h(d93Var);
        this.n = null;
        return true;
    }
}
