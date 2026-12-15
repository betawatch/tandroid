// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class pm7 extends ei0 implements Handler.Callback {
    public final yef K;
    public final l94 L;
    public final Handler M;
    public final mm7 N;
    public iaf O;
    public boolean P;
    public boolean Q;
    public long R;
    public km7 S;
    public long T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pm7(l94 l94Var, Looper looper) {
        super(5);
        Handler handler;
        yef yefVar = yef.d;
        this.L = l94Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = nmc.a;
            handler = new Handler(looper, this);
        }
        this.M = handler;
        this.K = yefVar;
        this.N = new mm7();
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
        r2 = nmc.a;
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
    
        r11.S = new km7(L(r15.e), (im7[]) r2.toArray(new im7[0]));
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a0, code lost:
    
        if (r2 != (-5)) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a2, code lost:
    
        r15 = (hs4) r1.c;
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
                mm7 mm7Var = this.N;
                mm7Var.clear();
                qq4 qq4Var = this.c;
                qq4Var.h();
                int A = A(qq4Var, mm7Var, 5);
                if (A != -3 || mm7Var.isEndOfStream()) {
                    if (A == -4) {
                        if (!mm7Var.isEndOfStream()) {
                        }
                        long j3 = this.I;
                        long j4 = j - this.w;
                        if (j3 != -9223372036854775807L) {
                        }
                    }
                }
            }
            km7 km7Var = this.S;
            if (km7Var == null || km7Var.b > L(j)) {
                z = false;
            } else {
                km7 km7Var2 = this.S;
                Handler handler = this.M;
                if (handler != null) {
                    handler.obtainMessage(1, km7Var2).sendToTarget();
                } else {
                    M(km7Var2);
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
    public final int G(hs4 hs4Var) {
        if (this.K.k(hs4Var)) {
            return d37.a(hs4Var.X == 0 ? 4 : 2, 0, 0, 0);
        }
        return d37.a(0, 0, 0, 0);
    }

    public final void K(km7 km7Var, ArrayList arrayList) {
        int i = 0;
        while (true) {
            im7[] im7VarArr = km7Var.a;
            if (i >= im7VarArr.length) {
                return;
            }
            hs4 a = im7VarArr[i].a();
            if (a != null) {
                yef yefVar = this.K;
                if (yefVar.k(a)) {
                    iaf g = yefVar.g(a);
                    byte[] c = im7VarArr[i].c();
                    c.getClass();
                    mm7 mm7Var = this.N;
                    mm7Var.clear();
                    mm7Var.c(c.length);
                    ByteBuffer byteBuffer = mm7Var.c;
                    String str = nmc.a;
                    byteBuffer.put(c);
                    mm7Var.e();
                    km7 a2 = g.a(mm7Var);
                    if (a2 != null) {
                        K(a2, arrayList);
                    }
                    i++;
                }
            }
            arrayList.add(im7VarArr[i]);
            i++;
        }
    }

    public final long L(long j) {
        k7f.p(j != -9223372036854775807L);
        k7f.p(this.T != -9223372036854775807L);
        return j - this.T;
    }

    public final void M(km7 km7Var) {
        l94 l94Var = this.L;
        q94 q94Var = l94Var.a;
        sz6 sz6Var = q94Var.o0;
        ue6 ue6Var = q94Var.m;
        qz6 a = sz6Var.a();
        int i = 0;
        while (true) {
            im7[] im7VarArr = km7Var.a;
            if (i >= im7VarArr.length) {
                break;
            }
            im7VarArr[i].b(a);
            i++;
        }
        q94Var.o0 = new sz6(a);
        sz6 S0 = q94Var.S0();
        if (!S0.equals(q94Var.Q)) {
            q94Var.Q = S0;
            ue6Var.c(14, new gx3(l94Var, (byte) 12));
        }
        ue6Var.c(28, new gx3(km7Var, (byte) 13));
        ue6Var.b();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            M((km7) message.obj);
            return true;
        }
        prb.a();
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
    public final void y(hs4[] hs4VarArr, long j, long j2, z57 z57Var) {
        this.O = this.K.g(hs4VarArr[0]);
        km7 km7Var = this.S;
        if (km7Var != null) {
            long j3 = km7Var.b;
            long j4 = (this.T + j3) - j2;
            if (j3 != j4) {
                km7Var = new km7(j4, km7Var.a);
            }
            this.S = km7Var;
        }
        this.T = j2;
    }
}
