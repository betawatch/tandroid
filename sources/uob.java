// default package

import java.io.EOFException;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class uob implements dcc {
    public final dcc a;
    public final rob b;
    public tob g;
    public hs4 h;
    public boolean i;
    public int d = 0;
    public int e = 0;
    public byte[] f = nmc.b;
    public final s68 c = new s68();

    public uob(dcc dccVar, rob robVar) {
        this.a = dccVar;
        this.b = robVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    @Override // dcc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j, int i, int i2, int i3, ccc cccVar) {
        uob uobVar;
        int i4;
        int i5;
        int i6;
        tob tobVar;
        byte[] bArr;
        sob sobVar;
        fg fgVar;
        if (this.g == null) {
            this.a.a(j, i, i2, i3, cccVar);
            return;
        }
        k7f.e("DRM on subtitles is not supported", cccVar == null);
        int i7 = (this.e - i3) - i2;
        try {
            tobVar = this.g;
            bArr = this.f;
            sobVar = sob.c;
            fgVar = new fg((Object) this, j, i, (byte) 7);
            uobVar = this;
            i4 = i2;
            i5 = i7;
        } catch (RuntimeException e) {
            e = e;
            uobVar = this;
            i4 = i2;
            i5 = i7;
        }
        try {
            tobVar.m(bArr, i5, i4, sobVar, fgVar);
        } catch (RuntimeException e2) {
            e = e2;
            RuntimeException runtimeException = e;
            if (!uobVar.i) {
                throw runtimeException;
            }
            jqd.g("SubtitleTranscodingTO", "Parsing subtitles failed, ignoring sample.", runtimeException);
            i6 = i5 + i4;
            uobVar.d = i6;
            if (i6 != uobVar.e) {
            }
        }
        i6 = i5 + i4;
        uobVar.d = i6;
        if (i6 != uobVar.e) {
            uobVar.d = 0;
            uobVar.e = 0;
        }
    }

    @Override // dcc
    public final void b(s68 s68Var, int i, int i2) {
        if (this.g == null) {
            this.a.b(s68Var, i, i2);
            return;
        }
        h(i);
        s68Var.k(this.e, i, this.f);
        this.e += i;
    }

    @Override // dcc
    public final int c(u93 u93Var, int i, boolean z) {
        if (this.g == null) {
            return this.a.c(u93Var, i, z);
        }
        h(i);
        int read = u93Var.read(this.f, this.e, i);
        if (read != -1) {
            this.e += read;
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // dcc
    public final /* synthetic */ void e(int i, s68 s68Var) {
        j4c.b(this, s68Var, i);
    }

    @Override // dcc
    public final int f(u93 u93Var, int i, boolean z) {
        return c(u93Var, i, z);
    }

    @Override // dcc
    public final void g(hs4 hs4Var) {
        hs4Var.t.getClass();
        String str = hs4Var.t;
        k7f.f(tm7.h(str) == 3);
        boolean equals = hs4Var.equals(this.h);
        rob robVar = this.b;
        if (!equals) {
            this.h = hs4Var;
            this.g = robVar.g(hs4Var) ? robVar.p(hs4Var) : null;
        }
        tob tobVar = this.g;
        dcc dccVar = this.a;
        if (tobVar == null) {
            dccVar.g(hs4Var);
            return;
        }
        gs4 a = hs4Var.a();
        a.s = tm7.n("application/x-media3-cues");
        a.k = str;
        a.x = Long.MAX_VALUE;
        a.T = robVar.y(hs4Var);
        j4c.v(a, dccVar);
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

    @Override // dcc
    public final void d(long j) {
    }
}
