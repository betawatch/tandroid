// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import j$.util.Objects;
import java.io.IOException;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class htb extends th0 implements Handler.Callback {
    public final fcf K;
    public final rb3 L;
    public n63 M;
    public final vp8 N;
    public boolean O;
    public byte P;
    public slb Q;
    public xlb R;
    public ylb S;
    public ylb T;
    public int U;
    public final Handler V;
    public final o84 W;
    public final nm4 X;
    public boolean Y;
    public boolean Z;
    public mr4 a0;
    public long b0;
    public long c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public htb(o84 o84Var, Looper looper) {
        super(3);
        Handler handler;
        vp8 vp8Var = ulb.A;
        byte b = 3;
        this.W = o84Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = wjc.a;
            handler = new Handler(looper, this);
        }
        this.V = handler;
        this.N = vp8Var;
        this.K = new fcf((byte) 16);
        this.L = new rb3(1, 0);
        this.X = new nm4(b, false);
        this.c0 = -9223372036854775807L;
        this.b0 = -9223372036854775807L;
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
    
        r22.Y = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0086, code lost:
    
        r0.c();
        r5 = r0.c;
        r5.getClass();
        r11 = r0.e;
        r6 = r5.array();
        r8 = r5.arrayOffset();
        r5 = r5.limit();
        r22.K.getClass();
        r10 = android.os.Parcel.obtain();
        r10.unmarshall(r6, r8, r5);
        r10.setDataPosition(0);
        r5 = r10.readBundle(android.os.Bundle.class.getClassLoader());
        r10.recycle();
        r6 = r5.getParcelableArrayList("c");
        r6.getClass();
        r10 = new o63(r11, r5.getLong("d"), d41.b(new o41((byte) 1), r6));
        r0.clear();
        r9 = r22.M.b(r10, r23);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0075, code lost:
    
        if (r13 >= (r5 - 1000000)) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0063, code lost:
    
        if (r8 == (-3)) goto L26;
     */
    @Override // th0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(long j, long j2) {
        boolean z;
        boolean z2;
        long j3;
        rb3 rb3Var;
        int A;
        if (this.E) {
            long j4 = this.c0;
            if (j4 != -9223372036854775807L && j >= j4) {
                Q();
                this.Z = true;
            }
        }
        if (this.Z) {
            return;
        }
        mr4 mr4Var = this.a0;
        mr4Var.getClass();
        boolean equals = Objects.equals(mr4Var.t, "application/x-media3-cues");
        Handler handler = this.V;
        int i = 5;
        boolean z3 = false;
        nm4 nm4Var = this.X;
        if (equals) {
            this.M.getClass();
            if (!this.Y && ((A = A(nm4Var, (rb3Var = this.L), 5)) != -3 || rb3Var.isEndOfStream())) {
                if (A == -4) {
                    if (!rb3Var.isEndOfStream()) {
                    }
                    long j5 = this.I;
                    long j6 = j - this.w;
                    if (j5 != -9223372036854775807L) {
                    }
                }
            }
            long a = this.M.a(this.b0);
            if (a == Long.MIN_VALUE && this.Y && !z3) {
                this.Z = true;
            }
            if (a != Long.MIN_VALUE && a <= j) {
                z3 = true;
            }
            if (z3) {
                rs5 c = this.M.c(j);
                long d = this.M.d(j);
                m63 m63Var = new m63(N(d), c);
                if (handler != null) {
                    handler.obtainMessage(1, m63Var).sendToTarget();
                } else {
                    P(m63Var);
                }
                this.M.e(d);
            }
            this.b0 = j;
            return;
        }
        K();
        this.b0 = j;
        if (this.T == null) {
            slb slbVar = this.Q;
            slbVar.getClass();
            slbVar.b(j);
            try {
                slb slbVar2 = this.Q;
                slbVar2.getClass();
                this.T = (ylb) slbVar2.c();
            } catch (tlb e) {
                qnd.d("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.a0, e);
                L();
                Q();
                slb slbVar3 = this.Q;
                slbVar3.getClass();
                slbVar3.release();
                this.Q = null;
                this.P = (byte) 0;
                O();
                return;
            }
        }
        if (this.n == 2) {
            if (this.S != null) {
                long M = M();
                z = false;
                while (M <= j) {
                    this.U++;
                    M = M();
                    z = true;
                }
            } else {
                z = false;
            }
            ylb ylbVar = this.T;
            if (ylbVar != null) {
                if (ylbVar.isEndOfStream()) {
                    if (!z && M() == Long.MAX_VALUE) {
                        if (this.P == 2) {
                            Q();
                            slb slbVar4 = this.Q;
                            slbVar4.getClass();
                            slbVar4.release();
                            this.Q = null;
                            this.P = (byte) 0;
                            O();
                        } else {
                            Q();
                            this.Z = true;
                        }
                    }
                } else if (ylbVar.timeUs <= j) {
                    ylb ylbVar2 = this.S;
                    if (ylbVar2 != null) {
                        ylbVar2.release();
                    }
                    this.U = ylbVar.h(j);
                    this.S = ylbVar;
                    this.T = null;
                    z = true;
                }
            }
            if (z) {
                this.S.getClass();
                int h = this.S.h(j);
                if (h == 0 || this.S.y() == 0) {
                    j3 = this.S.timeUs;
                } else {
                    ylb ylbVar3 = this.S;
                    j3 = h == -1 ? ylbVar3.k(ylbVar3.y() - 1) : ylbVar3.k(h - 1);
                }
                m63 m63Var2 = new m63(N(j3), this.S.p(j));
                if (handler != null) {
                    handler.obtainMessage(1, m63Var2).sendToTarget();
                } else {
                    P(m63Var2);
                }
            }
            if (this.P != 2) {
                while (!this.Y) {
                    try {
                        xlb xlbVar = this.R;
                        if (xlbVar == null) {
                            slb slbVar5 = this.Q;
                            slbVar5.getClass();
                            xlbVar = (xlb) slbVar5.d();
                            if (xlbVar == null) {
                                return;
                            } else {
                                this.R = xlbVar;
                            }
                        }
                        if (this.P == 1) {
                            xlbVar.setFlags(4);
                            slb slbVar6 = this.Q;
                            slbVar6.getClass();
                            slbVar6.e(xlbVar);
                            this.R = null;
                            this.P = (byte) 2;
                            return;
                        }
                        int A2 = A(nm4Var, xlbVar, i);
                        if (A2 == -3 && !xlbVar.isEndOfStream()) {
                            return;
                        }
                        if (A2 == -4) {
                            if (!xlbVar.isEndOfStream()) {
                                if (j < xlbVar.e - 1000000) {
                                    return;
                                }
                            }
                            long j7 = this.I;
                            long j8 = j - this.w;
                            if (j7 == -9223372036854775807L || j8 < j7 - 1000000) {
                                return;
                            }
                        }
                        int A3 = A(nm4Var, xlbVar, 0);
                        if (A3 == -4) {
                            if (xlbVar.isEndOfStream()) {
                                this.Y = true;
                                this.O = false;
                                z2 = false;
                            } else {
                                mr4 mr4Var2 = (mr4) nm4Var.c;
                                if (mr4Var2 == null) {
                                    return;
                                }
                                xlbVar.r = mr4Var2.y;
                                xlbVar.c();
                                z2 = this.O & (!xlbVar.isKeyFrame());
                                this.O = z2;
                            }
                            if (!z2) {
                                slb slbVar7 = this.Q;
                                slbVar7.getClass();
                                slbVar7.e(xlbVar);
                                this.R = null;
                            }
                        } else if (A3 == -3) {
                            return;
                        }
                        i = 5;
                    } catch (tlb e2) {
                        qnd.d("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.a0, e2);
                        L();
                        Q();
                        slb slbVar8 = this.Q;
                        slbVar8.getClass();
                        slbVar8.release();
                        this.Q = null;
                        this.P = (byte) 0;
                        O();
                        return;
                    }
                }
            }
        }
    }

    @Override // th0
    public final int G(mr4 mr4Var) {
        boolean equals = Objects.equals(mr4Var.t, "application/x-media3-cues");
        String str = mr4Var.t;
        if (!equals) {
            vp8 vp8Var = this.N;
            vp8Var.getClass();
            if (!((arf) vp8Var.b).i(mr4Var) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                return uk7.l(str) ? wx6.a(1, 0, 0, 0) : wx6.a(0, 0, 0, 0);
            }
        }
        return wx6.a(mr4Var.X == 0 ? 4 : 2, 0, 0, 0);
    }

    public final void K() {
        boolean z = Objects.equals(this.a0.t, "application/cea-608") || Objects.equals(this.a0.t, "application/x-mp4-cea-608") || Objects.equals(this.a0.t, "application/cea-708");
        String str = this.a0.t;
        if (z) {
            return;
        }
        xob.c(t7f.a("Legacy decoding is disabled, can't handle %s samples (expected %s).", str, "application/x-media3-cues"));
    }

    public final void L() {
        ps5 ps5Var = rs5.b;
        m63 m63Var = new m63(N(this.b0), yf9.e);
        Handler handler = this.V;
        if (handler != null) {
            handler.obtainMessage(1, m63Var).sendToTarget();
        } else {
            P(m63Var);
        }
    }

    public final long M() {
        if (this.U == -1) {
            return Long.MAX_VALUE;
        }
        this.S.getClass();
        if (this.U >= this.S.y()) {
            return Long.MAX_VALUE;
        }
        return this.S.k(this.U);
    }

    public final long N(long j) {
        q4f.p(j != -9223372036854775807L);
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
        slb dg3Var;
        char c = 1;
        this.O = true;
        mr4 mr4Var = this.a0;
        mr4Var.getClass();
        arf arfVar = (arf) this.N.b;
        String str = mr4Var.t;
        int i = mr4Var.T;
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
                    dg3Var = new xe1(str, i);
                    break;
                case 2:
                    dg3Var = new bf1(i, mr4Var.w);
                    break;
            }
            this.Q = dg3Var;
            dg3Var.a(this.x);
        }
        if (!arfVar.i(mr4Var)) {
            zf6.i(a10.i("Attempted to create decoder for unsupported MIME type: ", str));
            return;
        }
        bmb w = arfVar.w(mr4Var);
        dg3Var = new dg3(w.getClass().getSimpleName().concat("Decoder"), w);
        this.Q = dg3Var;
        dg3Var.a(this.x);
    }

    public final void P(m63 m63Var) {
        yf9 yf9Var = m63Var.a;
        o84 o84Var = this.W;
        o84Var.a.m.e(27, new kw3(yf9Var, (byte) 14));
        t84 t84Var = o84Var.a;
        t84Var.e0 = m63Var;
        t84Var.m.e(27, new kw3(m63Var, (byte) 11));
    }

    public final void Q() {
        this.R = null;
        this.U = -1;
        ylb ylbVar = this.S;
        if (ylbVar != null) {
            ylbVar.release();
            this.S = null;
        }
        ylb ylbVar2 = this.T;
        if (ylbVar2 != null) {
            ylbVar2.release();
            this.T = null;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            P((m63) message.obj);
            return true;
        }
        xob.b();
        return false;
    }

    @Override // th0
    public final String l() {
        return "TextRenderer";
    }

    @Override // th0
    public final boolean n() {
        return this.Z;
    }

    @Override // th0
    public final boolean o() {
        mr4 mr4Var = this.a0;
        if (mr4Var != null) {
            if (Objects.equals(mr4Var.t, "application/x-media3-cues")) {
                n63 n63Var = this.M;
                n63Var.getClass();
                if (n63Var.a(this.b0) == Long.MIN_VALUE) {
                    try {
                        rz9 rz9Var = this.r;
                        rz9Var.getClass();
                        rz9Var.g();
                        return true;
                    } catch (IOException unused) {
                        return false;
                    }
                }
            } else {
                if (this.Z) {
                    return false;
                }
                if (this.Y) {
                    ylb ylbVar = this.S;
                    long j = this.b0;
                    if (ylbVar == null || ylbVar.y() <= 0 || ylbVar.k(ylbVar.y() - 1) <= j) {
                        ylb ylbVar2 = this.T;
                        long j2 = this.b0;
                        if ((ylbVar2 == null || ylbVar2.y() <= 0 || ylbVar2.k(ylbVar2.y() - 1) <= j2) && this.R != null) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    @Override // th0
    public final void q() {
        this.a0 = null;
        this.c0 = -9223372036854775807L;
        L();
        this.b0 = -9223372036854775807L;
        if (this.Q != null) {
            Q();
            slb slbVar = this.Q;
            slbVar.getClass();
            slbVar.release();
            this.Q = null;
            this.P = (byte) 0;
        }
    }

    @Override // th0
    public final void s(long j, boolean z, boolean z2) {
        this.b0 = j;
        n63 n63Var = this.M;
        if (n63Var != null) {
            n63Var.clear();
        }
        L();
        this.Y = false;
        this.Z = false;
        this.c0 = -9223372036854775807L;
        mr4 mr4Var = this.a0;
        if (mr4Var == null || Objects.equals(mr4Var.t, "application/x-media3-cues")) {
            return;
        }
        if (this.P == 0) {
            Q();
            slb slbVar = this.Q;
            slbVar.getClass();
            slbVar.flush();
            slbVar.a(this.x);
            return;
        }
        Q();
        slb slbVar2 = this.Q;
        slbVar2.getClass();
        slbVar2.release();
        this.Q = null;
        this.P = (byte) 0;
        O();
    }

    @Override // th0
    public final void y(mr4[] mr4VarArr, long j, long j2, d47 d47Var) {
        mr4 mr4Var = mr4VarArr[0];
        this.a0 = mr4Var;
        if (Objects.equals(mr4Var.t, "application/x-media3-cues")) {
            this.M = this.a0.U == 1 ? new n77() : new k07((byte) 1);
            return;
        }
        K();
        if (this.Q != null) {
            this.P = (byte) 1;
        } else {
            O();
        }
    }
}
