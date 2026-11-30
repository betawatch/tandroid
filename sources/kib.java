// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class kib implements p84 {
    public final pib a;
    public final np4 b;
    public final ArrayList c;
    public v5c f;
    public r84 g;
    public or5 h;
    public int i;
    public byte j;
    public long[] k;
    public long l;
    public byte[] e = egc.b;
    public final i18 d = new i18();

    public kib(pib pibVar, np4 np4Var) {
        np4 np4Var2;
        this.a = pibVar;
        if (np4Var != null) {
            mp4 a = np4Var.a();
            a.s = oi7.n("application/x-media3-cues");
            a.k = np4Var.t;
            a.T = pibVar.r();
            np4Var2 = new np4(a);
        } else {
            np4Var2 = null;
        }
        this.b = np4Var2;
        this.c = new ArrayList();
        this.j = (byte) 0;
        this.k = egc.c;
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
    
        r1 = new oib(r3, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x008d, code lost:
    
        r17 = r1;
        r1 = new java.util.concurrent.atomic.AtomicLong(-9223372036854775807L);
        r19.a.l(r19.e, 0, r19.i, r17, new r0a(r19, r1, (byte) 8));
        java.util.Collections.sort(r8);
        r19.k = new long[r8.size()];
        r3 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ba, code lost:
    
        if (r3 >= r8.size()) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00bc, code lost:
    
        r19.k[r3] = ((jib) r8.get(r3)).a;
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
    
        r19.e = egc.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00f7, code lost:
    
        r19.j = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x008b, code lost:
    
        r1 = oib.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00fa, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0101, code lost:
    
        throw l18.a("SubtitleParser failed.", r0);
     */
    @Override // p84
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(q84 q84Var, w11 w11Var) {
        int i;
        byte b = this.j;
        u0f.p((b == 0 || b == 5) ? false : true);
        byte b2 = this.j;
        if (b2 == 1) {
            int b3 = ((ob3) q84Var).c != -1 ? que.b(((ob3) q84Var).c) : 1024;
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
            ob3 ob3Var = (ob3) q84Var;
            int read = ob3Var.read(bArr, i2, bArr.length - i2);
            if (read != -1) {
                this.i += read;
            }
            long j = ob3Var.c;
            if (j != -1) {
                i = 0;
            } else {
                i = 0;
            }
        } else {
            i = 0;
        }
        if (this.j == 3) {
            if (((ob3) q84Var).l(((ob3) q84Var).c != -1 ? que.b(((ob3) q84Var).c) : 1024) == -1) {
                long j2 = this.l;
                for (int f = j2 == -9223372036854775807L ? i : egc.f(this.k, j2, true); f < arrayList.size(); f++) {
                    g((jib) arrayList.get(f));
                }
                this.j = (byte) 4;
            }
        }
        if (this.j == 4) {
            return -1;
        }
        return i;
    }

    @Override // p84
    public final boolean c(q84 q84Var) {
        return true;
    }

    @Override // p84
    public final void d(long j, long j2) {
        byte b = this.j;
        byte b2 = 1;
        u0f.p((b == 0 || b == 5) ? false : true);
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

    @Override // p84
    public final List e() {
        qq5 qq5Var = sq5.b;
        return yc9.e;
    }

    @Override // p84
    public final void f(r84 r84Var) {
        u0f.p(this.j == 0);
        this.g = r84Var;
        v5c e0 = r84Var.e0(0, 3);
        this.f = e0;
        np4 np4Var = this.b;
        if (np4Var != null) {
            e0.g(np4Var);
            r84Var.C();
            or5 or5Var = new or5(-9223372036854775807L, new long[]{0}, new long[]{0});
            this.h = or5Var;
            r84Var.m0(or5Var);
        }
        this.j = (byte) 1;
    }

    public final void g(jib jibVar) {
        this.f.getClass();
        byte[] bArr = jibVar.b;
        int length = bArr.length;
        int length2 = bArr.length;
        i18 i18Var = this.d;
        i18Var.L(length2, bArr);
        this.f.e(length, i18Var);
        this.f.a(jibVar.a, 1, length, 0, null);
    }

    @Override // p84
    public final void release() {
        if (this.j == 5) {
            return;
        }
        this.a.reset();
        this.j = (byte) 5;
    }

    @Override // p84
    public final p84 a() {
        return this;
    }
}
