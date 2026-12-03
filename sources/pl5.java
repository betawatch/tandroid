// default package

import j$.util.Objects;
import java.io.EOFException;
import java.util.Arrays;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class pl5 implements v7c {
    public static final er4 f;
    public static final er4 g;
    public final v7c a;
    public final er4 b;
    public er4 c;
    public byte[] d;
    public int e;

    static {
        dr4 dr4Var = new dr4();
        dr4Var.s = jk7.n("application/id3");
        f = new er4(dr4Var);
        dr4 dr4Var2 = new dr4();
        dr4Var2.s = jk7.n("application/x-emsg");
        g = new er4(dr4Var2);
    }

    public pl5(v7c v7cVar, int i) {
        this.a = v7cVar;
        if (i == 1) {
            this.b = f;
        } else {
            if (i != 3) {
                pf6.i(ep9.j(i, "Unknown metadataType: "));
                throw null;
            }
            this.b = g;
        }
        this.d = new byte[0];
        this.e = 0;
    }

    @Override // v7c
    public final void a(long j, int i, int i2, int i3, u7c u7cVar) {
        this.c.getClass();
        int i4 = this.e - i3;
        d38 d38Var = new d38(Arrays.copyOfRange(this.d, i4 - i2, i4));
        byte[] bArr = this.d;
        System.arraycopy(bArr, i4, bArr, 0, i3);
        this.e = i3;
        String str = this.c.t;
        er4 er4Var = this.b;
        String str2 = er4Var.t;
        String str3 = er4Var.t;
        if (!Objects.equals(str, str2)) {
            if (!"application/x-emsg".equals(this.c.t)) {
                amd.f("HlsSampleStreamWrapper", "Ignoring sample for unsupported format: " + this.c.t);
                return;
            }
            h74 c = ds.c(d38Var);
            er4 a = c.a();
            if (a == null || !Objects.equals(str3, a.t)) {
                amd.f("HlsSampleStreamWrapper", "Ignoring EMSG. Expected it to contain wrapped " + str3 + " but actual wrapped format: " + c.a());
                return;
            }
            byte[] c2 = c.c();
            c2.getClass();
            d38Var = new d38(c2);
        }
        int a2 = d38Var.a();
        v7c v7cVar = this.a;
        v7cVar.e(a2, d38Var);
        v7cVar.a(j, i, a2, 0, u7cVar);
    }

    @Override // v7c
    public final void b(d38 d38Var, int i, int i2) {
        int i3 = this.e + i;
        byte[] bArr = this.d;
        if (bArr.length < i3) {
            bArr = Arrays.copyOf(bArr, (i3 / 2) + i3);
            this.d = bArr;
        }
        d38Var.k(this.e, i, bArr);
        this.e += i;
    }

    @Override // v7c
    public final int c(z83 z83Var, int i, boolean z) {
        int i2 = this.e + i;
        byte[] bArr = this.d;
        if (bArr.length < i2) {
            bArr = Arrays.copyOf(bArr, (i2 / 2) + i2);
            this.d = bArr;
        }
        int read = z83Var.read(bArr, this.e, i);
        if (read != -1) {
            this.e += read;
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // v7c
    public final /* synthetic */ void e(int i, d38 d38Var) {
        zzb.b(this, d38Var, i);
    }

    @Override // v7c
    public final int f(z83 z83Var, int i, boolean z) {
        return c(z83Var, i, z);
    }

    @Override // v7c
    public final void g(er4 er4Var) {
        this.c = er4Var;
        this.a.g(this.b);
    }

    @Override // v7c
    public final void d(long j) {
    }
}
