// default package

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class hcb implements e84 {
    public final mcb a;
    public final wo4 b;
    public final ArrayList c;
    public p8f f;
    public g84 g;
    public vq5 h;
    public int i;
    public byte j;
    public long[] k;
    public long l;
    public byte[] e = ojf.b;
    public final r18 d = new r18();

    public hcb(mcb mcbVar, wo4 wo4Var) {
        wo4 wo4Var2;
        this.a = mcbVar;
        if (wo4Var != null) {
            vo4 a = wo4Var.a();
            a.s = ch7.n("application/x-media3-cues");
            a.k = wo4Var.t;
            a.T = mcbVar.r0();
            wo4Var2 = new wo4(a);
        } else {
            wo4Var2 = null;
        }
        this.b = wo4Var2;
        this.c = new ArrayList();
        this.j = (byte) 0;
        this.k = ojf.c;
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
    
        r1 = new lcb(r3, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x008d, code lost:
    
        r17 = r1;
        r1 = new java.util.concurrent.atomic.AtomicLong(-9223372036854775807L);
        r19.a.S(r19.e, 0, r19.i, r17, new qo9(r19, r1, (byte) 12));
        java.util.Collections.sort(r8);
        r19.k = new long[r8.size()];
        r3 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ba, code lost:
    
        if (r3 >= r8.size()) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00bc, code lost:
    
        r19.k[r3] = ((gcb) r8.get(r3)).a;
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
        r1.I1(r19.h);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00f3, code lost:
    
        r19.e = ojf.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00f7, code lost:
    
        r19.j = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x008b, code lost:
    
        r1 = lcb.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00fa, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0101, code lost:
    
        throw u18.a("SubtitleParser failed.", r0);
     */
    @Override // e84
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(f84 f84Var, y21 y21Var) {
        int i;
        byte b = this.j;
        d7i.q((b == 0 || b == 5) ? false : true);
        byte b2 = this.j;
        if (b2 == 1) {
            int b3 = ((ab3) f84Var).c != -1 ? k1i.b(((ab3) f84Var).c) : 1024;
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
            ab3 ab3Var = (ab3) f84Var;
            int read = ab3Var.read(bArr, i2, bArr.length - i2);
            if (read != -1) {
                this.i += read;
            }
            long j = ab3Var.c;
            if (j != -1) {
                i = 0;
            } else {
                i = 0;
            }
        } else {
            i = 0;
        }
        if (this.j == 3) {
            if (((ab3) f84Var).g(((ab3) f84Var).c != -1 ? k1i.b(((ab3) f84Var).c) : 1024) == -1) {
                long j2 = this.l;
                for (int f = j2 == -9223372036854775807L ? i : ojf.f(this.k, j2, true); f < arrayList.size(); f++) {
                    g((gcb) arrayList.get(f));
                }
                this.j = (byte) 4;
            }
        }
        if (this.j == 4) {
            return -1;
        }
        return i;
    }

    @Override // e84
    public final boolean c(f84 f84Var) {
        return true;
    }

    @Override // e84
    public final void d(long j, long j2) {
        byte b = this.j;
        byte b2 = 1;
        d7i.q((b == 0 || b == 5) ? false : true);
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

    @Override // e84
    public final List e() {
        sn4 sn4Var = xp5.b;
        return da9.e;
    }

    @Override // e84
    public final void f(g84 g84Var) {
        d7i.q(this.j == 0);
        this.g = g84Var;
        p8f D1 = g84Var.D1(0, 3);
        this.f = D1;
        wo4 wo4Var = this.b;
        if (wo4Var != null) {
            D1.g(wo4Var);
            g84Var.J0();
            vq5 vq5Var = new vq5(-9223372036854775807L, new long[]{0}, new long[]{0});
            this.h = vq5Var;
            g84Var.I1(vq5Var);
        }
        this.j = (byte) 1;
    }

    public final void g(gcb gcbVar) {
        this.f.getClass();
        byte[] bArr = gcbVar.b;
        int length = bArr.length;
        int length2 = bArr.length;
        r18 r18Var = this.d;
        r18Var.L(length2, bArr);
        this.f.e(length, r18Var);
        this.f.a(gcbVar.a, 1, length, 0, null);
    }

    @Override // e84
    public final void release() {
        if (this.j == 5) {
            return;
        }
        this.a.reset();
        this.j = (byte) 5;
    }

    @Override // e84
    public final e84 a() {
        return this;
    }
}
