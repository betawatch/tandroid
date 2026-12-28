// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class om7 extends ui0 implements Handler.Callback {
    public final k4i N;
    public final y94 O;
    public final Handler P;
    public final lm7 Q;
    public pxh R;
    public boolean S;
    public boolean T;
    public long U;
    public jm7 V;
    public long W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public om7(y94 y94Var, Looper looper) {
        super(5);
        Handler handler;
        k4i k4iVar = k4i.d;
        this.O = y94Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = t7f.a;
            handler = new Handler(looper, this);
        }
        this.P = handler;
        this.N = k4iVar;
        this.Q = new lm7();
        this.W = -9223372036854775807L;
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
    
        r11.S = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0065, code lost:
    
        if (r15.e < r11.x) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0067, code lost:
    
        r15.r = r11.U;
        r15.c();
        r1 = r11.R;
        r2 = t7f.a;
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
    
        r11.V = new jm7(L(r15.e), (hm7[]) r2.toArray(new hm7[0]));
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a0, code lost:
    
        if (r2 != (-5)) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a2, code lost:
    
        r15 = (dt4) r1.c;
        r15.getClass();
        r11.U = r15.y;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x004e, code lost:
    
        if (r7 >= (r2 - 1000000)) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x003a, code lost:
    
        if (r2 == (-3)) goto L20;
     */
    @Override // ui0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(long j, long j2) {
        boolean z = true;
        while (z) {
            if (!this.S && this.V == null) {
                lm7 lm7Var = this.Q;
                lm7Var.clear();
                dy3 dy3Var = this.c;
                dy3Var.b();
                int A = A(dy3Var, lm7Var, 5);
                if (A != -3 || lm7Var.isEndOfStream()) {
                    if (A == -4) {
                        if (!lm7Var.isEndOfStream()) {
                        }
                        long j3 = this.L;
                        long j4 = j - this.w;
                        if (j3 != -9223372036854775807L) {
                        }
                    }
                }
            }
            jm7 jm7Var = this.V;
            if (jm7Var == null || jm7Var.b > L(j)) {
                z = false;
            } else {
                jm7 jm7Var2 = this.V;
                Handler handler = this.P;
                if (handler != null) {
                    handler.obtainMessage(1, jm7Var2).sendToTarget();
                } else {
                    M(jm7Var2);
                }
                this.V = null;
                z = true;
            }
            if (this.S && this.V == null) {
                this.T = true;
            }
        }
    }

    @Override // ui0
    public final int G(dt4 dt4Var) {
        if (this.N.j(dt4Var)) {
            return g59.b(dt4Var.X == 0 ? 4 : 2, 0, 0, 0);
        }
        return g59.b(0, 0, 0, 0);
    }

    public final void K(jm7 jm7Var, ArrayList arrayList) {
        int i = 0;
        while (true) {
            hm7[] hm7VarArr = jm7Var.a;
            if (i >= hm7VarArr.length) {
                return;
            }
            dt4 a = hm7VarArr[i].a();
            if (a != null) {
                k4i k4iVar = this.N;
                if (k4iVar.j(a)) {
                    pxh c = k4iVar.c(a);
                    byte[] c2 = hm7VarArr[i].c();
                    c2.getClass();
                    lm7 lm7Var = this.Q;
                    lm7Var.clear();
                    lm7Var.b(c2.length);
                    ByteBuffer byteBuffer = lm7Var.c;
                    String str = t7f.a;
                    byteBuffer.put(c2);
                    lm7Var.c();
                    jm7 a2 = c.a(lm7Var);
                    if (a2 != null) {
                        K(a2, arrayList);
                    }
                    i++;
                }
            }
            arrayList.add(hm7VarArr[i]);
            i++;
        }
    }

    public final long L(long j) {
        evh.q(j != -9223372036854775807L);
        evh.q(this.W != -9223372036854775807L);
        return j - this.W;
    }

    public final void M(jm7 jm7Var) {
        y94 y94Var = this.O;
        ea4 ea4Var = y94Var.a;
        vz6 vz6Var = ea4Var.o0;
        ze6 ze6Var = ea4Var.m;
        tz6 a = vz6Var.a();
        int i = 0;
        while (true) {
            hm7[] hm7VarArr = jm7Var.a;
            if (i >= hm7VarArr.length) {
                break;
            }
            hm7VarArr[i].b(a);
            i++;
        }
        ea4Var.o0 = new vz6(a);
        vz6 S0 = ea4Var.S0();
        if (!S0.equals(ea4Var.Q)) {
            ea4Var.Q = S0;
            ze6Var.c(14, new tu3(y94Var, (byte) 14));
        }
        ze6Var.c(28, new tu3(jm7Var, (byte) 15));
        ze6Var.b();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            M((jm7) message.obj);
            return true;
        }
        vce.a();
        return false;
    }

    @Override // ui0
    public final String i() {
        return "MetadataRenderer";
    }

    @Override // ui0
    public final boolean l() {
        return this.T;
    }

    @Override // ui0
    public final boolean m() {
        return true;
    }

    @Override // ui0
    public final void p() {
        this.V = null;
        this.R = null;
        this.W = -9223372036854775807L;
    }

    @Override // ui0
    public final void r(long j, boolean z, boolean z2) {
        this.V = null;
        this.S = false;
        this.T = false;
    }

    @Override // ui0
    public final void y(dt4[] dt4VarArr, long j, long j2, a67 a67Var) {
        this.R = this.N.c(dt4VarArr[0]);
        jm7 jm7Var = this.V;
        if (jm7Var != null) {
            long j3 = jm7Var.b;
            long j4 = (this.W + j3) - j2;
            if (j3 != j4) {
                jm7Var = new jm7(j4, jm7Var.a);
            }
            this.V = jm7Var;
        }
        this.W = j2;
    }
}
