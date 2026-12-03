// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ek7 extends sh0 implements Handler.Callback {
    public final qaf K;
    public final o84 L;
    public final Handler M;
    public final bk7 N;
    public s5f O;
    public boolean P;
    public boolean Q;
    public long R;
    public zj7 S;
    public long T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ek7(o84 o84Var, Looper looper) {
        super(5);
        Handler handler;
        qaf qafVar = qaf.d;
        this.L = o84Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = gic.a;
            handler = new Handler(looper, this);
        }
        this.M = handler;
        this.K = qafVar;
        this.N = new bk7();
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
        r2 = gic.a;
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
    
        r11.S = new zj7(L(r15.e), (xj7[]) r2.toArray(new xj7[0]));
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a0, code lost:
    
        if (r2 != (-5)) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a2, code lost:
    
        r15 = (cr4) r1.c;
        r15.getClass();
        r11.R = r15.y;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x004e, code lost:
    
        if (r7 >= (r2 - 1000000)) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x003a, code lost:
    
        if (r2 == (-3)) goto L20;
     */
    @Override // sh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(long j, long j2) {
        boolean z = true;
        while (z) {
            if (!this.P && this.S == null) {
                bk7 bk7Var = this.N;
                bk7Var.clear();
                dm4 dm4Var = this.c;
                dm4Var.i();
                int A = A(dm4Var, bk7Var, 5);
                if (A != -3 || bk7Var.isEndOfStream()) {
                    if (A == -4) {
                        if (!bk7Var.isEndOfStream()) {
                        }
                        long j3 = this.I;
                        long j4 = j - this.w;
                        if (j3 != -9223372036854775807L) {
                        }
                    }
                }
            }
            zj7 zj7Var = this.S;
            if (zj7Var == null || zj7Var.b > L(j)) {
                z = false;
            } else {
                zj7 zj7Var2 = this.S;
                Handler handler = this.M;
                if (handler != null) {
                    handler.obtainMessage(1, zj7Var2).sendToTarget();
                } else {
                    M(zj7Var2);
                }
                this.S = null;
                z = true;
            }
            if (this.P && this.S == null) {
                this.Q = true;
            }
        }
    }

    @Override // sh0
    public final int G(cr4 cr4Var) {
        if (this.K.m(cr4Var)) {
            return my6.a(cr4Var.X == 0 ? 4 : 2, 0, 0, 0);
        }
        return my6.a(0, 0, 0, 0);
    }

    public final void K(zj7 zj7Var, ArrayList arrayList) {
        int i = 0;
        while (true) {
            xj7[] xj7VarArr = zj7Var.a;
            if (i >= xj7VarArr.length) {
                return;
            }
            cr4 a = xj7VarArr[i].a();
            if (a != null) {
                qaf qafVar = this.K;
                if (qafVar.m(a)) {
                    s5f j = qafVar.j(a);
                    byte[] c = xj7VarArr[i].c();
                    c.getClass();
                    bk7 bk7Var = this.N;
                    bk7Var.clear();
                    bk7Var.c(c.length);
                    ByteBuffer byteBuffer = bk7Var.c;
                    String str = gic.a;
                    byteBuffer.put(c);
                    bk7Var.e();
                    zj7 a2 = j.a(bk7Var);
                    if (a2 != null) {
                        K(a2, arrayList);
                    }
                    i++;
                }
            }
            arrayList.add(xj7VarArr[i]);
            i++;
        }
    }

    public final long L(long j) {
        v2f.p(j != -9223372036854775807L);
        v2f.p(this.T != -9223372036854775807L);
        return j - this.T;
    }

    public final void M(zj7 zj7Var) {
        o84 o84Var = this.L;
        t84 t84Var = o84Var.a;
        jx6 jx6Var = t84Var.o0;
        bc6 bc6Var = t84Var.m;
        hx6 a = jx6Var.a();
        int i = 0;
        while (true) {
            xj7[] xj7VarArr = zj7Var.a;
            if (i >= xj7VarArr.length) {
                break;
            }
            xj7VarArr[i].b(a);
            i++;
        }
        t84Var.o0 = new jx6(a);
        jx6 S0 = t84Var.S0();
        if (!S0.equals(t84Var.Q)) {
            t84Var.Q = S0;
            bc6Var.c(14, new iw3(o84Var, (byte) 12));
        }
        bc6Var.c(28, new iw3(zj7Var, (byte) 13));
        bc6Var.b();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            M((zj7) message.obj);
            return true;
        }
        jnb.c();
        return false;
    }

    @Override // sh0
    public final String l() {
        return "MetadataRenderer";
    }

    @Override // sh0
    public final boolean n() {
        return this.Q;
    }

    @Override // sh0
    public final boolean o() {
        return true;
    }

    @Override // sh0
    public final void q() {
        this.S = null;
        this.O = null;
        this.T = -9223372036854775807L;
    }

    @Override // sh0
    public final void s(long j, boolean z, boolean z2) {
        this.S = null;
        this.P = false;
        this.Q = false;
    }

    @Override // sh0
    public final void y(cr4[] cr4VarArr, long j, long j2, r37 r37Var) {
        this.O = this.K.j(cr4VarArr[0]);
        zj7 zj7Var = this.S;
        if (zj7Var != null) {
            long j3 = zj7Var.b;
            long j4 = (this.T + j3) - j2;
            if (j3 != j4) {
                zj7Var = new zj7(j4, zj7Var.a);
            }
            this.S = zj7Var;
        }
        this.T = j2;
    }
}
