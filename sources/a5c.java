// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import j$.util.Objects;
import java.io.IOException;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class a5c extends qj0 implements Handler.Callback {
    public final f6g N;
    public final ze3 O;
    public o93 P;
    public final ef9 Q;
    public boolean R;
    public byte S;
    public lxb T;
    public qxb U;
    public rxb V;
    public rxb W;
    public int X;
    public final Handler Y;
    public final sd4 Z;
    public final yi4 a0;
    public boolean b0;
    public boolean c0;
    public gx4 d0;
    public long e0;
    public long f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a5c(sd4 sd4Var, Looper looper) {
        super(3);
        Handler handler;
        ef9 ef9Var = nxb.D;
        this.Z = sd4Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = swc.a;
            handler = new Handler(looper, this);
        }
        this.Y = handler;
        this.Q = ef9Var;
        this.N = new f6g((byte) 16);
        this.O = new ze3(1, 0);
        this.a0 = new yi4((byte) 5, false);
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
        r10 = new p93(r11, r5.getLong("d"), c61.b(new n61((byte) 1), r6));
        r0.clear();
        r9 = r22.P.b(r10, r23);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0075, code lost:
    
        if (r13 >= (r5 - 1000000)) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0063, code lost:
    
        if (r8 == (-3)) goto L26;
     */
    @Override // qj0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(long j, long j2) {
        boolean z;
        boolean z2;
        long j3;
        ze3 ze3Var;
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
        gx4 gx4Var = this.d0;
        gx4Var.getClass();
        boolean equals = Objects.equals(gx4Var.t, "application/x-media3-cues");
        Handler handler = this.Y;
        int i = 5;
        boolean z3 = false;
        yi4 yi4Var = this.a0;
        if (equals) {
            this.P.getClass();
            if (!this.b0 && ((A = A(yi4Var, (ze3Var = this.O), 5)) != -3 || ze3Var.isEndOfStream())) {
                if (A == -4) {
                    if (!ze3Var.isEndOfStream()) {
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
                x06 c = this.P.c(j);
                long d = this.P.d(j);
                n93 n93Var = new n93(N(d), c);
                if (handler != null) {
                    handler.obtainMessage(1, n93Var).sendToTarget();
                } else {
                    P(n93Var);
                }
                this.P.e(d);
            }
            this.e0 = j;
            return;
        }
        K();
        this.e0 = j;
        if (this.W == null) {
            lxb lxbVar = this.T;
            lxbVar.getClass();
            lxbVar.b(j);
            try {
                lxb lxbVar2 = this.T;
                lxbVar2.getClass();
                this.W = (rxb) lxbVar2.c();
            } catch (mxb e) {
                b2e.e("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.d0, e);
                L();
                Q();
                lxb lxbVar3 = this.T;
                lxbVar3.getClass();
                lxbVar3.release();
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
            rxb rxbVar = this.W;
            if (rxbVar != null) {
                if (rxbVar.isEndOfStream()) {
                    if (!z && M() == Long.MAX_VALUE) {
                        if (this.S == 2) {
                            Q();
                            lxb lxbVar4 = this.T;
                            lxbVar4.getClass();
                            lxbVar4.release();
                            this.T = null;
                            this.S = (byte) 0;
                            O();
                        } else {
                            Q();
                            this.c0 = true;
                        }
                    }
                } else if (rxbVar.timeUs <= j) {
                    rxb rxbVar2 = this.V;
                    if (rxbVar2 != null) {
                        rxbVar2.release();
                    }
                    this.X = rxbVar.d(j);
                    this.V = rxbVar;
                    this.W = null;
                    z = true;
                }
            }
            if (z) {
                this.V.getClass();
                int d2 = this.V.d(j);
                if (d2 == 0 || this.V.q() == 0) {
                    j3 = this.V.timeUs;
                } else {
                    rxb rxbVar3 = this.V;
                    j3 = d2 == -1 ? rxbVar3.j(rxbVar3.q() - 1) : rxbVar3.j(d2 - 1);
                }
                n93 n93Var2 = new n93(N(j3), this.V.p(j));
                if (handler != null) {
                    handler.obtainMessage(1, n93Var2).sendToTarget();
                } else {
                    P(n93Var2);
                }
            }
            if (this.S != 2) {
                while (!this.b0) {
                    try {
                        qxb qxbVar = this.U;
                        if (qxbVar == null) {
                            lxb lxbVar5 = this.T;
                            lxbVar5.getClass();
                            qxbVar = (qxb) lxbVar5.d();
                            if (qxbVar == null) {
                                return;
                            } else {
                                this.U = qxbVar;
                            }
                        }
                        if (this.S == 1) {
                            qxbVar.setFlags(4);
                            lxb lxbVar6 = this.T;
                            lxbVar6.getClass();
                            lxbVar6.e(qxbVar);
                            this.U = null;
                            this.S = (byte) 2;
                            return;
                        }
                        int A2 = A(yi4Var, qxbVar, i);
                        if (A2 == -3 && !qxbVar.isEndOfStream()) {
                            return;
                        }
                        if (A2 == -4) {
                            if (!qxbVar.isEndOfStream()) {
                                if (j < qxbVar.e - 1000000) {
                                    return;
                                }
                            }
                            long j7 = this.L;
                            long j8 = j - this.w;
                            if (j7 == -9223372036854775807L || j8 < j7 - 1000000) {
                                return;
                            }
                        }
                        int A3 = A(yi4Var, qxbVar, 0);
                        if (A3 == -4) {
                            if (qxbVar.isEndOfStream()) {
                                this.b0 = true;
                                this.R = false;
                                z2 = false;
                            } else {
                                gx4 gx4Var2 = (gx4) yi4Var.c;
                                if (gx4Var2 == null) {
                                    return;
                                }
                                qxbVar.r = gx4Var2.y;
                                qxbVar.c();
                                z2 = this.R & (!qxbVar.isKeyFrame());
                                this.R = z2;
                            }
                            if (!z2) {
                                lxb lxbVar7 = this.T;
                                lxbVar7.getClass();
                                lxbVar7.e(qxbVar);
                                this.U = null;
                            }
                        } else if (A3 == -3) {
                            return;
                        }
                        i = 5;
                    } catch (mxb e2) {
                        b2e.e("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.d0, e2);
                        L();
                        Q();
                        lxb lxbVar8 = this.T;
                        lxbVar8.getClass();
                        lxbVar8.release();
                        this.T = null;
                        this.S = (byte) 0;
                        O();
                        return;
                    }
                }
            }
        }
    }

    @Override // qj0
    public final int G(gx4 gx4Var) {
        boolean equals = Objects.equals(gx4Var.t, "application/x-media3-cues");
        String str = gx4Var.t;
        if (!equals) {
            ef9 ef9Var = this.Q;
            ef9Var.getClass();
            if (!((ntf) ef9Var.b).t(gx4Var) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                return lt7.l(str) ? hd9.b(1, 0, 0, 0) : hd9.b(0, 0, 0, 0);
            }
        }
        return hd9.b(gx4Var.X == 0 ? 4 : 2, 0, 0, 0);
    }

    public final void K() {
        boolean z = Objects.equals(this.d0.t, "application/cea-608") || Objects.equals(this.d0.t, "application/x-mp4-cea-608") || Objects.equals(this.d0.t, "application/cea-708");
        String str = this.d0.t;
        if (z) {
            return;
        }
        qac.g(omf.a("Legacy decoding is disabled, can't handle %s samples (expected %s).", str, "application/x-media3-cues"));
    }

    public final void L() {
        zv4 zv4Var = x06.b;
        n93 n93Var = new n93(N(this.e0), zp9.e);
        Handler handler = this.Y;
        if (handler != null) {
            handler.obtainMessage(1, n93Var).sendToTarget();
        } else {
            P(n93Var);
        }
    }

    public final long M() {
        if (this.X == -1) {
            return Long.MAX_VALUE;
        }
        this.V.getClass();
        if (this.X >= this.V.q()) {
            return Long.MAX_VALUE;
        }
        return this.V.j(this.X);
    }

    public final long N(long j) {
        tjf.q(j != -9223372036854775807L);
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
        lxb qk3Var;
        char c = 1;
        this.R = true;
        gx4 gx4Var = this.d0;
        gx4Var.getClass();
        ntf ntfVar = (ntf) this.Q.b;
        String str = gx4Var.t;
        int i = gx4Var.T;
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
                    qk3Var = new yg1(str, i);
                    break;
                case 2:
                    qk3Var = new ch1(i, gx4Var.w);
                    break;
            }
            this.T = qk3Var;
            qk3Var.a(this.x);
        }
        if (!ntfVar.t(gx4Var)) {
            to6.k(y50.i("Attempted to create decoder for unsupported MIME type: ", str));
            return;
        }
        uxb M = ntfVar.M(gx4Var);
        qk3Var = new qk3(M.getClass().getSimpleName().concat("Decoder"), M);
        this.T = qk3Var;
        qk3Var.a(this.x);
    }

    public final void P(n93 n93Var) {
        zp9 zp9Var = n93Var.a;
        sd4 sd4Var = this.Z;
        sd4Var.a.m.e(27, new yx3(zp9Var, (byte) 16));
        yd4 yd4Var = sd4Var.a;
        yd4Var.e0 = n93Var;
        yd4Var.m.e(27, new yx3(n93Var, (byte) 13));
    }

    public final void Q() {
        this.U = null;
        this.X = -1;
        rxb rxbVar = this.V;
        if (rxbVar != null) {
            rxbVar.release();
            this.V = null;
        }
        rxb rxbVar2 = this.W;
        if (rxbVar2 != null) {
            rxbVar2.release();
            this.W = null;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            P((n93) message.obj);
            return true;
        }
        qac.e();
        return false;
    }

    @Override // qj0
    public final String i() {
        return "TextRenderer";
    }

    @Override // qj0
    public final boolean l() {
        return this.c0;
    }

    @Override // qj0
    public final boolean m() {
        gx4 gx4Var = this.d0;
        if (gx4Var != null) {
            if (Objects.equals(gx4Var.t, "application/x-media3-cues")) {
                o93 o93Var = this.P;
                o93Var.getClass();
                if (o93Var.a(this.e0) == Long.MIN_VALUE) {
                    try {
                        caa caaVar = this.r;
                        caaVar.getClass();
                        caaVar.g();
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
                    rxb rxbVar = this.V;
                    long j = this.e0;
                    if (rxbVar == null || rxbVar.q() <= 0 || rxbVar.j(rxbVar.q() - 1) <= j) {
                        rxb rxbVar2 = this.W;
                        long j2 = this.e0;
                        if ((rxbVar2 == null || rxbVar2.q() <= 0 || rxbVar2.j(rxbVar2.q() - 1) <= j2) && this.U != null) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    @Override // qj0
    public final void o() {
        this.d0 = null;
        this.f0 = -9223372036854775807L;
        L();
        this.e0 = -9223372036854775807L;
        if (this.T != null) {
            Q();
            lxb lxbVar = this.T;
            lxbVar.getClass();
            lxbVar.release();
            this.T = null;
            this.S = (byte) 0;
        }
    }

    @Override // qj0
    public final void r(long j, boolean z, boolean z2) {
        this.e0 = j;
        o93 o93Var = this.P;
        if (o93Var != null) {
            o93Var.clear();
        }
        L();
        this.b0 = false;
        this.c0 = false;
        this.f0 = -9223372036854775807L;
        gx4 gx4Var = this.d0;
        if (gx4Var == null || Objects.equals(gx4Var.t, "application/x-media3-cues")) {
            return;
        }
        if (this.S == 0) {
            Q();
            lxb lxbVar = this.T;
            lxbVar.getClass();
            lxbVar.flush();
            lxbVar.a(this.x);
            return;
        }
        Q();
        lxb lxbVar2 = this.T;
        lxbVar2.getClass();
        lxbVar2.release();
        this.T = null;
        this.S = (byte) 0;
        O();
    }

    @Override // qj0
    public final void y(gx4[] gx4VarArr, long j, long j2, qc7 qc7Var) {
        gx4 gx4Var = gx4VarArr[0];
        this.d0 = gx4Var;
        if (Objects.equals(gx4Var.t, "application/x-media3-cues")) {
            this.P = this.d0.U == 1 ? new ag7() : new x87((byte) 1);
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
