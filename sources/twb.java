// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class twb implements pe4 {
    public final ywb a;
    public final ew4 b;
    public final ArrayList c;
    public rkc f;
    public re4 g;
    public s06 h;
    public int i;
    public byte j;
    public long[] k;
    public long l;
    public byte[] e = ovc.b;
    public final jd8 d = new jd8();

    public twb(ywb ywbVar, ew4 ew4Var) {
        ew4 ew4Var2;
        this.a = ywbVar;
        if (ew4Var != null) {
            dw4 a = ew4Var.a();
            a.s = ns7.n("application/x-media3-cues");
            a.k = ew4Var.t;
            a.T = ywbVar.r();
            ew4Var2 = new ew4(a);
        } else {
            ew4Var2 = null;
        }
        this.b = ew4Var2;
        this.c = new ArrayList();
        this.j = (byte) 0;
        this.k = ovc.c;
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
    
        r1 = new xwb(r3, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x008d, code lost:
    
        r17 = r1;
        r1 = new java.util.concurrent.atomic.AtomicLong(-9223372036854775807L);
        r19.a.q(r19.e, 0, r19.i, r17, new g8a(r19, r1, (byte) 11));
        java.util.Collections.sort(r8);
        r19.k = new long[r8.size()];
        r3 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ba, code lost:
    
        if (r3 >= r8.size()) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00bc, code lost:
    
        r19.k[r3] = ((swb) r8.get(r3)).a;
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
        r1.S1(r19.h);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00f3, code lost:
    
        r19.e = ovc.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00f7, code lost:
    
        r19.j = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x008b, code lost:
    
        r1 = xwb.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00fa, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0101, code lost:
    
        throw md8.a("SubtitleParser failed.", r0);
     */
    @Override // pe4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(qe4 qe4Var, w31 w31Var) {
        int i;
        byte b = this.j;
        nif.q((b == 0 || b == 5) ? false : true);
        byte b2 = this.j;
        if (b2 == 1) {
            int b3 = ((tf3) qe4Var).c != -1 ? bcf.b(((tf3) qe4Var).c) : 1024;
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
            tf3 tf3Var = (tf3) qe4Var;
            int read = tf3Var.read(bArr, i2, bArr.length - i2);
            if (read != -1) {
                this.i += read;
            }
            long j = tf3Var.c;
            if (j != -1) {
                i = 0;
            } else {
                i = 0;
            }
        } else {
            i = 0;
        }
        if (this.j == 3) {
            if (((tf3) qe4Var).g(((tf3) qe4Var).c != -1 ? bcf.b(((tf3) qe4Var).c) : 1024) == -1) {
                long j2 = this.l;
                for (int f = j2 == -9223372036854775807L ? i : ovc.f(this.k, j2, true); f < arrayList.size(); f++) {
                    g((swb) arrayList.get(f));
                }
                this.j = (byte) 4;
            }
        }
        if (this.j == 4) {
            return -1;
        }
        return i;
    }

    @Override // pe4
    public final boolean c(qe4 qe4Var) {
        return true;
    }

    @Override // pe4
    public final void d(long j, long j2) {
        byte b = this.j;
        byte b2 = 1;
        nif.q((b == 0 || b == 5) ? false : true);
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

    @Override // pe4
    public final List e() {
        xu4 xu4Var = uz5.b;
        return hp9.e;
    }

    @Override // pe4
    public final void f(re4 re4Var) {
        nif.q(this.j == 0);
        this.g = re4Var;
        rkc I1 = re4Var.I1(0, 3);
        this.f = I1;
        ew4 ew4Var = this.b;
        if (ew4Var != null) {
            I1.g(ew4Var);
            re4Var.E0();
            s06 s06Var = new s06(-9223372036854775807L, new long[]{0}, new long[]{0});
            this.h = s06Var;
            re4Var.S1(s06Var);
        }
        this.j = (byte) 1;
    }

    public final void g(swb swbVar) {
        this.f.getClass();
        byte[] bArr = swbVar.b;
        int length = bArr.length;
        int length2 = bArr.length;
        jd8 jd8Var = this.d;
        jd8Var.L(length2, bArr);
        this.f.e(length, jd8Var);
        this.f.a(swbVar.a, 1, length, 0, null);
    }

    @Override // pe4
    public final void release() {
        if (this.j == 5) {
            return;
        }
        this.a.reset();
        this.j = (byte) 5;
    }

    @Override // pe4
    public final pe4 a() {
        return this;
    }
}
