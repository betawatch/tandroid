// default package

import j$.util.Objects;
import java.io.EOFException;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class tt5 implements m4e {
    public static final bx4 f;
    public static final bx4 g;
    public final m4e a;
    public final bx4 b;
    public bx4 c;
    public byte[] d;
    public int e;

    static {
        ax4 ax4Var = new ax4();
        ax4Var.s = ht7.n("application/id3");
        f = new bx4(ax4Var);
        ax4 ax4Var2 = new ax4();
        ax4Var2.s = ht7.n("application/x-emsg");
        g = new bx4(ax4Var2);
    }

    public tt5(m4e m4eVar, int i) {
        this.a = m4eVar;
        if (i == 1) {
            this.b = f;
        } else {
            if (i != 3) {
                no6.j(uwb.i(i, "Unknown metadataType: "));
                throw null;
            }
            this.b = g;
        }
        this.d = new byte[0];
        this.e = 0;
    }

    @Override // m4e
    public final void a(long j, int i, int i2, int i3, l4e l4eVar) {
        this.c.getClass();
        int i4 = this.e - i3;
        td8 td8Var = new td8(Arrays.copyOfRange(this.d, i4 - i2, i4));
        byte[] bArr = this.d;
        System.arraycopy(bArr, i4, bArr, 0, i3);
        this.e = i3;
        String str = this.c.t;
        bx4 bx4Var = this.b;
        String str2 = bx4Var.t;
        String str3 = bx4Var.t;
        if (!Objects.equals(str, str2)) {
            if (!"application/x-emsg".equals(this.c.t)) {
                flf.g("HlsSampleStreamWrapper", "Ignoring sample for unsupported format: " + this.c.t);
                return;
            }
            zb4 c = qt.c(td8Var);
            bx4 a = c.a();
            if (a == null || !Objects.equals(str3, a.t)) {
                flf.g("HlsSampleStreamWrapper", "Ignoring EMSG. Expected it to contain wrapped " + str3 + " but actual wrapped format: " + c.a());
                return;
            }
            byte[] c2 = c.c();
            c2.getClass();
            td8Var = new td8(c2);
        }
        int a2 = td8Var.a();
        m4e m4eVar = this.a;
        m4eVar.e(a2, td8Var);
        m4eVar.a(j, i, a2, 0, l4eVar);
    }

    @Override // m4e
    public final void b(td8 td8Var, int i, int i2) {
        int i3 = this.e + i;
        byte[] bArr = this.d;
        if (bArr.length < i3) {
            bArr = Arrays.copyOf(bArr, (i3 / 2) + i3);
            this.d = bArr;
        }
        td8Var.k(this.e, i, bArr);
        this.e += i;
    }

    @Override // m4e
    public final int c(vb3 vb3Var, int i, boolean z) {
        int i2 = this.e + i;
        byte[] bArr = this.d;
        if (bArr.length < i2) {
            bArr = Arrays.copyOf(bArr, (i2 / 2) + i2);
            this.d = bArr;
        }
        int read = vb3Var.read(bArr, this.e, i);
        if (read != -1) {
            this.e += read;
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // m4e
    public final /* synthetic */ void e(int i, td8 td8Var) {
        uwb.e(this, td8Var, i);
    }

    @Override // m4e
    public final int f(vb3 vb3Var, int i, boolean z) {
        return c(vb3Var, i, z);
    }

    @Override // m4e
    public final void g(bx4 bx4Var) {
        this.c = bx4Var;
        this.a.g(this.b);
    }

    @Override // m4e
    public final void d(long j) {
    }
}
