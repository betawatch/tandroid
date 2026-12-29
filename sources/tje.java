// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import j$.util.Objects;
import java.io.IOException;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class tje extends ui0 implements Handler.Callback {
    public final fm5 N;
    public final xb3 O;
    public m63 P;
    public final q8b Q;
    public boolean R;
    public byte S;
    public wob T;
    public bpb U;
    public cpb V;
    public cpb W;
    public int X;
    public final Handler Y;
    public final z94 Z;
    public final ey3 a0;
    public boolean b0;
    public boolean c0;
    public et4 d0;
    public long e0;
    public long f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tje(z94 z94Var, Looper looper) {
        super(3);
        Handler handler;
        q8b q8bVar = yob.D;
        this.Z = z94Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = lbf.a;
            handler = new Handler(looper, this);
        }
        this.Y = handler;
        this.Q = q8bVar;
        this.N = new fm5((byte) 17);
        this.O = new xb3(1, 0);
        this.a0 = new ey3((byte) 9, false);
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
        r10 = new n63(r11, r5.getLong("d"), w41.b(new h51((byte) 1), r6));
        r0.clear();
        r9 = r22.P.j(r10, r23);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0075, code lost:
    
        if (r13 >= (r5 - 1000000)) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0063, code lost:
    
        if (r8 == (-3)) goto L26;
     */
    @Override // ui0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(long j, long j2) {
        boolean z;
        boolean z2;
        long j3;
        xb3 xb3Var;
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
        et4 et4Var = this.d0;
        et4Var.getClass();
        boolean equals = Objects.equals(et4Var.t, "application/x-media3-cues");
        Handler handler = this.Y;
        int i = 5;
        boolean z3 = false;
        ey3 ey3Var = this.a0;
        if (equals) {
            this.P.getClass();
            if (!this.b0 && ((A = A(ey3Var, (xb3Var = this.O), 5)) != -3 || xb3Var.isEndOfStream())) {
                if (A == -4) {
                    if (!xb3Var.isEndOfStream()) {
                    }
                    long j5 = this.L;
                    long j6 = j - this.w;
                    if (j5 != -9223372036854775807L) {
                    }
                }
            }
            long f = this.P.f(this.e0);
            if (f == Long.MIN_VALUE && this.b0 && !z3) {
                this.c0 = true;
            }
            if (f != Long.MIN_VALUE && f <= j) {
                z3 = true;
            }
            if (z3) {
                fv5 C = this.P.C(j);
                long T = this.P.T(j);
                l63 l63Var = new l63(N(T), C);
                if (handler != null) {
                    handler.obtainMessage(1, l63Var).sendToTarget();
                } else {
                    P(l63Var);
                }
                this.P.m0(T);
            }
            this.e0 = j;
            return;
        }
        K();
        this.e0 = j;
        if (this.W == null) {
            wob wobVar = this.T;
            wobVar.getClass();
            wobVar.b(j);
            try {
                wob wobVar2 = this.T;
                wobVar2.getClass();
                this.W = (cpb) wobVar2.c();
            } catch (xob e) {
                tgg.e("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.d0, e);
                L();
                Q();
                wob wobVar3 = this.T;
                wobVar3.getClass();
                wobVar3.release();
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
            cpb cpbVar = this.W;
            if (cpbVar != null) {
                if (cpbVar.isEndOfStream()) {
                    if (!z && M() == Long.MAX_VALUE) {
                        if (this.S == 2) {
                            Q();
                            wob wobVar4 = this.T;
                            wobVar4.getClass();
                            wobVar4.release();
                            this.T = null;
                            this.S = (byte) 0;
                            O();
                        } else {
                            Q();
                            this.c0 = true;
                        }
                    }
                } else if (cpbVar.timeUs <= j) {
                    cpb cpbVar2 = this.V;
                    if (cpbVar2 != null) {
                        cpbVar2.release();
                    }
                    this.X = cpbVar.g(j);
                    this.V = cpbVar;
                    this.W = null;
                    z = true;
                }
            }
            if (z) {
                this.V.getClass();
                int g = this.V.g(j);
                if (g == 0 || this.V.o0() == 0) {
                    j3 = this.V.timeUs;
                } else {
                    cpb cpbVar3 = this.V;
                    j3 = g == -1 ? cpbVar3.G(cpbVar3.o0() - 1) : cpbVar3.G(g - 1);
                }
                l63 l63Var2 = new l63(N(j3), this.V.V(j));
                if (handler != null) {
                    handler.obtainMessage(1, l63Var2).sendToTarget();
                } else {
                    P(l63Var2);
                }
            }
            if (this.S != 2) {
                while (!this.b0) {
                    try {
                        bpb bpbVar = this.U;
                        if (bpbVar == null) {
                            wob wobVar5 = this.T;
                            wobVar5.getClass();
                            bpbVar = (bpb) wobVar5.d();
                            if (bpbVar == null) {
                                return;
                            } else {
                                this.U = bpbVar;
                            }
                        }
                        if (this.S == 1) {
                            bpbVar.setFlags(4);
                            wob wobVar6 = this.T;
                            wobVar6.getClass();
                            wobVar6.e(bpbVar);
                            this.U = null;
                            this.S = (byte) 2;
                            return;
                        }
                        int A2 = A(ey3Var, bpbVar, i);
                        if (A2 == -3 && !bpbVar.isEndOfStream()) {
                            return;
                        }
                        if (A2 == -4) {
                            if (!bpbVar.isEndOfStream()) {
                                if (j < bpbVar.e - 1000000) {
                                    return;
                                }
                            }
                            long j7 = this.L;
                            long j8 = j - this.w;
                            if (j7 == -9223372036854775807L || j8 < j7 - 1000000) {
                                return;
                            }
                        }
                        int A3 = A(ey3Var, bpbVar, 0);
                        if (A3 == -4) {
                            if (bpbVar.isEndOfStream()) {
                                this.b0 = true;
                                this.R = false;
                                z2 = false;
                            } else {
                                et4 et4Var2 = (et4) ey3Var.c;
                                if (et4Var2 == null) {
                                    return;
                                }
                                bpbVar.r = et4Var2.y;
                                bpbVar.c();
                                z2 = this.R & (!bpbVar.isKeyFrame());
                                this.R = z2;
                            }
                            if (!z2) {
                                wob wobVar7 = this.T;
                                wobVar7.getClass();
                                wobVar7.e(bpbVar);
                                this.U = null;
                            }
                        } else if (A3 == -3) {
                            return;
                        }
                        i = 5;
                    } catch (xob e2) {
                        tgg.e("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.d0, e2);
                        L();
                        Q();
                        wob wobVar8 = this.T;
                        wobVar8.getClass();
                        wobVar8.release();
                        this.T = null;
                        this.S = (byte) 0;
                        O();
                        return;
                    }
                }
            }
        }
    }

    @Override // ui0
    public final int G(et4 et4Var) {
        boolean equals = Objects.equals(et4Var.t, "application/x-media3-cues");
        String str = et4Var.t;
        if (!equals) {
            q8b q8bVar = this.Q;
            q8bVar.getClass();
            if (!((yji) q8bVar.b).h(et4Var) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                return xn7.l(str) ? y69.b(1, 0, 0, 0) : y69.b(0, 0, 0, 0);
            }
        }
        return y69.b(et4Var.X == 0 ? 4 : 2, 0, 0, 0);
    }

    public final void K() {
        boolean z = Objects.equals(this.d0.t, "application/cea-608") || Objects.equals(this.d0.t, "application/x-mp4-cea-608") || Objects.equals(this.d0.t, "application/cea-708");
        String str = this.d0.t;
        if (z) {
            return;
        }
        rfe.b(q1i.a("Legacy decoding is disabled, can't handle %s samples (expected %s).", str, "application/x-media3-cues"));
    }

    public final void L() {
        yr4 yr4Var = fv5.b;
        l63 l63Var = new l63(N(this.e0), gj9.e);
        Handler handler = this.Y;
        if (handler != null) {
            handler.obtainMessage(1, l63Var).sendToTarget();
        } else {
            P(l63Var);
        }
    }

    public final long M() {
        if (this.X == -1) {
            return Long.MAX_VALUE;
        }
        this.V.getClass();
        if (this.X >= this.V.o0()) {
            return Long.MAX_VALUE;
        }
        return this.V.G(this.X);
    }

    public final long N(long j) {
        wyh.q(j != -9223372036854775807L);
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
        wob ph3Var;
        char c = 1;
        this.R = true;
        et4 et4Var = this.d0;
        et4Var.getClass();
        yji yjiVar = (yji) this.Q.b;
        String str = et4Var.t;
        int i = et4Var.T;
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
                    ph3Var = new mf1(str, i);
                    break;
                case 2:
                    ph3Var = new qf1(i, et4Var.w);
                    break;
            }
            this.T = ph3Var;
            ph3Var.a(this.x);
        }
        if (!yjiVar.h(et4Var)) {
            ej6.j(h50.i("Attempted to create decoder for unsupported MIME type: ", str));
            return;
        }
        fpb m = yjiVar.m(et4Var);
        ph3Var = new ph3(m.getClass().getSimpleName().concat("Decoder"), m);
        this.T = ph3Var;
        ph3Var.a(this.x);
    }

    public final void P(l63 l63Var) {
        gj9 gj9Var = l63Var.a;
        z94 z94Var = this.Z;
        z94Var.a.m.e(27, new uu3(gj9Var, (byte) 16));
        fa4 fa4Var = z94Var.a;
        fa4Var.e0 = l63Var;
        fa4Var.m.e(27, new uu3(l63Var, (byte) 13));
    }

    public final void Q() {
        this.U = null;
        this.X = -1;
        cpb cpbVar = this.V;
        if (cpbVar != null) {
            cpbVar.release();
            this.V = null;
        }
        cpb cpbVar2 = this.W;
        if (cpbVar2 != null) {
            cpbVar2.release();
            this.W = null;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            P((l63) message.obj);
            return true;
        }
        rfe.a();
        return false;
    }

    @Override // ui0
    public final String i() {
        return "TextRenderer";
    }

    @Override // ui0
    public final boolean l() {
        return this.c0;
    }

    @Override // ui0
    public final boolean m() {
        et4 et4Var = this.d0;
        if (et4Var != null) {
            if (Objects.equals(et4Var.t, "application/x-media3-cues")) {
                m63 m63Var = this.P;
                m63Var.getClass();
                if (m63Var.f(this.e0) == Long.MIN_VALUE) {
                    try {
                        y2a y2aVar = this.r;
                        y2aVar.getClass();
                        y2aVar.e();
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
                    cpb cpbVar = this.V;
                    long j = this.e0;
                    if (cpbVar == null || cpbVar.o0() <= 0 || cpbVar.G(cpbVar.o0() - 1) <= j) {
                        cpb cpbVar2 = this.W;
                        long j2 = this.e0;
                        if ((cpbVar2 == null || cpbVar2.o0() <= 0 || cpbVar2.G(cpbVar2.o0() - 1) <= j2) && this.U != null) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    @Override // ui0
    public final void p() {
        this.d0 = null;
        this.f0 = -9223372036854775807L;
        L();
        this.e0 = -9223372036854775807L;
        if (this.T != null) {
            Q();
            wob wobVar = this.T;
            wobVar.getClass();
            wobVar.release();
            this.T = null;
            this.S = (byte) 0;
        }
    }

    @Override // ui0
    public final void r(long j, boolean z, boolean z2) {
        this.e0 = j;
        m63 m63Var = this.P;
        if (m63Var != null) {
            m63Var.clear();
        }
        L();
        this.b0 = false;
        this.c0 = false;
        this.f0 = -9223372036854775807L;
        et4 et4Var = this.d0;
        if (et4Var == null || Objects.equals(et4Var.t, "application/x-media3-cues")) {
            return;
        }
        if (this.S == 0) {
            Q();
            wob wobVar = this.T;
            wobVar.getClass();
            wobVar.flush();
            wobVar.a(this.x);
            return;
        }
        Q();
        wob wobVar2 = this.T;
        wobVar2.getClass();
        wobVar2.release();
        this.T = null;
        this.S = (byte) 0;
        O();
    }

    @Override // ui0
    public final void y(et4[] et4VarArr, long j, long j2, h77 h77Var) {
        et4 et4Var = et4VarArr[0];
        this.d0 = et4Var;
        if (Objects.equals(et4Var.t, "application/x-media3-cues")) {
            this.P = this.d0.U == 1 ? new oa7() : new h39();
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
