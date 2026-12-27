// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import j$.util.Objects;
import java.io.IOException;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class lpd extends nj0 implements Handler.Callback {
    public final vqh N;
    public final te3 O;
    public h93 P;
    public final g9a Q;
    public boolean R;
    public byte S;
    public kyb T;
    public pyb U;
    public qyb V;
    public qyb W;
    public int X;
    public final Handler Y;
    public final nd4 Z;
    public final ti4 a0;
    public boolean b0;
    public boolean c0;
    public cx4 d0;
    public long e0;
    public long f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lpd(nd4 nd4Var, Looper looper) {
        super(3);
        Handler handler;
        g9a g9aVar = myb.D;
        this.Z = nd4Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = ghe.a;
            handler = new Handler(looper, this);
        }
        this.Y = handler;
        this.Q = g9aVar;
        this.N = new vqh((byte) 16);
        this.O = new te3(1, 0);
        this.a0 = new ti4((byte) 5, false);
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
        r10 = new i93(r11, r5.getLong("d"), y51.b(new j61((byte) 1), r6));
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
        te3 te3Var;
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
        cx4 cx4Var = this.d0;
        cx4Var.getClass();
        boolean equals = Objects.equals(cx4Var.t, "application/x-media3-cues");
        Handler handler = this.Y;
        int i = 5;
        boolean z3 = false;
        ti4 ti4Var = this.a0;
        if (equals) {
            this.P.getClass();
            if (!this.b0 && ((A = A(ti4Var, (te3Var = this.O), 5)) != -3 || te3Var.isEndOfStream())) {
                if (A == -4) {
                    if (!te3Var.isEndOfStream()) {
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
                t06 c = this.P.c(j);
                long d = this.P.d(j);
                g93 g93Var = new g93(N(d), c);
                if (handler != null) {
                    handler.obtainMessage(1, g93Var).sendToTarget();
                } else {
                    P(g93Var);
                }
                this.P.e(d);
            }
            this.e0 = j;
            return;
        }
        K();
        this.e0 = j;
        if (this.W == null) {
            kyb kybVar = this.T;
            kybVar.getClass();
            kybVar.b(j);
            try {
                kyb kybVar2 = this.T;
                kybVar2.getClass();
                this.W = (qyb) kybVar2.c();
            } catch (lyb e) {
                rmf.e("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.d0, e);
                L();
                Q();
                kyb kybVar3 = this.T;
                kybVar3.getClass();
                kybVar3.release();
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
            qyb qybVar = this.W;
            if (qybVar != null) {
                if (qybVar.isEndOfStream()) {
                    if (!z && M() == Long.MAX_VALUE) {
                        if (this.S == 2) {
                            Q();
                            kyb kybVar4 = this.T;
                            kybVar4.getClass();
                            kybVar4.release();
                            this.T = null;
                            this.S = (byte) 0;
                            O();
                        } else {
                            Q();
                            this.c0 = true;
                        }
                    }
                } else if (qybVar.timeUs <= j) {
                    qyb qybVar2 = this.V;
                    if (qybVar2 != null) {
                        qybVar2.release();
                    }
                    this.X = qybVar.d(j);
                    this.V = qybVar;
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
                    qyb qybVar3 = this.V;
                    j3 = d2 == -1 ? qybVar3.u(qybVar3.Q() - 1) : qybVar3.u(d2 - 1);
                }
                g93 g93Var2 = new g93(N(j3), this.V.C(j));
                if (handler != null) {
                    handler.obtainMessage(1, g93Var2).sendToTarget();
                } else {
                    P(g93Var2);
                }
            }
            if (this.S != 2) {
                while (!this.b0) {
                    try {
                        pyb pybVar = this.U;
                        if (pybVar == null) {
                            kyb kybVar5 = this.T;
                            kybVar5.getClass();
                            pybVar = (pyb) kybVar5.d();
                            if (pybVar == null) {
                                return;
                            } else {
                                this.U = pybVar;
                            }
                        }
                        if (this.S == 1) {
                            pybVar.setFlags(4);
                            kyb kybVar6 = this.T;
                            kybVar6.getClass();
                            kybVar6.e(pybVar);
                            this.U = null;
                            this.S = (byte) 2;
                            return;
                        }
                        int A2 = A(ti4Var, pybVar, i);
                        if (A2 == -3 && !pybVar.isEndOfStream()) {
                            return;
                        }
                        if (A2 == -4) {
                            if (!pybVar.isEndOfStream()) {
                                if (j < pybVar.e - 1000000) {
                                    return;
                                }
                            }
                            long j7 = this.L;
                            long j8 = j - this.w;
                            if (j7 == -9223372036854775807L || j8 < j7 - 1000000) {
                                return;
                            }
                        }
                        int A3 = A(ti4Var, pybVar, 0);
                        if (A3 == -4) {
                            if (pybVar.isEndOfStream()) {
                                this.b0 = true;
                                this.R = false;
                                z2 = false;
                            } else {
                                cx4 cx4Var2 = (cx4) ti4Var.c;
                                if (cx4Var2 == null) {
                                    return;
                                }
                                pybVar.r = cx4Var2.y;
                                pybVar.c();
                                z2 = this.R & (!pybVar.isKeyFrame());
                                this.R = z2;
                            }
                            if (!z2) {
                                kyb kybVar7 = this.T;
                                kybVar7.getClass();
                                kybVar7.e(pybVar);
                                this.U = null;
                            }
                        } else if (A3 == -3) {
                            return;
                        }
                        i = 5;
                    } catch (lyb e2) {
                        rmf.e("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.d0, e2);
                        L();
                        Q();
                        kyb kybVar8 = this.T;
                        kybVar8.getClass();
                        kybVar8.release();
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
    public final int G(cx4 cx4Var) {
        boolean equals = Objects.equals(cx4Var.t, "application/x-media3-cues");
        String str = cx4Var.t;
        if (!equals) {
            g9a g9aVar = this.Q;
            g9aVar.getClass();
            if (!((ceh) g9aVar.b).t(cx4Var) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                return vt7.l(str) ? de9.b(1, 0, 0, 0) : de9.b(0, 0, 0, 0);
            }
        }
        return de9.b(cx4Var.X == 0 ? 4 : 2, 0, 0, 0);
    }

    public final void K() {
        boolean z = Objects.equals(this.d0.t, "application/cea-608") || Objects.equals(this.d0.t, "application/x-mp4-cea-608") || Objects.equals(this.d0.t, "application/cea-708");
        String str = this.d0.t;
        if (z) {
            return;
        }
        dld.b(h7h.a("Legacy decoding is disabled, can't handle %s samples (expected %s).", str, "application/x-media3-cues"));
    }

    public final void L() {
        vv4 vv4Var = t06.b;
        g93 g93Var = new g93(N(this.e0), tq9.e);
        Handler handler = this.Y;
        if (handler != null) {
            handler.obtainMessage(1, g93Var).sendToTarget();
        } else {
            P(g93Var);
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
        i4h.q(j != -9223372036854775807L);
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
        kyb kk3Var;
        char c = 1;
        this.R = true;
        cx4 cx4Var = this.d0;
        cx4Var.getClass();
        ceh cehVar = (ceh) this.Q.b;
        String str = cx4Var.t;
        int i = cx4Var.T;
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
                    kk3Var = new ug1(str, i);
                    break;
                case 2:
                    kk3Var = new yg1(i, cx4Var.w);
                    break;
            }
            this.T = kk3Var;
            kk3Var.a(this.x);
        }
        if (!cehVar.t(cx4Var)) {
            po6.j(w50.i("Attempted to create decoder for unsupported MIME type: ", str));
            return;
        }
        uyb Y = cehVar.Y(cx4Var);
        kk3Var = new kk3(Y.getClass().getSimpleName().concat("Decoder"), Y);
        this.T = kk3Var;
        kk3Var.a(this.x);
    }

    public final void P(g93 g93Var) {
        tq9 tq9Var = g93Var.a;
        nd4 nd4Var = this.Z;
        nd4Var.a.m.e(27, new ux3(tq9Var, (byte) 16));
        td4 td4Var = nd4Var.a;
        td4Var.e0 = g93Var;
        td4Var.m.e(27, new ux3(g93Var, (byte) 13));
    }

    public final void Q() {
        this.U = null;
        this.X = -1;
        qyb qybVar = this.V;
        if (qybVar != null) {
            qybVar.release();
            this.V = null;
        }
        qyb qybVar2 = this.W;
        if (qybVar2 != null) {
            qybVar2.release();
            this.W = null;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            P((g93) message.obj);
            return true;
        }
        dld.a();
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
        cx4 cx4Var = this.d0;
        if (cx4Var != null) {
            if (Objects.equals(cx4Var.t, "application/x-media3-cues")) {
                h93 h93Var = this.P;
                h93Var.getClass();
                if (h93Var.a(this.e0) == Long.MIN_VALUE) {
                    try {
                        uaa uaaVar = this.r;
                        uaaVar.getClass();
                        uaaVar.b();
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
                    qyb qybVar = this.V;
                    long j = this.e0;
                    if (qybVar == null || qybVar.Q() <= 0 || qybVar.u(qybVar.Q() - 1) <= j) {
                        qyb qybVar2 = this.W;
                        long j2 = this.e0;
                        if ((qybVar2 == null || qybVar2.Q() <= 0 || qybVar2.u(qybVar2.Q() - 1) <= j2) && this.U != null) {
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
            kyb kybVar = this.T;
            kybVar.getClass();
            kybVar.release();
            this.T = null;
            this.S = (byte) 0;
        }
    }

    @Override // nj0
    public final void s(long j, boolean z, boolean z2) {
        this.e0 = j;
        h93 h93Var = this.P;
        if (h93Var != null) {
            h93Var.clear();
        }
        L();
        this.b0 = false;
        this.c0 = false;
        this.f0 = -9223372036854775807L;
        cx4 cx4Var = this.d0;
        if (cx4Var == null || Objects.equals(cx4Var.t, "application/x-media3-cues")) {
            return;
        }
        if (this.S == 0) {
            Q();
            kyb kybVar = this.T;
            kybVar.getClass();
            kybVar.flush();
            kybVar.a(this.x);
            return;
        }
        Q();
        kyb kybVar2 = this.T;
        kybVar2.getClass();
        kybVar2.release();
        this.T = null;
        this.S = (byte) 0;
        O();
    }

    @Override // nj0
    public final void y(cx4[] cx4VarArr, long j, long j2, xc7 xc7Var) {
        cx4 cx4Var = cx4VarArr[0];
        this.d0 = cx4Var;
        if (Objects.equals(cx4Var.t, "application/x-media3-cues")) {
            this.P = this.d0.U == 1 ? new gg7() : new ys4((byte) 2);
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
