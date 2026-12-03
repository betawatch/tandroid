// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class jkb implements fa4 {
    public final okb a;
    public final er4 b;
    public final ArrayList c;
    public v7c f;
    public ha4 g;
    public gt5 h;
    public int i;
    public byte j;
    public long[] k;
    public long l;
    public byte[] e = hic.b;
    public final d38 d = new d38();

    public jkb(okb okbVar, er4 er4Var) {
        er4 er4Var2;
        this.a = okbVar;
        if (er4Var != null) {
            dr4 a = er4Var.a();
            a.s = jk7.n("application/x-media3-cues");
            a.k = er4Var.t;
            a.T = okbVar.K();
            er4Var2 = new er4(a);
        } else {
            er4Var2 = null;
        }
        this.b = er4Var2;
        this.c = new ArrayList();
        this.j = (byte) 0;
        this.k = hic.c;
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
    
        r1 = new nkb(r3, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x008d, code lost:
    
        r17 = r1;
        r1 = new java.util.concurrent.atomic.AtomicLong(-9223372036854775807L);
        r19.a.E(r19.e, 0, r19.i, r17, new k2a(r19, r1, (byte) 8));
        java.util.Collections.sort(r8);
        r19.k = new long[r8.size()];
        r3 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ba, code lost:
    
        if (r3 >= r8.size()) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00bc, code lost:
    
        r19.k[r3] = ((ikb) r8.get(r3)).a;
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
        r1.m0(r19.h);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00f3, code lost:
    
        r19.e = hic.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00f7, code lost:
    
        r19.j = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x008b, code lost:
    
        r1 = nkb.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00fa, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0101, code lost:
    
        throw g38.a("SubtitleParser failed.", r0);
     */
    @Override // fa4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(ga4 ga4Var, u21 u21Var) {
        int i;
        byte b = this.j;
        v2f.p((b == 0 || b == 5) ? false : true);
        byte b2 = this.j;
        if (b2 == 1) {
            int b3 = ((cd3) ga4Var).c != -1 ? twe.b(((cd3) ga4Var).c) : 1024;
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
            cd3 cd3Var = (cd3) ga4Var;
            int read = cd3Var.read(bArr, i2, bArr.length - i2);
            if (read != -1) {
                this.i += read;
            }
            long j = cd3Var.c;
            if (j != -1) {
                i = 0;
            } else {
                i = 0;
            }
        } else {
            i = 0;
        }
        if (this.j == 3) {
            if (((cd3) ga4Var).k(((cd3) ga4Var).c != -1 ? twe.b(((cd3) ga4Var).c) : 1024) == -1) {
                long j2 = this.l;
                for (int f = j2 == -9223372036854775807L ? i : hic.f(this.k, j2, true); f < arrayList.size(); f++) {
                    g((ikb) arrayList.get(f));
                }
                this.j = (byte) 4;
            }
        }
        if (this.j == 4) {
            return -1;
        }
        return i;
    }

    @Override // fa4
    public final boolean c(ga4 ga4Var) {
        return true;
    }

    @Override // fa4
    public final void d(long j, long j2) {
        byte b = this.j;
        byte b2 = 1;
        v2f.p((b == 0 || b == 5) ? false : true);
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

    @Override // fa4
    public final List e() {
        is5 is5Var = ks5.b;
        return te9.e;
    }

    @Override // fa4
    public final void f(ha4 ha4Var) {
        v2f.p(this.j == 0);
        this.g = ha4Var;
        v7c e0 = ha4Var.e0(0, 3);
        this.f = e0;
        er4 er4Var = this.b;
        if (er4Var != null) {
            e0.g(er4Var);
            ha4Var.B();
            gt5 gt5Var = new gt5(-9223372036854775807L, new long[]{0}, new long[]{0});
            this.h = gt5Var;
            ha4Var.m0(gt5Var);
        }
        this.j = (byte) 1;
    }

    public final void g(ikb ikbVar) {
        this.f.getClass();
        byte[] bArr = ikbVar.b;
        int length = bArr.length;
        int length2 = bArr.length;
        d38 d38Var = this.d;
        d38Var.L(length2, bArr);
        this.f.e(length, d38Var);
        this.f.a(ikbVar.a, 1, length, 0, null);
    }

    @Override // fa4
    public final void release() {
        if (this.j == 5) {
            return;
        }
        this.a.reset();
        this.j = (byte) 5;
    }

    @Override // fa4
    public final fa4 a() {
        return this;
    }
}
