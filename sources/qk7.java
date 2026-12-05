// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class qk7 extends th0 implements Handler.Callback {
    public final fcf K;
    public final o84 L;
    public final Handler M;
    public final nk7 N;
    public l7f O;
    public boolean P;
    public boolean Q;
    public long R;
    public lk7 S;
    public long T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qk7(o84 o84Var, Looper looper) {
        super(5);
        Handler handler;
        fcf fcfVar = fcf.d;
        this.L = o84Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = wjc.a;
            handler = new Handler(looper, this);
        }
        this.M = handler;
        this.K = fcfVar;
        this.N = new nk7();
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
        r15.c();
        r1 = r11.O;
        r2 = wjc.a;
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
    
        r11.S = new lk7(L(r15.e), (jk7[]) r2.toArray(new jk7[0]));
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a0, code lost:
    
        if (r2 != (-5)) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a2, code lost:
    
        r15 = (mr4) r1.c;
        r15.getClass();
        r11.R = r15.y;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x004e, code lost:
    
        if (r7 >= (r2 - 1000000)) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x003a, code lost:
    
        if (r2 == (-3)) goto L20;
     */
    @Override // th0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(long j, long j2) {
        boolean z = true;
        while (z) {
            if (!this.P && this.S == null) {
                nk7 nk7Var = this.N;
                nk7Var.clear();
                nm4 nm4Var = this.c;
                nm4Var.i();
                int A = A(nm4Var, nk7Var, 5);
                if (A != -3 || nk7Var.isEndOfStream()) {
                    if (A == -4) {
                        if (!nk7Var.isEndOfStream()) {
                        }
                        long j3 = this.I;
                        long j4 = j - this.w;
                        if (j3 != -9223372036854775807L) {
                        }
                    }
                }
            }
            lk7 lk7Var = this.S;
            if (lk7Var == null || lk7Var.b > L(j)) {
                z = false;
            } else {
                lk7 lk7Var2 = this.S;
                Handler handler = this.M;
                if (handler != null) {
                    handler.obtainMessage(1, lk7Var2).sendToTarget();
                } else {
                    M(lk7Var2);
                }
                this.S = null;
                z = true;
            }
            if (this.P && this.S == null) {
                this.Q = true;
            }
        }
    }

    @Override // th0
    public final int G(mr4 mr4Var) {
        if (this.K.m(mr4Var)) {
            return wx6.a(mr4Var.X == 0 ? 4 : 2, 0, 0, 0);
        }
        return wx6.a(0, 0, 0, 0);
    }

    public final void K(lk7 lk7Var, ArrayList arrayList) {
        int i = 0;
        while (true) {
            jk7[] jk7VarArr = lk7Var.a;
            if (i >= jk7VarArr.length) {
                return;
            }
            mr4 a = jk7VarArr[i].a();
            if (a != null) {
                fcf fcfVar = this.K;
                if (fcfVar.m(a)) {
                    l7f e = fcfVar.e(a);
                    byte[] c = jk7VarArr[i].c();
                    c.getClass();
                    nk7 nk7Var = this.N;
                    nk7Var.clear();
                    nk7Var.b(c.length);
                    ByteBuffer byteBuffer = nk7Var.c;
                    String str = wjc.a;
                    byteBuffer.put(c);
                    nk7Var.c();
                    lk7 a2 = e.a(nk7Var);
                    if (a2 != null) {
                        K(a2, arrayList);
                    }
                    i++;
                }
            }
            arrayList.add(jk7VarArr[i]);
            i++;
        }
    }

    public final long L(long j) {
        q4f.p(j != -9223372036854775807L);
        q4f.p(this.T != -9223372036854775807L);
        return j - this.T;
    }

    public final void M(lk7 lk7Var) {
        o84 o84Var = this.L;
        t84 t84Var = o84Var.a;
        vx6 vx6Var = t84Var.o0;
        nc6 nc6Var = t84Var.m;
        tx6 a = vx6Var.a();
        int i = 0;
        while (true) {
            jk7[] jk7VarArr = lk7Var.a;
            if (i >= jk7VarArr.length) {
                break;
            }
            jk7VarArr[i].b(a);
            i++;
        }
        t84Var.o0 = new vx6(a);
        vx6 S0 = t84Var.S0();
        if (!S0.equals(t84Var.Q)) {
            t84Var.Q = S0;
            nc6Var.c(14, new kw3(o84Var, (byte) 12));
        }
        nc6Var.c(28, new kw3(lk7Var, (byte) 13));
        nc6Var.b();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            M((lk7) message.obj);
            return true;
        }
        xob.b();
        return false;
    }

    @Override // th0
    public final String l() {
        return "MetadataRenderer";
    }

    @Override // th0
    public final boolean n() {
        return this.Q;
    }

    @Override // th0
    public final boolean o() {
        return true;
    }

    @Override // th0
    public final void q() {
        this.S = null;
        this.O = null;
        this.T = -9223372036854775807L;
    }

    @Override // th0
    public final void s(long j, boolean z, boolean z2) {
        this.S = null;
        this.P = false;
        this.Q = false;
    }

    @Override // th0
    public final void y(mr4[] mr4VarArr, long j, long j2, d47 d47Var) {
        this.O = this.K.e(mr4VarArr[0]);
        lk7 lk7Var = this.S;
        if (lk7Var != null) {
            long j3 = lk7Var.b;
            long j4 = (this.T + j3) - j2;
            if (j3 != j4) {
                lk7Var = new lk7(j4, lk7Var.a);
            }
            this.S = lk7Var;
        }
        this.T = j2;
    }
}
