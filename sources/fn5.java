// default package

import j$.util.Objects;
import java.io.EOFException;
import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class fn5 implements dac {
    public static final sr4 f;
    public static final sr4 g;
    public final dac a;
    public final sr4 b;
    public sr4 c;
    public byte[] d;
    public int e;

    static {
        rr4 rr4Var = new rr4();
        rr4Var.s = tl7.n("application/id3");
        f = new sr4(rr4Var);
        rr4 rr4Var2 = new rr4();
        rr4Var2.s = tl7.n("application/x-emsg");
        g = new sr4(rr4Var2);
    }

    public fn5(dac dacVar, int i) {
        this.a = dacVar;
        if (i == 1) {
            this.b = f;
        } else {
            if (i != 3) {
                ih6.i(gp9.k(i, "Unknown metadataType: "));
                throw null;
            }
            this.b = g;
        }
        this.d = new byte[0];
        this.e = 0;
    }

    @Override // dac
    public final void a(long j, int i, int i2, int i3, cac cacVar) {
        this.c.getClass();
        int i4 = this.e - i3;
        o58 o58Var = new o58(Arrays.copyOfRange(this.d, i4 - i2, i4));
        byte[] bArr = this.d;
        System.arraycopy(bArr, i4, bArr, 0, i3);
        this.e = i3;
        String str = this.c.t;
        sr4 sr4Var = this.b;
        String str2 = sr4Var.t;
        String str3 = sr4Var.t;
        if (!Objects.equals(str, str2)) {
            if (!"application/x-emsg".equals(this.c.t)) {
                hod.f("HlsSampleStreamWrapper", "Ignoring sample for unsupported format: " + this.c.t);
                return;
            }
            n74 c = ps.c(o58Var);
            sr4 a = c.a();
            if (a == null || !Objects.equals(str3, a.t)) {
                hod.f("HlsSampleStreamWrapper", "Ignoring EMSG. Expected it to contain wrapped " + str3 + " but actual wrapped format: " + c.a());
                return;
            }
            byte[] c2 = c.c();
            c2.getClass();
            o58Var = new o58(c2);
        }
        int a2 = o58Var.a();
        dac dacVar = this.a;
        dacVar.e(a2, o58Var);
        dacVar.a(j, i, a2, 0, cacVar);
    }

    @Override // dac
    public final void b(o58 o58Var, int i, int i2) {
        int i3 = this.e + i;
        byte[] bArr = this.d;
        if (bArr.length < i3) {
            bArr = Arrays.copyOf(bArr, (i3 / 2) + i3);
            this.d = bArr;
        }
        o58Var.k(this.e, i, bArr);
        this.e += i;
    }

    @Override // dac
    public final int c(g93 g93Var, int i, boolean z) {
        int i2 = this.e + i;
        byte[] bArr = this.d;
        if (bArr.length < i2) {
            bArr = Arrays.copyOf(bArr, (i2 / 2) + i2);
            this.d = bArr;
        }
        int read = g93Var.read(bArr, this.e, i);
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
        this.c = sr4Var;
        this.a.g(this.b);
    }

    @Override // dac
    public final void d(long j) {
    }
}
