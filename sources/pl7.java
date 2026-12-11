// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class pl7 extends ei0 implements Handler.Callback {
    public final wcf K;
    public final v84 L;
    public final Handler M;
    public final ml7 N;
    public c8f O;
    public boolean P;
    public boolean Q;
    public long R;
    public kl7 S;
    public long T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pl7(v84 v84Var, Looper looper) {
        super(5);
        Handler handler;
        wcf wcfVar = wcf.d;
        this.L = v84Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = nkc.a;
            handler = new Handler(looper, this);
        }
        this.M = handler;
        this.K = wcfVar;
        this.N = new ml7();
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
        r2 = nkc.a;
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
    
        r11.S = new kl7(L(r15.e), (il7[]) r2.toArray(new il7[0]));
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a0, code lost:
    
        if (r2 != (-5)) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a2, code lost:
    
        r15 = (sr4) r1.c;
        r15.getClass();
        r11.R = r15.y;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x004e, code lost:
    
        if (r7 >= (r2 - 1000000)) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x003a, code lost:
    
        if (r2 == (-3)) goto L20;
     */
    @Override // ei0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(long j, long j2) {
        boolean z = true;
        while (z) {
            if (!this.P && this.S == null) {
                ml7 ml7Var = this.N;
                ml7Var.clear();
                bq4 bq4Var = this.c;
                bq4Var.b();
                int A = A(bq4Var, ml7Var, 5);
                if (A != -3 || ml7Var.isEndOfStream()) {
                    if (A == -4) {
                        if (!ml7Var.isEndOfStream()) {
                        }
                        long j3 = this.I;
                        long j4 = j - this.w;
                        if (j3 != -9223372036854775807L) {
                        }
                    }
                }
            }
            kl7 kl7Var = this.S;
            if (kl7Var == null || kl7Var.b > L(j)) {
                z = false;
            } else {
                kl7 kl7Var2 = this.S;
                Handler handler = this.M;
                if (handler != null) {
                    handler.obtainMessage(1, kl7Var2).sendToTarget();
                } else {
                    M(kl7Var2);
                }
                this.S = null;
                z = true;
            }
            if (this.P && this.S == null) {
                this.Q = true;
            }
        }
    }

    @Override // ei0
    public final int G(sr4 sr4Var) {
        if (this.K.m(sr4Var)) {
            return xz6.a(sr4Var.X == 0 ? 4 : 2, 0, 0, 0);
        }
        return xz6.a(0, 0, 0, 0);
    }

    public final void K(kl7 kl7Var, ArrayList arrayList) {
        int i = 0;
        while (true) {
            il7[] il7VarArr = kl7Var.a;
            if (i >= il7VarArr.length) {
                return;
            }
            sr4 a = il7VarArr[i].a();
            if (a != null) {
                wcf wcfVar = this.K;
                if (wcfVar.m(a)) {
                    c8f c = wcfVar.c(a);
                    byte[] c2 = il7VarArr[i].c();
                    c2.getClass();
                    ml7 ml7Var = this.N;
                    ml7Var.clear();
                    ml7Var.b(c2.length);
                    ByteBuffer byteBuffer = ml7Var.c;
                    String str = nkc.a;
                    byteBuffer.put(c2);
                    ml7Var.c();
                    kl7 a2 = c.a(ml7Var);
                    if (a2 != null) {
                        K(a2, arrayList);
                    }
                    i++;
                }
            }
            arrayList.add(il7VarArr[i]);
            i++;
        }
    }

    public final long L(long j) {
        g5f.p(j != -9223372036854775807L);
        g5f.p(this.T != -9223372036854775807L);
        return j - this.T;
    }

    public final void M(kl7 kl7Var) {
        v84 v84Var = this.L;
        a94 a94Var = v84Var.a;
        uy6 uy6Var = a94Var.o0;
        wd6 wd6Var = a94Var.m;
        sy6 a = uy6Var.a();
        int i = 0;
        while (true) {
            il7[] il7VarArr = kl7Var.a;
            if (i >= il7VarArr.length) {
                break;
            }
            il7VarArr[i].b(a);
            i++;
        }
        a94Var.o0 = new uy6(a);
        uy6 S0 = a94Var.S0();
        if (!S0.equals(a94Var.Q)) {
            a94Var.Q = S0;
            wd6Var.c(14, new lw3(v84Var, (byte) 13));
        }
        wd6Var.c(28, new lw3(kl7Var, (byte) 14));
        wd6Var.b();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            M((kl7) message.obj);
            return true;
        }
        xpb.b();
        return false;
    }

    @Override // ei0
    public final String i() {
        return "MetadataRenderer";
    }

    @Override // ei0
    public final boolean n() {
        return this.Q;
    }

    @Override // ei0
    public final boolean o() {
        return true;
    }

    @Override // ei0
    public final void q() {
        this.S = null;
        this.O = null;
        this.T = -9223372036854775807L;
    }

    @Override // ei0
    public final void s(long j, boolean z, boolean z2) {
        this.S = null;
        this.P = false;
        this.Q = false;
    }

    @Override // ei0
    public final void y(sr4[] sr4VarArr, long j, long j2, b57 b57Var) {
        this.O = this.K.c(sr4VarArr[0]);
        kl7 kl7Var = this.S;
        if (kl7Var != null) {
            long j3 = kl7Var.b;
            long j4 = (this.T + j3) - j2;
            if (j3 != j4) {
                kl7Var = new kl7(j4, kl7Var.a);
            }
            this.S = kl7Var;
        }
        this.T = j2;
    }
}
