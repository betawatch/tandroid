// default package

import java.io.EOFException;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class okb implements u7c {
    public final u7c a;
    public final lkb b;
    public nkb g;
    public cr4 h;
    public boolean i;
    public int d = 0;
    public int e = 0;
    public byte[] f = gic.b;
    public final c38 c = new c38();

    public okb(u7c u7cVar, lkb lkbVar) {
        this.a = u7cVar;
        this.b = lkbVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    @Override // u7c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j, int i, int i2, int i3, t7c t7cVar) {
        okb okbVar;
        int i4;
        int i5;
        int i6;
        nkb nkbVar;
        byte[] bArr;
        mkb mkbVar;
        sf sfVar;
        if (this.g == null) {
            this.a.a(j, i, i2, i3, t7cVar);
            return;
        }
        v2f.e("DRM on subtitles is not supported", t7cVar == null);
        int i7 = (this.e - i3) - i2;
        try {
            nkbVar = this.g;
            bArr = this.f;
            mkbVar = mkb.c;
            sfVar = new sf((Object) this, j, i, (byte) 7);
            okbVar = this;
            i4 = i2;
            i5 = i7;
        } catch (RuntimeException e) {
            e = e;
            okbVar = this;
            i4 = i2;
            i5 = i7;
        }
        try {
            nkbVar.E(bArr, i5, i4, mkbVar, sfVar);
        } catch (RuntimeException e2) {
            e = e2;
            RuntimeException runtimeException = e;
            if (!okbVar.i) {
                throw runtimeException;
            }
            amd.g("SubtitleTranscodingTO", "Parsing subtitles failed, ignoring sample.", runtimeException);
            i6 = i5 + i4;
            okbVar.d = i6;
            if (i6 != okbVar.e) {
            }
        }
        i6 = i5 + i4;
        okbVar.d = i6;
        if (i6 != okbVar.e) {
            okbVar.d = 0;
            okbVar.e = 0;
        }
    }

    @Override // u7c
    public final void b(c38 c38Var, int i, int i2) {
        if (this.g == null) {
            this.a.b(c38Var, i, i2);
            return;
        }
        h(i);
        c38Var.k(this.e, i, this.f);
        this.e += i;
    }

    @Override // u7c
    public final int c(y83 y83Var, int i, boolean z) {
        if (this.g == null) {
            return this.a.c(y83Var, i, z);
        }
        h(i);
        int read = y83Var.read(this.f, this.e, i);
        if (read != -1) {
            this.e += read;
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // u7c
    public final /* synthetic */ void e(int i, c38 c38Var) {
        ttb.b(this, c38Var, i);
    }

    @Override // u7c
    public final int f(y83 y83Var, int i, boolean z) {
        return c(y83Var, i, z);
    }

    @Override // u7c
    public final void g(cr4 cr4Var) {
        cr4Var.t.getClass();
        String str = cr4Var.t;
        v2f.f(ik7.h(str) == 3);
        boolean equals = cr4Var.equals(this.h);
        lkb lkbVar = this.b;
        if (!equals) {
            this.h = cr4Var;
            this.g = lkbVar.k(cr4Var) ? lkbVar.w(cr4Var) : null;
        }
        nkb nkbVar = this.g;
        u7c u7cVar = this.a;
        if (nkbVar == null) {
            u7cVar.g(cr4Var);
            return;
        }
        br4 a = cr4Var.a();
        a.s = ik7.n("application/x-media3-cues");
        a.k = str;
        a.x = Long.MAX_VALUE;
        a.T = lkbVar.B(cr4Var);
        ttb.v(a, u7cVar);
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

    @Override // u7c
    public final void d(long j) {
    }
}
