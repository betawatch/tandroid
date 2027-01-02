// default package

import java.io.EOFException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ncb implements p8f {
    public final p8f a;
    public final kcb b;
    public mcb g;
    public wo4 h;
    public boolean i;
    public int d = 0;
    public int e = 0;
    public byte[] f = ojf.b;
    public final r18 c = new r18();

    public ncb(p8f p8fVar, kcb kcbVar) {
        this.a = p8fVar;
        this.b = kcbVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    @Override // p8f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j, int i, int i2, int i3, o8f o8fVar) {
        ncb ncbVar;
        int i4;
        int i5;
        int i6;
        mcb mcbVar;
        byte[] bArr;
        lcb lcbVar;
        gh ghVar;
        if (this.g == null) {
            this.a.a(j, i, i2, i3, o8fVar);
            return;
        }
        d7i.e("DRM on subtitles is not supported", o8fVar == null);
        int i7 = (this.e - i3) - i2;
        try {
            mcbVar = this.g;
            bArr = this.f;
            lcbVar = lcb.c;
            ghVar = new gh((Object) this, j, i, (byte) 7);
            ncbVar = this;
            i4 = i2;
            i5 = i7;
        } catch (RuntimeException e) {
            e = e;
            ncbVar = this;
            i4 = i2;
            i5 = i7;
        }
        try {
            mcbVar.S(bArr, i5, i4, lcbVar, ghVar);
        } catch (RuntimeException e2) {
            e = e2;
            RuntimeException runtimeException = e;
            if (!ncbVar.i) {
                throw runtimeException;
            }
            dog.h("SubtitleTranscodingTO", "Parsing subtitles failed, ignoring sample.", runtimeException);
            i6 = i5 + i4;
            ncbVar.d = i6;
            if (i6 != ncbVar.e) {
            }
        }
        i6 = i5 + i4;
        ncbVar.d = i6;
        if (i6 != ncbVar.e) {
            ncbVar.d = 0;
            ncbVar.e = 0;
        }
    }

    @Override // p8f
    public final void b(r18 r18Var, int i, int i2) {
        if (this.g == null) {
            this.a.b(r18Var, i, i2);
            return;
        }
        h(i);
        r18Var.k(this.e, i, this.f);
        this.e += i;
    }

    @Override // p8f
    public final int c(h63 h63Var, int i, boolean z) {
        if (this.g == null) {
            return this.a.c(h63Var, i, z);
        }
        h(i);
        int read = h63Var.read(this.f, this.e, i);
        if (read != -1) {
            this.e += read;
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // p8f
    public final /* synthetic */ void e(int i, r18 r18Var) {
        dja.d(this, r18Var, i);
    }

    @Override // p8f
    public final int f(h63 h63Var, int i, boolean z) {
        return c(h63Var, i, z);
    }

    @Override // p8f
    public final void g(wo4 wo4Var) {
        wo4Var.t.getClass();
        String str = wo4Var.t;
        d7i.f(ch7.h(str) == 3);
        boolean equals = wo4Var.equals(this.h);
        kcb kcbVar = this.b;
        if (!equals) {
            this.h = wo4Var;
            this.g = kcbVar.i(wo4Var) ? kcbVar.r(wo4Var) : null;
        }
        mcb mcbVar = this.g;
        p8f p8fVar = this.a;
        if (mcbVar == null) {
            p8fVar.g(wo4Var);
            return;
        }
        vo4 a = wo4Var.a();
        a.s = ch7.n("application/x-media3-cues");
        a.k = str;
        a.x = Long.MAX_VALUE;
        a.T = kcbVar.w(wo4Var);
        dja.s(a, p8fVar);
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

    @Override // p8f
    public final void d(long j) {
    }
}
