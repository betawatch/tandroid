// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import j$.util.Objects;
import java.io.IOException;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class f4c extends qi0 implements Handler.Callback {
    public final c5g N;
    public final xd3 O;
    public m83 P;
    public final kf8 Q;
    public boolean R;
    public byte S;
    public pwb T;
    public uwb U;
    public vwb V;
    public vwb W;
    public int X;
    public final Handler Y;
    public final pc4 Z;
    public final bb4 a0;
    public boolean b0;
    public boolean c0;
    public ew4 d0;
    public long e0;
    public long f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f4c(pc4 pc4Var, Looper looper) {
        super(3);
        Handler handler;
        kf8 kf8Var = rwb.D;
        this.Z = pc4Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = ovc.a;
            handler = new Handler(looper, this);
        }
        this.Y = handler;
        this.Q = kf8Var;
        this.N = new c5g((byte) 16);
        this.O = new xd3(1, 0);
        this.a0 = new bb4((byte) 6, false);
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
    
        r0.e();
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
        r10 = new n83(r11, r5.getLong("d"), e51.b(new p51((byte) 1), r6));
        r0.clear();
        r9 = r22.P.b(r10, r23);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0075, code lost:
    
        if (r13 >= (r5 - 1000000)) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0063, code lost:
    
        if (r8 == (-3)) goto L26;
     */
    @Override // qi0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(long j, long j2) {
        boolean z;
        boolean z2;
        long j3;
        xd3 xd3Var;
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
        ew4 ew4Var = this.d0;
        ew4Var.getClass();
        boolean equals = Objects.equals(ew4Var.t, "application/x-media3-cues");
        Handler handler = this.Y;
        int i = 5;
        boolean z3 = false;
        bb4 bb4Var = this.a0;
        if (equals) {
            this.P.getClass();
            if (!this.b0 && ((A = A(bb4Var, (xd3Var = this.O), 5)) != -3 || xd3Var.isEndOfStream())) {
                if (A == -4) {
                    if (!xd3Var.isEndOfStream()) {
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
                uz5 c = this.P.c(j);
                long d = this.P.d(j);
                l83 l83Var = new l83(N(d), c);
                if (handler != null) {
                    handler.obtainMessage(1, l83Var).sendToTarget();
                } else {
                    P(l83Var);
                }
                this.P.e(d);
            }
            this.e0 = j;
            return;
        }
        K();
        this.e0 = j;
        if (this.W == null) {
            pwb pwbVar = this.T;
            pwbVar.getClass();
            pwbVar.b(j);
            try {
                pwb pwbVar2 = this.T;
                pwbVar2.getClass();
                this.W = (vwb) pwbVar2.c();
            } catch (qwb e) {
                v0e.e("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.d0, e);
                L();
                Q();
                pwb pwbVar3 = this.T;
                pwbVar3.getClass();
                pwbVar3.release();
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
            vwb vwbVar = this.W;
            if (vwbVar != null) {
                if (vwbVar.isEndOfStream()) {
                    if (!z && M() == Long.MAX_VALUE) {
                        if (this.S == 2) {
                            Q();
                            pwb pwbVar4 = this.T;
                            pwbVar4.getClass();
                            pwbVar4.release();
                            this.T = null;
                            this.S = (byte) 0;
                            O();
                        } else {
                            Q();
                            this.c0 = true;
                        }
                    }
                } else if (vwbVar.timeUs <= j) {
                    vwb vwbVar2 = this.V;
                    if (vwbVar2 != null) {
                        vwbVar2.release();
                    }
                    this.X = vwbVar.a(j);
                    this.V = vwbVar;
                    this.W = null;
                    z = true;
                }
            }
            if (z) {
                this.V.getClass();
                int a2 = this.V.a(j);
                if (a2 == 0 || this.V.l() == 0) {
                    j3 = this.V.timeUs;
                } else {
                    vwb vwbVar3 = this.V;
                    j3 = a2 == -1 ? vwbVar3.d(vwbVar3.l() - 1) : vwbVar3.d(a2 - 1);
                }
                l83 l83Var2 = new l83(N(j3), this.V.h(j));
                if (handler != null) {
                    handler.obtainMessage(1, l83Var2).sendToTarget();
                } else {
                    P(l83Var2);
                }
            }
            if (this.S != 2) {
                while (!this.b0) {
                    try {
                        uwb uwbVar = this.U;
                        if (uwbVar == null) {
                            pwb pwbVar5 = this.T;
                            pwbVar5.getClass();
                            uwbVar = (uwb) pwbVar5.d();
                            if (uwbVar == null) {
                                return;
                            } else {
                                this.U = uwbVar;
                            }
                        }
                        if (this.S == 1) {
                            uwbVar.setFlags(4);
                            pwb pwbVar6 = this.T;
                            pwbVar6.getClass();
                            pwbVar6.e(uwbVar);
                            this.U = null;
                            this.S = (byte) 2;
                            return;
                        }
                        int A2 = A(bb4Var, uwbVar, i);
                        if (A2 == -3 && !uwbVar.isEndOfStream()) {
                            return;
                        }
                        if (A2 == -4) {
                            if (!uwbVar.isEndOfStream()) {
                                if (j < uwbVar.e - 1000000) {
                                    return;
                                }
                            }
                            long j7 = this.L;
                            long j8 = j - this.w;
                            if (j7 == -9223372036854775807L || j8 < j7 - 1000000) {
                                return;
                            }
                        }
                        int A3 = A(bb4Var, uwbVar, 0);
                        if (A3 == -4) {
                            if (uwbVar.isEndOfStream()) {
                                this.b0 = true;
                                this.R = false;
                                z2 = false;
                            } else {
                                ew4 ew4Var2 = (ew4) bb4Var.c;
                                if (ew4Var2 == null) {
                                    return;
                                }
                                uwbVar.r = ew4Var2.y;
                                uwbVar.e();
                                z2 = this.R & (!uwbVar.isKeyFrame());
                                this.R = z2;
                            }
                            if (!z2) {
                                pwb pwbVar7 = this.T;
                                pwbVar7.getClass();
                                pwbVar7.e(uwbVar);
                                this.U = null;
                            }
                        } else if (A3 == -3) {
                            return;
                        }
                        i = 5;
                    } catch (qwb e2) {
                        v0e.e("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.d0, e2);
                        L();
                        Q();
                        pwb pwbVar8 = this.T;
                        pwbVar8.getClass();
                        pwbVar8.release();
                        this.T = null;
                        this.S = (byte) 0;
                        O();
                        return;
                    }
                }
            }
        }
    }

    @Override // qi0
    public final int G(ew4 ew4Var) {
        boolean equals = Objects.equals(ew4Var.t, "application/x-media3-cues");
        String str = ew4Var.t;
        if (!equals) {
            kf8 kf8Var = this.Q;
            kf8Var.getClass();
            if (!((jsf) kf8Var.b).s(ew4Var) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                return ns7.l(str) ? le9.c(1, 0, 0, 0) : le9.c(0, 0, 0, 0);
            }
        }
        return le9.c(ew4Var.X == 0 ? 4 : 2, 0, 0, 0);
    }

    public final void K() {
        boolean z = Objects.equals(this.d0.t, "application/cea-608") || Objects.equals(this.d0.t, "application/x-mp4-cea-608") || Objects.equals(this.d0.t, "application/cea-708");
        String str = this.d0.t;
        if (z) {
            return;
        }
        wzb.b(jlf.a("Legacy decoding is disabled, can't handle %s samples (expected %s).", str, "application/x-media3-cues"));
    }

    public final void L() {
        xu4 xu4Var = uz5.b;
        l83 l83Var = new l83(N(this.e0), hp9.e);
        Handler handler = this.Y;
        if (handler != null) {
            handler.obtainMessage(1, l83Var).sendToTarget();
        } else {
            P(l83Var);
        }
    }

    public final long M() {
        if (this.X == -1) {
            return Long.MAX_VALUE;
        }
        this.V.getClass();
        if (this.X >= this.V.l()) {
            return Long.MAX_VALUE;
        }
        return this.V.d(this.X);
    }

    public final long N(long j) {
        nif.q(j != -9223372036854775807L);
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
        pwb oj3Var;
        char c = 1;
        this.R = true;
        ew4 ew4Var = this.d0;
        ew4Var.getClass();
        jsf jsfVar = (jsf) this.Q.b;
        String str = ew4Var.t;
        int i = ew4Var.T;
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
                    oj3Var = new bg1(str, i);
                    break;
                case 2:
                    oj3Var = new fg1(i, ew4Var.w);
                    break;
            }
            this.T = oj3Var;
            oj3Var.a(this.x);
        }
        if (!jsfVar.s(ew4Var)) {
            nn6.k(y40.i("Attempted to create decoder for unsupported MIME type: ", str));
            return;
        }
        ywb M = jsfVar.M(ew4Var);
        oj3Var = new oj3(M.getClass().getSimpleName().concat("Decoder"), M);
        this.T = oj3Var;
        oj3Var.a(this.x);
    }

    public final void P(l83 l83Var) {
        hp9 hp9Var = l83Var.a;
        pc4 pc4Var = this.Z;
        pc4Var.a.m.e(27, new b04(hp9Var, (byte) 13));
        vc4 vc4Var = pc4Var.a;
        vc4Var.e0 = l83Var;
        vc4Var.m.e(27, new b04(l83Var, (byte) 10));
    }

    public final void Q() {
        this.U = null;
        this.X = -1;
        vwb vwbVar = this.V;
        if (vwbVar != null) {
            vwbVar.release();
            this.V = null;
        }
        vwb vwbVar2 = this.W;
        if (vwbVar2 != null) {
            vwbVar2.release();
            this.W = null;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            P((l83) message.obj);
            return true;
        }
        wzb.a();
        return false;
    }

    @Override // qi0
    public final String i() {
        return "TextRenderer";
    }

    @Override // qi0
    public final boolean l() {
        return this.c0;
    }

    @Override // qi0
    public final boolean m() {
        ew4 ew4Var = this.d0;
        if (ew4Var != null) {
            if (Objects.equals(ew4Var.t, "application/x-media3-cues")) {
                m83 m83Var = this.P;
                m83Var.getClass();
                if (m83Var.a(this.e0) == Long.MIN_VALUE) {
                    try {
                        o9a o9aVar = this.r;
                        o9aVar.getClass();
                        o9aVar.g();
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
                    vwb vwbVar = this.V;
                    long j = this.e0;
                    if (vwbVar == null || vwbVar.l() <= 0 || vwbVar.d(vwbVar.l() - 1) <= j) {
                        vwb vwbVar2 = this.W;
                        long j2 = this.e0;
                        if ((vwbVar2 == null || vwbVar2.l() <= 0 || vwbVar2.d(vwbVar2.l() - 1) <= j2) && this.U != null) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    @Override // qi0
    public final void o() {
        this.d0 = null;
        this.f0 = -9223372036854775807L;
        L();
        this.e0 = -9223372036854775807L;
        if (this.T != null) {
            Q();
            pwb pwbVar = this.T;
            pwbVar.getClass();
            pwbVar.release();
            this.T = null;
            this.S = (byte) 0;
        }
    }

    @Override // qi0
    public final void s(long j, boolean z, boolean z2) {
        this.e0 = j;
        m83 m83Var = this.P;
        if (m83Var != null) {
            m83Var.clear();
        }
        L();
        this.b0 = false;
        this.c0 = false;
        this.f0 = -9223372036854775807L;
        ew4 ew4Var = this.d0;
        if (ew4Var == null || Objects.equals(ew4Var.t, "application/x-media3-cues")) {
            return;
        }
        if (this.S == 0) {
            Q();
            pwb pwbVar = this.T;
            pwbVar.getClass();
            pwbVar.flush();
            pwbVar.a(this.x);
            return;
        }
        Q();
        pwb pwbVar2 = this.T;
        pwbVar2.getClass();
        pwbVar2.release();
        this.T = null;
        this.S = (byte) 0;
        O();
    }

    @Override // qi0
    public final void y(ew4[] ew4VarArr, long j, long j2, sb7 sb7Var) {
        ew4 ew4Var = ew4VarArr[0];
        this.d0 = ew4Var;
        if (Objects.equals(ew4Var.t, "application/x-media3-cues")) {
            this.P = this.d0.U == 1 ? new cf7() : new l49((byte) 1);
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
