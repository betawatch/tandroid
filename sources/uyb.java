// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class uyb implements tf4 {
    public final azb a;
    public final ix4 b;
    public final ArrayList c;
    public vmc f;
    public vf4 g;
    public z16 h;
    public int i;
    public byte j;
    public long[] k;
    public long l;
    public byte[] e = ayc.b;
    public final ye8 d = new ye8();

    public uyb(azb azbVar, ix4 ix4Var) {
        ix4 ix4Var2;
        this.a = azbVar;
        if (ix4Var != null) {
            hx4 a = ix4Var.a();
            a.s = zt7.n("application/x-media3-cues");
            a.k = ix4Var.t;
            a.T = azbVar.t();
            ix4Var2 = new ix4(a);
        } else {
            ix4Var2 = null;
        }
        this.b = ix4Var2;
        this.c = new ArrayList();
        this.j = (byte) 0;
        this.k = ayc.c;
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
    
        r1 = new zyb(r3, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x008d, code lost:
    
        r17 = r1;
        r1 = new java.util.concurrent.atomic.AtomicLong(-9223372036854775807L);
        r19.a.s(r19.e, 0, r19.i, r17, new l9a(r19, r1, (byte) 11));
        java.util.Collections.sort(r8);
        r19.k = new long[r8.size()];
        r3 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ba, code lost:
    
        if (r3 >= r8.size()) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00bc, code lost:
    
        r19.k[r3] = ((tyb) r8.get(r3)).a;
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
        r1.A1(r19.h);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00f3, code lost:
    
        r19.e = ayc.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00f7, code lost:
    
        r19.j = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x008b, code lost:
    
        r1 = zyb.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00fa, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0101, code lost:
    
        throw bf8.a("SubtitleParser failed.", r0);
     */
    @Override // tf4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(uf4 uf4Var, w41 w41Var) {
        int i;
        byte b = this.j;
        alf.q((b == 0 || b == 5) ? false : true);
        byte b2 = this.j;
        if (b2 == 1) {
            int b3 = ((xg3) uf4Var).c != -1 ? oef.b(((xg3) uf4Var).c) : 1024;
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
            xg3 xg3Var = (xg3) uf4Var;
            int read = xg3Var.read(bArr, i2, bArr.length - i2);
            if (read != -1) {
                this.i += read;
            }
            long j = xg3Var.c;
            if (j != -1) {
                i = 0;
            } else {
                i = 0;
            }
        } else {
            i = 0;
        }
        if (this.j == 3) {
            if (((xg3) uf4Var).g(((xg3) uf4Var).c != -1 ? oef.b(((xg3) uf4Var).c) : 1024) == -1) {
                long j2 = this.l;
                for (int f = j2 == -9223372036854775807L ? i : ayc.f(this.k, j2, true); f < arrayList.size(); f++) {
                    g((tyb) arrayList.get(f));
                }
                this.j = (byte) 4;
            }
        }
        if (this.j == 4) {
            return -1;
        }
        return i;
    }

    @Override // tf4
    public final boolean c(uf4 uf4Var) {
        return true;
    }

    @Override // tf4
    public final void d(long j, long j2) {
        byte b = this.j;
        byte b2 = 1;
        alf.q((b == 0 || b == 5) ? false : true);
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

    @Override // tf4
    public final List e() {
        bw4 bw4Var = b16.b;
        return zq9.e;
    }

    @Override // tf4
    public final void f(vf4 vf4Var) {
        alf.q(this.j == 0);
        this.g = vf4Var;
        vmc n1 = vf4Var.n1(0, 3);
        this.f = n1;
        ix4 ix4Var = this.b;
        if (ix4Var != null) {
            n1.g(ix4Var);
            vf4Var.a0();
            z16 z16Var = new z16(-9223372036854775807L, new long[]{0}, new long[]{0});
            this.h = z16Var;
            vf4Var.A1(z16Var);
        }
        this.j = (byte) 1;
    }

    public final void g(tyb tybVar) {
        this.f.getClass();
        byte[] bArr = tybVar.b;
        int length = bArr.length;
        int length2 = bArr.length;
        ye8 ye8Var = this.d;
        ye8Var.L(length2, bArr);
        this.f.e(length, ye8Var);
        this.f.a(tybVar.a, 1, length, 0, null);
    }

    @Override // tf4
    public final void release() {
        if (this.j == 5) {
            return;
        }
        this.a.reset();
        this.j = (byte) 5;
    }

    @Override // tf4
    public final tf4 a() {
        return this;
    }
}
