// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class tn7 extends ui0 implements Handler.Callback {
    public final d8i N;
    public final z94 O;
    public final Handler P;
    public final qn7 Q;
    public h1i R;
    public boolean S;
    public boolean T;
    public long U;
    public on7 V;
    public long W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tn7(z94 z94Var, Looper looper) {
        super(5);
        Handler handler;
        d8i d8iVar = d8i.d;
        this.O = z94Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = lbf.a;
            handler = new Handler(looper, this);
        }
        this.P = handler;
        this.N = d8iVar;
        this.Q = new qn7();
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
        r2 = lbf.a;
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
    
        r11.V = new on7(L(r15.e), (mn7[]) r2.toArray(new mn7[0]));
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a0, code lost:
    
        if (r2 != (-5)) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a2, code lost:
    
        r15 = (et4) r1.c;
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
                qn7 qn7Var = this.Q;
                qn7Var.clear();
                ey3 ey3Var = this.c;
                ey3Var.b();
                int A = A(ey3Var, qn7Var, 5);
                if (A != -3 || qn7Var.isEndOfStream()) {
                    if (A == -4) {
                        if (!qn7Var.isEndOfStream()) {
                        }
                        long j3 = this.L;
                        long j4 = j - this.w;
                        if (j3 != -9223372036854775807L) {
                        }
                    }
                }
            }
            on7 on7Var = this.V;
            if (on7Var == null || on7Var.b > L(j)) {
                z = false;
            } else {
                on7 on7Var2 = this.V;
                Handler handler = this.P;
                if (handler != null) {
                    handler.obtainMessage(1, on7Var2).sendToTarget();
                } else {
                    M(on7Var2);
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
    public final int G(et4 et4Var) {
        if (this.N.j(et4Var)) {
            return y69.b(et4Var.X == 0 ? 4 : 2, 0, 0, 0);
        }
        return y69.b(0, 0, 0, 0);
    }

    public final void K(on7 on7Var, ArrayList arrayList) {
        int i = 0;
        while (true) {
            mn7[] mn7VarArr = on7Var.a;
            if (i >= mn7VarArr.length) {
                return;
            }
            et4 a = mn7VarArr[i].a();
            if (a != null) {
                d8i d8iVar = this.N;
                if (d8iVar.j(a)) {
                    h1i c = d8iVar.c(a);
                    byte[] c2 = mn7VarArr[i].c();
                    c2.getClass();
                    qn7 qn7Var = this.Q;
                    qn7Var.clear();
                    qn7Var.b(c2.length);
                    ByteBuffer byteBuffer = qn7Var.c;
                    String str = lbf.a;
                    byteBuffer.put(c2);
                    qn7Var.c();
                    on7 a2 = c.a(qn7Var);
                    if (a2 != null) {
                        K(a2, arrayList);
                    }
                    i++;
                }
            }
            arrayList.add(mn7VarArr[i]);
            i++;
        }
    }

    public final long L(long j) {
        wyh.q(j != -9223372036854775807L);
        wyh.q(this.W != -9223372036854775807L);
        return j - this.W;
    }

    public final void M(on7 on7Var) {
        z94 z94Var = this.O;
        fa4 fa4Var = z94Var.a;
        c17 c17Var = fa4Var.o0;
        df6 df6Var = fa4Var.m;
        a17 a = c17Var.a();
        int i = 0;
        while (true) {
            mn7[] mn7VarArr = on7Var.a;
            if (i >= mn7VarArr.length) {
                break;
            }
            mn7VarArr[i].b(a);
            i++;
        }
        fa4Var.o0 = new c17(a);
        c17 S0 = fa4Var.S0();
        if (!S0.equals(fa4Var.Q)) {
            fa4Var.Q = S0;
            df6Var.c(14, new uu3(z94Var, (byte) 14));
        }
        df6Var.c(28, new uu3(on7Var, (byte) 15));
        df6Var.b();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            M((on7) message.obj);
            return true;
        }
        rfe.a();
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
    public final void y(et4[] et4VarArr, long j, long j2, h77 h77Var) {
        this.R = this.N.c(et4VarArr[0]);
        on7 on7Var = this.V;
        if (on7Var != null) {
            long j3 = on7Var.b;
            long j4 = (this.W + j3) - j2;
            if (j3 != j4) {
                on7Var = new on7(j4, on7Var.a);
            }
            this.V = on7Var;
        }
        this.W = j2;
    }
}
