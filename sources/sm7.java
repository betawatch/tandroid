// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class sm7 extends ei0 implements Handler.Callback {
    public final cff K;
    public final m94 L;
    public final Handler M;
    public final pm7 N;
    public maf O;
    public boolean P;
    public boolean Q;
    public long R;
    public nm7 S;
    public long T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sm7(m94 m94Var, Looper looper) {
        super(5);
        Handler handler;
        cff cffVar = cff.d;
        this.L = m94Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = smc.a;
            handler = new Handler(looper, this);
        }
        this.M = handler;
        this.K = cffVar;
        this.N = new pm7();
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
        r2 = smc.a;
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
    
        r11.S = new nm7(L(r15.e), (lm7[]) r2.toArray(new lm7[0]));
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
                pm7 pm7Var = this.N;
                pm7Var.clear();
                rq4 rq4Var = this.c;
                rq4Var.h();
                int A = A(rq4Var, pm7Var, 5);
                if (A != -3 || pm7Var.isEndOfStream()) {
                    if (A == -4) {
                        if (!pm7Var.isEndOfStream()) {
                        }
                        long j3 = this.I;
                        long j4 = j - this.w;
                        if (j3 != -9223372036854775807L) {
                        }
                    }
                }
            }
            nm7 nm7Var = this.S;
            if (nm7Var == null || nm7Var.b > L(j)) {
                z = false;
            } else {
                nm7 nm7Var2 = this.S;
                Handler handler = this.M;
                if (handler != null) {
                    handler.obtainMessage(1, nm7Var2).sendToTarget();
                } else {
                    M(nm7Var2);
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
            return g37.a(is4Var.X == 0 ? 4 : 2, 0, 0, 0);
        }
        return g37.a(0, 0, 0, 0);
    }

    public final void K(nm7 nm7Var, ArrayList arrayList) {
        int i = 0;
        while (true) {
            lm7[] lm7VarArr = nm7Var.a;
            if (i >= lm7VarArr.length) {
                return;
            }
            is4 a = lm7VarArr[i].a();
            if (a != null) {
                cff cffVar = this.K;
                if (cffVar.k(a)) {
                    maf g = cffVar.g(a);
                    byte[] c = lm7VarArr[i].c();
                    c.getClass();
                    pm7 pm7Var = this.N;
                    pm7Var.clear();
                    pm7Var.c(c.length);
                    ByteBuffer byteBuffer = pm7Var.c;
                    String str = smc.a;
                    byteBuffer.put(c);
                    pm7Var.e();
                    nm7 a2 = g.a(pm7Var);
                    if (a2 != null) {
                        K(a2, arrayList);
                    }
                    i++;
                }
            }
            arrayList.add(lm7VarArr[i]);
            i++;
        }
    }

    public final long L(long j) {
        o7f.p(j != -9223372036854775807L);
        o7f.p(this.T != -9223372036854775807L);
        return j - this.T;
    }

    public final void M(nm7 nm7Var) {
        m94 m94Var = this.L;
        r94 r94Var = m94Var.a;
        vz6 vz6Var = r94Var.o0;
        xe6 xe6Var = r94Var.m;
        tz6 a = vz6Var.a();
        int i = 0;
        while (true) {
            lm7[] lm7VarArr = nm7Var.a;
            if (i >= lm7VarArr.length) {
                break;
            }
            lm7VarArr[i].b(a);
            i++;
        }
        r94Var.o0 = new vz6(a);
        vz6 S0 = r94Var.S0();
        if (!S0.equals(r94Var.Q)) {
            r94Var.Q = S0;
            xe6Var.c(14, new hx3(m94Var, (byte) 12));
        }
        xe6Var.c(28, new hx3(nm7Var, (byte) 13));
        xe6Var.b();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            M((nm7) message.obj);
            return true;
        }
        vrb.a();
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
    public final void y(is4[] is4VarArr, long j, long j2, c67 c67Var) {
        this.O = this.K.g(is4VarArr[0]);
        nm7 nm7Var = this.S;
        if (nm7Var != null) {
            long j3 = nm7Var.b;
            long j4 = (this.T + j3) - j2;
            if (j3 != j4) {
                nm7Var = new nm7(j4, nm7Var.a);
            }
            this.S = nm7Var;
        }
        this.T = j2;
    }
}
