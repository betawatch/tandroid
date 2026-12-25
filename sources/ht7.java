// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ht7 extends qj0 implements Handler.Callback {
    public final ntf N;
    public final sd4 O;
    public final Handler P;
    public final et7 Q;
    public hmf R;
    public boolean S;
    public boolean T;
    public long U;
    public ct7 V;
    public long W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ht7(sd4 sd4Var, Looper looper) {
        super(5);
        Handler handler;
        ntf ntfVar = ntf.d;
        this.O = sd4Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = swc.a;
            handler = new Handler(looper, this);
        }
        this.P = handler;
        this.N = ntfVar;
        this.Q = new et7();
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
        r2 = swc.a;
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
    
        r11.V = new ct7(L(r15.e), (at7[]) r2.toArray(new at7[0]));
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a0, code lost:
    
        if (r2 != (-5)) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a2, code lost:
    
        r15 = (gx4) r1.c;
        r15.getClass();
        r11.U = r15.y;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x004e, code lost:
    
        if (r7 >= (r2 - 1000000)) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x003a, code lost:
    
        if (r2 == (-3)) goto L20;
     */
    @Override // qj0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(long j, long j2) {
        boolean z = true;
        while (z) {
            if (!this.S && this.V == null) {
                et7 et7Var = this.Q;
                et7Var.clear();
                yi4 yi4Var = this.c;
                yi4Var.k();
                int A = A(yi4Var, et7Var, 5);
                if (A != -3 || et7Var.isEndOfStream()) {
                    if (A == -4) {
                        if (!et7Var.isEndOfStream()) {
                        }
                        long j3 = this.L;
                        long j4 = j - this.w;
                        if (j3 != -9223372036854775807L) {
                        }
                    }
                }
            }
            ct7 ct7Var = this.V;
            if (ct7Var == null || ct7Var.b > L(j)) {
                z = false;
            } else {
                ct7 ct7Var2 = this.V;
                Handler handler = this.P;
                if (handler != null) {
                    handler.obtainMessage(1, ct7Var2).sendToTarget();
                } else {
                    M(ct7Var2);
                }
                this.V = null;
                z = true;
            }
            if (this.S && this.V == null) {
                this.T = true;
            }
        }
    }

    @Override // qj0
    public final int G(gx4 gx4Var) {
        if (this.N.t(gx4Var)) {
            return hd9.b(gx4Var.X == 0 ? 4 : 2, 0, 0, 0);
        }
        return hd9.b(0, 0, 0, 0);
    }

    public final void K(ct7 ct7Var, ArrayList arrayList) {
        int i = 0;
        while (true) {
            at7[] at7VarArr = ct7Var.a;
            if (i >= at7VarArr.length) {
                return;
            }
            gx4 a = at7VarArr[i].a();
            if (a != null) {
                ntf ntfVar = this.N;
                if (ntfVar.t(a)) {
                    hmf h1 = ntfVar.h1(a);
                    byte[] c = at7VarArr[i].c();
                    c.getClass();
                    et7 et7Var = this.Q;
                    et7Var.clear();
                    et7Var.b(c.length);
                    ByteBuffer byteBuffer = et7Var.c;
                    String str = swc.a;
                    byteBuffer.put(c);
                    et7Var.c();
                    ct7 a2 = h1.a(et7Var);
                    if (a2 != null) {
                        K(a2, arrayList);
                    }
                    i++;
                }
            }
            arrayList.add(at7VarArr[i]);
            i++;
        }
    }

    public final long L(long j) {
        tjf.q(j != -9223372036854775807L);
        tjf.q(this.W != -9223372036854775807L);
        return j - this.W;
    }

    public final void M(ct7 ct7Var) {
        sd4 sd4Var = this.O;
        yd4 yd4Var = sd4Var.a;
        l67 l67Var = yd4Var.o0;
        il6 il6Var = yd4Var.m;
        j67 a = l67Var.a();
        int i = 0;
        while (true) {
            at7[] at7VarArr = ct7Var.a;
            if (i >= at7VarArr.length) {
                break;
            }
            at7VarArr[i].b(a);
            i++;
        }
        yd4Var.o0 = new l67(a);
        l67 S0 = yd4Var.S0();
        if (!S0.equals(yd4Var.Q)) {
            yd4Var.Q = S0;
            il6Var.c(14, new yx3(sd4Var, (byte) 14));
        }
        il6Var.c(28, new yx3(ct7Var, (byte) 15));
        il6Var.b();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            M((ct7) message.obj);
            return true;
        }
        qac.e();
        return false;
    }

    @Override // qj0
    public final String i() {
        return "MetadataRenderer";
    }

    @Override // qj0
    public final boolean l() {
        return this.T;
    }

    @Override // qj0
    public final boolean m() {
        return true;
    }

    @Override // qj0
    public final void o() {
        this.V = null;
        this.R = null;
        this.W = -9223372036854775807L;
    }

    @Override // qj0
    public final void r(long j, boolean z, boolean z2) {
        this.V = null;
        this.S = false;
        this.T = false;
    }

    @Override // qj0
    public final void y(gx4[] gx4VarArr, long j, long j2, qc7 qc7Var) {
        this.R = this.N.h1(gx4VarArr[0]);
        ct7 ct7Var = this.V;
        if (ct7Var != null) {
            long j3 = ct7Var.b;
            long j4 = (this.W + j3) - j2;
            if (j3 != j4) {
                ct7Var = new ct7(j4, ct7Var.a);
            }
            this.V = ct7Var;
        }
        this.W = j2;
    }
}
