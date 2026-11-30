// default package

import java.io.EOFException;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class jhb implements o4c {
    public final o4c a;
    public final ghb b;
    public ihb g;
    public ip4 h;
    public boolean i;
    public int d = 0;
    public int e = 0;
    public byte[] f = xec.b;
    public final b08 c = new b08();

    public jhb(o4c o4cVar, ghb ghbVar) {
        this.a = o4cVar;
        this.b = ghbVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    @Override // o4c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j, int i, int i2, int i3, n4c n4cVar) {
        jhb jhbVar;
        int i4;
        int i5;
        int i6;
        ihb ihbVar;
        byte[] bArr;
        hhb hhbVar;
        kf kfVar;
        if (this.g == null) {
            this.a.a(j, i, i2, i3, n4cVar);
            return;
        }
        yye.e("DRM on subtitles is not supported", n4cVar == null);
        int i7 = (this.e - i3) - i2;
        try {
            ihbVar = this.g;
            bArr = this.f;
            hhbVar = hhb.c;
            kfVar = new kf((Object) this, j, i, (byte) 7);
            jhbVar = this;
            i4 = i2;
            i5 = i7;
        } catch (RuntimeException e) {
            e = e;
            jhbVar = this;
            i4 = i2;
            i5 = i7;
        }
        try {
            ihbVar.l(bArr, i5, i4, hhbVar, kfVar);
        } catch (RuntimeException e2) {
            e = e2;
            RuntimeException runtimeException = e;
            if (!jhbVar.i) {
                throw runtimeException;
            }
            bid.g("SubtitleTranscodingTO", "Parsing subtitles failed, ignoring sample.", runtimeException);
            i6 = i5 + i4;
            jhbVar.d = i6;
            if (i6 != jhbVar.e) {
            }
        }
        i6 = i5 + i4;
        jhbVar.d = i6;
        if (i6 != jhbVar.e) {
            jhbVar.d = 0;
            jhbVar.e = 0;
        }
    }

    @Override // o4c
    public final void b(b08 b08Var, int i, int i2) {
        if (this.g == null) {
            this.a.b(b08Var, i, i2);
            return;
        }
        h(i);
        b08Var.k(this.e, i, this.f);
        this.e += i;
    }

    @Override // o4c
    public final int c(i73 i73Var, int i, boolean z) {
        if (this.g == null) {
            return this.a.c(i73Var, i, z);
        }
        h(i);
        int read = i73Var.read(this.f, this.e, i);
        if (read != -1) {
            this.e += read;
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // o4c
    public final /* synthetic */ void e(int i, b08 b08Var) {
        mqb.b(this, b08Var, i);
    }

    @Override // o4c
    public final int f(i73 i73Var, int i, boolean z) {
        return c(i73Var, i, z);
    }

    @Override // o4c
    public final void g(ip4 ip4Var) {
        ip4Var.t.getClass();
        String str = ip4Var.t;
        yye.f(lh7.h(str) == 3);
        boolean equals = ip4Var.equals(this.h);
        ghb ghbVar = this.b;
        if (!equals) {
            this.h = ip4Var;
            this.g = ghbVar.j(ip4Var) ? ghbVar.s(ip4Var) : null;
        }
        ihb ihbVar = this.g;
        o4c o4cVar = this.a;
        if (ihbVar == null) {
            o4cVar.g(ip4Var);
            return;
        }
        hp4 a = ip4Var.a();
        a.s = lh7.n("application/x-media3-cues");
        a.k = str;
        a.x = Long.MAX_VALUE;
        a.T = ghbVar.y(ip4Var);
        mqb.v(a, o4cVar);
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

    @Override // o4c
    public final void d(long j) {
    }
}
