// default package

import j$.util.Objects;
import java.io.EOFException;
import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class io5 implements e0f {
    public static final et4 f;
    public static final et4 g;
    public final e0f a;
    public final et4 b;
    public et4 c;
    public byte[] d;
    public int e;

    static {
        dt4 dt4Var = new dt4();
        dt4Var.s = xn7.n("application/id3");
        f = new et4(dt4Var);
        dt4 dt4Var2 = new dt4();
        dt4Var2.s = xn7.n("application/x-emsg");
        g = new et4(dt4Var2);
    }

    public io5(e0f e0fVar, int i) {
        this.a = e0fVar;
        if (i == 1) {
            this.b = f;
        } else {
            if (i != 3) {
                ej6.j(mob.j(i, "Unknown metadataType: "));
                throw null;
            }
            this.b = g;
        }
        this.d = new byte[0];
        this.e = 0;
    }

    @Override // e0f
    public final void a(long j, int i, int i2, int i3, d0f d0fVar) {
        this.c.getClass();
        int i4 = this.e - i3;
        r88 r88Var = new r88(Arrays.copyOfRange(this.d, i4 - i2, i4));
        byte[] bArr = this.d;
        System.arraycopy(bArr, i4, bArr, 0, i3);
        this.e = i3;
        String str = this.c.t;
        et4 et4Var = this.b;
        String str2 = et4Var.t;
        String str3 = et4Var.t;
        if (!Objects.equals(str, str2)) {
            if (!"application/x-emsg".equals(this.c.t)) {
                tgg.g("HlsSampleStreamWrapper", "Ignoring sample for unsupported format: " + this.c.t);
                return;
            }
            m84 c = ct.c(r88Var);
            et4 a = c.a();
            if (a == null || !Objects.equals(str3, a.t)) {
                tgg.g("HlsSampleStreamWrapper", "Ignoring EMSG. Expected it to contain wrapped " + str3 + " but actual wrapped format: " + c.a());
                return;
            }
            byte[] c2 = c.c();
            c2.getClass();
            r88Var = new r88(c2);
        }
        int a2 = r88Var.a();
        e0f e0fVar = this.a;
        e0fVar.e(a2, r88Var);
        e0fVar.a(j, i, a2, 0, d0fVar);
    }

    @Override // e0f
    public final void b(r88 r88Var, int i, int i2) {
        int i3 = this.e + i;
        byte[] bArr = this.d;
        if (bArr.length < i3) {
            bArr = Arrays.copyOf(bArr, (i3 / 2) + i3);
            this.d = bArr;
        }
        r88Var.k(this.e, i, bArr);
        this.e += i;
    }

    @Override // e0f
    public final int c(a93 a93Var, int i, boolean z) {
        int i2 = this.e + i;
        byte[] bArr = this.d;
        if (bArr.length < i2) {
            bArr = Arrays.copyOf(bArr, (i2 / 2) + i2);
            this.d = bArr;
        }
        int read = a93Var.read(bArr, this.e, i);
        if (read != -1) {
            this.e += read;
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // e0f
    public final /* synthetic */ void e(int i, r88 r88Var) {
        mob.f(this, r88Var, i);
    }

    @Override // e0f
    public final int f(a93 a93Var, int i, boolean z) {
        return c(a93Var, i, z);
    }

    @Override // e0f
    public final void g(et4 et4Var) {
        this.c = et4Var;
        this.a.g(this.b);
    }

    @Override // e0f
    public final void d(long j) {
    }
}
