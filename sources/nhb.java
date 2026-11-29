// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class nhb implements h94 {
    public final shb a;
    public final np4 b;
    public final ArrayList c;
    public y4c f;
    public j94 g;
    public gr5 h;
    public int i;
    public byte j;
    public long[] k;
    public long l;
    public byte[] e = ifc.b;
    public final n08 d = new n08();

    public nhb(shb shbVar, np4 np4Var) {
        np4 np4Var2;
        this.a = shbVar;
        if (np4Var != null) {
            mp4 a = np4Var.a();
            a.s = hi7.n("application/x-media3-cues");
            a.k = np4Var.t;
            a.T = shbVar.V();
            np4Var2 = new np4(a);
        } else {
            np4Var2 = null;
        }
        this.b = np4Var2;
        this.c = new ArrayList();
        this.j = (byte) 0;
        this.k = ifc.c;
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
    
        r1 = new rhb(r3, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x008d, code lost:
    
        r17 = r1;
        r1 = new java.util.concurrent.atomic.AtomicLong(-9223372036854775807L);
        r19.a.J(r19.e, 0, r19.i, r17, new sz9(r19, r1, (byte) 8));
        java.util.Collections.sort(r8);
        r19.k = new long[r8.size()];
        r3 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ba, code lost:
    
        if (r3 >= r8.size()) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00bc, code lost:
    
        r19.k[r3] = ((mhb) r8.get(r3)).a;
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
    
        r19.e = ifc.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00f7, code lost:
    
        r19.j = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x008b, code lost:
    
        r1 = rhb.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00fa, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0101, code lost:
    
        throw q08.a("SubtitleParser failed.", r0);
     */
    @Override // h94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(i94 i94Var, v21 v21Var) {
        int i;
        byte b = this.j;
        kze.p((b == 0 || b == 5) ? false : true);
        byte b2 = this.j;
        if (b2 == 1) {
            int b3 = ((kc3) i94Var).c != -1 ? ite.b(((kc3) i94Var).c) : 1024;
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
            kc3 kc3Var = (kc3) i94Var;
            int read = kc3Var.read(bArr, i2, bArr.length - i2);
            if (read != -1) {
                this.i += read;
            }
            long j = kc3Var.c;
            if (j != -1) {
                i = 0;
            } else {
                i = 0;
            }
        } else {
            i = 0;
        }
        if (this.j == 3) {
            if (((kc3) i94Var).l(((kc3) i94Var).c != -1 ? ite.b(((kc3) i94Var).c) : 1024) == -1) {
                long j2 = this.l;
                for (int f = j2 == -9223372036854775807L ? i : ifc.f(this.k, j2, true); f < arrayList.size(); f++) {
                    g((mhb) arrayList.get(f));
                }
                this.j = (byte) 4;
            }
        }
        if (this.j == 4) {
            return -1;
        }
        return i;
    }

    @Override // h94
    public final boolean c(i94 i94Var) {
        return true;
    }

    @Override // h94
    public final void d(long j, long j2) {
        byte b = this.j;
        byte b2 = 1;
        kze.p((b == 0 || b == 5) ? false : true);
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

    @Override // h94
    public final List e() {
        iq5 iq5Var = kq5.b;
        return bc9.e;
    }

    @Override // h94
    public final void f(j94 j94Var) {
        kze.p(this.j == 0);
        this.g = j94Var;
        y4c e0 = j94Var.e0(0, 3);
        this.f = e0;
        np4 np4Var = this.b;
        if (np4Var != null) {
            e0.g(np4Var);
            j94Var.B();
            gr5 gr5Var = new gr5(-9223372036854775807L, new long[]{0}, new long[]{0});
            this.h = gr5Var;
            j94Var.m0(gr5Var);
        }
        this.j = (byte) 1;
    }

    public final void g(mhb mhbVar) {
        this.f.getClass();
        byte[] bArr = mhbVar.b;
        int length = bArr.length;
        int length2 = bArr.length;
        n08 n08Var = this.d;
        n08Var.L(length2, bArr);
        this.f.e(length, n08Var);
        this.f.a(mhbVar.a, 1, length, 0, null);
    }

    @Override // h94
    public final void release() {
        if (this.j == 5) {
            return;
        }
        this.a.reset();
        this.j = (byte) 5;
    }

    @Override // h94
    public final h94 a() {
        return this;
    }
}
