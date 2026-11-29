// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class di7 extends vh0 implements Handler.Callback {
    public final i7f K;
    public final q74 L;
    public final Handler M;
    public final ai7 N;
    public i2f O;
    public boolean P;
    public boolean Q;
    public long R;
    public yh7 S;
    public long T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public di7(q74 q74Var, Looper looper) {
        super(5);
        Handler handler;
        i7f i7fVar = i7f.d;
        this.L = q74Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = ifc.a;
            handler = new Handler(looper, this);
        }
        this.M = handler;
        this.K = i7fVar;
        this.N = new ai7();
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
        r2 = ifc.a;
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
    
        r11.S = new yh7(L(r15.e), (wh7[]) r2.toArray(new wh7[0]));
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a0, code lost:
    
        if (r2 != (-5)) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a2, code lost:
    
        r15 = (np4) r1.c;
        r15.getClass();
        r11.R = r15.y;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x004e, code lost:
    
        if (r7 >= (r2 - 1000000)) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x003a, code lost:
    
        if (r2 == (-3)) goto L20;
     */
    @Override // vh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(long j, long j2) {
        boolean z = true;
        while (z) {
            if (!this.P && this.S == null) {
                ai7 ai7Var = this.N;
                ai7Var.clear();
                pk4 pk4Var = this.c;
                pk4Var.h();
                int A = A(pk4Var, ai7Var, 5);
                if (A != -3 || ai7Var.isEndOfStream()) {
                    if (A == -4) {
                        if (!ai7Var.isEndOfStream()) {
                        }
                        long j3 = this.I;
                        long j4 = j - this.w;
                        if (j3 != -9223372036854775807L) {
                        }
                    }
                }
            }
            yh7 yh7Var = this.S;
            if (yh7Var == null || yh7Var.b > L(j)) {
                z = false;
            } else {
                yh7 yh7Var2 = this.S;
                Handler handler = this.M;
                if (handler != null) {
                    handler.obtainMessage(1, yh7Var2).sendToTarget();
                } else {
                    M(yh7Var2);
                }
                this.S = null;
                z = true;
            }
            if (this.P && this.S == null) {
                this.Q = true;
            }
        }
    }

    @Override // vh0
    public final int G(np4 np4Var) {
        if (this.K.n(np4Var)) {
            return ow6.a(np4Var.X == 0 ? 4 : 2, 0, 0, 0);
        }
        return ow6.a(0, 0, 0, 0);
    }

    public final void K(yh7 yh7Var, ArrayList arrayList) {
        int i = 0;
        while (true) {
            wh7[] wh7VarArr = yh7Var.a;
            if (i >= wh7VarArr.length) {
                return;
            }
            np4 a = wh7VarArr[i].a();
            if (a != null) {
                i7f i7fVar = this.K;
                if (i7fVar.n(a)) {
                    i2f j = i7fVar.j(a);
                    byte[] c = wh7VarArr[i].c();
                    c.getClass();
                    ai7 ai7Var = this.N;
                    ai7Var.clear();
                    ai7Var.c(c.length);
                    ByteBuffer byteBuffer = ai7Var.c;
                    String str = ifc.a;
                    byteBuffer.put(c);
                    ai7Var.d();
                    yh7 a2 = j.a(ai7Var);
                    if (a2 != null) {
                        K(a2, arrayList);
                    }
                    i++;
                }
            }
            arrayList.add(wh7VarArr[i]);
            i++;
        }
    }

    public final long L(long j) {
        kze.p(j != -9223372036854775807L);
        kze.p(this.T != -9223372036854775807L);
        return j - this.T;
    }

    public final void M(yh7 yh7Var) {
        q74 q74Var = this.L;
        v74 v74Var = q74Var.a;
        lv6 lv6Var = v74Var.o0;
        ca6 ca6Var = v74Var.m;
        jv6 a = lv6Var.a();
        int i = 0;
        while (true) {
            wh7[] wh7VarArr = yh7Var.a;
            if (i >= wh7VarArr.length) {
                break;
            }
            wh7VarArr[i].b(a);
            i++;
        }
        v74Var.o0 = new lv6(a);
        lv6 S0 = v74Var.S0();
        if (!S0.equals(v74Var.Q)) {
            v74Var.Q = S0;
            ca6Var.c(14, new ks3(q74Var, (byte) 14));
        }
        ca6Var.c(28, new ks3(yh7Var, (byte) 15));
        ca6Var.b();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            M((yh7) message.obj);
            return true;
        }
        okb.c();
        return false;
    }

    @Override // vh0
    public final String l() {
        return "MetadataRenderer";
    }

    @Override // vh0
    public final boolean n() {
        return this.Q;
    }

    @Override // vh0
    public final boolean o() {
        return true;
    }

    @Override // vh0
    public final void q() {
        this.S = null;
        this.O = null;
        this.T = -9223372036854775807L;
    }

    @Override // vh0
    public final void s(long j, boolean z, boolean z2) {
        this.S = null;
        this.P = false;
        this.Q = false;
    }

    @Override // vh0
    public final void y(np4[] np4VarArr, long j, long j2, s17 s17Var) {
        this.O = this.K.j(np4VarArr[0]);
        yh7 yh7Var = this.S;
        if (yh7Var != null) {
            long j3 = yh7Var.b;
            long j4 = (this.T + j3) - j2;
            if (j3 != j4) {
                yh7Var = new yh7(j4, yh7Var.a);
            }
            this.S = yh7Var;
        }
        this.T = j2;
    }
}
