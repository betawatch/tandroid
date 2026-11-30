// default package

import java.io.EOFException;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class qib implements v5c {
    public final v5c a;
    public final nib b;
    public pib g;
    public np4 h;
    public boolean i;
    public int d = 0;
    public int e = 0;
    public byte[] f = egc.b;
    public final i18 c = new i18();

    public qib(v5c v5cVar, nib nibVar) {
        this.a = v5cVar;
        this.b = nibVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    @Override // v5c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j, int i, int i2, int i3, u5c u5cVar) {
        qib qibVar;
        int i4;
        int i5;
        int i6;
        pib pibVar;
        byte[] bArr;
        oib oibVar;
        lf lfVar;
        if (this.g == null) {
            this.a.a(j, i, i2, i3, u5cVar);
            return;
        }
        u0f.e("DRM on subtitles is not supported", u5cVar == null);
        int i7 = (this.e - i3) - i2;
        try {
            pibVar = this.g;
            bArr = this.f;
            oibVar = oib.c;
            lfVar = new lf((Object) this, j, i, (byte) 7);
            qibVar = this;
            i4 = i2;
            i5 = i7;
        } catch (RuntimeException e) {
            e = e;
            qibVar = this;
            i4 = i2;
            i5 = i7;
        }
        try {
            pibVar.l(bArr, i5, i4, oibVar, lfVar);
        } catch (RuntimeException e2) {
            e = e2;
            RuntimeException runtimeException = e;
            if (!qibVar.i) {
                throw runtimeException;
            }
            xjd.g("SubtitleTranscodingTO", "Parsing subtitles failed, ignoring sample.", runtimeException);
            i6 = i5 + i4;
            qibVar.d = i6;
            if (i6 != qibVar.e) {
            }
        }
        i6 = i5 + i4;
        qibVar.d = i6;
        if (i6 != qibVar.e) {
            qibVar.d = 0;
            qibVar.e = 0;
        }
    }

    @Override // v5c
    public final void b(i18 i18Var, int i, int i2) {
        if (this.g == null) {
            this.a.b(i18Var, i, i2);
            return;
        }
        h(i);
        i18Var.k(this.e, i, this.f);
        this.e += i;
    }

    @Override // v5c
    public final int c(l73 l73Var, int i, boolean z) {
        if (this.g == null) {
            return this.a.c(l73Var, i, z);
        }
        h(i);
        int read = l73Var.read(this.f, this.e, i);
        if (read != -1) {
            this.e += read;
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // v5c
    public final /* synthetic */ void e(int i, i18 i18Var) {
        irb.b(this, i18Var, i);
    }

    @Override // v5c
    public final int f(l73 l73Var, int i, boolean z) {
        return c(l73Var, i, z);
    }

    @Override // v5c
    public final void g(np4 np4Var) {
        np4Var.t.getClass();
        String str = np4Var.t;
        u0f.f(oi7.h(str) == 3);
        boolean equals = np4Var.equals(this.h);
        nib nibVar = this.b;
        if (!equals) {
            this.h = np4Var;
            this.g = nibVar.j(np4Var) ? nibVar.r(np4Var) : null;
        }
        pib pibVar = this.g;
        v5c v5cVar = this.a;
        if (pibVar == null) {
            v5cVar.g(np4Var);
            return;
        }
        mp4 a = np4Var.a();
        a.s = oi7.n("application/x-media3-cues");
        a.k = str;
        a.x = Long.MAX_VALUE;
        a.T = nibVar.B(np4Var);
        irb.w(a, v5cVar);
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

    @Override // v5c
    public final void d(long j) {
    }
}
