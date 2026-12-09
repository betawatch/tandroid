// default package

import java.io.EOFException;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class gnb implements jac {
    public final jac a;
    public final dnb b;
    public fnb g;
    public ur4 h;
    public boolean i;
    public int d = 0;
    public int e = 0;
    public byte[] f = wkc.b;
    public final z58 c = new z58();

    public gnb(jac jacVar, dnb dnbVar) {
        this.a = jacVar;
        this.b = dnbVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    @Override // jac
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j, int i, int i2, int i3, iac iacVar) {
        gnb gnbVar;
        int i4;
        int i5;
        int i6;
        fnb fnbVar;
        byte[] bArr;
        enb enbVar;
        fg fgVar;
        if (this.g == null) {
            this.a.a(j, i, i2, i3, iacVar);
            return;
        }
        p5f.e("DRM on subtitles is not supported", iacVar == null);
        int i7 = (this.e - i3) - i2;
        try {
            fnbVar = this.g;
            bArr = this.f;
            enbVar = enb.c;
            fgVar = new fg((Object) this, j, i, (byte) 7);
            gnbVar = this;
            i4 = i2;
            i5 = i7;
        } catch (RuntimeException e) {
            e = e;
            gnbVar = this;
            i4 = i2;
            i5 = i7;
        }
        try {
            fnbVar.m(bArr, i5, i4, enbVar, fgVar);
        } catch (RuntimeException e2) {
            e = e2;
            RuntimeException runtimeException = e;
            if (!gnbVar.i) {
                throw runtimeException;
            }
            ood.g("SubtitleTranscodingTO", "Parsing subtitles failed, ignoring sample.", runtimeException);
            i6 = i5 + i4;
            gnbVar.d = i6;
            if (i6 != gnbVar.e) {
            }
        }
        i6 = i5 + i4;
        gnbVar.d = i6;
        if (i6 != gnbVar.e) {
            gnbVar.d = 0;
            gnbVar.e = 0;
        }
    }

    @Override // jac
    public final void b(z58 z58Var, int i, int i2) {
        if (this.g == null) {
            this.a.b(z58Var, i, i2);
            return;
        }
        h(i);
        z58Var.k(this.e, i, this.f);
        this.e += i;
    }

    @Override // jac
    public final int c(i93 i93Var, int i, boolean z) {
        if (this.g == null) {
            return this.a.c(i93Var, i, z);
        }
        h(i);
        int read = i93Var.read(this.f, this.e, i);
        if (read != -1) {
            this.e += read;
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // jac
    public final /* synthetic */ void e(int i, z58 z58Var) {
        kwb.b(this, z58Var, i);
    }

    @Override // jac
    public final int f(i93 i93Var, int i, boolean z) {
        return c(i93Var, i, z);
    }

    @Override // jac
    public final void g(ur4 ur4Var) {
        ur4Var.t.getClass();
        String str = ur4Var.t;
        p5f.f(gm7.h(str) == 3);
        boolean equals = ur4Var.equals(this.h);
        dnb dnbVar = this.b;
        if (!equals) {
            this.h = ur4Var;
            this.g = dnbVar.j(ur4Var) ? dnbVar.v(ur4Var) : null;
        }
        fnb fnbVar = this.g;
        jac jacVar = this.a;
        if (fnbVar == null) {
            jacVar.g(ur4Var);
            return;
        }
        tr4 a = ur4Var.a();
        a.s = gm7.n("application/x-media3-cues");
        a.k = str;
        a.x = Long.MAX_VALUE;
        a.T = dnbVar.A(ur4Var);
        kwb.v(a, jacVar);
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

    @Override // jac
    public final void d(long j) {
    }
}
