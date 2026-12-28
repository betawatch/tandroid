// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class smb implements wb4 {
    public final xmb a;
    public final dt4 b;
    public final ArrayList c;
    public axe f;
    public yb4 g;
    public bw5 h;
    public int i;
    public byte j;
    public long[] k;
    public long l;
    public byte[] e = t7f.b;
    public final z68 d = new z68();

    public smb(xmb xmbVar, dt4 dt4Var) {
        dt4 dt4Var2;
        this.a = xmbVar;
        if (dt4Var != null) {
            ct4 a = dt4Var.a();
            a.s = sm7.n("application/x-media3-cues");
            a.k = dt4Var.t;
            a.T = xmbVar.r0();
            dt4Var2 = new dt4(a);
        } else {
            dt4Var2 = null;
        }
        this.b = dt4Var2;
        this.c = new ArrayList();
        this.j = (byte) 0;
        this.k = t7f.c;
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
    
        r1 = new wmb(r3, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x008d, code lost:
    
        r17 = r1;
        r1 = new java.util.concurrent.atomic.AtomicLong(-9223372036854775807L);
        r19.a.l0(r19.e, 0, r19.i, r17, new dx9(r19, r1, (byte) 12));
        java.util.Collections.sort(r8);
        r19.k = new long[r8.size()];
        r3 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ba, code lost:
    
        if (r3 >= r8.size()) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00bc, code lost:
    
        r19.k[r3] = ((rmb) r8.get(r3)).a;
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
        r1.Z0(r19.h);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00f3, code lost:
    
        r19.e = t7f.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00f7, code lost:
    
        r19.j = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x008b, code lost:
    
        r1 = wmb.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00fa, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0101, code lost:
    
        throw c78.a("SubtitleParser failed.", r0);
     */
    @Override // wb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(xb4 xb4Var, o31 o31Var) {
        int i;
        byte b = this.j;
        evh.q((b == 0 || b == 5) ? false : true);
        byte b2 = this.j;
        if (b2 == 1) {
            int b3 = ((sd3) xb4Var).c != -1 ? eph.b(((sd3) xb4Var).c) : 1024;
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
            sd3 sd3Var = (sd3) xb4Var;
            int read = sd3Var.read(bArr, i2, bArr.length - i2);
            if (read != -1) {
                this.i += read;
            }
            long j = sd3Var.c;
            if (j != -1) {
                i = 0;
            } else {
                i = 0;
            }
        } else {
            i = 0;
        }
        if (this.j == 3) {
            if (((sd3) xb4Var).f(((sd3) xb4Var).c != -1 ? eph.b(((sd3) xb4Var).c) : 1024) == -1) {
                long j2 = this.l;
                for (int f = j2 == -9223372036854775807L ? i : t7f.f(this.k, j2, true); f < arrayList.size(); f++) {
                    g((rmb) arrayList.get(f));
                }
                this.j = (byte) 4;
            }
        }
        if (this.j == 4) {
            return -1;
        }
        return i;
    }

    @Override // wb4
    public final boolean c(xb4 xb4Var) {
        return true;
    }

    @Override // wb4
    public final void d(long j, long j2) {
        byte b = this.j;
        byte b2 = 1;
        evh.q((b == 0 || b == 5) ? false : true);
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

    @Override // wb4
    public final List e() {
        xr4 xr4Var = dv5.b;
        return oh9.e;
    }

    @Override // wb4
    public final void f(yb4 yb4Var) {
        evh.q(this.j == 0);
        this.g = yb4Var;
        axe X0 = yb4Var.X0(0, 3);
        this.f = X0;
        dt4 dt4Var = this.b;
        if (dt4Var != null) {
            X0.g(dt4Var);
            yb4Var.n0();
            bw5 bw5Var = new bw5(-9223372036854775807L, new long[]{0}, new long[]{0});
            this.h = bw5Var;
            yb4Var.Z0(bw5Var);
        }
        this.j = (byte) 1;
    }

    public final void g(rmb rmbVar) {
        this.f.getClass();
        byte[] bArr = rmbVar.b;
        int length = bArr.length;
        int length2 = bArr.length;
        z68 z68Var = this.d;
        z68Var.L(length2, bArr);
        this.f.e(length, z68Var);
        this.f.a(rmbVar.a, 1, length, 0, null);
    }

    @Override // wb4
    public final void release() {
        if (this.j == 5) {
            return;
        }
        this.a.reset();
        this.j = (byte) 5;
    }

    @Override // wb4
    public final wb4 a() {
        return this;
    }
}
