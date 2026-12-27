// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class rt7 extends nj0 implements Handler.Callback {
    public final ceh N;
    public final nd4 O;
    public final Handler P;
    public final ot7 Q;
    public b7h R;
    public boolean S;
    public boolean T;
    public long U;
    public mt7 V;
    public long W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rt7(nd4 nd4Var, Looper looper) {
        super(5);
        Handler handler;
        ceh cehVar = ceh.d;
        this.O = nd4Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = ghe.a;
            handler = new Handler(looper, this);
        }
        this.P = handler;
        this.N = cehVar;
        this.Q = new ot7();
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
        r2 = ghe.a;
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
    
        r11.V = new mt7(L(r15.e), (kt7[]) r2.toArray(new kt7[0]));
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a0, code lost:
    
        if (r2 != (-5)) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a2, code lost:
    
        r15 = (cx4) r1.c;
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
                ot7 ot7Var = this.Q;
                ot7Var.clear();
                ti4 ti4Var = this.c;
                ti4Var.k();
                int A = A(ti4Var, ot7Var, 5);
                if (A != -3 || ot7Var.isEndOfStream()) {
                    if (A == -4) {
                        if (!ot7Var.isEndOfStream()) {
                        }
                        long j3 = this.L;
                        long j4 = j - this.w;
                        if (j3 != -9223372036854775807L) {
                        }
                    }
                }
            }
            mt7 mt7Var = this.V;
            if (mt7Var == null || mt7Var.b > L(j)) {
                z = false;
            } else {
                mt7 mt7Var2 = this.V;
                Handler handler = this.P;
                if (handler != null) {
                    handler.obtainMessage(1, mt7Var2).sendToTarget();
                } else {
                    M(mt7Var2);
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
    public final int G(cx4 cx4Var) {
        if (this.N.t(cx4Var)) {
            return de9.b(cx4Var.X == 0 ? 4 : 2, 0, 0, 0);
        }
        return de9.b(0, 0, 0, 0);
    }

    public final void K(mt7 mt7Var, ArrayList arrayList) {
        int i = 0;
        while (true) {
            kt7[] kt7VarArr = mt7Var.a;
            if (i >= kt7VarArr.length) {
                return;
            }
            cx4 a = kt7VarArr[i].a();
            if (a != null) {
                ceh cehVar = this.N;
                if (cehVar.t(a)) {
                    b7h d1 = cehVar.d1(a);
                    byte[] c = kt7VarArr[i].c();
                    c.getClass();
                    ot7 ot7Var = this.Q;
                    ot7Var.clear();
                    ot7Var.b(c.length);
                    ByteBuffer byteBuffer = ot7Var.c;
                    String str = ghe.a;
                    byteBuffer.put(c);
                    ot7Var.c();
                    mt7 a2 = d1.a(ot7Var);
                    if (a2 != null) {
                        K(a2, arrayList);
                    }
                    i++;
                }
            }
            arrayList.add(kt7VarArr[i]);
            i++;
        }
    }

    public final long L(long j) {
        i4h.q(j != -9223372036854775807L);
        i4h.q(this.W != -9223372036854775807L);
        return j - this.W;
    }

    public final void M(mt7 mt7Var) {
        nd4 nd4Var = this.O;
        td4 td4Var = nd4Var.a;
        t67 t67Var = td4Var.o0;
        el6 el6Var = td4Var.m;
        r67 a = t67Var.a();
        int i = 0;
        while (true) {
            kt7[] kt7VarArr = mt7Var.a;
            if (i >= kt7VarArr.length) {
                break;
            }
            kt7VarArr[i].b(a);
            i++;
        }
        td4Var.o0 = new t67(a);
        t67 S0 = td4Var.S0();
        if (!S0.equals(td4Var.Q)) {
            td4Var.Q = S0;
            el6Var.c(14, new ux3(nd4Var, (byte) 14));
        }
        el6Var.c(28, new ux3(mt7Var, (byte) 15));
        el6Var.b();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            M((mt7) message.obj);
            return true;
        }
        dld.a();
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
    public final void y(cx4[] cx4VarArr, long j, long j2, xc7 xc7Var) {
        this.R = this.N.d1(cx4VarArr[0]);
        mt7 mt7Var = this.V;
        if (mt7Var != null) {
            long j3 = mt7Var.b;
            long j4 = (this.W + j3) - j2;
            if (j3 != j4) {
                mt7Var = new mt7(j4, mt7Var.a);
            }
            this.V = mt7Var;
        }
        this.W = j2;
    }
}
