// default package

import java.io.EOFException;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class kmb implements p9c {
    public final p9c a;
    public final hmb b;
    public jmb g;
    public or4 h;
    public boolean i;
    public int d = 0;
    public int e = 0;
    public byte[] f = dkc.b;
    public final r48 c = new r48();

    public kmb(p9c p9cVar, hmb hmbVar) {
        this.a = p9cVar;
        this.b = hmbVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    @Override // p9c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j, int i, int i2, int i3, o9c o9cVar) {
        kmb kmbVar;
        int i4;
        int i5;
        int i6;
        jmb jmbVar;
        byte[] bArr;
        imb imbVar;
        zf zfVar;
        if (this.g == null) {
            this.a.a(j, i, i2, i3, o9cVar);
            return;
        }
        u4f.e("DRM on subtitles is not supported", o9cVar == null);
        int i7 = (this.e - i3) - i2;
        try {
            jmbVar = this.g;
            bArr = this.f;
            imbVar = imb.c;
            zfVar = new zf((Object) this, j, i, (byte) 7);
            kmbVar = this;
            i4 = i2;
            i5 = i7;
        } catch (RuntimeException e) {
            e = e;
            kmbVar = this;
            i4 = i2;
            i5 = i7;
        }
        try {
            jmbVar.s(bArr, i5, i4, imbVar, zfVar);
        } catch (RuntimeException e2) {
            e = e2;
            RuntimeException runtimeException = e;
            if (!kmbVar.i) {
                throw runtimeException;
            }
            vnd.g("SubtitleTranscodingTO", "Parsing subtitles failed, ignoring sample.", runtimeException);
            i6 = i5 + i4;
            kmbVar.d = i6;
            if (i6 != kmbVar.e) {
            }
        }
        i6 = i5 + i4;
        kmbVar.d = i6;
        if (i6 != kmbVar.e) {
            kmbVar.d = 0;
            kmbVar.e = 0;
        }
    }

    @Override // p9c
    public final void b(r48 r48Var, int i, int i2) {
        if (this.g == null) {
            this.a.b(r48Var, i, i2);
            return;
        }
        h(i);
        r48Var.k(this.e, i, this.f);
        this.e += i;
    }

    @Override // p9c
    public final int c(d93 d93Var, int i, boolean z) {
        if (this.g == null) {
            return this.a.c(d93Var, i, z);
        }
        h(i);
        int read = d93Var.read(this.f, this.e, i);
        if (read != -1) {
            this.e += read;
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // p9c
    public final /* synthetic */ void e(int i, r48 r48Var) {
        pvb.b(this, r48Var, i);
    }

    @Override // p9c
    public final int f(d93 d93Var, int i, boolean z) {
        return c(d93Var, i, z);
    }

    @Override // p9c
    public final void g(or4 or4Var) {
        or4Var.t.getClass();
        String str = or4Var.t;
        u4f.f(al7.h(str) == 3);
        boolean equals = or4Var.equals(this.h);
        hmb hmbVar = this.b;
        if (!equals) {
            this.h = or4Var;
            this.g = hmbVar.j(or4Var) ? hmbVar.v(or4Var) : null;
        }
        jmb jmbVar = this.g;
        p9c p9cVar = this.a;
        if (jmbVar == null) {
            p9cVar.g(or4Var);
            return;
        }
        nr4 a = or4Var.a();
        a.s = al7.n("application/x-media3-cues");
        a.k = str;
        a.x = Long.MAX_VALUE;
        a.T = hmbVar.y(or4Var);
        pvb.v(a, p9cVar);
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

    @Override // p9c
    public final void d(long j) {
    }
}
