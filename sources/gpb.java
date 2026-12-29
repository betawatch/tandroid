// default package

import java.io.EOFException;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class gpb implements e0f {
    public final e0f a;
    public final dpb b;
    public fpb g;
    public et4 h;
    public boolean i;
    public int d = 0;
    public int e = 0;
    public byte[] f = lbf.b;
    public final r88 c = new r88();

    public gpb(e0f e0fVar, dpb dpbVar) {
        this.a = e0fVar;
        this.b = dpbVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    @Override // e0f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j, int i, int i2, int i3, d0f d0fVar) {
        gpb gpbVar;
        int i4;
        int i5;
        int i6;
        fpb fpbVar;
        byte[] bArr;
        epb epbVar;
        ch chVar;
        if (this.g == null) {
            this.a.a(j, i, i2, i3, d0fVar);
            return;
        }
        wyh.e("DRM on subtitles is not supported", d0fVar == null);
        int i7 = (this.e - i3) - i2;
        try {
            fpbVar = this.g;
            bArr = this.f;
            epbVar = epb.c;
            chVar = new ch((Object) this, j, i, (byte) 7);
            gpbVar = this;
            i4 = i2;
            i5 = i7;
        } catch (RuntimeException e) {
            e = e;
            gpbVar = this;
            i4 = i2;
            i5 = i7;
        }
        try {
            fpbVar.k0(bArr, i5, i4, epbVar, chVar);
        } catch (RuntimeException e2) {
            e = e2;
            RuntimeException runtimeException = e;
            if (!gpbVar.i) {
                throw runtimeException;
            }
            tgg.h("SubtitleTranscodingTO", "Parsing subtitles failed, ignoring sample.", runtimeException);
            i6 = i5 + i4;
            gpbVar.d = i6;
            if (i6 != gpbVar.e) {
            }
        }
        i6 = i5 + i4;
        gpbVar.d = i6;
        if (i6 != gpbVar.e) {
            gpbVar.d = 0;
            gpbVar.e = 0;
        }
    }

    @Override // e0f
    public final void b(r88 r88Var, int i, int i2) {
        if (this.g == null) {
            this.a.b(r88Var, i, i2);
            return;
        }
        h(i);
        r88Var.k(this.e, i, this.f);
        this.e += i;
    }

    @Override // e0f
    public final int c(a93 a93Var, int i, boolean z) {
        if (this.g == null) {
            return this.a.c(a93Var, i, z);
        }
        h(i);
        int read = a93Var.read(this.f, this.e, i);
        if (read != -1) {
            this.e += read;
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // e0f
    public final /* synthetic */ void e(int i, r88 r88Var) {
        mob.f(this, r88Var, i);
    }

    @Override // e0f
    public final int f(a93 a93Var, int i, boolean z) {
        return c(a93Var, i, z);
    }

    @Override // e0f
    public final void g(et4 et4Var) {
        et4Var.t.getClass();
        String str = et4Var.t;
        wyh.f(xn7.h(str) == 3);
        boolean equals = et4Var.equals(this.h);
        dpb dpbVar = this.b;
        if (!equals) {
            this.h = et4Var;
            this.g = dpbVar.h(et4Var) ? dpbVar.m(et4Var) : null;
        }
        fpb fpbVar = this.g;
        e0f e0fVar = this.a;
        if (fpbVar == null) {
            e0fVar.g(et4Var);
            return;
        }
        dt4 a = et4Var.a();
        a.s = xn7.n("application/x-media3-cues");
        a.k = str;
        a.x = Long.MAX_VALUE;
        a.T = dpbVar.x(et4Var);
        mob.u(a, e0fVar);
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

    @Override // e0f
    public final void d(long j) {
    }
}
