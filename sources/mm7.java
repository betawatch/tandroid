// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class mm7 extends ei0 implements Handler.Callback {
    public final oef K;
    public final j94 L;
    public final Handler M;
    public final jm7 N;
    public y9f O;
    public boolean P;
    public boolean Q;
    public long R;
    public hm7 S;
    public long T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mm7(j94 j94Var, Looper looper) {
        super(5);
        Handler handler;
        oef oefVar = oef.d;
        this.L = j94Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = gmc.a;
            handler = new Handler(looper, this);
        }
        this.M = handler;
        this.K = oefVar;
        this.N = new jm7();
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
        r2 = gmc.a;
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
    
        r11.S = new hm7(L(r15.e), (fm7[]) r2.toArray(new fm7[0]));
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a0, code lost:
    
        if (r2 != (-5)) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a2, code lost:
    
        r15 = (fs4) r1.c;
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
                jm7 jm7Var = this.N;
                jm7Var.clear();
                oq4 oq4Var = this.c;
                oq4Var.c();
                int A = A(oq4Var, jm7Var, 5);
                if (A != -3 || jm7Var.isEndOfStream()) {
                    if (A == -4) {
                        if (!jm7Var.isEndOfStream()) {
                        }
                        long j3 = this.I;
                        long j4 = j - this.w;
                        if (j3 != -9223372036854775807L) {
                        }
                    }
                }
            }
            hm7 hm7Var = this.S;
            if (hm7Var == null || hm7Var.b > L(j)) {
                z = false;
            } else {
                hm7 hm7Var2 = this.S;
                Handler handler = this.M;
                if (handler != null) {
                    handler.obtainMessage(1, hm7Var2).sendToTarget();
                } else {
                    M(hm7Var2);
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
    public final int G(fs4 fs4Var) {
        if (this.K.k(fs4Var)) {
            return a37.a(fs4Var.X == 0 ? 4 : 2, 0, 0, 0);
        }
        return a37.a(0, 0, 0, 0);
    }

    public final void K(hm7 hm7Var, ArrayList arrayList) {
        int i = 0;
        while (true) {
            fm7[] fm7VarArr = hm7Var.a;
            if (i >= fm7VarArr.length) {
                return;
            }
            fs4 a = fm7VarArr[i].a();
            if (a != null) {
                oef oefVar = this.K;
                if (oefVar.k(a)) {
                    y9f g = oefVar.g(a);
                    byte[] c = fm7VarArr[i].c();
                    c.getClass();
                    jm7 jm7Var = this.N;
                    jm7Var.clear();
                    jm7Var.c(c.length);
                    ByteBuffer byteBuffer = jm7Var.c;
                    String str = gmc.a;
                    byteBuffer.put(c);
                    jm7Var.e();
                    hm7 a2 = g.a(jm7Var);
                    if (a2 != null) {
                        K(a2, arrayList);
                    }
                    i++;
                }
            }
            arrayList.add(fm7VarArr[i]);
            i++;
        }
    }

    public final long L(long j) {
        a7f.p(j != -9223372036854775807L);
        a7f.p(this.T != -9223372036854775807L);
        return j - this.T;
    }

    public final void M(hm7 hm7Var) {
        j94 j94Var = this.L;
        o94 o94Var = j94Var.a;
        pz6 pz6Var = o94Var.o0;
        se6 se6Var = o94Var.m;
        nz6 a = pz6Var.a();
        int i = 0;
        while (true) {
            fm7[] fm7VarArr = hm7Var.a;
            if (i >= fm7VarArr.length) {
                break;
            }
            fm7VarArr[i].b(a);
            i++;
        }
        o94Var.o0 = new pz6(a);
        pz6 S0 = o94Var.S0();
        if (!S0.equals(o94Var.Q)) {
            o94Var.Q = S0;
            se6Var.c(14, new ex3(j94Var, (byte) 12));
        }
        se6Var.c(28, new ex3(hm7Var, (byte) 13));
        se6Var.b();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            M((hm7) message.obj);
            return true;
        }
        irb.a();
        return false;
    }

    @Override // ei0
    public final String l() {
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
    public final void y(fs4[] fs4VarArr, long j, long j2, w57 w57Var) {
        this.O = this.K.g(fs4VarArr[0]);
        hm7 hm7Var = this.S;
        if (hm7Var != null) {
            long j3 = hm7Var.b;
            long j4 = (this.T + j3) - j2;
            if (j3 != j4) {
                hm7Var = new hm7(j4, hm7Var.a);
            }
            this.S = hm7Var;
        }
        this.T = j2;
    }
}
