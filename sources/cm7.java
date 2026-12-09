// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class cm7 extends di0 implements Handler.Callback {
    public final edf K;
    public final w84 L;
    public final Handler M;
    public final zl7 N;
    public l8f O;
    public boolean P;
    public boolean Q;
    public long R;
    public xl7 S;
    public long T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cm7(w84 w84Var, Looper looper) {
        super(5);
        Handler handler;
        edf edfVar = edf.d;
        this.L = w84Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = wkc.a;
            handler = new Handler(looper, this);
        }
        this.M = handler;
        this.K = edfVar;
        this.N = new zl7();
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
        r2 = wkc.a;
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
    
        r11.S = new xl7(L(r15.e), (vl7[]) r2.toArray(new vl7[0]));
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a0, code lost:
    
        if (r2 != (-5)) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a2, code lost:
    
        r15 = (ur4) r1.c;
        r15.getClass();
        r11.R = r15.y;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x004e, code lost:
    
        if (r7 >= (r2 - 1000000)) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x003a, code lost:
    
        if (r2 == (-3)) goto L20;
     */
    @Override // di0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(long j, long j2) {
        boolean z = true;
        while (z) {
            if (!this.P && this.S == null) {
                zl7 zl7Var = this.N;
                zl7Var.clear();
                dq4 dq4Var = this.c;
                dq4Var.b();
                int A = A(dq4Var, zl7Var, 5);
                if (A != -3 || zl7Var.isEndOfStream()) {
                    if (A == -4) {
                        if (!zl7Var.isEndOfStream()) {
                        }
                        long j3 = this.I;
                        long j4 = j - this.w;
                        if (j3 != -9223372036854775807L) {
                        }
                    }
                }
            }
            xl7 xl7Var = this.S;
            if (xl7Var == null || xl7Var.b > L(j)) {
                z = false;
            } else {
                xl7 xl7Var2 = this.S;
                Handler handler = this.M;
                if (handler != null) {
                    handler.obtainMessage(1, xl7Var2).sendToTarget();
                } else {
                    M(xl7Var2);
                }
                this.S = null;
                z = true;
            }
            if (this.P && this.S == null) {
                this.Q = true;
            }
        }
    }

    @Override // di0
    public final int G(ur4 ur4Var) {
        if (this.K.n(ur4Var)) {
            return j07.a(ur4Var.X == 0 ? 4 : 2, 0, 0, 0);
        }
        return j07.a(0, 0, 0, 0);
    }

    public final void K(xl7 xl7Var, ArrayList arrayList) {
        int i = 0;
        while (true) {
            vl7[] vl7VarArr = xl7Var.a;
            if (i >= vl7VarArr.length) {
                return;
            }
            ur4 a = vl7VarArr[i].a();
            if (a != null) {
                edf edfVar = this.K;
                if (edfVar.n(a)) {
                    l8f j = edfVar.j(a);
                    byte[] c = vl7VarArr[i].c();
                    c.getClass();
                    zl7 zl7Var = this.N;
                    zl7Var.clear();
                    zl7Var.b(c.length);
                    ByteBuffer byteBuffer = zl7Var.c;
                    String str = wkc.a;
                    byteBuffer.put(c);
                    zl7Var.c();
                    xl7 a2 = j.a(zl7Var);
                    if (a2 != null) {
                        K(a2, arrayList);
                    }
                    i++;
                }
            }
            arrayList.add(vl7VarArr[i]);
            i++;
        }
    }

    public final long L(long j) {
        p5f.p(j != -9223372036854775807L);
        p5f.p(this.T != -9223372036854775807L);
        return j - this.T;
    }

    public final void M(xl7 xl7Var) {
        w84 w84Var = this.L;
        b94 b94Var = w84Var.a;
        gz6 gz6Var = b94Var.o0;
        xd6 xd6Var = b94Var.m;
        ez6 a = gz6Var.a();
        int i = 0;
        while (true) {
            vl7[] vl7VarArr = xl7Var.a;
            if (i >= vl7VarArr.length) {
                break;
            }
            vl7VarArr[i].b(a);
            i++;
        }
        b94Var.o0 = new gz6(a);
        gz6 S0 = b94Var.S0();
        if (!S0.equals(b94Var.Q)) {
            b94Var.Q = S0;
            xd6Var.c(14, new nw3(w84Var, (byte) 13));
        }
        xd6Var.c(28, new nw3(xl7Var, (byte) 14));
        xd6Var.b();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            M((xl7) message.obj);
            return true;
        }
        bqb.b();
        return false;
    }

    @Override // di0
    public final String i() {
        return "MetadataRenderer";
    }

    @Override // di0
    public final boolean n() {
        return this.Q;
    }

    @Override // di0
    public final boolean o() {
        return true;
    }

    @Override // di0
    public final void q() {
        this.S = null;
        this.O = null;
        this.T = -9223372036854775807L;
    }

    @Override // di0
    public final void s(long j, boolean z, boolean z2) {
        this.S = null;
        this.P = false;
        this.Q = false;
    }

    @Override // di0
    public final void y(ur4[] ur4VarArr, long j, long j2, n57 n57Var) {
        this.O = this.K.j(ur4VarArr[0]);
        xl7 xl7Var = this.S;
        if (xl7Var != null) {
            long j3 = xl7Var.b;
            long j4 = (this.T + j3) - j2;
            if (j3 != j4) {
                xl7Var = new xl7(j4, xl7Var.a);
            }
            this.S = xl7Var;
        }
        this.T = j2;
    }
}
