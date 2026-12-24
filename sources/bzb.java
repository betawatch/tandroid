// default package

import java.io.EOFException;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class bzb implements vmc {
    public final vmc a;
    public final yyb b;
    public azb g;
    public ix4 h;
    public boolean i;
    public int d = 0;
    public int e = 0;
    public byte[] f = ayc.b;
    public final ye8 c = new ye8();

    public bzb(vmc vmcVar, yyb yybVar) {
        this.a = vmcVar;
        this.b = yybVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    @Override // vmc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j, int i, int i2, int i3, umc umcVar) {
        bzb bzbVar;
        int i4;
        int i5;
        int i6;
        azb azbVar;
        byte[] bArr;
        zyb zybVar;
        gh ghVar;
        if (this.g == null) {
            this.a.a(j, i, i2, i3, umcVar);
            return;
        }
        alf.e("DRM on subtitles is not supported", umcVar == null);
        int i7 = (this.e - i3) - i2;
        try {
            azbVar = this.g;
            bArr = this.f;
            zybVar = zyb.c;
            ghVar = new gh((Object) this, j, i, (byte) 7);
            bzbVar = this;
            i4 = i2;
            i5 = i7;
        } catch (RuntimeException e) {
            e = e;
            bzbVar = this;
            i4 = i2;
            i5 = i7;
        }
        try {
            azbVar.s(bArr, i5, i4, zybVar, ghVar);
        } catch (RuntimeException e2) {
            e = e2;
            RuntimeException runtimeException = e;
            if (!bzbVar.i) {
                throw runtimeException;
            }
            j3e.h("SubtitleTranscodingTO", "Parsing subtitles failed, ignoring sample.", runtimeException);
            i6 = i5 + i4;
            bzbVar.d = i6;
            if (i6 != bzbVar.e) {
            }
        }
        i6 = i5 + i4;
        bzbVar.d = i6;
        if (i6 != bzbVar.e) {
            bzbVar.d = 0;
            bzbVar.e = 0;
        }
    }

    @Override // vmc
    public final void b(ye8 ye8Var, int i, int i2) {
        if (this.g == null) {
            this.a.b(ye8Var, i, i2);
            return;
        }
        h(i);
        ye8Var.k(this.e, i, this.f);
        this.e += i;
    }

    @Override // vmc
    public final int c(ec3 ec3Var, int i, boolean z) {
        if (this.g == null) {
            return this.a.c(ec3Var, i, z);
        }
        h(i);
        int read = ec3Var.read(this.f, this.e, i);
        if (read != -1) {
            this.e += read;
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // vmc
    public final /* synthetic */ void e(int i, ye8 ye8Var) {
        xyb.e(this, ye8Var, i);
    }

    @Override // vmc
    public final int f(ec3 ec3Var, int i, boolean z) {
        return c(ec3Var, i, z);
    }

    @Override // vmc
    public final void g(ix4 ix4Var) {
        ix4Var.t.getClass();
        String str = ix4Var.t;
        alf.f(zt7.h(str) == 3);
        boolean equals = ix4Var.equals(this.h);
        yyb yybVar = this.b;
        if (!equals) {
            this.h = ix4Var;
            this.g = yybVar.t(ix4Var) ? yybVar.M(ix4Var) : null;
        }
        azb azbVar = this.g;
        vmc vmcVar = this.a;
        if (azbVar == null) {
            vmcVar.g(ix4Var);
            return;
        }
        hx4 a = ix4Var.a();
        a.s = zt7.n("application/x-media3-cues");
        a.k = str;
        a.x = Long.MAX_VALUE;
        a.T = yybVar.W0(ix4Var);
        xyb.t(a, vmcVar);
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

    @Override // vmc
    public final void d(long j) {
    }
}
