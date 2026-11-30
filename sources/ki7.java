// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ki7 extends vg0 implements Handler.Callback {
    public final o8f K;
    public final y64 L;
    public final Handler M;
    public final hi7 N;
    public q3f O;
    public boolean P;
    public boolean Q;
    public long R;
    public fi7 S;
    public long T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ki7(y64 y64Var, Looper looper) {
        super(5);
        Handler handler;
        o8f o8fVar = o8f.d;
        this.L = y64Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = egc.a;
            handler = new Handler(looper, this);
        }
        this.M = handler;
        this.K = o8fVar;
        this.N = new hi7();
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
        r2 = egc.a;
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
    
        r11.S = new fi7(L(r15.e), (di7[]) r2.toArray(new di7[0]));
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
    @Override // vg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(long j, long j2) {
        boolean z = true;
        while (z) {
            if (!this.P && this.S == null) {
                hi7 hi7Var = this.N;
                hi7Var.clear();
                ao4 ao4Var = this.c;
                ao4Var.s();
                int A = A(ao4Var, hi7Var, 5);
                if (A != -3 || hi7Var.isEndOfStream()) {
                    if (A == -4) {
                        if (!hi7Var.isEndOfStream()) {
                        }
                        long j3 = this.I;
                        long j4 = j - this.w;
                        if (j3 != -9223372036854775807L) {
                        }
                    }
                }
            }
            fi7 fi7Var = this.S;
            if (fi7Var == null || fi7Var.b > L(j)) {
                z = false;
            } else {
                fi7 fi7Var2 = this.S;
                Handler handler = this.M;
                if (handler != null) {
                    handler.obtainMessage(1, fi7Var2).sendToTarget();
                } else {
                    M(fi7Var2);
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
    public final int G(np4 np4Var) {
        if (this.K.o(np4Var)) {
            return uv6.a(np4Var.X == 0 ? 4 : 2, 0, 0, 0);
        }
        return uv6.a(0, 0, 0, 0);
    }

    public final void K(fi7 fi7Var, ArrayList arrayList) {
        int i = 0;
        while (true) {
            di7[] di7VarArr = fi7Var.a;
            if (i >= di7VarArr.length) {
                return;
            }
            np4 a = di7VarArr[i].a();
            if (a != null) {
                o8f o8fVar = this.K;
                if (o8fVar.o(a)) {
                    q3f l = o8fVar.l(a);
                    byte[] c = di7VarArr[i].c();
                    c.getClass();
                    hi7 hi7Var = this.N;
                    hi7Var.clear();
                    hi7Var.c(c.length);
                    ByteBuffer byteBuffer = hi7Var.c;
                    String str = egc.a;
                    byteBuffer.put(c);
                    hi7Var.d();
                    fi7 a2 = l.a(hi7Var);
                    if (a2 != null) {
                        K(a2, arrayList);
                    }
                    i++;
                }
            }
            arrayList.add(di7VarArr[i]);
            i++;
        }
    }

    public final long L(long j) {
        u0f.p(j != -9223372036854775807L);
        u0f.p(this.T != -9223372036854775807L);
        return j - this.T;
    }

    public final void M(fi7 fi7Var) {
        y64 y64Var = this.L;
        d74 d74Var = y64Var.a;
        tv6 tv6Var = d74Var.o0;
        ka6 ka6Var = d74Var.m;
        rv6 a = tv6Var.a();
        int i = 0;
        while (true) {
            di7[] di7VarArr = fi7Var.a;
            if (i >= di7VarArr.length) {
                break;
            }
            di7VarArr[i].b(a);
            i++;
        }
        d74Var.o0 = new tv6(a);
        tv6 S0 = d74Var.S0();
        if (!S0.equals(d74Var.Q)) {
            d74Var.Q = S0;
            ka6Var.c(14, new yu3(y64Var, (byte) 11));
        }
        ka6Var.c(28, new yu3(fi7Var, (byte) 12));
        ka6Var.b();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            M((fi7) message.obj);
            return true;
        }
        llb.c();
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
    public final void y(np4[] np4VarArr, long j, long j2, a27 a27Var) {
        this.O = this.K.l(np4VarArr[0]);
        fi7 fi7Var = this.S;
        if (fi7Var != null) {
            long j3 = fi7Var.b;
            long j4 = (this.T + j3) - j2;
            if (j3 != j4) {
                fi7Var = new fi7(j4, fi7Var.a);
            }
            this.S = fi7Var;
        }
        this.T = j2;
    }
}
