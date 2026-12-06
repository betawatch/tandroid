// default package

import j$.util.Objects;
import java.io.EOFException;
import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class cm5 implements p9c {
    public static final or4 f;
    public static final or4 g;
    public final p9c a;
    public final or4 b;
    public or4 c;
    public byte[] d;
    public int e;

    static {
        nr4 nr4Var = new nr4();
        nr4Var.s = al7.n("application/id3");
        f = new or4(nr4Var);
        nr4 nr4Var2 = new nr4();
        nr4Var2.s = al7.n("application/x-emsg");
        g = new or4(nr4Var2);
    }

    public cm5(p9c p9cVar, int i) {
        this.a = p9cVar;
        if (i == 1) {
            this.b = f;
        } else {
            if (i != 3) {
                eg6.i(to9.k(i, "Unknown metadataType: "));
                throw null;
            }
            this.b = g;
        }
        this.d = new byte[0];
        this.e = 0;
    }

    @Override // p9c
    public final void a(long j, int i, int i2, int i3, o9c o9cVar) {
        this.c.getClass();
        int i4 = this.e - i3;
        r48 r48Var = new r48(Arrays.copyOfRange(this.d, i4 - i2, i4));
        byte[] bArr = this.d;
        System.arraycopy(bArr, i4, bArr, 0, i3);
        this.e = i3;
        String str = this.c.t;
        or4 or4Var = this.b;
        String str2 = or4Var.t;
        String str3 = or4Var.t;
        if (!Objects.equals(str, str2)) {
            if (!"application/x-emsg".equals(this.c.t)) {
                vnd.f("HlsSampleStreamWrapper", "Ignoring sample for unsupported format: " + this.c.t);
                return;
            }
            k74 c = is.c(r48Var);
            or4 a = c.a();
            if (a == null || !Objects.equals(str3, a.t)) {
                vnd.f("HlsSampleStreamWrapper", "Ignoring EMSG. Expected it to contain wrapped " + str3 + " but actual wrapped format: " + c.a());
                return;
            }
            byte[] c2 = c.c();
            c2.getClass();
            r48Var = new r48(c2);
        }
        int a2 = r48Var.a();
        p9c p9cVar = this.a;
        p9cVar.e(a2, r48Var);
        p9cVar.a(j, i, a2, 0, o9cVar);
    }

    @Override // p9c
    public final void b(r48 r48Var, int i, int i2) {
        int i3 = this.e + i;
        byte[] bArr = this.d;
        if (bArr.length < i3) {
            bArr = Arrays.copyOf(bArr, (i3 / 2) + i3);
            this.d = bArr;
        }
        r48Var.k(this.e, i, bArr);
        this.e += i;
    }

    @Override // p9c
    public final int c(d93 d93Var, int i, boolean z) {
        int i2 = this.e + i;
        byte[] bArr = this.d;
        if (bArr.length < i2) {
            bArr = Arrays.copyOf(bArr, (i2 / 2) + i2);
            this.d = bArr;
        }
        int read = d93Var.read(bArr, this.e, i);
        if (read != -1) {
            this.e += read;
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // p9c
    public final /* synthetic */ void e(int i, r48 r48Var) {
        pvb.b(this, r48Var, i);
    }

    @Override // p9c
    public final int f(d93 d93Var, int i, boolean z) {
        return c(d93Var, i, z);
    }

    @Override // p9c
    public final void g(or4 or4Var) {
        this.c = or4Var;
        this.a.g(this.b);
    }

    @Override // p9c
    public final void d(long j) {
    }
}
