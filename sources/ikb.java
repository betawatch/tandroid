// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ikb implements ea4 {
    public final nkb a;
    public final cr4 b;
    public final ArrayList c;
    public u7c f;
    public ga4 g;
    public et5 h;
    public int i;
    public byte j;
    public long[] k;
    public long l;
    public byte[] e = gic.b;
    public final c38 d = new c38();

    public ikb(nkb nkbVar, cr4 cr4Var) {
        cr4 cr4Var2;
        this.a = nkbVar;
        if (cr4Var != null) {
            br4 a = cr4Var.a();
            a.s = ik7.n("application/x-media3-cues");
            a.k = cr4Var.t;
            a.T = nkbVar.K();
            cr4Var2 = new cr4(a);
        } else {
            cr4Var2 = null;
        }
        this.b = cr4Var2;
        this.c = new ArrayList();
        this.j = (byte) 0;
        this.k = gic.c;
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
    
        r1 = new mkb(r3, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x008d, code lost:
    
        r17 = r1;
        r1 = new java.util.concurrent.atomic.AtomicLong(-9223372036854775807L);
        r19.a.E(r19.e, 0, r19.i, r17, new j2a(r19, r1, (byte) 8));
        java.util.Collections.sort(r8);
        r19.k = new long[r8.size()];
        r3 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ba, code lost:
    
        if (r3 >= r8.size()) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00bc, code lost:
    
        r19.k[r3] = ((hkb) r8.get(r3)).a;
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
    
        r19.e = gic.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00f7, code lost:
    
        r19.j = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x008b, code lost:
    
        r1 = mkb.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00fa, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0101, code lost:
    
        throw f38.a("SubtitleParser failed.", r0);
     */
    @Override // ea4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(fa4 fa4Var, t21 t21Var) {
        int i;
        byte b = this.j;
        v2f.p((b == 0 || b == 5) ? false : true);
        byte b2 = this.j;
        if (b2 == 1) {
            int b3 = ((bd3) fa4Var).c != -1 ? twe.b(((bd3) fa4Var).c) : 1024;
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
            bd3 bd3Var = (bd3) fa4Var;
            int read = bd3Var.read(bArr, i2, bArr.length - i2);
            if (read != -1) {
                this.i += read;
            }
            long j = bd3Var.c;
            if (j != -1) {
                i = 0;
            } else {
                i = 0;
            }
        } else {
            i = 0;
        }
        if (this.j == 3) {
            if (((bd3) fa4Var).k(((bd3) fa4Var).c != -1 ? twe.b(((bd3) fa4Var).c) : 1024) == -1) {
                long j2 = this.l;
                for (int f = j2 == -9223372036854775807L ? i : gic.f(this.k, j2, true); f < arrayList.size(); f++) {
                    g((hkb) arrayList.get(f));
                }
                this.j = (byte) 4;
            }
        }
        if (this.j == 4) {
            return -1;
        }
        return i;
    }

    @Override // ea4
    public final boolean c(fa4 fa4Var) {
        return true;
    }

    @Override // ea4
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

    @Override // ea4
    public final List e() {
        gs5 gs5Var = is5.b;
        return se9.e;
    }

    @Override // ea4
    public final void f(ga4 ga4Var) {
        v2f.p(this.j == 0);
        this.g = ga4Var;
        u7c e0 = ga4Var.e0(0, 3);
        this.f = e0;
        cr4 cr4Var = this.b;
        if (cr4Var != null) {
            e0.g(cr4Var);
            ga4Var.B();
            et5 et5Var = new et5(-9223372036854775807L, new long[]{0}, new long[]{0});
            this.h = et5Var;
            ga4Var.m0(et5Var);
        }
        this.j = (byte) 1;
    }

    public final void g(hkb hkbVar) {
        this.f.getClass();
        byte[] bArr = hkbVar.b;
        int length = bArr.length;
        int length2 = bArr.length;
        c38 c38Var = this.d;
        c38Var.L(length2, bArr);
        this.f.e(length, c38Var);
        this.f.a(hkbVar.a, 1, length, 0, null);
    }

    @Override // ea4
    public final void release() {
        if (this.j == 5) {
            return;
        }
        this.a.reset();
        this.j = (byte) 5;
    }

    @Override // ea4
    public final ea4 a() {
        return this;
    }
}
