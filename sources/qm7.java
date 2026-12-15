// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class qm7 extends ei0 implements Handler.Callback {
    public final aff K;
    public final m94 L;
    public final Handler M;
    public final nm7 N;
    public kaf O;
    public boolean P;
    public boolean Q;
    public long R;
    public lm7 S;
    public long T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qm7(m94 m94Var, Looper looper) {
        super(5);
        Handler handler;
        aff affVar = aff.d;
        this.L = m94Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = pmc.a;
            handler = new Handler(looper, this);
        }
        this.M = handler;
        this.K = affVar;
        this.N = new nm7();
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
        r15.e();
        r1 = r11.O;
        r2 = pmc.a;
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
    
        r11.S = new lm7(L(r15.e), (jm7[]) r2.toArray(new jm7[0]));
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
                nm7 nm7Var = this.N;
                nm7Var.clear();
                rq4 rq4Var = this.c;
                rq4Var.h();
                int A = A(rq4Var, nm7Var, 5);
                if (A != -3 || nm7Var.isEndOfStream()) {
                    if (A == -4) {
                        if (!nm7Var.isEndOfStream()) {
                        }
                        long j3 = this.I;
                        long j4 = j - this.w;
                        if (j3 != -9223372036854775807L) {
                        }
                    }
                }
            }
            lm7 lm7Var = this.S;
            if (lm7Var == null || lm7Var.b > L(j)) {
                z = false;
            } else {
                lm7 lm7Var2 = this.S;
                Handler handler = this.M;
                if (handler != null) {
                    handler.obtainMessage(1, lm7Var2).sendToTarget();
                } else {
                    M(lm7Var2);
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
        if (this.K.k(is4Var)) {
            return e37.a(is4Var.X == 0 ? 4 : 2, 0, 0, 0);
        }
        return e37.a(0, 0, 0, 0);
    }

    public final void K(lm7 lm7Var, ArrayList arrayList) {
        int i = 0;
        while (true) {
            jm7[] jm7VarArr = lm7Var.a;
            if (i >= jm7VarArr.length) {
                return;
            }
            is4 a = jm7VarArr[i].a();
            if (a != null) {
                aff affVar = this.K;
                if (affVar.k(a)) {
                    kaf g = affVar.g(a);
                    byte[] c = jm7VarArr[i].c();
                    c.getClass();
                    nm7 nm7Var = this.N;
                    nm7Var.clear();
                    nm7Var.c(c.length);
                    ByteBuffer byteBuffer = nm7Var.c;
                    String str = pmc.a;
                    byteBuffer.put(c);
                    nm7Var.e();
                    lm7 a2 = g.a(nm7Var);
                    if (a2 != null) {
                        K(a2, arrayList);
                    }
                    i++;
                }
            }
            arrayList.add(jm7VarArr[i]);
            i++;
        }
    }

    public final long L(long j) {
        m7f.p(j != -9223372036854775807L);
        m7f.p(this.T != -9223372036854775807L);
        return j - this.T;
    }

    public final void M(lm7 lm7Var) {
        m94 m94Var = this.L;
        r94 r94Var = m94Var.a;
        tz6 tz6Var = r94Var.o0;
        ve6 ve6Var = r94Var.m;
        rz6 a = tz6Var.a();
        int i = 0;
        while (true) {
            jm7[] jm7VarArr = lm7Var.a;
            if (i >= jm7VarArr.length) {
                break;
            }
            jm7VarArr[i].b(a);
            i++;
        }
        r94Var.o0 = new tz6(a);
        tz6 S0 = r94Var.S0();
        if (!S0.equals(r94Var.Q)) {
            r94Var.Q = S0;
            ve6Var.c(14, new hx3(m94Var, (byte) 12));
        }
        ve6Var.c(28, new hx3(lm7Var, (byte) 13));
        ve6Var.b();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            M((lm7) message.obj);
            return true;
        }
        trb.a();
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
    public final void y(is4[] is4VarArr, long j, long j2, a67 a67Var) {
        this.O = this.K.g(is4VarArr[0]);
        lm7 lm7Var = this.S;
        if (lm7Var != null) {
            long j3 = lm7Var.b;
            long j4 = (this.T + j3) - j2;
            if (j3 != j4) {
                lm7Var = new lm7(j4, lm7Var.a);
            }
            this.S = lm7Var;
        }
        this.T = j2;
    }
}
