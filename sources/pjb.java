// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class pjb implements l94 {
    public final ujb a;
    public final kq4 b;
    public final ArrayList c;
    public a7c f;
    public n94 g;
    public ls5 h;
    public int i;
    public byte j;
    public long[] k;
    public long l;
    public byte[] e = jhc.b;
    public final m28 d = new m28();

    public pjb(ujb ujbVar, kq4 kq4Var) {
        kq4 kq4Var2;
        this.a = ujbVar;
        if (kq4Var != null) {
            jq4 a = kq4Var.a();
            a.s = pj7.n("application/x-media3-cues");
            a.k = kq4Var.t;
            a.T = ujbVar.L();
            kq4Var2 = new kq4(a);
        } else {
            kq4Var2 = null;
        }
        this.b = kq4Var2;
        this.c = new ArrayList();
        this.j = (byte) 0;
        this.k = jhc.c;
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
    
        r1 = new tjb(r3, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x008d, code lost:
    
        r17 = r1;
        r1 = new java.util.concurrent.atomic.AtomicLong(-9223372036854775807L);
        r19.a.B(r19.e, 0, r19.i, r17, new t1a(r19, r1, (byte) 8));
        java.util.Collections.sort(r8);
        r19.k = new long[r8.size()];
        r3 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ba, code lost:
    
        if (r3 >= r8.size()) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00bc, code lost:
    
        r19.k[r3] = ((ojb) r8.get(r3)).a;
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
        r1.f0(r19.h);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00f3, code lost:
    
        r19.e = jhc.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00f7, code lost:
    
        r19.j = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x008b, code lost:
    
        r1 = tjb.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00fa, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0101, code lost:
    
        throw p28.a("SubtitleParser failed.", r0);
     */
    @Override // l94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(m94 m94Var, h21 h21Var) {
        int i;
        byte b = this.j;
        x1f.p((b == 0 || b == 5) ? false : true);
        byte b2 = this.j;
        if (b2 == 1) {
            int b3 = ((ic3) m94Var).c != -1 ? vve.b(((ic3) m94Var).c) : 1024;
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
            ic3 ic3Var = (ic3) m94Var;
            int read = ic3Var.read(bArr, i2, bArr.length - i2);
            if (read != -1) {
                this.i += read;
            }
            long j = ic3Var.c;
            if (j != -1) {
                i = 0;
            } else {
                i = 0;
            }
        } else {
            i = 0;
        }
        if (this.j == 3) {
            if (((ic3) m94Var).j(((ic3) m94Var).c != -1 ? vve.b(((ic3) m94Var).c) : 1024) == -1) {
                long j2 = this.l;
                for (int f = j2 == -9223372036854775807L ? i : jhc.f(this.k, j2, true); f < arrayList.size(); f++) {
                    g((ojb) arrayList.get(f));
                }
                this.j = (byte) 4;
            }
        }
        if (this.j == 4) {
            return -1;
        }
        return i;
    }

    @Override // l94
    public final boolean c(m94 m94Var) {
        return true;
    }

    @Override // l94
    public final void d(long j, long j2) {
        byte b = this.j;
        byte b2 = 1;
        x1f.p((b == 0 || b == 5) ? false : true);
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

    @Override // l94
    public final List e() {
        nr5 nr5Var = pr5.b;
        return ce9.e;
    }

    @Override // l94
    public final void f(n94 n94Var) {
        x1f.p(this.j == 0);
        this.g = n94Var;
        a7c c0 = n94Var.c0(0, 3);
        this.f = c0;
        kq4 kq4Var = this.b;
        if (kq4Var != null) {
            c0.g(kq4Var);
            n94Var.B();
            ls5 ls5Var = new ls5(-9223372036854775807L, new long[]{0}, new long[]{0});
            this.h = ls5Var;
            n94Var.f0(ls5Var);
        }
        this.j = (byte) 1;
    }

    public final void g(ojb ojbVar) {
        this.f.getClass();
        byte[] bArr = ojbVar.b;
        int length = bArr.length;
        int length2 = bArr.length;
        m28 m28Var = this.d;
        m28Var.L(length2, bArr);
        this.f.e(length, m28Var);
        this.f.a(ojbVar.a, 1, length, 0, null);
    }

    @Override // l94
    public final void release() {
        if (this.j == 5) {
            return;
        }
        this.a.reset();
        this.j = (byte) 5;
    }

    @Override // l94
    public final l94 a() {
        return this;
    }
}
