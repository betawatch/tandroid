// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class lj7 extends fh0 implements Handler.Callback {
    public final q9f K;
    public final u74 L;
    public final Handler M;
    public final ij7 N;
    public u4f O;
    public boolean P;
    public boolean Q;
    public long R;
    public gj7 S;
    public long T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lj7(u74 u74Var, Looper looper) {
        super(5);
        Handler handler;
        q9f q9fVar = q9f.d;
        this.L = u74Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = jhc.a;
            handler = new Handler(looper, this);
        }
        this.M = handler;
        this.K = q9fVar;
        this.N = new ij7();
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
        r2 = jhc.a;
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
    
        r11.S = new gj7(L(r15.e), (ej7[]) r2.toArray(new ej7[0]));
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a0, code lost:
    
        if (r2 != (-5)) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a2, code lost:
    
        r15 = (kq4) r1.c;
        r15.getClass();
        r11.R = r15.y;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x004e, code lost:
    
        if (r7 >= (r2 - 1000000)) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x003a, code lost:
    
        if (r2 == (-3)) goto L20;
     */
    @Override // fh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(long j, long j2) {
        boolean z = true;
        while (z) {
            if (!this.P && this.S == null) {
                ij7 ij7Var = this.N;
                ij7Var.clear();
                jl4 jl4Var = this.c;
                jl4Var.g();
                int A = A(jl4Var, ij7Var, 5);
                if (A != -3 || ij7Var.isEndOfStream()) {
                    if (A == -4) {
                        if (!ij7Var.isEndOfStream()) {
                        }
                        long j3 = this.I;
                        long j4 = j - this.w;
                        if (j3 != -9223372036854775807L) {
                        }
                    }
                }
            }
            gj7 gj7Var = this.S;
            if (gj7Var == null || gj7Var.b > L(j)) {
                z = false;
            } else {
                gj7 gj7Var2 = this.S;
                Handler handler = this.M;
                if (handler != null) {
                    handler.obtainMessage(1, gj7Var2).sendToTarget();
                } else {
                    M(gj7Var2);
                }
                this.S = null;
                z = true;
            }
            if (this.P && this.S == null) {
                this.Q = true;
            }
        }
    }

    @Override // fh0
    public final int G(kq4 kq4Var) {
        if (this.K.o(kq4Var)) {
            return sw6.a(kq4Var.X == 0 ? 4 : 2, 0, 0, 0);
        }
        return sw6.a(0, 0, 0, 0);
    }

    public final void K(gj7 gj7Var, ArrayList arrayList) {
        int i = 0;
        while (true) {
            ej7[] ej7VarArr = gj7Var.a;
            if (i >= ej7VarArr.length) {
                return;
            }
            kq4 a = ej7VarArr[i].a();
            if (a != null) {
                q9f q9fVar = this.K;
                if (q9fVar.o(a)) {
                    u4f k = q9fVar.k(a);
                    byte[] c = ej7VarArr[i].c();
                    c.getClass();
                    ij7 ij7Var = this.N;
                    ij7Var.clear();
                    ij7Var.b(c.length);
                    ByteBuffer byteBuffer = ij7Var.c;
                    String str = jhc.a;
                    byteBuffer.put(c);
                    ij7Var.c();
                    gj7 a2 = k.a(ij7Var);
                    if (a2 != null) {
                        K(a2, arrayList);
                    }
                    i++;
                }
            }
            arrayList.add(ej7VarArr[i]);
            i++;
        }
    }

    public final long L(long j) {
        x1f.p(j != -9223372036854775807L);
        x1f.p(this.T != -9223372036854775807L);
        return j - this.T;
    }

    public final void M(gj7 gj7Var) {
        u74 u74Var = this.L;
        z74 z74Var = u74Var.a;
        rw6 rw6Var = z74Var.o0;
        ib6 ib6Var = z74Var.m;
        pw6 a = rw6Var.a();
        int i = 0;
        while (true) {
            ej7[] ej7VarArr = gj7Var.a;
            if (i >= ej7VarArr.length) {
                break;
            }
            ej7VarArr[i].b(a);
            i++;
        }
        z74Var.o0 = new rw6(a);
        rw6 S0 = z74Var.S0();
        if (!S0.equals(z74Var.Q)) {
            z74Var.Q = S0;
            ib6Var.c(14, new pv3(u74Var, (byte) 12));
        }
        ib6Var.c(28, new pv3(gj7Var, (byte) 13));
        ib6Var.b();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            M((gj7) message.obj);
            return true;
        }
        qmb.c();
        return false;
    }

    @Override // fh0
    public final String l() {
        return "MetadataRenderer";
    }

    @Override // fh0
    public final boolean n() {
        return this.Q;
    }

    @Override // fh0
    public final boolean o() {
        return true;
    }

    @Override // fh0
    public final void q() {
        this.S = null;
        this.O = null;
        this.T = -9223372036854775807L;
    }

    @Override // fh0
    public final void s(long j, boolean z, boolean z2) {
        this.S = null;
        this.P = false;
        this.Q = false;
    }

    @Override // fh0
    public final void y(kq4[] kq4VarArr, long j, long j2, z27 z27Var) {
        this.O = this.K.k(kq4VarArr[0]);
        gj7 gj7Var = this.S;
        if (gj7Var != null) {
            long j3 = gj7Var.b;
            long j4 = (this.T + j3) - j2;
            if (j3 != j4) {
                gj7Var = new gj7(j4, gj7Var.a);
            }
            this.S = gj7Var;
        }
        this.T = j2;
    }
}
