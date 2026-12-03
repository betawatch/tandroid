// default package

import java.io.EOFException;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class pkb implements v7c {
    public final v7c a;
    public final mkb b;
    public okb g;
    public er4 h;
    public boolean i;
    public int d = 0;
    public int e = 0;
    public byte[] f = hic.b;
    public final d38 c = new d38();

    public pkb(v7c v7cVar, mkb mkbVar) {
        this.a = v7cVar;
        this.b = mkbVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    @Override // v7c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j, int i, int i2, int i3, u7c u7cVar) {
        pkb pkbVar;
        int i4;
        int i5;
        int i6;
        okb okbVar;
        byte[] bArr;
        nkb nkbVar;
        tf tfVar;
        if (this.g == null) {
            this.a.a(j, i, i2, i3, u7cVar);
            return;
        }
        v2f.e("DRM on subtitles is not supported", u7cVar == null);
        int i7 = (this.e - i3) - i2;
        try {
            okbVar = this.g;
            bArr = this.f;
            nkbVar = nkb.c;
            tfVar = new tf((Object) this, j, i, (byte) 7);
            pkbVar = this;
            i4 = i2;
            i5 = i7;
        } catch (RuntimeException e) {
            e = e;
            pkbVar = this;
            i4 = i2;
            i5 = i7;
        }
        try {
            okbVar.E(bArr, i5, i4, nkbVar, tfVar);
        } catch (RuntimeException e2) {
            e = e2;
            RuntimeException runtimeException = e;
            if (!pkbVar.i) {
                throw runtimeException;
            }
            amd.g("SubtitleTranscodingTO", "Parsing subtitles failed, ignoring sample.", runtimeException);
            i6 = i5 + i4;
            pkbVar.d = i6;
            if (i6 != pkbVar.e) {
            }
        }
        i6 = i5 + i4;
        pkbVar.d = i6;
        if (i6 != pkbVar.e) {
            pkbVar.d = 0;
            pkbVar.e = 0;
        }
    }

    @Override // v7c
    public final void b(d38 d38Var, int i, int i2) {
        if (this.g == null) {
            this.a.b(d38Var, i, i2);
            return;
        }
        h(i);
        d38Var.k(this.e, i, this.f);
        this.e += i;
    }

    @Override // v7c
    public final int c(z83 z83Var, int i, boolean z) {
        if (this.g == null) {
            return this.a.c(z83Var, i, z);
        }
        h(i);
        int read = z83Var.read(this.f, this.e, i);
        if (read != -1) {
            this.e += read;
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // v7c
    public final /* synthetic */ void e(int i, d38 d38Var) {
        zzb.b(this, d38Var, i);
    }

    @Override // v7c
    public final int f(z83 z83Var, int i, boolean z) {
        return c(z83Var, i, z);
    }

    @Override // v7c
    public final void g(er4 er4Var) {
        er4Var.t.getClass();
        String str = er4Var.t;
        v2f.f(jk7.h(str) == 3);
        boolean equals = er4Var.equals(this.h);
        mkb mkbVar = this.b;
        if (!equals) {
            this.h = er4Var;
            this.g = mkbVar.k(er4Var) ? mkbVar.w(er4Var) : null;
        }
        okb okbVar = this.g;
        v7c v7cVar = this.a;
        if (okbVar == null) {
            v7cVar.g(er4Var);
            return;
        }
        dr4 a = er4Var.a();
        a.s = jk7.n("application/x-media3-cues");
        a.k = str;
        a.x = Long.MAX_VALUE;
        a.T = mkbVar.B(er4Var);
        zzb.v(a, v7cVar);
    }

    public final void h(int i) {
        int length = this.f.length;
        int i2 = this.e;
        if (length - i2 >= i) {
            return;
        }
        int i3 = i2 - this.d;
        int max = Math.max(i3 << 1, i + i3);
        byte[] bArr = this.f;
        byte[] bArr2 = max <= bArr.length ? bArr : new byte[max];
        System.arraycopy(bArr, this.d, bArr2, 0, i3);
        this.d = 0;
        this.e = i3;
        this.f = bArr2;
    }

    @Override // v7c
    public final void d(long j) {
    }
}
