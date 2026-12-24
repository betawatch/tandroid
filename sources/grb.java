// default package

import java.io.EOFException;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class grb implements wec {
    public final wec a;
    public final drb b;
    public frb g;
    public is4 h;
    public boolean i;
    public int d = 0;
    public int e = 0;
    public byte[] f = spc.b;
    public final m88 c = new m88();

    public grb(wec wecVar, drb drbVar) {
        this.a = wecVar;
        this.b = drbVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    @Override // wec
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j, int i, int i2, int i3, vec vecVar) {
        grb grbVar;
        int i4;
        int i5;
        int i6;
        frb frbVar;
        byte[] bArr;
        erb erbVar;
        fg fgVar;
        if (this.g == null) {
            this.a.a(j, i, i2, i3, vecVar);
            return;
        }
        vaf.e("DRM on subtitles is not supported", vecVar == null);
        int i7 = (this.e - i3) - i2;
        try {
            frbVar = this.g;
            bArr = this.f;
            erbVar = erb.c;
            fgVar = new fg((Object) this, j, i, (byte) 7);
            grbVar = this;
            i4 = i2;
            i5 = i7;
        } catch (RuntimeException e) {
            e = e;
            grbVar = this;
            i4 = i2;
            i5 = i7;
        }
        try {
            frbVar.n(bArr, i5, i4, erbVar, fgVar);
        } catch (RuntimeException e2) {
            e = e2;
            RuntimeException runtimeException = e;
            if (!grbVar.i) {
                throw runtimeException;
            }
            rtd.g("SubtitleTranscodingTO", "Parsing subtitles failed, ignoring sample.", runtimeException);
            i6 = i5 + i4;
            grbVar.d = i6;
            if (i6 != grbVar.e) {
            }
        }
        i6 = i5 + i4;
        grbVar.d = i6;
        if (i6 != grbVar.e) {
            grbVar.d = 0;
            grbVar.e = 0;
        }
    }

    @Override // wec
    public final void b(m88 m88Var, int i, int i2) {
        if (this.g == null) {
            this.a.b(m88Var, i, i2);
            return;
        }
        h(i);
        m88Var.k(this.e, i, this.f);
        this.e += i;
    }

    @Override // wec
    public final int c(p93 p93Var, int i, boolean z) {
        if (this.g == null) {
            return this.a.c(p93Var, i, z);
        }
        h(i);
        int read = p93Var.read(this.f, this.e, i);
        if (read != -1) {
            this.e += read;
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // wec
    public final /* synthetic */ void e(int i, m88 m88Var) {
        m0c.b(this, m88Var, i);
    }

    @Override // wec
    public final int f(p93 p93Var, int i, boolean z) {
        return c(p93Var, i, z);
    }

    @Override // wec
    public final void g(is4 is4Var) {
        is4Var.t.getClass();
        String str = is4Var.t;
        vaf.f(yn7.h(str) == 3);
        boolean equals = is4Var.equals(this.h);
        drb drbVar = this.b;
        if (!equals) {
            this.h = is4Var;
            this.g = drbVar.g(is4Var) ? drbVar.n(is4Var) : null;
        }
        frb frbVar = this.g;
        wec wecVar = this.a;
        if (frbVar == null) {
            wecVar.g(is4Var);
            return;
        }
        hs4 a = is4Var.a();
        a.s = yn7.n("application/x-media3-cues");
        a.k = str;
        a.x = Long.MAX_VALUE;
        a.T = drbVar.y(is4Var);
        m0c.v(a, wecVar);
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

    @Override // wec
    public final void d(long j) {
    }
}
