// default package

import j$.util.Objects;
import java.io.EOFException;
import java.util.Arrays;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ao5 implements wbc {
    public static final fs4 f;
    public static final fs4 g;
    public final wbc a;
    public final fs4 b;
    public fs4 c;
    public byte[] d;
    public int e;

    static {
        es4 es4Var = new es4();
        es4Var.s = qm7.n("application/id3");
        f = new fs4(es4Var);
        es4 es4Var2 = new es4();
        es4Var2.s = qm7.n("application/x-emsg");
        g = new fs4(es4Var2);
    }

    public ao5(wbc wbcVar, int i) {
        this.a = wbcVar;
        if (i == 1) {
            this.b = f;
        } else {
            if (i != 3) {
                ei6.j(ms9.j(i, "Unknown metadataType: "));
                throw null;
            }
            this.b = g;
        }
        this.d = new byte[0];
        this.e = 0;
    }

    @Override // wbc
    public final void a(long j, int i, int i2, int i3, vbc vbcVar) {
        this.c.getClass();
        int i4 = this.e - i3;
        p68 p68Var = new p68(Arrays.copyOfRange(this.d, i4 - i2, i4));
        byte[] bArr = this.d;
        System.arraycopy(bArr, i4, bArr, 0, i3);
        this.e = i3;
        String str = this.c.t;
        fs4 fs4Var = this.b;
        String str2 = fs4Var.t;
        String str3 = fs4Var.t;
        if (!Objects.equals(str, str2)) {
            if (!"application/x-emsg".equals(this.c.t)) {
                zpd.f("HlsSampleStreamWrapper", "Ignoring sample for unsupported format: " + this.c.t);
                return;
            }
            b84 c = qs.c(p68Var);
            fs4 a = c.a();
            if (a == null || !Objects.equals(str3, a.t)) {
                zpd.f("HlsSampleStreamWrapper", "Ignoring EMSG. Expected it to contain wrapped " + str3 + " but actual wrapped format: " + c.a());
                return;
            }
            byte[] c2 = c.c();
            c2.getClass();
            p68Var = new p68(c2);
        }
        int a2 = p68Var.a();
        wbc wbcVar = this.a;
        wbcVar.e(a2, p68Var);
        wbcVar.a(j, i, a2, 0, vbcVar);
    }

    @Override // wbc
    public final void b(p68 p68Var, int i, int i2) {
        int i3 = this.e + i;
        byte[] bArr = this.d;
        if (bArr.length < i3) {
            bArr = Arrays.copyOf(bArr, (i3 / 2) + i3);
            this.d = bArr;
        }
        p68Var.k(this.e, i, bArr);
        this.e += i;
    }

    @Override // wbc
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

    @Override // wbc
    public final /* synthetic */ void e(int i, p68 p68Var) {
        c4c.b(this, p68Var, i);
    }

    @Override // wbc
    public final int f(u93 u93Var, int i, boolean z) {
        return c(u93Var, i, z);
    }

    @Override // wbc
    public final void g(fs4 fs4Var) {
        this.c = fs4Var;
        this.a.g(this.b);
    }

    @Override // wbc
    public final void d(long j) {
    }
}
