// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class apb implements xb4 {
    public final fpb a;
    public final et4 b;
    public final ArrayList c;
    public e0f f;
    public zb4 g;
    public dw5 h;
    public int i;
    public byte j;
    public long[] k;
    public long l;
    public byte[] e = lbf.b;
    public final r88 d = new r88();

    public apb(fpb fpbVar, et4 et4Var) {
        et4 et4Var2;
        this.a = fpbVar;
        if (et4Var != null) {
            dt4 a = et4Var.a();
            a.s = xn7.n("application/x-media3-cues");
            a.k = et4Var.t;
            a.T = fpbVar.m0();
            et4Var2 = new et4(a);
        } else {
            et4Var2 = null;
        }
        this.b = et4Var2;
        this.c = new ArrayList();
        this.j = (byte) 0;
        this.k = lbf.c;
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
    
        r1 = new epb(r3, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x008d, code lost:
    
        r17 = r1;
        r1 = new java.util.concurrent.atomic.AtomicLong(-9223372036854775807L);
        r19.a.k0(r19.e, 0, r19.i, r17, new hv9(r19, r1, (byte) 13));
        java.util.Collections.sort(r8);
        r19.k = new long[r8.size()];
        r3 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ba, code lost:
    
        if (r3 >= r8.size()) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00bc, code lost:
    
        r19.k[r3] = ((zob) r8.get(r3)).a;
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
        r1.h1(r19.h);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00f3, code lost:
    
        r19.e = lbf.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00f7, code lost:
    
        r19.j = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x008b, code lost:
    
        r1 = epb.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00fa, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0101, code lost:
    
        throw u88.a("SubtitleParser failed.", r0);
     */
    @Override // xb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(yb4 yb4Var, p31 p31Var) {
        int i;
        byte b = this.j;
        wyh.q((b == 0 || b == 5) ? false : true);
        byte b2 = this.j;
        if (b2 == 1) {
            int b3 = ((td3) yb4Var).c != -1 ? xsh.b(((td3) yb4Var).c) : 1024;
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
            td3 td3Var = (td3) yb4Var;
            int read = td3Var.read(bArr, i2, bArr.length - i2);
            if (read != -1) {
                this.i += read;
            }
            long j = td3Var.c;
            if (j != -1) {
                i = 0;
            } else {
                i = 0;
            }
        } else {
            i = 0;
        }
        if (this.j == 3) {
            if (((td3) yb4Var).f(((td3) yb4Var).c != -1 ? xsh.b(((td3) yb4Var).c) : 1024) == -1) {
                long j2 = this.l;
                for (int f = j2 == -9223372036854775807L ? i : lbf.f(this.k, j2, true); f < arrayList.size(); f++) {
                    g((zob) arrayList.get(f));
                }
                this.j = (byte) 4;
            }
        }
        if (this.j == 4) {
            return -1;
        }
        return i;
    }

    @Override // xb4
    public final boolean c(yb4 yb4Var) {
        return true;
    }

    @Override // xb4
    public final void d(long j, long j2) {
        byte b = this.j;
        byte b2 = 1;
        wyh.q((b == 0 || b == 5) ? false : true);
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

    @Override // xb4
    public final List e() {
        yr4 yr4Var = fv5.b;
        return gj9.e;
    }

    @Override // xb4
    public final void f(zb4 zb4Var) {
        wyh.q(this.j == 0);
        this.g = zb4Var;
        e0f Z0 = zb4Var.Z0(0, 3);
        this.f = Z0;
        et4 et4Var = this.b;
        if (et4Var != null) {
            Z0.g(et4Var);
            zb4Var.z0();
            dw5 dw5Var = new dw5(-9223372036854775807L, new long[]{0}, new long[]{0});
            this.h = dw5Var;
            zb4Var.h1(dw5Var);
        }
        this.j = (byte) 1;
    }

    public final void g(zob zobVar) {
        this.f.getClass();
        byte[] bArr = zobVar.b;
        int length = bArr.length;
        int length2 = bArr.length;
        r88 r88Var = this.d;
        r88Var.L(length2, bArr);
        this.f.e(length, r88Var);
        this.f.a(zobVar.a, 1, length, 0, null);
    }

    @Override // xb4
    public final void release() {
        if (this.j == 5) {
            return;
        }
        this.a.reset();
        this.j = (byte) 5;
    }

    @Override // xb4
    public final xb4 a() {
        return this;
    }
}
