// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class dt7 extends nj0 implements Handler.Callback {
    public final nch N;
    public final md4 O;
    public final Handler P;
    public final at7 Q;
    public n5h R;
    public boolean S;
    public boolean T;
    public long U;
    public ys7 V;
    public long W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dt7(md4 md4Var, Looper looper) {
        super(5);
        Handler handler;
        nch nchVar = nch.d;
        this.O = md4Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = ufe.a;
            handler = new Handler(looper, this);
        }
        this.P = handler;
        this.N = nchVar;
        this.Q = new at7();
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
        r2 = ufe.a;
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
    
        r11.V = new ys7(L(r15.e), (ws7[]) r2.toArray(new ws7[0]));
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a0, code lost:
    
        if (r2 != (-5)) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a2, code lost:
    
        r15 = (bx4) r1.c;
        r15.getClass();
        r11.U = r15.y;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x004e, code lost:
    
        if (r7 >= (r2 - 1000000)) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x003a, code lost:
    
        if (r2 == (-3)) goto L20;
     */
    @Override // nj0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(long j, long j2) {
        boolean z = true;
        while (z) {
            if (!this.S && this.V == null) {
                at7 at7Var = this.Q;
                at7Var.clear();
                si4 si4Var = this.c;
                si4Var.k();
                int A = A(si4Var, at7Var, 5);
                if (A != -3 || at7Var.isEndOfStream()) {
                    if (A == -4) {
                        if (!at7Var.isEndOfStream()) {
                        }
                        long j3 = this.L;
                        long j4 = j - this.w;
                        if (j3 != -9223372036854775807L) {
                        }
                    }
                }
            }
            ys7 ys7Var = this.V;
            if (ys7Var == null || ys7Var.b > L(j)) {
                z = false;
            } else {
                ys7 ys7Var2 = this.V;
                Handler handler = this.P;
                if (handler != null) {
                    handler.obtainMessage(1, ys7Var2).sendToTarget();
                } else {
                    M(ys7Var2);
                }
                this.V = null;
                z = true;
            }
            if (this.S && this.V == null) {
                this.T = true;
            }
        }
    }

    @Override // nj0
    public final int G(bx4 bx4Var) {
        if (this.N.t(bx4Var)) {
            return dd9.b(bx4Var.X == 0 ? 4 : 2, 0, 0, 0);
        }
        return dd9.b(0, 0, 0, 0);
    }

    public final void K(ys7 ys7Var, ArrayList arrayList) {
        int i = 0;
        while (true) {
            ws7[] ws7VarArr = ys7Var.a;
            if (i >= ws7VarArr.length) {
                return;
            }
            bx4 a = ws7VarArr[i].a();
            if (a != null) {
                nch nchVar = this.N;
                if (nchVar.t(a)) {
                    n5h c1 = nchVar.c1(a);
                    byte[] c = ws7VarArr[i].c();
                    c.getClass();
                    at7 at7Var = this.Q;
                    at7Var.clear();
                    at7Var.b(c.length);
                    ByteBuffer byteBuffer = at7Var.c;
                    String str = ufe.a;
                    byteBuffer.put(c);
                    at7Var.c();
                    ys7 a2 = c1.a(at7Var);
                    if (a2 != null) {
                        K(a2, arrayList);
                    }
                    i++;
                }
            }
            arrayList.add(ws7VarArr[i]);
            i++;
        }
    }

    public final long L(long j) {
        v2h.q(j != -9223372036854775807L);
        v2h.q(this.W != -9223372036854775807L);
        return j - this.W;
    }

    public final void M(ys7 ys7Var) {
        md4 md4Var = this.O;
        sd4 sd4Var = md4Var.a;
        f67 f67Var = sd4Var.o0;
        cl6 cl6Var = sd4Var.m;
        d67 a = f67Var.a();
        int i = 0;
        while (true) {
            ws7[] ws7VarArr = ys7Var.a;
            if (i >= ws7VarArr.length) {
                break;
            }
            ws7VarArr[i].b(a);
            i++;
        }
        sd4Var.o0 = new f67(a);
        f67 S0 = sd4Var.S0();
        if (!S0.equals(sd4Var.Q)) {
            sd4Var.Q = S0;
            cl6Var.c(14, new tx3(md4Var, (byte) 14));
        }
        cl6Var.c(28, new tx3(ys7Var, (byte) 15));
        cl6Var.b();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            M((ys7) message.obj);
            return true;
        }
        ujd.a();
        return false;
    }

    @Override // nj0
    public final String i() {
        return "MetadataRenderer";
    }

    @Override // nj0
    public final boolean l() {
        return this.T;
    }

    @Override // nj0
    public final boolean m() {
        return true;
    }

    @Override // nj0
    public final void p() {
        this.V = null;
        this.R = null;
        this.W = -9223372036854775807L;
    }

    @Override // nj0
    public final void s(long j, boolean z, boolean z2) {
        this.V = null;
        this.S = false;
        this.T = false;
    }

    @Override // nj0
    public final void y(bx4[] bx4VarArr, long j, long j2, jc7 jc7Var) {
        this.R = this.N.c1(bx4VarArr[0]);
        ys7 ys7Var = this.V;
        if (ys7Var != null) {
            long j3 = ys7Var.b;
            long j4 = (this.W + j3) - j2;
            if (j3 != j4) {
                ys7Var = new ys7(j4, ys7Var.a);
            }
            this.V = ys7Var;
        }
        this.W = j2;
    }
}
