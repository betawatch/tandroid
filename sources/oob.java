// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class oob implements bb4 {
    public final tob a;
    public final hs4 b;
    public final ArrayList c;
    public dcc f;
    public db4 g;
    public uv5 h;
    public int i;
    public byte j;
    public long[] k;
    public long l;
    public byte[] e = nmc.b;
    public final s68 d = new s68();

    public oob(tob tobVar, hs4 hs4Var) {
        hs4 hs4Var2;
        this.a = tobVar;
        if (hs4Var != null) {
            gs4 a = hs4Var.a();
            a.s = tm7.n("application/x-media3-cues");
            a.k = hs4Var.t;
            a.T = tobVar.p();
            hs4Var2 = new hs4(a);
        } else {
            hs4Var2 = null;
        }
        this.b = hs4Var2;
        this.c = new ArrayList();
        this.j = (byte) 0;
        this.k = nmc.c;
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
    
        r1 = new sob(r3, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x008d, code lost:
    
        r17 = r1;
        r1 = new java.util.concurrent.atomic.AtomicLong(-9223372036854775807L);
        r19.a.m(r19.e, 0, r19.i, r17, new x0a(r19, r1, (byte) 10));
        java.util.Collections.sort(r8);
        r19.k = new long[r8.size()];
        r3 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ba, code lost:
    
        if (r3 >= r8.size()) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00bc, code lost:
    
        r19.k[r3] = ((nob) r8.get(r3)).a;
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
    
        r19.e = nmc.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00f7, code lost:
    
        r19.j = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x008b, code lost:
    
        r1 = sob.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00fa, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0101, code lost:
    
        throw v68.a("SubtitleParser failed.", r0);
     */
    @Override // bb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(cb4 cb4Var, e31 e31Var) {
        int i;
        byte b = this.j;
        k7f.p((b == 0 || b == 5) ? false : true);
        byte b2 = this.j;
        if (b2 == 1) {
            int b3 = ((yd3) cb4Var).c != -1 ? f1f.b(((yd3) cb4Var).c) : 1024;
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
            yd3 yd3Var = (yd3) cb4Var;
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
            if (((yd3) cb4Var).k(((yd3) cb4Var).c != -1 ? f1f.b(((yd3) cb4Var).c) : 1024) == -1) {
                long j2 = this.l;
                for (int f = j2 == -9223372036854775807L ? i : nmc.f(this.k, j2, true); f < arrayList.size(); f++) {
                    g((nob) arrayList.get(f));
                }
                this.j = (byte) 4;
            }
        }
        if (this.j == 4) {
            return -1;
        }
        return i;
    }

    @Override // bb4
    public final boolean c(cb4 cb4Var) {
        return true;
    }

    @Override // bb4
    public final void d(long j, long j2) {
        byte b = this.j;
        byte b2 = 1;
        k7f.p((b == 0 || b == 5) ? false : true);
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

    @Override // bb4
    public final List e() {
        wu5 wu5Var = yu5.b;
        return ii9.e;
    }

    @Override // bb4
    public final void f(db4 db4Var) {
        k7f.p(this.j == 0);
        this.g = db4Var;
        dcc m0 = db4Var.m0(0, 3);
        this.f = m0;
        hs4 hs4Var = this.b;
        if (hs4Var != null) {
            m0.g(hs4Var);
            db4Var.C();
            uv5 uv5Var = new uv5(-9223372036854775807L, new long[]{0}, new long[]{0});
            this.h = uv5Var;
            db4Var.w0(uv5Var);
        }
        this.j = (byte) 1;
    }

    public final void g(nob nobVar) {
        this.f.getClass();
        byte[] bArr = nobVar.b;
        int length = bArr.length;
        int length2 = bArr.length;
        s68 s68Var = this.d;
        s68Var.L(length2, bArr);
        this.f.e(length, s68Var);
        this.f.a(nobVar.a, 1, length, 0, null);
    }

    @Override // bb4
    public final void release() {
        if (this.j == 5) {
            return;
        }
        this.a.reset();
        this.j = (byte) 5;
    }

    @Override // bb4
    public final bb4 a() {
        return this;
    }
}
