// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class rob implements cb4 {
    public final wob a;
    public final is4 b;
    public final ArrayList c;
    public fcc f;
    public eb4 g;
    public vv5 h;
    public int i;
    public byte j;
    public long[] k;
    public long l;
    public byte[] e = pmc.b;
    public final t68 d = new t68();

    public rob(wob wobVar, is4 is4Var) {
        is4 is4Var2;
        this.a = wobVar;
        if (is4Var != null) {
            hs4 a = is4Var.a();
            a.s = um7.n("application/x-media3-cues");
            a.k = is4Var.t;
            a.T = wobVar.p();
            is4Var2 = new is4(a);
        } else {
            is4Var2 = null;
        }
        this.b = is4Var2;
        this.c = new ArrayList();
        this.j = (byte) 0;
        this.k = pmc.c;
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
    
        r1 = new vob(r3, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x008d, code lost:
    
        r17 = r1;
        r1 = new java.util.concurrent.atomic.AtomicLong(-9223372036854775807L);
        r19.a.m(r19.e, 0, r19.i, r17, new y0a(r19, r1, (byte) 10));
        java.util.Collections.sort(r8);
        r19.k = new long[r8.size()];
        r3 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ba, code lost:
    
        if (r3 >= r8.size()) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00bc, code lost:
    
        r19.k[r3] = ((qob) r8.get(r3)).a;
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
        r1.w0(r19.h);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00f3, code lost:
    
        r19.e = pmc.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00f7, code lost:
    
        r19.j = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x008b, code lost:
    
        r1 = vob.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00fa, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0101, code lost:
    
        throw w68.a("SubtitleParser failed.", r0);
     */
    @Override // cb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(db4 db4Var, e31 e31Var) {
        int i;
        byte b = this.j;
        m7f.p((b == 0 || b == 5) ? false : true);
        byte b2 = this.j;
        if (b2 == 1) {
            int b3 = ((yd3) db4Var).c != -1 ? h1f.b(((yd3) db4Var).c) : 1024;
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
            yd3 yd3Var = (yd3) db4Var;
            int read = yd3Var.read(bArr, i2, bArr.length - i2);
            if (read != -1) {
                this.i += read;
            }
            long j = yd3Var.c;
            if (j != -1) {
                i = 0;
            } else {
                i = 0;
            }
        } else {
            i = 0;
        }
        if (this.j == 3) {
            if (((yd3) db4Var).k(((yd3) db4Var).c != -1 ? h1f.b(((yd3) db4Var).c) : 1024) == -1) {
                long j2 = this.l;
                for (int f = j2 == -9223372036854775807L ? i : pmc.f(this.k, j2, true); f < arrayList.size(); f++) {
                    g((qob) arrayList.get(f));
                }
                this.j = (byte) 4;
            }
        }
        if (this.j == 4) {
            return -1;
        }
        return i;
    }

    @Override // cb4
    public final boolean c(db4 db4Var) {
        return true;
    }

    @Override // cb4
    public final void d(long j, long j2) {
        byte b = this.j;
        byte b2 = 1;
        m7f.p((b == 0 || b == 5) ? false : true);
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

    @Override // cb4
    public final List e() {
        xu5 xu5Var = zu5.b;
        return ji9.e;
    }

    @Override // cb4
    public final void f(eb4 eb4Var) {
        m7f.p(this.j == 0);
        this.g = eb4Var;
        fcc m0 = eb4Var.m0(0, 3);
        this.f = m0;
        is4 is4Var = this.b;
        if (is4Var != null) {
            m0.g(is4Var);
            eb4Var.C();
            vv5 vv5Var = new vv5(-9223372036854775807L, new long[]{0}, new long[]{0});
            this.h = vv5Var;
            eb4Var.w0(vv5Var);
        }
        this.j = (byte) 1;
    }

    public final void g(qob qobVar) {
        this.f.getClass();
        byte[] bArr = qobVar.b;
        int length = bArr.length;
        int length2 = bArr.length;
        t68 t68Var = this.d;
        t68Var.L(length2, bArr);
        this.f.e(length, t68Var);
        this.f.a(qobVar.a, 1, length, 0, null);
    }

    @Override // cb4
    public final void release() {
        if (this.j == 5) {
            return;
        }
        this.a.reset();
        this.j = (byte) 5;
    }

    @Override // cb4
    public final cb4 a() {
        return this;
    }
}
