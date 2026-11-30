// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class hh7 extends vg0 implements Handler.Callback {
    public final w6f K;
    public final w64 L;
    public final Handler M;
    public final eh7 N;
    public w1f O;
    public boolean P;
    public boolean Q;
    public long R;
    public ch7 S;
    public long T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hh7(w64 w64Var, Looper looper) {
        super(5);
        Handler handler;
        w6f w6fVar = w6f.d;
        this.L = w64Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = xec.a;
            handler = new Handler(looper, this);
        }
        this.M = handler;
        this.K = w6fVar;
        this.N = new eh7();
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
        r15.d();
        r1 = r11.O;
        r2 = xec.a;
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
    
        r11.S = new ch7(L(r15.e), (ah7[]) r2.toArray(new ah7[0]));
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a0, code lost:
    
        if (r2 != (-5)) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a2, code lost:
    
        r15 = (ip4) r1.c;
        r15.getClass();
        r11.R = r15.y;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x004e, code lost:
    
        if (r7 >= (r2 - 1000000)) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x003a, code lost:
    
        if (r2 == (-3)) goto L20;
     */
    @Override // vg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(long j, long j2) {
        boolean z = true;
        while (z) {
            if (!this.P && this.S == null) {
                eh7 eh7Var = this.N;
                eh7Var.clear();
                vn4 vn4Var = this.c;
                vn4Var.t();
                int A = A(vn4Var, eh7Var, 5);
                if (A != -3 || eh7Var.isEndOfStream()) {
                    if (A == -4) {
                        if (!eh7Var.isEndOfStream()) {
                        }
                        long j3 = this.I;
                        long j4 = j - this.w;
                        if (j3 != -9223372036854775807L) {
                        }
                    }
                }
            }
            ch7 ch7Var = this.S;
            if (ch7Var == null || ch7Var.b > L(j)) {
                z = false;
            } else {
                ch7 ch7Var2 = this.S;
                Handler handler = this.M;
                if (handler != null) {
                    handler.obtainMessage(1, ch7Var2).sendToTarget();
                } else {
                    M(ch7Var2);
                }
                this.S = null;
                z = true;
            }
            if (this.P && this.S == null) {
                this.Q = true;
            }
        }
    }

    @Override // vg0
    public final int G(ip4 ip4Var) {
        if (this.K.o(ip4Var)) {
            return uv6.a(ip4Var.X == 0 ? 4 : 2, 0, 0, 0);
        }
        return uv6.a(0, 0, 0, 0);
    }

    public final void K(ch7 ch7Var, ArrayList arrayList) {
        int i = 0;
        while (true) {
            ah7[] ah7VarArr = ch7Var.a;
            if (i >= ah7VarArr.length) {
                return;
            }
            ip4 a = ah7VarArr[i].a();
            if (a != null) {
                w6f w6fVar = this.K;
                if (w6fVar.o(a)) {
                    w1f k = w6fVar.k(a);
                    byte[] c = ah7VarArr[i].c();
                    c.getClass();
                    eh7 eh7Var = this.N;
                    eh7Var.clear();
                    eh7Var.c(c.length);
                    ByteBuffer byteBuffer = eh7Var.c;
                    String str = xec.a;
                    byteBuffer.put(c);
                    eh7Var.d();
                    ch7 a2 = k.a(eh7Var);
                    if (a2 != null) {
                        K(a2, arrayList);
                    }
                    i++;
                }
            }
            arrayList.add(ah7VarArr[i]);
            i++;
        }
    }

    public final long L(long j) {
        yye.p(j != -9223372036854775807L);
        yye.p(this.T != -9223372036854775807L);
        return j - this.T;
    }

    public final void M(ch7 ch7Var) {
        w64 w64Var = this.L;
        b74 b74Var = w64Var.a;
        ru6 ru6Var = b74Var.o0;
        h96 h96Var = b74Var.m;
        pu6 a = ru6Var.a();
        int i = 0;
        while (true) {
            ah7[] ah7VarArr = ch7Var.a;
            if (i >= ah7VarArr.length) {
                break;
            }
            ah7VarArr[i].b(a);
            i++;
        }
        b74Var.o0 = new ru6(a);
        ru6 S0 = b74Var.S0();
        if (!S0.equals(b74Var.Q)) {
            b74Var.Q = S0;
            h96Var.c(14, new ou3(w64Var, (byte) 12));
        }
        h96Var.c(28, new ou3(ch7Var, (byte) 13));
        h96Var.b();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            M((ch7) message.obj);
            return true;
        }
        wtb.g();
        return false;
    }

    @Override // vg0
    public final String l() {
        return "MetadataRenderer";
    }

    @Override // vg0
    public final boolean n() {
        return this.Q;
    }

    @Override // vg0
    public final boolean o() {
        return true;
    }

    @Override // vg0
    public final void q() {
        this.S = null;
        this.O = null;
        this.T = -9223372036854775807L;
    }

    @Override // vg0
    public final void s(long j, boolean z, boolean z2) {
        this.S = null;
        this.P = false;
        this.Q = false;
    }

    @Override // vg0
    public final void y(ip4[] ip4VarArr, long j, long j2, z07 z07Var) {
        this.O = this.K.k(ip4VarArr[0]);
        ch7 ch7Var = this.S;
        if (ch7Var != null) {
            long j3 = ch7Var.b;
            long j4 = (this.T + j3) - j2;
            if (j3 != j4) {
                ch7Var = new ch7(j4, ch7Var.a);
            }
            this.S = ch7Var;
        }
        this.T = j2;
    }
}
