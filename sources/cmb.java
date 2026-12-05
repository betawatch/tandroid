// default package

import java.io.EOFException;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class cmb implements j9c {
    public final j9c a;
    public final zlb b;
    public bmb g;
    public mr4 h;
    public boolean i;
    public int d = 0;
    public int e = 0;
    public byte[] f = wjc.b;
    public final l48 c = new l48();

    public cmb(j9c j9cVar, zlb zlbVar) {
        this.a = j9cVar;
        this.b = zlbVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    @Override // j9c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j, int i, int i2, int i3, i9c i9cVar) {
        cmb cmbVar;
        int i4;
        int i5;
        int i6;
        bmb bmbVar;
        byte[] bArr;
        amb ambVar;
        tf tfVar;
        if (this.g == null) {
            this.a.a(j, i, i2, i3, i9cVar);
            return;
        }
        q4f.e("DRM on subtitles is not supported", i9cVar == null);
        int i7 = (this.e - i3) - i2;
        try {
            bmbVar = this.g;
            bArr = this.f;
            ambVar = amb.c;
            tfVar = new tf((Object) this, j, i, (byte) 7);
            cmbVar = this;
            i4 = i2;
            i5 = i7;
        } catch (RuntimeException e) {
            e = e;
            cmbVar = this;
            i4 = i2;
            i5 = i7;
        }
        try {
            bmbVar.m(bArr, i5, i4, ambVar, tfVar);
        } catch (RuntimeException e2) {
            e = e2;
            RuntimeException runtimeException = e;
            if (!cmbVar.i) {
                throw runtimeException;
            }
            qnd.g("SubtitleTranscodingTO", "Parsing subtitles failed, ignoring sample.", runtimeException);
            i6 = i5 + i4;
            cmbVar.d = i6;
            if (i6 != cmbVar.e) {
            }
        }
        i6 = i5 + i4;
        cmbVar.d = i6;
        if (i6 != cmbVar.e) {
            cmbVar.d = 0;
            cmbVar.e = 0;
        }
    }

    @Override // j9c
    public final void b(l48 l48Var, int i, int i2) {
        if (this.g == null) {
            this.a.b(l48Var, i, i2);
            return;
        }
        h(i);
        l48Var.k(this.e, i, this.f);
        this.e += i;
    }

    @Override // j9c
    public final int c(y83 y83Var, int i, boolean z) {
        if (this.g == null) {
            return this.a.c(y83Var, i, z);
        }
        h(i);
        int read = y83Var.read(this.f, this.e, i);
        if (read != -1) {
            this.e += read;
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // j9c
    public final /* synthetic */ void e(int i, l48 l48Var) {
        wub.b(this, l48Var, i);
    }

    @Override // j9c
    public final int f(y83 y83Var, int i, boolean z) {
        return c(y83Var, i, z);
    }

    @Override // j9c
    public final void g(mr4 mr4Var) {
        mr4Var.t.getClass();
        String str = mr4Var.t;
        q4f.f(uk7.h(str) == 3);
        boolean equals = mr4Var.equals(this.h);
        zlb zlbVar = this.b;
        if (!equals) {
            this.h = mr4Var;
            this.g = zlbVar.i(mr4Var) ? zlbVar.w(mr4Var) : null;
        }
        bmb bmbVar = this.g;
        j9c j9cVar = this.a;
        if (bmbVar == null) {
            j9cVar.g(mr4Var);
            return;
        }
        lr4 a = mr4Var.a();
        a.s = uk7.n("application/x-media3-cues");
        a.k = str;
        a.x = Long.MAX_VALUE;
        a.T = zlbVar.I(mr4Var);
        wub.w(a, j9cVar);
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

    @Override // j9c
    public final void d(long j) {
    }
}
