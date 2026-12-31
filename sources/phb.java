// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class phb implements w94 {
    public final uhb a;
    public final qq4 b;
    public final ArrayList c;
    public m8f f;
    public y94 g;
    public ts5 h;
    public int i;
    public byte j;
    public long[] k;
    public long l;
    public byte[] e = pjf.b;
    public final h48 d = new h48();

    public phb(uhb uhbVar, qq4 qq4Var) {
        qq4 qq4Var2;
        this.a = uhbVar;
        if (qq4Var != null) {
            pq4 a = qq4Var.a();
            a.s = rj7.n("application/x-media3-cues");
            a.k = qq4Var.t;
            a.T = uhbVar.b1();
            qq4Var2 = new qq4(a);
        } else {
            qq4Var2 = null;
        }
        this.b = qq4Var2;
        this.c = new ArrayList();
        this.j = (byte) 0;
        this.k = pjf.c;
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
    
        r1 = new thb(r3, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x008d, code lost:
    
        r17 = r1;
        r1 = new java.util.concurrent.atomic.AtomicLong(-9223372036854775807L);
        r19.a.O0(r19.e, 0, r19.i, r17, new zs9(r19, r1, (byte) 12));
        java.util.Collections.sort(r8);
        r19.k = new long[r8.size()];
        r3 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ba, code lost:
    
        if (r3 >= r8.size()) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00bc, code lost:
    
        r19.k[r3] = ((ohb) r8.get(r3)).a;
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
        r1.S1(r19.h);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00f3, code lost:
    
        r19.e = pjf.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00f7, code lost:
    
        r19.j = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x008b, code lost:
    
        r1 = thb.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00fa, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0101, code lost:
    
        throw k48.a("SubtitleParser failed.", r0);
     */
    @Override // w94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(x94 x94Var, d31 d31Var) {
        int i;
        byte b = this.j;
        a7i.q((b == 0 || b == 5) ? false : true);
        byte b2 = this.j;
        if (b2 == 1) {
            int b3 = ((ec3) x94Var).c != -1 ? h1i.b(((ec3) x94Var).c) : 1024;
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
            ec3 ec3Var = (ec3) x94Var;
            int read = ec3Var.read(bArr, i2, bArr.length - i2);
            if (read != -1) {
                this.i += read;
            }
            long j = ec3Var.c;
            if (j != -1) {
                i = 0;
            } else {
                i = 0;
            }
        } else {
            i = 0;
        }
        if (this.j == 3) {
            if (((ec3) x94Var).h(((ec3) x94Var).c != -1 ? h1i.b(((ec3) x94Var).c) : 1024) == -1) {
                long j2 = this.l;
                for (int f = j2 == -9223372036854775807L ? i : pjf.f(this.k, j2, true); f < arrayList.size(); f++) {
                    g((ohb) arrayList.get(f));
                }
                this.j = (byte) 4;
            }
        }
        if (this.j == 4) {
            return -1;
        }
        return i;
    }

    @Override // w94
    public final boolean c(x94 x94Var) {
        return true;
    }

    @Override // w94
    public final void d(long j, long j2) {
        byte b = this.j;
        byte b2 = 1;
        a7i.q((b == 0 || b == 5) ? false : true);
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

    @Override // w94
    public final List e() {
        mp4 mp4Var = vr5.b;
        return wd9.e;
    }

    @Override // w94
    public final void f(y94 y94Var) {
        a7i.q(this.j == 0);
        this.g = y94Var;
        m8f D1 = y94Var.D1(0, 3);
        this.f = D1;
        qq4 qq4Var = this.b;
        if (qq4Var != null) {
            D1.g(qq4Var);
            y94Var.O0();
            ts5 ts5Var = new ts5(-9223372036854775807L, new long[]{0}, new long[]{0});
            this.h = ts5Var;
            y94Var.S1(ts5Var);
        }
        this.j = (byte) 1;
    }

    public final void g(ohb ohbVar) {
        this.f.getClass();
        byte[] bArr = ohbVar.b;
        int length = bArr.length;
        int length2 = bArr.length;
        h48 h48Var = this.d;
        h48Var.L(length2, bArr);
        this.f.e(length, h48Var);
        this.f.a(ohbVar.a, 1, length, 0, null);
    }

    @Override // w94
    public final void release() {
        if (this.j == 5) {
            return;
        }
        this.a.reset();
        this.j = (byte) 5;
    }

    @Override // w94
    public final w94 a() {
        return this;
    }
}
