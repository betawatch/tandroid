// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import j$.util.Objects;
import java.io.IOException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ate extends ni0 implements Handler.Callback {
    public final fh5 N;
    public final d93 O;
    public u33 P;
    public final cla Q;
    public boolean R;
    public byte S;
    public dcb T;
    public icb U;
    public jcb V;
    public jcb W;
    public int X;
    public final Handler Y;
    public final g64 Z;
    public final nf3 a0;
    public boolean b0;
    public boolean c0;
    public wo4 d0;
    public long e0;
    public long f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ate(g64 g64Var, Looper looper) {
        super(3);
        Handler handler;
        cla claVar = fcb.D;
        this.Z = g64Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = ojf.a;
            handler = new Handler(looper, this);
        }
        this.Y = handler;
        this.Q = claVar;
        this.N = new fh5((byte) 17);
        this.O = new d93(1, 0);
        this.a0 = new nf3((byte) 12, false);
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
    
        r0.d();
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
        r10 = new v33(r11, r5.getLong("d"), e41.b(new p41((byte) 1), r6));
        r0.clear();
        r9 = r22.P.b(r10, r23);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0075, code lost:
    
        if (r13 >= (r5 - 1000000)) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0063, code lost:
    
        if (r8 == (-3)) goto L26;
     */
    @Override // ni0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(long j, long j2) {
        boolean z;
        boolean z2;
        long j3;
        d93 d93Var;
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
        wo4 wo4Var = this.d0;
        wo4Var.getClass();
        boolean equals = Objects.equals(wo4Var.t, "application/x-media3-cues");
        Handler handler = this.Y;
        int i = 5;
        boolean z3 = false;
        nf3 nf3Var = this.a0;
        if (equals) {
            this.P.getClass();
            if (!this.b0 && ((A = A(nf3Var, (d93Var = this.O), 5)) != -3 || d93Var.isEndOfStream())) {
                if (A == -4) {
                    if (!d93Var.isEndOfStream()) {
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
                xp5 c = this.P.c(j);
                long d = this.P.d(j);
                t33 t33Var = new t33(N(d), c);
                if (handler != null) {
                    handler.obtainMessage(1, t33Var).sendToTarget();
                } else {
                    P(t33Var);
                }
                this.P.e(d);
            }
            this.e0 = j;
            return;
        }
        K();
        this.e0 = j;
        if (this.W == null) {
            dcb dcbVar = this.T;
            dcbVar.getClass();
            dcbVar.b(j);
            try {
                dcb dcbVar2 = this.T;
                dcbVar2.getClass();
                this.W = (jcb) dcbVar2.c();
            } catch (ecb e) {
                dog.e("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.d0, e);
                L();
                Q();
                dcb dcbVar3 = this.T;
                dcbVar3.getClass();
                dcbVar3.release();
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
            jcb jcbVar = this.W;
            if (jcbVar != null) {
                if (jcbVar.isEndOfStream()) {
                    if (!z && M() == Long.MAX_VALUE) {
                        if (this.S == 2) {
                            Q();
                            dcb dcbVar4 = this.T;
                            dcbVar4.getClass();
                            dcbVar4.release();
                            this.T = null;
                            this.S = (byte) 0;
                            O();
                        } else {
                            Q();
                            this.c0 = true;
                        }
                    }
                } else if (jcbVar.timeUs <= j) {
                    jcb jcbVar2 = this.V;
                    if (jcbVar2 != null) {
                        jcbVar2.release();
                    }
                    this.X = jcbVar.a(j);
                    this.V = jcbVar;
                    this.W = null;
                    z = true;
                }
            }
            if (z) {
                this.V.getClass();
                int a2 = this.V.a(j);
                if (a2 == 0 || this.V.T() == 0) {
                    j3 = this.V.timeUs;
                } else {
                    jcb jcbVar3 = this.V;
                    j3 = a2 == -1 ? jcbVar3.v(jcbVar3.T() - 1) : jcbVar3.v(a2 - 1);
                }
                t33 t33Var2 = new t33(N(j3), this.V.Q(j));
                if (handler != null) {
                    handler.obtainMessage(1, t33Var2).sendToTarget();
                } else {
                    P(t33Var2);
                }
            }
            if (this.S != 2) {
                while (!this.b0) {
                    try {
                        icb icbVar = this.U;
                        if (icbVar == null) {
                            dcb dcbVar5 = this.T;
                            dcbVar5.getClass();
                            icbVar = (icb) dcbVar5.d();
                            if (icbVar == null) {
                                return;
                            } else {
                                this.U = icbVar;
                            }
                        }
                        if (this.S == 1) {
                            icbVar.setFlags(4);
                            dcb dcbVar6 = this.T;
                            dcbVar6.getClass();
                            dcbVar6.e(icbVar);
                            this.U = null;
                            this.S = (byte) 2;
                            return;
                        }
                        int A2 = A(nf3Var, icbVar, i);
                        if (A2 == -3 && !icbVar.isEndOfStream()) {
                            return;
                        }
                        if (A2 == -4) {
                            if (!icbVar.isEndOfStream()) {
                                if (j < icbVar.e - 1000000) {
                                    return;
                                }
                            }
                            long j7 = this.L;
                            long j8 = j - this.w;
                            if (j7 == -9223372036854775807L || j8 < j7 - 1000000) {
                                return;
                            }
                        }
                        int A3 = A(nf3Var, icbVar, 0);
                        if (A3 == -4) {
                            if (icbVar.isEndOfStream()) {
                                this.b0 = true;
                                this.R = false;
                                z2 = false;
                            } else {
                                wo4 wo4Var2 = (wo4) nf3Var.c;
                                if (wo4Var2 == null) {
                                    return;
                                }
                                icbVar.r = wo4Var2.y;
                                icbVar.d();
                                z2 = this.R & (!icbVar.isKeyFrame());
                                this.R = z2;
                            }
                            if (!z2) {
                                dcb dcbVar7 = this.T;
                                dcbVar7.getClass();
                                dcbVar7.e(icbVar);
                                this.U = null;
                            }
                        } else if (A3 == -3) {
                            return;
                        }
                        i = 5;
                    } catch (ecb e2) {
                        dog.e("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.d0, e2);
                        L();
                        Q();
                        dcb dcbVar8 = this.T;
                        dcbVar8.getClass();
                        dcbVar8.release();
                        this.T = null;
                        this.S = (byte) 0;
                        O();
                        return;
                    }
                }
            }
        }
    }

    @Override // ni0
    public final int G(wo4 wo4Var) {
        boolean equals = Objects.equals(wo4Var.t, "application/x-media3-cues");
        String str = wo4Var.t;
        if (!equals) {
            cla claVar = this.Q;
            claVar.getClass();
            if (!((cri) claVar.b).i(wo4Var) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                return ch7.l(str) ? s98.b(1, 0, 0, 0) : s98.b(0, 0, 0, 0);
            }
        }
        return s98.b(wo4Var.X == 0 ? 4 : 2, 0, 0, 0);
    }

    public final void K() {
        boolean z = Objects.equals(this.d0.t, "application/cea-608") || Objects.equals(this.d0.t, "application/x-mp4-cea-608") || Objects.equals(this.d0.t, "application/cea-708");
        String str = this.d0.t;
        if (z) {
            return;
        }
        fce.b(nbi.a("Legacy decoding is disabled, can't handle %s samples (expected %s).", str, "application/x-media3-cues"));
    }

    public final void L() {
        sn4 sn4Var = xp5.b;
        t33 t33Var = new t33(N(this.e0), da9.e);
        Handler handler = this.Y;
        if (handler != null) {
            handler.obtainMessage(1, t33Var).sendToTarget();
        } else {
            P(t33Var);
        }
    }

    public final long M() {
        if (this.X == -1) {
            return Long.MAX_VALUE;
        }
        this.V.getClass();
        if (this.X >= this.V.T()) {
            return Long.MAX_VALUE;
        }
        return this.V.v(this.X);
    }

    public final long N(long j) {
        d7i.q(j != -9223372036854775807L);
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
        dcb ve3Var;
        char c = 1;
        this.R = true;
        wo4 wo4Var = this.d0;
        wo4Var.getClass();
        cri criVar = (cri) this.Q.b;
        String str = wo4Var.t;
        int i = wo4Var.T;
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
                    ve3Var = new re1(str, i);
                    break;
                case 2:
                    ve3Var = new ve1(i, wo4Var.w);
                    break;
            }
            this.T = ve3Var;
            ve3Var.a(this.x);
        }
        if (!criVar.i(wo4Var)) {
            ld6.l(b50.i("Attempted to create decoder for unsupported MIME type: ", str));
            return;
        }
        mcb r = criVar.r(wo4Var);
        ve3Var = new ve3(r.getClass().getSimpleName().concat("Decoder"), r);
        this.T = ve3Var;
        ve3Var.a(this.x);
    }

    public final void P(t33 t33Var) {
        da9 da9Var = t33Var.a;
        g64 g64Var = this.Z;
        g64Var.a.m.e(27, new ur3(da9Var, (byte) 16));
        m64 m64Var = g64Var.a;
        m64Var.e0 = t33Var;
        m64Var.m.e(27, new ur3(t33Var, (byte) 13));
    }

    public final void Q() {
        this.U = null;
        this.X = -1;
        jcb jcbVar = this.V;
        if (jcbVar != null) {
            jcbVar.release();
            this.V = null;
        }
        jcb jcbVar2 = this.W;
        if (jcbVar2 != null) {
            jcbVar2.release();
            this.W = null;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            P((t33) message.obj);
            return true;
        }
        fce.a();
        return false;
    }

    @Override // ni0
    public final String j() {
        return "TextRenderer";
    }

    @Override // ni0
    public final boolean l() {
        return this.c0;
    }

    @Override // ni0
    public final boolean m() {
        wo4 wo4Var = this.d0;
        if (wo4Var != null) {
            if (Objects.equals(wo4Var.t, "application/x-media3-cues")) {
                u33 u33Var = this.P;
                u33Var.getClass();
                if (u33Var.a(this.e0) == Long.MIN_VALUE) {
                    try {
                        ss9 ss9Var = this.r;
                        ss9Var.getClass();
                        ss9Var.e();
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
                    jcb jcbVar = this.V;
                    long j = this.e0;
                    if (jcbVar == null || jcbVar.T() <= 0 || jcbVar.v(jcbVar.T() - 1) <= j) {
                        jcb jcbVar2 = this.W;
                        long j2 = this.e0;
                        if ((jcbVar2 == null || jcbVar2.T() <= 0 || jcbVar2.v(jcbVar2.T() - 1) <= j2) && this.U != null) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    @Override // ni0
    public final void o() {
        this.d0 = null;
        this.f0 = -9223372036854775807L;
        L();
        this.e0 = -9223372036854775807L;
        if (this.T != null) {
            Q();
            dcb dcbVar = this.T;
            dcbVar.getClass();
            dcbVar.release();
            this.T = null;
            this.S = (byte) 0;
        }
    }

    @Override // ni0
    public final void q(long j, boolean z, boolean z2) {
        this.e0 = j;
        u33 u33Var = this.P;
        if (u33Var != null) {
            u33Var.clear();
        }
        L();
        this.b0 = false;
        this.c0 = false;
        this.f0 = -9223372036854775807L;
        wo4 wo4Var = this.d0;
        if (wo4Var == null || Objects.equals(wo4Var.t, "application/x-media3-cues")) {
            return;
        }
        if (this.S == 0) {
            Q();
            dcb dcbVar = this.T;
            dcbVar.getClass();
            dcbVar.flush();
            dcbVar.a(this.x);
            return;
        }
        Q();
        dcb dcbVar2 = this.T;
        dcbVar2.getClass();
        dcbVar2.release();
        this.T = null;
        this.S = (byte) 0;
        O();
    }

    @Override // ni0
    public final void y(wo4[] wo4VarArr, long j, long j2, c17 c17Var) {
        wo4 wo4Var = wo4VarArr[0];
        this.d0 = wo4Var;
        if (Objects.equals(wo4Var.t, "application/x-media3-cues")) {
            this.P = this.d0.U == 1 ? new e47() : new dh2((byte) 2);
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
