// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class un7 extends ei0 implements Handler.Callback {
    public final kif K;
    public final j94 L;
    public final Handler M;
    public final rn7 N;
    public qdf O;
    public boolean P;
    public boolean Q;
    public long R;
    public pn7 S;
    public long T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public un7(j94 j94Var, Looper looper) {
        super(5);
        Handler handler;
        kif kifVar = kif.d;
        this.L = j94Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = spc.a;
            handler = new Handler(looper, this);
        }
        this.M = handler;
        this.K = kifVar;
        this.N = new rn7();
        this.T = -9223372036854775807L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0036, code lost:
    
        if (r12 < (r15.e - 1000000)) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0050, code lost:
    
        r2 = A(r1, r15, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0054, code lost:
    
        if (r2 != (-4)) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005a, code lost:
    
        if (r15.isEndOfStream() == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005c, code lost:
    
        r11.P = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0065, code lost:
    
        if (r15.e < r11.x) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0067, code lost:
    
        r15.r = r11.R;
        r15.d();
        r1 = r11.O;
        r2 = spc.a;
        r1 = r1.a(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0076, code lost:
    
        if (r1 == null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0078, code lost:
    
        r2 = new java.util.ArrayList(r1.a.length);
        K(r1, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0087, code lost:
    
        if (r2.isEmpty() != false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0089, code lost:
    
        r11.S = new pn7(L(r15.e), (nn7[]) r2.toArray(new nn7[0]));
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a0, code lost:
    
        if (r2 != (-5)) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a2, code lost:
    
        r15 = (is4) r1.c;
        r15.getClass();
        r11.R = r15.y;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x004e, code lost:
    
        if (r7 >= (r2 - 1000000)) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x003a, code lost:
    
        if (r2 == (-3)) goto L20;
     */
    @Override // ei0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(long j, long j2) {
        boolean z = true;
        while (z) {
            if (!this.P && this.S == null) {
                rn7 rn7Var = this.N;
                rn7Var.clear();
                fn4 fn4Var = this.c;
                fn4Var.k();
                int A = A(fn4Var, rn7Var, 5);
                if (A != -3 || rn7Var.isEndOfStream()) {
                    if (A == -4) {
                        if (!rn7Var.isEndOfStream()) {
                        }
                        long j3 = this.I;
                        long j4 = j - this.w;
                        if (j3 != -9223372036854775807L) {
                        }
                    }
                }
            }
            pn7 pn7Var = this.S;
            if (pn7Var == null || pn7Var.b > L(j)) {
                z = false;
            } else {
                pn7 pn7Var2 = this.S;
                Handler handler = this.M;
                if (handler != null) {
                    handler.obtainMessage(1, pn7Var2).sendToTarget();
                } else {
                    M(pn7Var2);
                }
                this.S = null;
                z = true;
            }
            if (this.P && this.S == null) {
                this.Q = true;
            }
        }
    }

    @Override // ei0
    public final int G(is4 is4Var) {
        if (this.K.j(is4Var)) {
            return j47.a(is4Var.X == 0 ? 4 : 2, 0, 0, 0);
        }
        return j47.a(0, 0, 0, 0);
    }

    public final void K(pn7 pn7Var, ArrayList arrayList) {
        int i = 0;
        while (true) {
            nn7[] nn7VarArr = pn7Var.a;
            if (i >= nn7VarArr.length) {
                return;
            }
            is4 a = nn7VarArr[i].a();
            if (a != null) {
                kif kifVar = this.K;
                if (kifVar.j(a)) {
                    qdf c = kifVar.c(a);
                    byte[] c2 = nn7VarArr[i].c();
                    c2.getClass();
                    rn7 rn7Var = this.N;
                    rn7Var.clear();
                    rn7Var.c(c2.length);
                    ByteBuffer byteBuffer = rn7Var.c;
                    String str = spc.a;
                    byteBuffer.put(c2);
                    rn7Var.d();
                    pn7 a2 = c.a(rn7Var);
                    if (a2 != null) {
                        K(a2, arrayList);
                    }
                    i++;
                }
            }
            arrayList.add(nn7VarArr[i]);
            i++;
        }
    }

    public final long L(long j) {
        uaf.p(j != -9223372036854775807L);
        uaf.p(this.T != -9223372036854775807L);
        return j - this.T;
    }

    public final void M(pn7 pn7Var) {
        j94 j94Var = this.L;
        o94 o94Var = j94Var.a;
        x07 x07Var = o94Var.o0;
        jf6 jf6Var = o94Var.m;
        v07 a = x07Var.a();
        int i = 0;
        while (true) {
            nn7[] nn7VarArr = pn7Var.a;
            if (i >= nn7VarArr.length) {
                break;
            }
            nn7VarArr[i].b(a);
            i++;
        }
        o94Var.o0 = new x07(a);
        x07 S0 = o94Var.S0();
        if (!S0.equals(o94Var.Q)) {
            o94Var.Q = S0;
            jf6Var.c(14, new dx3(j94Var, (byte) 13));
        }
        jf6Var.c(28, new dx3(pn7Var, (byte) 14));
        jf6Var.b();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            M((pn7) message.obj);
            return true;
        }
        cub.a();
        return false;
    }

    @Override // ei0
    public final String l() {
        return "MetadataRenderer";
    }

    @Override // ei0
    public final boolean n() {
        return this.Q;
    }

    @Override // ei0
    public final boolean o() {
        return true;
    }

    @Override // ei0
    public final void q() {
        this.S = null;
        this.O = null;
        this.T = -9223372036854775807L;
    }

    @Override // ei0
    public final void s(long j, boolean z, boolean z2) {
        this.S = null;
        this.P = false;
        this.Q = false;
    }

    @Override // ei0
    public final void y(is4[] is4VarArr, long j, long j2, f77 f77Var) {
        this.O = this.K.c(is4VarArr[0]);
        pn7 pn7Var = this.S;
        if (pn7Var != null) {
            long j3 = pn7Var.b;
            long j4 = (this.T + j3) - j2;
            if (j3 != j4) {
                pn7Var = new pn7(j4, pn7Var.a);
            }
            this.S = pn7Var;
        }
        this.T = j2;
    }
}
