// default package

import j$.util.Objects;
import java.io.EOFException;
import java.util.Arrays;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class do5 implements fcc {
    public static final is4 f;
    public static final is4 g;
    public final fcc a;
    public final is4 b;
    public is4 c;
    public byte[] d;
    public int e;

    static {
        hs4 hs4Var = new hs4();
        hs4Var.s = um7.n("application/id3");
        f = new is4(hs4Var);
        hs4 hs4Var2 = new hs4();
        hs4Var2.s = um7.n("application/x-emsg");
        g = new is4(hs4Var2);
    }

    public do5(fcc fccVar, int i) {
        this.a = fccVar;
        if (i == 1) {
            this.b = f;
        } else {
            if (i != 3) {
                hi6.j(qs9.j(i, "Unknown metadataType: "));
                throw null;
            }
            this.b = g;
        }
        this.d = new byte[0];
        this.e = 0;
    }

    @Override // fcc
    public final void a(long j, int i, int i2, int i3, ecc eccVar) {
        this.c.getClass();
        int i4 = this.e - i3;
        t68 t68Var = new t68(Arrays.copyOfRange(this.d, i4 - i2, i4));
        byte[] bArr = this.d;
        System.arraycopy(bArr, i4, bArr, 0, i3);
        this.e = i3;
        String str = this.c.t;
        is4 is4Var = this.b;
        String str2 = is4Var.t;
        String str3 = is4Var.t;
        if (!Objects.equals(str, str2)) {
            if (!"application/x-emsg".equals(this.c.t)) {
                lqd.f("HlsSampleStreamWrapper", "Ignoring sample for unsupported format: " + this.c.t);
                return;
            }
            e84 c = qs.c(t68Var);
            is4 a = c.a();
            if (a == null || !Objects.equals(str3, a.t)) {
                lqd.f("HlsSampleStreamWrapper", "Ignoring EMSG. Expected it to contain wrapped " + str3 + " but actual wrapped format: " + c.a());
                return;
            }
            byte[] c2 = c.c();
            c2.getClass();
            t68Var = new t68(c2);
        }
        int a2 = t68Var.a();
        fcc fccVar = this.a;
        fccVar.e(a2, t68Var);
        fccVar.a(j, i, a2, 0, eccVar);
    }

    @Override // fcc
    public final void b(t68 t68Var, int i, int i2) {
        int i3 = this.e + i;
        byte[] bArr = this.d;
        if (bArr.length < i3) {
            bArr = Arrays.copyOf(bArr, (i3 / 2) + i3);
            this.d = bArr;
        }
        t68Var.k(this.e, i, bArr);
        this.e += i;
    }

    @Override // fcc
    public final int c(u93 u93Var, int i, boolean z) {
        int i2 = this.e + i;
        byte[] bArr = this.d;
        if (bArr.length < i2) {
            bArr = Arrays.copyOf(bArr, (i2 / 2) + i2);
            this.d = bArr;
        }
        int read = u93Var.read(bArr, this.e, i);
        if (read != -1) {
            this.e += read;
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // fcc
    public final /* synthetic */ void e(int i, t68 t68Var) {
        l4c.b(this, t68Var, i);
    }

    @Override // fcc
    public final int f(u93 u93Var, int i, boolean z) {
        return c(u93Var, i, z);
    }

    @Override // fcc
    public final void g(is4 is4Var) {
        this.c = is4Var;
        this.a.g(this.b);
    }

    @Override // fcc
    public final void d(long j) {
    }
}
