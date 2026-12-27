// default package

import java.io.EOFException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class oxb implements m4e {
    public final m4e a;
    public final lxb b;
    public nxb g;
    public bx4 h;
    public boolean i;
    public int d = 0;
    public int e = 0;
    public byte[] f = ufe.b;
    public final td8 c = new td8();

    public oxb(m4e m4eVar, lxb lxbVar) {
        this.a = m4eVar;
        this.b = lxbVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    @Override // m4e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j, int i, int i2, int i3, l4e l4eVar) {
        oxb oxbVar;
        int i4;
        int i5;
        int i6;
        nxb nxbVar;
        byte[] bArr;
        mxb mxbVar;
        fh fhVar;
        if (this.g == null) {
            this.a.a(j, i, i2, i3, l4eVar);
            return;
        }
        v2h.e("DRM on subtitles is not supported", l4eVar == null);
        int i7 = (this.e - i3) - i2;
        try {
            nxbVar = this.g;
            bArr = this.f;
            mxbVar = mxb.c;
            fhVar = new fh((Object) this, j, i, (byte) 7);
            oxbVar = this;
            i4 = i2;
            i5 = i7;
        } catch (RuntimeException e) {
            e = e;
            oxbVar = this;
            i4 = i2;
            i5 = i7;
        }
        try {
            nxbVar.u(bArr, i5, i4, mxbVar, fhVar);
        } catch (RuntimeException e2) {
            e = e2;
            RuntimeException runtimeException = e;
            if (!oxbVar.i) {
                throw runtimeException;
            }
            flf.h("SubtitleTranscodingTO", "Parsing subtitles failed, ignoring sample.", runtimeException);
            i6 = i5 + i4;
            oxbVar.d = i6;
            if (i6 != oxbVar.e) {
            }
        }
        i6 = i5 + i4;
        oxbVar.d = i6;
        if (i6 != oxbVar.e) {
            oxbVar.d = 0;
            oxbVar.e = 0;
        }
    }

    @Override // m4e
    public final void b(td8 td8Var, int i, int i2) {
        if (this.g == null) {
            this.a.b(td8Var, i, i2);
            return;
        }
        h(i);
        td8Var.k(this.e, i, this.f);
        this.e += i;
    }

    @Override // m4e
    public final int c(vb3 vb3Var, int i, boolean z) {
        if (this.g == null) {
            return this.a.c(vb3Var, i, z);
        }
        h(i);
        int read = vb3Var.read(this.f, this.e, i);
        if (read != -1) {
            this.e += read;
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // m4e
    public final /* synthetic */ void e(int i, td8 td8Var) {
        uwb.e(this, td8Var, i);
    }

    @Override // m4e
    public final int f(vb3 vb3Var, int i, boolean z) {
        return c(vb3Var, i, z);
    }

    @Override // m4e
    public final void g(bx4 bx4Var) {
        bx4Var.t.getClass();
        String str = bx4Var.t;
        v2h.f(ht7.h(str) == 3);
        boolean equals = bx4Var.equals(this.h);
        lxb lxbVar = this.b;
        if (!equals) {
            this.h = bx4Var;
            this.g = lxbVar.t(bx4Var) ? lxbVar.X(bx4Var) : null;
        }
        nxb nxbVar = this.g;
        m4e m4eVar = this.a;
        if (nxbVar == null) {
            m4eVar.g(bx4Var);
            return;
        }
        ax4 a = bx4Var.a();
        a.s = ht7.n("application/x-media3-cues");
        a.k = str;
        a.x = Long.MAX_VALUE;
        a.T = lxbVar.U0(bx4Var);
        uwb.t(a, m4eVar);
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

    @Override // m4e
    public final void d(long j) {
    }
}
