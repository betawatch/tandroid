// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import j$.util.Objects;
import java.io.IOException;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class h6c extends qj0 implements Handler.Callback {
    public final o7g N;
    public final bf3 O;
    public q93 P;
    public final eg9 Q;
    public boolean R;
    public byte S;
    public qyb T;
    public vyb U;
    public wyb V;
    public wyb W;
    public int X;
    public final Handler Y;
    public final ud4 Z;
    public final aj4 a0;
    public boolean b0;
    public boolean c0;
    public ix4 d0;
    public long e0;
    public long f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h6c(ud4 ud4Var, Looper looper) {
        super(3);
        Handler handler;
        eg9 eg9Var = syb.D;
        this.Z = ud4Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = ayc.a;
            handler = new Handler(looper, this);
        }
        this.Y = handler;
        this.Q = eg9Var;
        this.N = new o7g((byte) 16);
        this.O = new bf3(1, 0);
        this.a0 = new aj4((byte) 5, false);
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
        r10 = new r93(r11, r5.getLong("d"), e61.b(new p61((byte) 1), r6));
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
        bf3 bf3Var;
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
        ix4 ix4Var = this.d0;
        ix4Var.getClass();
        boolean equals = Objects.equals(ix4Var.t, "application/x-media3-cues");
        Handler handler = this.Y;
        int i = 5;
        boolean z3 = false;
        aj4 aj4Var = this.a0;
        if (equals) {
            this.P.getClass();
            if (!this.b0 && ((A = A(aj4Var, (bf3Var = this.O), 5)) != -3 || bf3Var.isEndOfStream())) {
                if (A == -4) {
                    if (!bf3Var.isEndOfStream()) {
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
                b16 c = this.P.c(j);
                long d = this.P.d(j);
                p93 p93Var = new p93(N(d), c);
                if (handler != null) {
                    handler.obtainMessage(1, p93Var).sendToTarget();
                } else {
                    P(p93Var);
                }
                this.P.e(d);
            }
            this.e0 = j;
            return;
        }
        K();
        this.e0 = j;
        if (this.W == null) {
            qyb qybVar = this.T;
            qybVar.getClass();
            qybVar.b(j);
            try {
                qyb qybVar2 = this.T;
                qybVar2.getClass();
                this.W = (wyb) qybVar2.c();
            } catch (ryb e) {
                j3e.e("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.d0, e);
                L();
                Q();
                qyb qybVar3 = this.T;
                qybVar3.getClass();
                qybVar3.release();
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
            wyb wybVar = this.W;
            if (wybVar != null) {
                if (wybVar.isEndOfStream()) {
                    if (!z && M() == Long.MAX_VALUE) {
                        if (this.S == 2) {
                            Q();
                            qyb qybVar4 = this.T;
                            qybVar4.getClass();
                            qybVar4.release();
                            this.T = null;
                            this.S = (byte) 0;
                            O();
                        } else {
                            Q();
                            this.c0 = true;
                        }
                    }
                } else if (wybVar.timeUs <= j) {
                    wyb wybVar2 = this.V;
                    if (wybVar2 != null) {
                        wybVar2.release();
                    }
                    this.X = wybVar.d(j);
                    this.V = wybVar;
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
                    wyb wybVar3 = this.V;
                    j3 = d2 == -1 ? wybVar3.j(wybVar3.q() - 1) : wybVar3.j(d2 - 1);
                }
                p93 p93Var2 = new p93(N(j3), this.V.p(j));
                if (handler != null) {
                    handler.obtainMessage(1, p93Var2).sendToTarget();
                } else {
                    P(p93Var2);
                }
            }
            if (this.S != 2) {
                while (!this.b0) {
                    try {
                        vyb vybVar = this.U;
                        if (vybVar == null) {
                            qyb qybVar5 = this.T;
                            qybVar5.getClass();
                            vybVar = (vyb) qybVar5.d();
                            if (vybVar == null) {
                                return;
                            } else {
                                this.U = vybVar;
                            }
                        }
                        if (this.S == 1) {
                            vybVar.setFlags(4);
                            qyb qybVar6 = this.T;
                            qybVar6.getClass();
                            qybVar6.e(vybVar);
                            this.U = null;
                            this.S = (byte) 2;
                            return;
                        }
                        int A2 = A(aj4Var, vybVar, i);
                        if (A2 == -3 && !vybVar.isEndOfStream()) {
                            return;
                        }
                        if (A2 == -4) {
                            if (!vybVar.isEndOfStream()) {
                                if (j < vybVar.e - 1000000) {
                                    return;
                                }
                            }
                            long j7 = this.L;
                            long j8 = j - this.w;
                            if (j7 == -9223372036854775807L || j8 < j7 - 1000000) {
                                return;
                            }
                        }
                        int A3 = A(aj4Var, vybVar, 0);
                        if (A3 == -4) {
                            if (vybVar.isEndOfStream()) {
                                this.b0 = true;
                                this.R = false;
                                z2 = false;
                            } else {
                                ix4 ix4Var2 = (ix4) aj4Var.c;
                                if (ix4Var2 == null) {
                                    return;
                                }
                                vybVar.r = ix4Var2.y;
                                vybVar.c();
                                z2 = this.R & (!vybVar.isKeyFrame());
                                this.R = z2;
                            }
                            if (!z2) {
                                qyb qybVar7 = this.T;
                                qybVar7.getClass();
                                qybVar7.e(vybVar);
                                this.U = null;
                            }
                        } else if (A3 == -3) {
                            return;
                        }
                        i = 5;
                    } catch (ryb e2) {
                        j3e.e("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.d0, e2);
                        L();
                        Q();
                        qyb qybVar8 = this.T;
                        qybVar8.getClass();
                        qybVar8.release();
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
    public final int G(ix4 ix4Var) {
        boolean equals = Objects.equals(ix4Var.t, "application/x-media3-cues");
        String str = ix4Var.t;
        if (!equals) {
            eg9 eg9Var = this.Q;
            eg9Var.getClass();
            if (!((wuf) eg9Var.b).t(ix4Var) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                return zt7.l(str) ? dg9.b(1, 0, 0, 0) : dg9.b(0, 0, 0, 0);
            }
        }
        return dg9.b(ix4Var.X == 0 ? 4 : 2, 0, 0, 0);
    }

    public final void K() {
        boolean z = Objects.equals(this.d0.t, "application/cea-608") || Objects.equals(this.d0.t, "application/x-mp4-cea-608") || Objects.equals(this.d0.t, "application/cea-708");
        String str = this.d0.t;
        if (z) {
            return;
        }
        w5c.h(wnf.a("Legacy decoding is disabled, can't handle %s samples (expected %s).", str, "application/x-media3-cues"));
    }

    public final void L() {
        bw4 bw4Var = b16.b;
        p93 p93Var = new p93(N(this.e0), zq9.e);
        Handler handler = this.Y;
        if (handler != null) {
            handler.obtainMessage(1, p93Var).sendToTarget();
        } else {
            P(p93Var);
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
        alf.q(j != -9223372036854775807L);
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
        qyb sk3Var;
        char c = 1;
        this.R = true;
        ix4 ix4Var = this.d0;
        ix4Var.getClass();
        wuf wufVar = (wuf) this.Q.b;
        String str = ix4Var.t;
        int i = ix4Var.T;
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
                    sk3Var = new ah1(str, i);
                    break;
                case 2:
                    sk3Var = new eh1(i, ix4Var.w);
                    break;
            }
            this.T = sk3Var;
            sk3Var.a(this.x);
        }
        if (!wufVar.t(ix4Var)) {
            wo6.j(y50.i("Attempted to create decoder for unsupported MIME type: ", str));
            return;
        }
        azb M = wufVar.M(ix4Var);
        sk3Var = new sk3(M.getClass().getSimpleName().concat("Decoder"), M);
        this.T = sk3Var;
        sk3Var.a(this.x);
    }

    public final void P(p93 p93Var) {
        zq9 zq9Var = p93Var.a;
        ud4 ud4Var = this.Z;
        ud4Var.a.m.e(27, new ay3(zq9Var, (byte) 16));
        ae4 ae4Var = ud4Var.a;
        ae4Var.e0 = p93Var;
        ae4Var.m.e(27, new ay3(p93Var, (byte) 13));
    }

    public final void Q() {
        this.U = null;
        this.X = -1;
        wyb wybVar = this.V;
        if (wybVar != null) {
            wybVar.release();
            this.V = null;
        }
        wyb wybVar2 = this.W;
        if (wybVar2 != null) {
            wybVar2.release();
            this.W = null;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            P((p93) message.obj);
            return true;
        }
        w5c.e();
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
        ix4 ix4Var = this.d0;
        if (ix4Var != null) {
            if (Objects.equals(ix4Var.t, "application/x-media3-cues")) {
                q93 q93Var = this.P;
                q93Var.getClass();
                if (q93Var.a(this.e0) == Long.MIN_VALUE) {
                    try {
                        cba cbaVar = this.r;
                        cbaVar.getClass();
                        cbaVar.g();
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
                    wyb wybVar = this.V;
                    long j = this.e0;
                    if (wybVar == null || wybVar.q() <= 0 || wybVar.j(wybVar.q() - 1) <= j) {
                        wyb wybVar2 = this.W;
                        long j2 = this.e0;
                        if ((wybVar2 == null || wybVar2.q() <= 0 || wybVar2.j(wybVar2.q() - 1) <= j2) && this.U != null) {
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
            qyb qybVar = this.T;
            qybVar.getClass();
            qybVar.release();
            this.T = null;
            this.S = (byte) 0;
        }
    }

    @Override // qj0
    public final void r(long j, boolean z, boolean z2) {
        this.e0 = j;
        q93 q93Var = this.P;
        if (q93Var != null) {
            q93Var.clear();
        }
        L();
        this.b0 = false;
        this.c0 = false;
        this.f0 = -9223372036854775807L;
        ix4 ix4Var = this.d0;
        if (ix4Var == null || Objects.equals(ix4Var.t, "application/x-media3-cues")) {
            return;
        }
        if (this.S == 0) {
            Q();
            qyb qybVar = this.T;
            qybVar.getClass();
            qybVar.flush();
            qybVar.a(this.x);
            return;
        }
        Q();
        qyb qybVar2 = this.T;
        qybVar2.getClass();
        qybVar2.release();
        this.T = null;
        this.S = (byte) 0;
        O();
    }

    @Override // qj0
    public final void y(ix4[] ix4VarArr, long j, long j2, fd7 fd7Var) {
        ix4 ix4Var = ix4VarArr[0];
        this.d0 = ix4Var;
        if (Objects.equals(ix4Var.t, "application/x-media3-cues")) {
            this.P = this.d0.U == 1 ? new pg7() : new m97((byte) 1);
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
