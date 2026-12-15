// default package

import java.io.EOFException;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class nob implements wbc {
    public final wbc a;
    public final kob b;
    public mob g;
    public fs4 h;
    public boolean i;
    public int d = 0;
    public int e = 0;
    public byte[] f = gmc.b;
    public final p68 c = new p68();

    public nob(wbc wbcVar, kob kobVar) {
        this.a = wbcVar;
        this.b = kobVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    @Override // wbc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j, int i, int i2, int i3, vbc vbcVar) {
        nob nobVar;
        int i4;
        int i5;
        int i6;
        mob mobVar;
        byte[] bArr;
        lob lobVar;
        fg fgVar;
        if (this.g == null) {
            this.a.a(j, i, i2, i3, vbcVar);
            return;
        }
        a7f.e("DRM on subtitles is not supported", vbcVar == null);
        int i7 = (this.e - i3) - i2;
        try {
            mobVar = this.g;
            bArr = this.f;
            lobVar = lob.c;
            fgVar = new fg((Object) this, j, i, (byte) 7);
            nobVar = this;
            i4 = i2;
            i5 = i7;
        } catch (RuntimeException e) {
            e = e;
            nobVar = this;
            i4 = i2;
            i5 = i7;
        }
        try {
            mobVar.l(bArr, i5, i4, lobVar, fgVar);
        } catch (RuntimeException e2) {
            e = e2;
            RuntimeException runtimeException = e;
            if (!nobVar.i) {
                throw runtimeException;
            }
            zpd.g("SubtitleTranscodingTO", "Parsing subtitles failed, ignoring sample.", runtimeException);
            i6 = i5 + i4;
            nobVar.d = i6;
            if (i6 != nobVar.e) {
            }
        }
        i6 = i5 + i4;
        nobVar.d = i6;
        if (i6 != nobVar.e) {
            nobVar.d = 0;
            nobVar.e = 0;
        }
    }

    @Override // wbc
    public final void b(p68 p68Var, int i, int i2) {
        if (this.g == null) {
            this.a.b(p68Var, i, i2);
            return;
        }
        h(i);
        p68Var.k(this.e, i, this.f);
        this.e += i;
    }

    @Override // wbc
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

    @Override // wbc
    public final /* synthetic */ void e(int i, p68 p68Var) {
        c4c.b(this, p68Var, i);
    }

    @Override // wbc
    public final int f(u93 u93Var, int i, boolean z) {
        return c(u93Var, i, z);
    }

    @Override // wbc
    public final void g(fs4 fs4Var) {
        fs4Var.t.getClass();
        String str = fs4Var.t;
        a7f.f(qm7.h(str) == 3);
        boolean equals = fs4Var.equals(this.h);
        kob kobVar = this.b;
        if (!equals) {
            this.h = fs4Var;
            this.g = kobVar.g(fs4Var) ? kobVar.p(fs4Var) : null;
        }
        mob mobVar = this.g;
        wbc wbcVar = this.a;
        if (mobVar == null) {
            wbcVar.g(fs4Var);
            return;
        }
        es4 a = fs4Var.a();
        a.s = qm7.n("application/x-media3-cues");
        a.k = str;
        a.x = Long.MAX_VALUE;
        a.T = kobVar.y(fs4Var);
        c4c.v(a, wbcVar);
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

    @Override // wbc
    public final void d(long j) {
    }
}
