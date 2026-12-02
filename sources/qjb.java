// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class qjb implements k94 {
    public final vjb a;
    public final jq4 b;
    public final ArrayList c;
    public c7c f;
    public m94 g;
    public ks5 h;
    public int i;
    public byte j;
    public long[] k;
    public long l;
    public byte[] e = mhc.b;
    public final n28 d = new n28();

    public qjb(vjb vjbVar, jq4 jq4Var) {
        jq4 jq4Var2;
        this.a = vjbVar;
        if (jq4Var != null) {
            iq4 a = jq4Var.a();
            a.s = pj7.n("application/x-media3-cues");
            a.k = jq4Var.t;
            a.T = vjbVar.L();
            jq4Var2 = new jq4(a);
        } else {
            jq4Var2 = null;
        }
        this.b = jq4Var2;
        this.c = new ArrayList();
        this.j = (byte) 0;
        this.k = mhc.c;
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
    
        r1 = new ujb(r3, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x008d, code lost:
    
        r17 = r1;
        r1 = new java.util.concurrent.atomic.AtomicLong(-9223372036854775807L);
        r19.a.B(r19.e, 0, r19.i, r17, new u1a(r19, r1, (byte) 8));
        java.util.Collections.sort(r8);
        r19.k = new long[r8.size()];
        r3 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ba, code lost:
    
        if (r3 >= r8.size()) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00bc, code lost:
    
        r19.k[r3] = ((pjb) r8.get(r3)).a;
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
    
        r19.e = mhc.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00f7, code lost:
    
        r19.j = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x008b, code lost:
    
        r1 = ujb.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00fa, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0101, code lost:
    
        throw q28.a("SubtitleParser failed.", r0);
     */
    @Override // k94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(l94 l94Var, h21 h21Var) {
        int i;
        byte b = this.j;
        y1f.p((b == 0 || b == 5) ? false : true);
        byte b2 = this.j;
        if (b2 == 1) {
            int b3 = ((ic3) l94Var).c != -1 ? wve.b(((ic3) l94Var).c) : 1024;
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
            ic3 ic3Var = (ic3) l94Var;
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
            if (((ic3) l94Var).j(((ic3) l94Var).c != -1 ? wve.b(((ic3) l94Var).c) : 1024) == -1) {
                long j2 = this.l;
                for (int f = j2 == -9223372036854775807L ? i : mhc.f(this.k, j2, true); f < arrayList.size(); f++) {
                    g((pjb) arrayList.get(f));
                }
                this.j = (byte) 4;
            }
        }
        if (this.j == 4) {
            return -1;
        }
        return i;
    }

    @Override // k94
    public final boolean c(l94 l94Var) {
        return true;
    }

    @Override // k94
    public final void d(long j, long j2) {
        byte b = this.j;
        byte b2 = 1;
        y1f.p((b == 0 || b == 5) ? false : true);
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

    @Override // k94
    public final List e() {
        mr5 mr5Var = or5.b;
        return de9.e;
    }

    @Override // k94
    public final void f(m94 m94Var) {
        y1f.p(this.j == 0);
        this.g = m94Var;
        c7c c0 = m94Var.c0(0, 3);
        this.f = c0;
        jq4 jq4Var = this.b;
        if (jq4Var != null) {
            c0.g(jq4Var);
            m94Var.B();
            ks5 ks5Var = new ks5(-9223372036854775807L, new long[]{0}, new long[]{0});
            this.h = ks5Var;
            m94Var.f0(ks5Var);
        }
        this.j = (byte) 1;
    }

    public final void g(pjb pjbVar) {
        this.f.getClass();
        byte[] bArr = pjbVar.b;
        int length = bArr.length;
        int length2 = bArr.length;
        n28 n28Var = this.d;
        n28Var.L(length2, bArr);
        this.f.e(length, n28Var);
        this.f.a(pjbVar.a, 1, length, 0, null);
    }

    @Override // k94
    public final void release() {
        if (this.j == 5) {
            return;
        }
        this.a.reset();
        this.j = (byte) 5;
    }

    @Override // k94
    public final k94 a() {
        return this;
    }
}
