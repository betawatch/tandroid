// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class js7 extends qi0 implements Handler.Callback {
    public final jsf N;
    public final pc4 O;
    public final Handler P;
    public final gs7 Q;
    public clf R;
    public boolean S;
    public boolean T;
    public long U;
    public es7 V;
    public long W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public js7(pc4 pc4Var, Looper looper) {
        super(5);
        Handler handler;
        jsf jsfVar = jsf.d;
        this.O = pc4Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = ovc.a;
            handler = new Handler(looper, this);
        }
        this.P = handler;
        this.N = jsfVar;
        this.Q = new gs7();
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
        r15.e();
        r1 = r11.R;
        r2 = ovc.a;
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
    
        r11.V = new es7(L(r15.e), (cs7[]) r2.toArray(new cs7[0]));
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a0, code lost:
    
        if (r2 != (-5)) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a2, code lost:
    
        r15 = (ew4) r1.c;
        r15.getClass();
        r11.U = r15.y;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x004e, code lost:
    
        if (r7 >= (r2 - 1000000)) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x003a, code lost:
    
        if (r2 == (-3)) goto L20;
     */
    @Override // qi0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(long j, long j2) {
        boolean z = true;
        while (z) {
            if (!this.S && this.V == null) {
                gs7 gs7Var = this.Q;
                gs7Var.clear();
                bb4 bb4Var = this.c;
                bb4Var.b();
                int A = A(bb4Var, gs7Var, 5);
                if (A != -3 || gs7Var.isEndOfStream()) {
                    if (A == -4) {
                        if (!gs7Var.isEndOfStream()) {
                        }
                        long j3 = this.L;
                        long j4 = j - this.w;
                        if (j3 != -9223372036854775807L) {
                        }
                    }
                }
            }
            es7 es7Var = this.V;
            if (es7Var == null || es7Var.b > L(j)) {
                z = false;
            } else {
                es7 es7Var2 = this.V;
                Handler handler = this.P;
                if (handler != null) {
                    handler.obtainMessage(1, es7Var2).sendToTarget();
                } else {
                    M(es7Var2);
                }
                this.V = null;
                z = true;
            }
            if (this.S && this.V == null) {
                this.T = true;
            }
        }
    }

    @Override // qi0
    public final int G(ew4 ew4Var) {
        if (this.N.s(ew4Var)) {
            return le9.c(ew4Var.X == 0 ? 4 : 2, 0, 0, 0);
        }
        return le9.c(0, 0, 0, 0);
    }

    public final void K(es7 es7Var, ArrayList arrayList) {
        int i = 0;
        while (true) {
            cs7[] cs7VarArr = es7Var.a;
            if (i >= cs7VarArr.length) {
                return;
            }
            ew4 a = cs7VarArr[i].a();
            if (a != null) {
                jsf jsfVar = this.N;
                if (jsfVar.s(a)) {
                    clf x1 = jsfVar.x1(a);
                    byte[] c = cs7VarArr[i].c();
                    c.getClass();
                    gs7 gs7Var = this.Q;
                    gs7Var.clear();
                    gs7Var.c(c.length);
                    ByteBuffer byteBuffer = gs7Var.c;
                    String str = ovc.a;
                    byteBuffer.put(c);
                    gs7Var.e();
                    es7 a2 = x1.a(gs7Var);
                    if (a2 != null) {
                        K(a2, arrayList);
                    }
                    i++;
                }
            }
            arrayList.add(cs7VarArr[i]);
            i++;
        }
    }

    public final long L(long j) {
        nif.q(j != -9223372036854775807L);
        nif.q(this.W != -9223372036854775807L);
        return j - this.W;
    }

    public final void M(es7 es7Var) {
        pc4 pc4Var = this.O;
        vc4 vc4Var = pc4Var.a;
        o57 o57Var = vc4Var.o0;
        bk6 bk6Var = vc4Var.m;
        m57 a = o57Var.a();
        int i = 0;
        while (true) {
            cs7[] cs7VarArr = es7Var.a;
            if (i >= cs7VarArr.length) {
                break;
            }
            cs7VarArr[i].b(a);
            i++;
        }
        vc4Var.o0 = new o57(a);
        o57 S0 = vc4Var.S0();
        if (!S0.equals(vc4Var.Q)) {
            vc4Var.Q = S0;
            bk6Var.c(14, new b04(pc4Var, (byte) 11));
        }
        bk6Var.c(28, new b04(es7Var, (byte) 12));
        bk6Var.b();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            M((es7) message.obj);
            return true;
        }
        wzb.a();
        return false;
    }

    @Override // qi0
    public final String i() {
        return "MetadataRenderer";
    }

    @Override // qi0
    public final boolean l() {
        return this.T;
    }

    @Override // qi0
    public final boolean m() {
        return true;
    }

    @Override // qi0
    public final void o() {
        this.V = null;
        this.R = null;
        this.W = -9223372036854775807L;
    }

    @Override // qi0
    public final void s(long j, boolean z, boolean z2) {
        this.V = null;
        this.S = false;
        this.T = false;
    }

    @Override // qi0
    public final void y(ew4[] ew4VarArr, long j, long j2, sb7 sb7Var) {
        this.R = this.N.x1(ew4VarArr[0]);
        es7 es7Var = this.V;
        if (es7Var != null) {
            long j3 = es7Var.b;
            long j4 = (this.W + j3) - j2;
            if (j3 != j4) {
                es7Var = new es7(j4, es7Var.a);
            }
            this.V = es7Var;
        }
        this.W = j2;
    }
}
