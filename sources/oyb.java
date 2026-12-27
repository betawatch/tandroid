// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class oyb implements mf4 {
    public final uyb a;
    public final cx4 b;
    public final ArrayList c;
    public z5e f;
    public of4 g;
    public r16 h;
    public int i;
    public byte j;
    public long[] k;
    public long l;
    public byte[] e = ghe.b;
    public final te8 d = new te8();

    public oyb(uyb uybVar, cx4 cx4Var) {
        cx4 cx4Var2;
        this.a = uybVar;
        if (cx4Var != null) {
            bx4 a = cx4Var.a();
            a.s = vt7.n("application/x-media3-cues");
            a.k = cx4Var.t;
            a.T = uybVar.w();
            cx4Var2 = new cx4(a);
        } else {
            cx4Var2 = null;
        }
        this.b = cx4Var2;
        this.c = new ArrayList();
        this.j = (byte) 0;
        this.k = ghe.c;
        this.l = -9223372036854775807L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0078, code lost:
    
        if (r19.i != r13) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007d, code lost:
    
        if (r1 == (-1)) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x007f, code lost:
    
        r3 = r19.l;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0083, code lost:
    
        if (r3 == (-9223372036854775807L)) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0085, code lost:
    
        r1 = new tyb(r3, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x008d, code lost:
    
        r17 = r1;
        r1 = new java.util.concurrent.atomic.AtomicLong(-9223372036854775807L);
        r19.a.u(r19.e, 0, r19.i, r17, new m6a(r19, r1, (byte) 12));
        java.util.Collections.sort(r8);
        r19.k = new long[r8.size()];
        r3 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ba, code lost:
    
        if (r3 >= r8.size()) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00bc, code lost:
    
        r19.k[r3] = ((nyb) r8.get(r3)).a;
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00d1, code lost:
    
        if (r1.get() == (-9223372036854775807L)) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00d3, code lost:
    
        r3 = r19.f;
        r3.getClass();
        r3.d(r1.get());
        r3 = r19.h;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00e1, code lost:
    
        if (r3 == null) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00e3, code lost:
    
        r3.c = r1.get();
        r1 = r19.g;
        r1.getClass();
        r1.F0(r19.h);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00f3, code lost:
    
        r19.e = ghe.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00f7, code lost:
    
        r19.j = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x008b, code lost:
    
        r1 = tyb.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00fa, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0101, code lost:
    
        throw we8.a("SubtitleParser failed.", r0);
     */
    @Override // mf4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(nf4 nf4Var, q41 q41Var) {
        int i;
        byte b = this.j;
        i4h.q((b == 0 || b == 5) ? false : true);
        byte b2 = this.j;
        if (b2 == 1) {
            int b3 = ((pg3) nf4Var).c != -1 ? wxg.b(((pg3) nf4Var).c) : 1024;
            if (b3 > this.e.length) {
                this.e = new byte[b3];
            }
            this.i = 0;
            this.j = (byte) 2;
            b2 = 2;
        }
        ArrayList arrayList = this.c;
        if (b2 == 2) {
            byte[] bArr = this.e;
            if (bArr.length == this.i) {
                bArr = Arrays.copyOf(bArr, bArr.length + 1024);
                this.e = bArr;
            }
            int i2 = this.i;
            pg3 pg3Var = (pg3) nf4Var;
            int read = pg3Var.read(bArr, i2, bArr.length - i2);
            if (read != -1) {
                this.i += read;
            }
            long j = pg3Var.c;
            if (j != -1) {
                i = 0;
            } else {
                i = 0;
            }
        } else {
            i = 0;
        }
        if (this.j == 3) {
            if (((pg3) nf4Var).i(((pg3) nf4Var).c != -1 ? wxg.b(((pg3) nf4Var).c) : 1024) == -1) {
                long j2 = this.l;
                for (int f = j2 == -9223372036854775807L ? i : ghe.f(this.k, j2, true); f < arrayList.size(); f++) {
                    g((nyb) arrayList.get(f));
                }
                this.j = (byte) 4;
            }
        }
        if (this.j == 4) {
            return -1;
        }
        return i;
    }

    @Override // mf4
    public final boolean c(nf4 nf4Var) {
        return true;
    }

    @Override // mf4
    public final void d(long j, long j2) {
        byte b = this.j;
        byte b2 = 1;
        i4h.q((b == 0 || b == 5) ? false : true);
        this.l = j2;
        byte b3 = this.j;
        if (b3 == 2) {
            this.j = (byte) 1;
        } else {
            b2 = b3;
        }
        if (b2 == 4) {
            this.j = (byte) 3;
        }
    }

    @Override // mf4
    public final List e() {
        vv4 vv4Var = t06.b;
        return tq9.e;
    }

    @Override // mf4
    public final void f(of4 of4Var) {
        i4h.q(this.j == 0);
        this.g = of4Var;
        z5e E0 = of4Var.E0(0, 3);
        this.f = E0;
        cx4 cx4Var = this.b;
        if (cx4Var != null) {
            E0.g(cx4Var);
            of4Var.S();
            r16 r16Var = new r16(-9223372036854775807L, new long[]{0}, new long[]{0});
            this.h = r16Var;
            of4Var.F0(r16Var);
        }
        this.j = (byte) 1;
    }

    public final void g(nyb nybVar) {
        this.f.getClass();
        byte[] bArr = nybVar.b;
        int length = bArr.length;
        int length2 = bArr.length;
        te8 te8Var = this.d;
        te8Var.L(length2, bArr);
        this.f.e(length, te8Var);
        this.f.a(nybVar.a, 1, length, 0, null);
    }

    @Override // mf4
    public final void release() {
        if (this.j == 5) {
            return;
        }
        this.a.reset();
        this.j = (byte) 5;
    }

    @Override // mf4
    public final mf4 a() {
        return this;
    }
}
