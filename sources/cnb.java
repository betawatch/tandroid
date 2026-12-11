// default package

import java.io.EOFException;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class cnb implements dac {
    public final dac a;
    public final zmb b;
    public bnb g;
    public sr4 h;
    public boolean i;
    public int d = 0;
    public int e = 0;
    public byte[] f = nkc.b;
    public final o58 c = new o58();

    public cnb(dac dacVar, zmb zmbVar) {
        this.a = dacVar;
        this.b = zmbVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    @Override // dac
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j, int i, int i2, int i3, cac cacVar) {
        cnb cnbVar;
        int i4;
        int i5;
        int i6;
        bnb bnbVar;
        byte[] bArr;
        anb anbVar;
        eg egVar;
        if (this.g == null) {
            this.a.a(j, i, i2, i3, cacVar);
            return;
        }
        g5f.e("DRM on subtitles is not supported", cacVar == null);
        int i7 = (this.e - i3) - i2;
        try {
            bnbVar = this.g;
            bArr = this.f;
            anbVar = anb.c;
            egVar = new eg((Object) this, j, i, (byte) 7);
            cnbVar = this;
            i4 = i2;
            i5 = i7;
        } catch (RuntimeException e) {
            e = e;
            cnbVar = this;
            i4 = i2;
            i5 = i7;
        }
        try {
            bnbVar.r(bArr, i5, i4, anbVar, egVar);
        } catch (RuntimeException e2) {
            e = e2;
            RuntimeException runtimeException = e;
            if (!cnbVar.i) {
                throw runtimeException;
            }
            hod.g("SubtitleTranscodingTO", "Parsing subtitles failed, ignoring sample.", runtimeException);
            i6 = i5 + i4;
            cnbVar.d = i6;
            if (i6 != cnbVar.e) {
            }
        }
        i6 = i5 + i4;
        cnbVar.d = i6;
        if (i6 != cnbVar.e) {
            cnbVar.d = 0;
            cnbVar.e = 0;
        }
    }

    @Override // dac
    public final void b(o58 o58Var, int i, int i2) {
        if (this.g == null) {
            this.a.b(o58Var, i, i2);
            return;
        }
        h(i);
        o58Var.k(this.e, i, this.f);
        this.e += i;
    }

    @Override // dac
    public final int c(g93 g93Var, int i, boolean z) {
        if (this.g == null) {
            return this.a.c(g93Var, i, z);
        }
        h(i);
        int read = g93Var.read(this.f, this.e, i);
        if (read != -1) {
            this.e += read;
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // dac
    public final /* synthetic */ void e(int i, o58 o58Var) {
        gwb.b(this, o58Var, i);
    }

    @Override // dac
    public final int f(g93 g93Var, int i, boolean z) {
        return c(g93Var, i, z);
    }

    @Override // dac
    public final void g(sr4 sr4Var) {
        sr4Var.t.getClass();
        String str = sr4Var.t;
        g5f.f(tl7.h(str) == 3);
        boolean equals = sr4Var.equals(this.h);
        zmb zmbVar = this.b;
        if (!equals) {
            this.h = sr4Var;
            this.g = zmbVar.j(sr4Var) ? zmbVar.v(sr4Var) : null;
        }
        bnb bnbVar = this.g;
        dac dacVar = this.a;
        if (bnbVar == null) {
            dacVar.g(sr4Var);
            return;
        }
        rr4 a = sr4Var.a();
        a.s = tl7.n("application/x-media3-cues");
        a.k = str;
        a.x = Long.MAX_VALUE;
        a.T = zmbVar.A(sr4Var);
        gwb.v(a, dacVar);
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

    @Override // dac
    public final void d(long j) {
    }
}
