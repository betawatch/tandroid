// default package

import j$.util.Objects;
import java.io.EOFException;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class gj5 implements p8f {
    public static final wo4 f;
    public static final wo4 g;
    public final p8f a;
    public final wo4 b;
    public wo4 c;
    public byte[] d;
    public int e;

    static {
        vo4 vo4Var = new vo4();
        vo4Var.s = ch7.n("application/id3");
        f = new wo4(vo4Var);
        vo4 vo4Var2 = new vo4();
        vo4Var2.s = ch7.n("application/x-emsg");
        g = new wo4(vo4Var2);
    }

    public gj5(p8f p8fVar, int i) {
        this.a = p8fVar;
        if (i == 1) {
            this.b = f;
        } else {
            if (i != 3) {
                ld6.l(dja.j(i, "Unknown metadataType: "));
                throw null;
            }
            this.b = g;
        }
        this.d = new byte[0];
        this.e = 0;
    }

    @Override // p8f
    public final void a(long j, int i, int i2, int i3, o8f o8fVar) {
        this.c.getClass();
        int i4 = this.e - i3;
        r18 r18Var = new r18(Arrays.copyOfRange(this.d, i4 - i2, i4));
        byte[] bArr = this.d;
        System.arraycopy(bArr, i4, bArr, 0, i3);
        this.e = i3;
        String str = this.c.t;
        wo4 wo4Var = this.b;
        String str2 = wo4Var.t;
        String str3 = wo4Var.t;
        if (!Objects.equals(str, str2)) {
            if (!"application/x-emsg".equals(this.c.t)) {
                dog.g("HlsSampleStreamWrapper", "Ignoring sample for unsupported format: " + this.c.t);
                return;
            }
            t44 c = et.c(r18Var);
            wo4 a = c.a();
            if (a == null || !Objects.equals(str3, a.t)) {
                dog.g("HlsSampleStreamWrapper", "Ignoring EMSG. Expected it to contain wrapped " + str3 + " but actual wrapped format: " + c.a());
                return;
            }
            byte[] c2 = c.c();
            c2.getClass();
            r18Var = new r18(c2);
        }
        int a2 = r18Var.a();
        p8f p8fVar = this.a;
        p8fVar.e(a2, r18Var);
        p8fVar.a(j, i, a2, 0, o8fVar);
    }

    @Override // p8f
    public final void b(r18 r18Var, int i, int i2) {
        int i3 = this.e + i;
        byte[] bArr = this.d;
        if (bArr.length < i3) {
            bArr = Arrays.copyOf(bArr, (i3 / 2) + i3);
            this.d = bArr;
        }
        r18Var.k(this.e, i, bArr);
        this.e += i;
    }

    @Override // p8f
    public final int c(h63 h63Var, int i, boolean z) {
        int i2 = this.e + i;
        byte[] bArr = this.d;
        if (bArr.length < i2) {
            bArr = Arrays.copyOf(bArr, (i2 / 2) + i2);
            this.d = bArr;
        }
        int read = h63Var.read(bArr, this.e, i);
        if (read != -1) {
            this.e += read;
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // p8f
    public final /* synthetic */ void e(int i, r18 r18Var) {
        dja.d(this, r18Var, i);
    }

    @Override // p8f
    public final int f(h63 h63Var, int i, boolean z) {
        return c(h63Var, i, z);
    }

    @Override // p8f
    public final void g(wo4 wo4Var) {
        this.c = wo4Var;
        this.a.g(this.b);
    }

    @Override // p8f
    public final void d(long j) {
    }
}
