// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class hob implements za4 {
    public final mob a;
    public final fs4 b;
    public final ArrayList c;
    public wbc f;
    public bb4 g;
    public sv5 h;
    public int i;
    public byte j;
    public long[] k;
    public long l;
    public byte[] e = gmc.b;
    public final p68 d = new p68();

    public hob(mob mobVar, fs4 fs4Var) {
        fs4 fs4Var2;
        this.a = mobVar;
        if (fs4Var != null) {
            es4 a = fs4Var.a();
            a.s = qm7.n("application/x-media3-cues");
            a.k = fs4Var.t;
            a.T = mobVar.p();
            fs4Var2 = new fs4(a);
        } else {
            fs4Var2 = null;
        }
        this.b = fs4Var2;
        this.c = new ArrayList();
        this.j = (byte) 0;
        this.k = gmc.c;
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
    
        r1 = new lob(r3, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x008d, code lost:
    
        r17 = r1;
        r1 = new java.util.concurrent.atomic.AtomicLong(-9223372036854775807L);
        r19.a.l(r19.e, 0, r19.i, r17, new u0a(r19, r1, (byte) 10));
        java.util.Collections.sort(r8);
        r19.k = new long[r8.size()];
        r3 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ba, code lost:
    
        if (r3 >= r8.size()) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00bc, code lost:
    
        r19.k[r3] = ((gob) r8.get(r3)).a;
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
    
        r19.e = gmc.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00f7, code lost:
    
        r19.j = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x008b, code lost:
    
        r1 = lob.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00fa, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0101, code lost:
    
        throw s68.a("SubtitleParser failed.", r0);
     */
    @Override // za4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(ab4 ab4Var, e31 e31Var) {
        int i;
        byte b = this.j;
        a7f.p((b == 0 || b == 5) ? false : true);
        byte b2 = this.j;
        if (b2 == 1) {
            int b3 = ((yd3) ab4Var).c != -1 ? v0f.b(((yd3) ab4Var).c) : 1024;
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
            yd3 yd3Var = (yd3) ab4Var;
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
            if (((yd3) ab4Var).k(((yd3) ab4Var).c != -1 ? v0f.b(((yd3) ab4Var).c) : 1024) == -1) {
                long j2 = this.l;
                for (int f = j2 == -9223372036854775807L ? i : gmc.f(this.k, j2, true); f < arrayList.size(); f++) {
                    g((gob) arrayList.get(f));
                }
                this.j = (byte) 4;
            }
        }
        if (this.j == 4) {
            return -1;
        }
        return i;
    }

    @Override // za4
    public final boolean c(ab4 ab4Var) {
        return true;
    }

    @Override // za4
    public final void d(long j, long j2) {
        byte b = this.j;
        byte b2 = 1;
        a7f.p((b == 0 || b == 5) ? false : true);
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

    @Override // za4
    public final List e() {
        uu5 uu5Var = wu5.b;
        return fi9.e;
    }

    @Override // za4
    public final void f(bb4 bb4Var) {
        a7f.p(this.j == 0);
        this.g = bb4Var;
        wbc m0 = bb4Var.m0(0, 3);
        this.f = m0;
        fs4 fs4Var = this.b;
        if (fs4Var != null) {
            m0.g(fs4Var);
            bb4Var.C();
            sv5 sv5Var = new sv5(-9223372036854775807L, new long[]{0}, new long[]{0});
            this.h = sv5Var;
            bb4Var.w0(sv5Var);
        }
        this.j = (byte) 1;
    }

    public final void g(gob gobVar) {
        this.f.getClass();
        byte[] bArr = gobVar.b;
        int length = bArr.length;
        int length2 = bArr.length;
        p68 p68Var = this.d;
        p68Var.L(length2, bArr);
        this.f.e(length, p68Var);
        this.f.a(gobVar.a, 1, length, 0, null);
    }

    @Override // za4
    public final void release() {
        if (this.j == 5) {
            return;
        }
        this.a.reset();
        this.j = (byte) 5;
    }

    @Override // za4
    public final za4 a() {
        return this;
    }
}
