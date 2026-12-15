// default package

import j$.util.Objects;
import java.io.EOFException;
import java.util.Arrays;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class co5 implements dcc {
    public static final hs4 f;
    public static final hs4 g;
    public final dcc a;
    public final hs4 b;
    public hs4 c;
    public byte[] d;
    public int e;

    static {
        gs4 gs4Var = new gs4();
        gs4Var.s = tm7.n("application/id3");
        f = new hs4(gs4Var);
        gs4 gs4Var2 = new gs4();
        gs4Var2.s = tm7.n("application/x-emsg");
        g = new hs4(gs4Var2);
    }

    public co5(dcc dccVar, int i) {
        this.a = dccVar;
        if (i == 1) {
            this.b = f;
        } else {
            if (i != 3) {
                gi6.j(ps9.j(i, "Unknown metadataType: "));
                throw null;
            }
            this.b = g;
        }
        this.d = new byte[0];
        this.e = 0;
    }

    @Override // dcc
    public final void a(long j, int i, int i2, int i3, ccc cccVar) {
        this.c.getClass();
        int i4 = this.e - i3;
        s68 s68Var = new s68(Arrays.copyOfRange(this.d, i4 - i2, i4));
        byte[] bArr = this.d;
        System.arraycopy(bArr, i4, bArr, 0, i3);
        this.e = i3;
        String str = this.c.t;
        hs4 hs4Var = this.b;
        String str2 = hs4Var.t;
        String str3 = hs4Var.t;
        if (!Objects.equals(str, str2)) {
            if (!"application/x-emsg".equals(this.c.t)) {
                jqd.f("HlsSampleStreamWrapper", "Ignoring sample for unsupported format: " + this.c.t);
                return;
            }
            d84 c = qs.c(s68Var);
            hs4 a = c.a();
            if (a == null || !Objects.equals(str3, a.t)) {
                jqd.f("HlsSampleStreamWrapper", "Ignoring EMSG. Expected it to contain wrapped " + str3 + " but actual wrapped format: " + c.a());
                return;
            }
            byte[] c2 = c.c();
            c2.getClass();
            s68Var = new s68(c2);
        }
        int a2 = s68Var.a();
        dcc dccVar = this.a;
        dccVar.e(a2, s68Var);
        dccVar.a(j, i, a2, 0, cccVar);
    }

    @Override // dcc
    public final void b(s68 s68Var, int i, int i2) {
        int i3 = this.e + i;
        byte[] bArr = this.d;
        if (bArr.length < i3) {
            bArr = Arrays.copyOf(bArr, (i3 / 2) + i3);
            this.d = bArr;
        }
        s68Var.k(this.e, i, bArr);
        this.e += i;
    }

    @Override // dcc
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

    @Override // dcc
    public final /* synthetic */ void e(int i, s68 s68Var) {
        j4c.b(this, s68Var, i);
    }

    @Override // dcc
    public final int f(u93 u93Var, int i, boolean z) {
        return c(u93Var, i, z);
    }

    @Override // dcc
    public final void g(hs4 hs4Var) {
        this.c = hs4Var;
        this.a.g(this.b);
    }

    @Override // dcc
    public final void d(long j) {
    }
}
