// default package

import java.io.EOFException;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class thb implements y4c {
    public final y4c a;
    public final qhb b;
    public shb g;
    public np4 h;
    public boolean i;
    public int d = 0;
    public int e = 0;
    public byte[] f = ifc.b;
    public final n08 c = new n08();

    public thb(y4c y4cVar, qhb qhbVar) {
        this.a = y4cVar;
        this.b = qhbVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    @Override // y4c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j, int i, int i2, int i3, x4c x4cVar) {
        thb thbVar;
        int i4;
        int i5;
        int i6;
        shb shbVar;
        byte[] bArr;
        rhb rhbVar;
        lg lgVar;
        if (this.g == null) {
            this.a.a(j, i, i2, i3, x4cVar);
            return;
        }
        kze.e("DRM on subtitles is not supported", x4cVar == null);
        int i7 = (this.e - i3) - i2;
        try {
            shbVar = this.g;
            bArr = this.f;
            rhbVar = rhb.c;
            lgVar = new lg((Object) this, j, i, (byte) 7);
            thbVar = this;
            i4 = i2;
            i5 = i7;
        } catch (RuntimeException e) {
            e = e;
            thbVar = this;
            i4 = i2;
            i5 = i7;
        }
        try {
            shbVar.J(bArr, i5, i4, rhbVar, lgVar);
        } catch (RuntimeException e2) {
            e = e2;
            RuntimeException runtimeException = e;
            if (!thbVar.i) {
                throw runtimeException;
            }
            rid.g("SubtitleTranscodingTO", "Parsing subtitles failed, ignoring sample.", runtimeException);
            i6 = i5 + i4;
            thbVar.d = i6;
            if (i6 != thbVar.e) {
            }
        }
        i6 = i5 + i4;
        thbVar.d = i6;
        if (i6 != thbVar.e) {
            thbVar.d = 0;
            thbVar.e = 0;
        }
    }

    @Override // y4c
    public final void b(n08 n08Var, int i, int i2) {
        if (this.g == null) {
            this.a.b(n08Var, i, i2);
            return;
        }
        h(i);
        n08Var.k(this.e, i, this.f);
        this.e += i;
    }

    @Override // y4c
    public final int c(h83 h83Var, int i, boolean z) {
        if (this.g == null) {
            return this.a.c(h83Var, i, z);
        }
        h(i);
        int read = h83Var.read(this.f, this.e, i);
        if (read != -1) {
            this.e += read;
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // y4c
    public final /* synthetic */ void e(int i, n08 n08Var) {
        yqb.b(this, n08Var, i);
    }

    @Override // y4c
    public final int f(h83 h83Var, int i, boolean z) {
        return c(h83Var, i, z);
    }

    @Override // y4c
    public final void g(np4 np4Var) {
        np4Var.t.getClass();
        String str = np4Var.t;
        kze.f(hi7.h(str) == 3);
        boolean equals = np4Var.equals(this.h);
        qhb qhbVar = this.b;
        if (!equals) {
            this.h = np4Var;
            this.g = qhbVar.j(np4Var) ? qhbVar.r(np4Var) : null;
        }
        shb shbVar = this.g;
        y4c y4cVar = this.a;
        if (shbVar == null) {
            y4cVar.g(np4Var);
            return;
        }
        mp4 a = np4Var.a();
        a.s = hi7.n("application/x-media3-cues");
        a.k = str;
        a.x = Long.MAX_VALUE;
        a.T = qhbVar.y(np4Var);
        yqb.v(a, y4cVar);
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

    @Override // y4c
    public final void d(long j) {
    }
}
