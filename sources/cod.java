// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import j$.util.Objects;
import java.io.IOException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class cod extends nj0 implements Handler.Callback {
    public final gph N;
    public final se3 O;
    public g93 P;
    public final h8a Q;
    public boolean R;
    public byte S;
    public exb T;
    public jxb U;
    public kxb V;
    public kxb W;
    public int X;
    public final Handler Y;
    public final md4 Z;
    public final si4 a0;
    public boolean b0;
    public boolean c0;
    public bx4 d0;
    public long e0;
    public long f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cod(md4 md4Var, Looper looper) {
        super(3);
        Handler handler;
        h8a h8aVar = gxb.D;
        this.Z = md4Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = ufe.a;
            handler = new Handler(looper, this);
        }
        this.Y = handler;
        this.Q = h8aVar;
        this.N = new gph((byte) 16);
        this.O = new se3(1, 0);
        this.a0 = new si4((byte) 5, false);
        this.f0 = -9223372036854775807L;
        this.e0 = -9223372036854775807L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:159:0x0282, code lost:
    
        if (r7 == (-3)) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005f, code lost:
    
        if (r23 < (r0.e - 1000000)) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007b, code lost:
    
        if (A(r11, r0, 0) != (-4)) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0081, code lost:
    
        if (r0.isEndOfStream() == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0083, code lost:
    
        r22.b0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0086, code lost:
    
        r0.c();
        r5 = r0.c;
        r5.getClass();
        r11 = r0.e;
        r6 = r5.array();
        r8 = r5.arrayOffset();
        r5 = r5.limit();
        r22.N.getClass();
        r10 = android.os.Parcel.obtain();
        r10.unmarshall(r6, r8, r5);
        r10.setDataPosition(0);
        r5 = r10.readBundle(android.os.Bundle.class.getClassLoader());
        r10.recycle();
        r6 = r5.getParcelableArrayList("c");
        r6.getClass();
        r10 = new h93(r11, r5.getLong("d"), x51.b(new i61((byte) 1), r6));
        r0.clear();
        r9 = r22.P.b(r10, r23);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0075, code lost:
    
        if (r13 >= (r5 - 1000000)) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0063, code lost:
    
        if (r8 == (-3)) goto L26;
     */
    @Override // nj0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(long j, long j2) {
        boolean z;
        boolean z2;
        long j3;
        se3 se3Var;
        int A;
        if (this.H) {
            long j4 = this.f0;
            if (j4 != -9223372036854775807L && j >= j4) {
                Q();
                this.c0 = true;
            }
        }
        if (this.c0) {
            return;
        }
        bx4 bx4Var = this.d0;
        bx4Var.getClass();
        boolean equals = Objects.equals(bx4Var.t, "application/x-media3-cues");
        Handler handler = this.Y;
        int i = 5;
        boolean z3 = false;
        si4 si4Var = this.a0;
        if (equals) {
            this.P.getClass();
            if (!this.b0 && ((A = A(si4Var, (se3Var = this.O), 5)) != -3 || se3Var.isEndOfStream())) {
                if (A == -4) {
                    if (!se3Var.isEndOfStream()) {
                    }
                    long j5 = this.L;
                    long j6 = j - this.w;
                    if (j5 != -9223372036854775807L) {
                    }
                }
            }
            long a = this.P.a(this.e0);
            if (a == Long.MIN_VALUE && this.b0 && !z3) {
                this.c0 = true;
            }
            if (a != Long.MIN_VALUE && a <= j) {
                z3 = true;
            }
            if (z3) {
                r06 c = this.P.c(j);
                long d = this.P.d(j);
                f93 f93Var = new f93(N(d), c);
                if (handler != null) {
                    handler.obtainMessage(1, f93Var).sendToTarget();
                } else {
                    P(f93Var);
                }
                this.P.e(d);
            }
            this.e0 = j;
            return;
        }
        K();
        this.e0 = j;
        if (this.W == null) {
            exb exbVar = this.T;
            exbVar.getClass();
            exbVar.b(j);
            try {
                exb exbVar2 = this.T;
                exbVar2.getClass();
                this.W = (kxb) exbVar2.c();
            } catch (fxb e) {
                flf.e("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.d0, e);
                L();
                Q();
                exb exbVar3 = this.T;
                exbVar3.getClass();
                exbVar3.release();
                this.T = null;
                this.S = (byte) 0;
                O();
                return;
            }
        }
        if (this.n == 2) {
            if (this.V != null) {
                long M = M();
                z = false;
                while (M <= j) {
                    this.X++;
                    M = M();
                    z = true;
                }
            } else {
                z = false;
            }
            kxb kxbVar = this.W;
            if (kxbVar != null) {
                if (kxbVar.isEndOfStream()) {
                    if (!z && M() == Long.MAX_VALUE) {
                        if (this.S == 2) {
                            Q();
                            exb exbVar4 = this.T;
                            exbVar4.getClass();
                            exbVar4.release();
                            this.T = null;
                            this.S = (byte) 0;
                            O();
                        } else {
                            Q();
                            this.c0 = true;
                        }
                    }
                } else if (kxbVar.timeUs <= j) {
                    kxb kxbVar2 = this.V;
                    if (kxbVar2 != null) {
                        kxbVar2.release();
                    }
                    this.X = kxbVar.d(j);
                    this.V = kxbVar;
                    this.W = null;
                    z = true;
                }
            }
            if (z) {
                this.V.getClass();
                int d2 = this.V.d(j);
                if (d2 == 0 || this.V.Q() == 0) {
                    j3 = this.V.timeUs;
                } else {
                    kxb kxbVar3 = this.V;
                    j3 = d2 == -1 ? kxbVar3.u(kxbVar3.Q() - 1) : kxbVar3.u(d2 - 1);
                }
                f93 f93Var2 = new f93(N(j3), this.V.C(j));
                if (handler != null) {
                    handler.obtainMessage(1, f93Var2).sendToTarget();
                } else {
                    P(f93Var2);
                }
            }
            if (this.S != 2) {
                while (!this.b0) {
                    try {
                        jxb jxbVar = this.U;
                        if (jxbVar == null) {
                            exb exbVar5 = this.T;
                            exbVar5.getClass();
                            jxbVar = (jxb) exbVar5.d();
                            if (jxbVar == null) {
                                return;
                            } else {
                                this.U = jxbVar;
                            }
                        }
                        if (this.S == 1) {
                            jxbVar.setFlags(4);
                            exb exbVar6 = this.T;
                            exbVar6.getClass();
                            exbVar6.e(jxbVar);
                            this.U = null;
                            this.S = (byte) 2;
                            return;
                        }
                        int A2 = A(si4Var, jxbVar, i);
                        if (A2 == -3 && !jxbVar.isEndOfStream()) {
                            return;
                        }
                        if (A2 == -4) {
                            if (!jxbVar.isEndOfStream()) {
                                if (j < jxbVar.e - 1000000) {
                                    return;
                                }
                            }
                            long j7 = this.L;
                            long j8 = j - this.w;
                            if (j7 == -9223372036854775807L || j8 < j7 - 1000000) {
                                return;
                            }
                        }
                        int A3 = A(si4Var, jxbVar, 0);
                        if (A3 == -4) {
                            if (jxbVar.isEndOfStream()) {
                                this.b0 = true;
                                this.R = false;
                                z2 = false;
                            } else {
                                bx4 bx4Var2 = (bx4) si4Var.c;
                                if (bx4Var2 == null) {
                                    return;
                                }
                                jxbVar.r = bx4Var2.y;
                                jxbVar.c();
                                z2 = this.R & (!jxbVar.isKeyFrame());
                                this.R = z2;
                            }
                            if (!z2) {
                                exb exbVar7 = this.T;
                                exbVar7.getClass();
                                exbVar7.e(jxbVar);
                                this.U = null;
                            }
                        } else if (A3 == -3) {
                            return;
                        }
                        i = 5;
                    } catch (fxb e2) {
                        flf.e("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.d0, e2);
                        L();
                        Q();
                        exb exbVar8 = this.T;
                        exbVar8.getClass();
                        exbVar8.release();
                        this.T = null;
                        this.S = (byte) 0;
                        O();
                        return;
                    }
                }
            }
        }
    }

    @Override // nj0
    public final int G(bx4 bx4Var) {
        boolean equals = Objects.equals(bx4Var.t, "application/x-media3-cues");
        String str = bx4Var.t;
        if (!equals) {
            h8a h8aVar = this.Q;
            h8aVar.getClass();
            if (!((nch) h8aVar.b).t(bx4Var) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                return ht7.l(str) ? dd9.b(1, 0, 0, 0) : dd9.b(0, 0, 0, 0);
            }
        }
        return dd9.b(bx4Var.X == 0 ? 4 : 2, 0, 0, 0);
    }

    public final void K() {
        boolean z = Objects.equals(this.d0.t, "application/cea-608") || Objects.equals(this.d0.t, "application/x-mp4-cea-608") || Objects.equals(this.d0.t, "application/cea-708");
        String str = this.d0.t;
        if (z) {
            return;
        }
        ujd.b(t5h.a("Legacy decoding is disabled, can't handle %s samples (expected %s).", str, "application/x-media3-cues"));
    }

    public final void L() {
        uv4 uv4Var = r06.b;
        f93 f93Var = new f93(N(this.e0), up9.e);
        Handler handler = this.Y;
        if (handler != null) {
            handler.obtainMessage(1, f93Var).sendToTarget();
        } else {
            P(f93Var);
        }
    }

    public final long M() {
        if (this.X == -1) {
            return Long.MAX_VALUE;
        }
        this.V.getClass();
        if (this.X >= this.V.Q()) {
            return Long.MAX_VALUE;
        }
        return this.V.u(this.X);
    }

    public final long N(long j) {
        v2h.q(j != -9223372036854775807L);
        return j - this.w;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002d, code lost:
    
        if (r3.equals("application/cea-608") == false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void O() {
        exb jk3Var;
        char c = 1;
        this.R = true;
        bx4 bx4Var = this.d0;
        bx4Var.getClass();
        nch nchVar = (nch) this.Q.b;
        String str = bx4Var.t;
        int i = bx4Var.T;
        if (str != null) {
            switch (str.hashCode()) {
                case 930165504:
                    if (str.equals("application/x-mp4-cea-608")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 1566015601:
                    break;
                case 1566016562:
                    if (str.equals("application/cea-708")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                case 1:
                    jk3Var = new tg1(str, i);
                    break;
                case 2:
                    jk3Var = new xg1(i, bx4Var.w);
                    break;
            }
            this.T = jk3Var;
            jk3Var.a(this.x);
        }
        if (!nchVar.t(bx4Var)) {
            no6.j(w50.i("Attempted to create decoder for unsupported MIME type: ", str));
            return;
        }
        nxb X = nchVar.X(bx4Var);
        jk3Var = new jk3(X.getClass().getSimpleName().concat("Decoder"), X);
        this.T = jk3Var;
        jk3Var.a(this.x);
    }

    public final void P(f93 f93Var) {
        up9 up9Var = f93Var.a;
        md4 md4Var = this.Z;
        md4Var.a.m.e(27, new tx3(up9Var, (byte) 16));
        sd4 sd4Var = md4Var.a;
        sd4Var.e0 = f93Var;
        sd4Var.m.e(27, new tx3(f93Var, (byte) 13));
    }

    public final void Q() {
        this.U = null;
        this.X = -1;
        kxb kxbVar = this.V;
        if (kxbVar != null) {
            kxbVar.release();
            this.V = null;
        }
        kxb kxbVar2 = this.W;
        if (kxbVar2 != null) {
            kxbVar2.release();
            this.W = null;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            P((f93) message.obj);
            return true;
        }
        ujd.a();
        return false;
    }

    @Override // nj0
    public final String i() {
        return "TextRenderer";
    }

    @Override // nj0
    public final boolean l() {
        return this.c0;
    }

    @Override // nj0
    public final boolean m() {
        bx4 bx4Var = this.d0;
        if (bx4Var != null) {
            if (Objects.equals(bx4Var.t, "application/x-media3-cues")) {
                g93 g93Var = this.P;
                g93Var.getClass();
                if (g93Var.a(this.e0) == Long.MIN_VALUE) {
                    try {
                        v9a v9aVar = this.r;
                        v9aVar.getClass();
                        v9aVar.b();
                        return true;
                    } catch (IOException unused) {
                        return false;
                    }
                }
            } else {
                if (this.c0) {
                    return false;
                }
                if (this.b0) {
                    kxb kxbVar = this.V;
                    long j = this.e0;
                    if (kxbVar == null || kxbVar.Q() <= 0 || kxbVar.u(kxbVar.Q() - 1) <= j) {
                        kxb kxbVar2 = this.W;
                        long j2 = this.e0;
                        if ((kxbVar2 == null || kxbVar2.Q() <= 0 || kxbVar2.u(kxbVar2.Q() - 1) <= j2) && this.U != null) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    @Override // nj0
    public final void p() {
        this.d0 = null;
        this.f0 = -9223372036854775807L;
        L();
        this.e0 = -9223372036854775807L;
        if (this.T != null) {
            Q();
            exb exbVar = this.T;
            exbVar.getClass();
            exbVar.release();
            this.T = null;
            this.S = (byte) 0;
        }
    }

    @Override // nj0
    public final void s(long j, boolean z, boolean z2) {
        this.e0 = j;
        g93 g93Var = this.P;
        if (g93Var != null) {
            g93Var.clear();
        }
        L();
        this.b0 = false;
        this.c0 = false;
        this.f0 = -9223372036854775807L;
        bx4 bx4Var = this.d0;
        if (bx4Var == null || Objects.equals(bx4Var.t, "application/x-media3-cues")) {
            return;
        }
        if (this.S == 0) {
            Q();
            exb exbVar = this.T;
            exbVar.getClass();
            exbVar.flush();
            exbVar.a(this.x);
            return;
        }
        Q();
        exb exbVar2 = this.T;
        exbVar2.getClass();
        exbVar2.release();
        this.T = null;
        this.S = (byte) 0;
        O();
    }

    @Override // nj0
    public final void y(bx4[] bx4VarArr, long j, long j2, jc7 jc7Var) {
        bx4 bx4Var = bx4VarArr[0];
        this.d0 = bx4Var;
        if (Objects.equals(bx4Var.t, "application/x-media3-cues")) {
            this.P = this.d0.U == 1 ? new sf7() : new xs4((byte) 2);
            return;
        }
        K();
        if (this.T != null) {
            this.S = (byte) 1;
        } else {
            O();
        }
    }
}
