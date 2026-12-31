// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class nj7 extends oi0 implements Handler.Callback {
    public final rfi N;
    public final y74 O;
    public final Handler P;
    public final kj7 Q;
    public k9i R;
    public boolean S;
    public boolean T;
    public long U;
    public ij7 V;
    public long W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nj7(y74 y74Var, Looper looper) {
        super(5);
        Handler handler;
        rfi rfiVar = rfi.c;
        this.O = y74Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = pjf.a;
            handler = new Handler(looper, this);
        }
        this.P = handler;
        this.N = rfiVar;
        this.Q = new kj7();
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
        r2 = pjf.a;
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
    
        r11.V = new ij7(L(r15.e), (gj7[]) r2.toArray(new gj7[0]));
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a0, code lost:
    
        if (r2 != (-5)) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a2, code lost:
    
        r15 = (qq4) r1.c;
        r15.getClass();
        r11.U = r15.y;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x004e, code lost:
    
        if (r7 >= (r2 - 1000000)) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x003a, code lost:
    
        if (r2 == (-3)) goto L20;
     */
    @Override // oi0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(long j, long j2) {
        boolean z = true;
        while (z) {
            if (!this.S && this.V == null) {
                kj7 kj7Var = this.Q;
                kj7Var.clear();
                oj3 oj3Var = this.c;
                oj3Var.j();
                int A = A(oj3Var, kj7Var, 5);
                if (A != -3 || kj7Var.isEndOfStream()) {
                    if (A == -4) {
                        if (!kj7Var.isEndOfStream()) {
                        }
                        long j3 = this.L;
                        long j4 = j - this.w;
                        if (j3 != -9223372036854775807L) {
                        }
                    }
                }
            }
            ij7 ij7Var = this.V;
            if (ij7Var == null || ij7Var.b > L(j)) {
                z = false;
            } else {
                ij7 ij7Var2 = this.V;
                Handler handler = this.P;
                if (handler != null) {
                    handler.obtainMessage(1, ij7Var2).sendToTarget();
                } else {
                    M(ij7Var2);
                }
                this.V = null;
                z = true;
            }
            if (this.S && this.V == null) {
                this.T = true;
            }
        }
    }

    @Override // oi0
    public final int G(qq4 qq4Var) {
        if (this.N.j(qq4Var)) {
            return dd8.b(qq4Var.X == 0 ? 4 : 2, 0, 0, 0);
        }
        return dd8.b(0, 0, 0, 0);
    }

    public final void K(ij7 ij7Var, ArrayList arrayList) {
        int i = 0;
        while (true) {
            gj7[] gj7VarArr = ij7Var.a;
            if (i >= gj7VarArr.length) {
                return;
            }
            qq4 a = gj7VarArr[i].a();
            if (a != null) {
                rfi rfiVar = this.N;
                if (rfiVar.j(a)) {
                    k9i c = rfiVar.c(a);
                    byte[] c2 = gj7VarArr[i].c();
                    c2.getClass();
                    kj7 kj7Var = this.Q;
                    kj7Var.clear();
                    kj7Var.b(c2.length);
                    ByteBuffer byteBuffer = kj7Var.c;
                    String str = pjf.a;
                    byteBuffer.put(c2);
                    kj7Var.c();
                    ij7 a2 = c.a(kj7Var);
                    if (a2 != null) {
                        K(a2, arrayList);
                    }
                    i++;
                }
            }
            arrayList.add(gj7VarArr[i]);
            i++;
        }
    }

    public final long L(long j) {
        a7i.q(j != -9223372036854775807L);
        a7i.q(this.W != -9223372036854775807L);
        return j - this.W;
    }

    public final void M(ij7 ij7Var) {
        y74 y74Var = this.O;
        e84 e84Var = y74Var.a;
        ex6 ex6Var = e84Var.o0;
        pb6 pb6Var = e84Var.m;
        cx6 a = ex6Var.a();
        int i = 0;
        while (true) {
            gj7[] gj7VarArr = ij7Var.a;
            if (i >= gj7VarArr.length) {
                break;
            }
            gj7VarArr[i].b(a);
            i++;
        }
        e84Var.o0 = new ex6(a);
        ex6 S0 = e84Var.S0();
        if (!S0.equals(e84Var.Q)) {
            e84Var.Q = S0;
            pb6Var.c(14, new et3(y74Var, (byte) 14));
        }
        pb6Var.c(28, new et3(ij7Var, (byte) 15));
        pb6Var.b();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            M((ij7) message.obj);
            return true;
        }
        une.a();
        return false;
    }

    @Override // oi0
    public final String i() {
        return "MetadataRenderer";
    }

    @Override // oi0
    public final boolean l() {
        return this.T;
    }

    @Override // oi0
    public final boolean m() {
        return true;
    }

    @Override // oi0
    public final void o() {
        this.V = null;
        this.R = null;
        this.W = -9223372036854775807L;
    }

    @Override // oi0
    public final void r(long j, boolean z, boolean z2) {
        this.V = null;
        this.S = false;
        this.T = false;
    }

    @Override // oi0
    public final void y(qq4[] qq4VarArr, long j, long j2, k37 k37Var) {
        this.R = this.N.c(qq4VarArr[0]);
        ij7 ij7Var = this.V;
        if (ij7Var != null) {
            long j3 = ij7Var.b;
            long j4 = (this.W + j3) - j2;
            if (j3 != j4) {
                ij7Var = new ij7(j4, ij7Var.a);
            }
            this.V = ij7Var;
        }
        this.W = j2;
    }
}
