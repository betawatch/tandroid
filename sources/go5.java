// default package

import j$.util.Objects;
import java.io.EOFException;
import java.util.Arrays;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class go5 implements axe {
    public static final dt4 f;
    public static final dt4 g;
    public final axe a;
    public final dt4 b;
    public dt4 c;
    public byte[] d;
    public int e;

    static {
        ct4 ct4Var = new ct4();
        ct4Var.s = sm7.n("application/id3");
        f = new dt4(ct4Var);
        ct4 ct4Var2 = new ct4();
        ct4Var2.s = sm7.n("application/x-emsg");
        g = new dt4(ct4Var2);
    }

    public go5(axe axeVar, int i) {
        this.a = axeVar;
        if (i == 1) {
            this.b = f;
        } else {
            if (i != 3) {
                ji6.l(emb.j(i, "Unknown metadataType: "));
                throw null;
            }
            this.b = g;
        }
        this.d = new byte[0];
        this.e = 0;
    }

    @Override // axe
    public final void a(long j, int i, int i2, int i3, zwe zweVar) {
        this.c.getClass();
        int i4 = this.e - i3;
        z68 z68Var = new z68(Arrays.copyOfRange(this.d, i4 - i2, i4));
        byte[] bArr = this.d;
        System.arraycopy(bArr, i4, bArr, 0, i3);
        this.e = i3;
        String str = this.c.t;
        dt4 dt4Var = this.b;
        String str2 = dt4Var.t;
        String str3 = dt4Var.t;
        if (!Objects.equals(str, str2)) {
            if (!"application/x-emsg".equals(this.c.t)) {
                cdg.g("HlsSampleStreamWrapper", "Ignoring sample for unsupported format: " + this.c.t);
                return;
            }
            l84 c = ct.c(z68Var);
            dt4 a = c.a();
            if (a == null || !Objects.equals(str3, a.t)) {
                cdg.g("HlsSampleStreamWrapper", "Ignoring EMSG. Expected it to contain wrapped " + str3 + " but actual wrapped format: " + c.a());
                return;
            }
            byte[] c2 = c.c();
            c2.getClass();
            z68Var = new z68(c2);
        }
        int a2 = z68Var.a();
        axe axeVar = this.a;
        axeVar.e(a2, z68Var);
        axeVar.a(j, i, a2, 0, zweVar);
    }

    @Override // axe
    public final void b(z68 z68Var, int i, int i2) {
        int i3 = this.e + i;
        byte[] bArr = this.d;
        if (bArr.length < i3) {
            bArr = Arrays.copyOf(bArr, (i3 / 2) + i3);
            this.d = bArr;
        }
        z68Var.k(this.e, i, bArr);
        this.e += i;
    }

    @Override // axe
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

    @Override // axe
    public final /* synthetic */ void e(int i, z68 z68Var) {
        emb.f(this, z68Var, i);
    }

    @Override // axe
    public final int f(z83 z83Var, int i, boolean z) {
        return c(z83Var, i, z);
    }

    @Override // axe
    public final void g(dt4 dt4Var) {
        this.c = dt4Var;
        this.a.g(this.b);
    }

    @Override // axe
    public final void d(long j) {
    }
}
