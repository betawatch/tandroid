// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import j$.util.Objects;
import java.io.IOException;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class urb extends th0 implements Handler.Callback {
    public final qaf K;
    public final sb3 L;
    public o63 M;
    public final yt8 N;
    public boolean O;
    public byte P;
    public fkb Q;
    public kkb R;
    public lkb S;
    public lkb T;
    public int U;
    public final Handler V;
    public final p84 W;
    public final em4 X;
    public boolean Y;
    public boolean Z;
    public er4 a0;
    public long b0;
    public long c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public urb(p84 p84Var, Looper looper) {
        super(3);
        Handler handler;
        yt8 yt8Var = hkb.A;
        byte b = 3;
        this.W = p84Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = hic.a;
            handler = new Handler(looper, this);
        }
        this.V = handler;
        this.N = yt8Var;
        this.K = new qaf((byte) 16);
        this.L = new sb3(1, 0);
        this.X = new em4(b, false);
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
    
        r0.e();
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
        r10 = new p63(r11, r5.getLong("d"), d41.b(new o41((byte) 1), r6));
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
        sb3 sb3Var;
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
        er4 er4Var = this.a0;
        er4Var.getClass();
        boolean equals = Objects.equals(er4Var.t, "application/x-media3-cues");
        Handler handler = this.V;
        int i = 5;
        boolean z3 = false;
        em4 em4Var = this.X;
        if (equals) {
            this.M.getClass();
            if (!this.Y && ((A = A(em4Var, (sb3Var = this.L), 5)) != -3 || sb3Var.isEndOfStream())) {
                if (A == -4) {
                    if (!sb3Var.isEndOfStream()) {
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
                ks5 c = this.M.c(j);
                long d = this.M.d(j);
                n63 n63Var = new n63(N(d), c);
                if (handler != null) {
                    handler.obtainMessage(1, n63Var).sendToTarget();
                } else {
                    P(n63Var);
                }
                this.M.e(d);
            }
            this.b0 = j;
            return;
        }
        K();
        this.b0 = j;
        if (this.T == null) {
            fkb fkbVar = this.Q;
            fkbVar.getClass();
            fkbVar.b(j);
            try {
                fkb fkbVar2 = this.Q;
                fkbVar2.getClass();
                this.T = (lkb) fkbVar2.c();
            } catch (gkb e) {
                amd.d("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.a0, e);
                L();
                Q();
                fkb fkbVar3 = this.Q;
                fkbVar3.getClass();
                fkbVar3.release();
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
            lkb lkbVar = this.T;
            if (lkbVar != null) {
                if (lkbVar.isEndOfStream()) {
                    if (!z && M() == Long.MAX_VALUE) {
                        if (this.P == 2) {
                            Q();
                            fkb fkbVar4 = this.Q;
                            fkbVar4.getClass();
                            fkbVar4.release();
                            this.Q = null;
                            this.P = (byte) 0;
                            O();
                        } else {
                            Q();
                            this.Z = true;
                        }
                    }
                } else if (lkbVar.timeUs <= j) {
                    lkb lkbVar2 = this.S;
                    if (lkbVar2 != null) {
                        lkbVar2.release();
                    }
                    this.U = lkbVar.a(j);
                    this.S = lkbVar;
                    this.T = null;
                    z = true;
                }
            }
            if (z) {
                this.S.getClass();
                int a2 = this.S.a(j);
                if (a2 == 0 || this.S.g() == 0) {
                    j3 = this.S.timeUs;
                } else {
                    lkb lkbVar3 = this.S;
                    j3 = a2 == -1 ? lkbVar3.d(lkbVar3.g() - 1) : lkbVar3.d(a2 - 1);
                }
                n63 n63Var2 = new n63(N(j3), this.S.f(j));
                if (handler != null) {
                    handler.obtainMessage(1, n63Var2).sendToTarget();
                } else {
                    P(n63Var2);
                }
            }
            if (this.P != 2) {
                while (!this.Y) {
                    try {
                        kkb kkbVar = this.R;
                        if (kkbVar == null) {
                            fkb fkbVar5 = this.Q;
                            fkbVar5.getClass();
                            kkbVar = (kkb) fkbVar5.d();
                            if (kkbVar == null) {
                                return;
                            } else {
                                this.R = kkbVar;
                            }
                        }
                        if (this.P == 1) {
                            kkbVar.setFlags(4);
                            fkb fkbVar6 = this.Q;
                            fkbVar6.getClass();
                            fkbVar6.e(kkbVar);
                            this.R = null;
                            this.P = (byte) 2;
                            return;
                        }
                        int A2 = A(em4Var, kkbVar, i);
                        if (A2 == -3 && !kkbVar.isEndOfStream()) {
                            return;
                        }
                        if (A2 == -4) {
                            if (!kkbVar.isEndOfStream()) {
                                if (j < kkbVar.e - 1000000) {
                                    return;
                                }
                            }
                            long j7 = this.I;
                            long j8 = j - this.w;
                            if (j7 == -9223372036854775807L || j8 < j7 - 1000000) {
                                return;
                            }
                        }
                        int A3 = A(em4Var, kkbVar, 0);
                        if (A3 == -4) {
                            if (kkbVar.isEndOfStream()) {
                                this.Y = true;
                                this.O = false;
                                z2 = false;
                            } else {
                                er4 er4Var2 = (er4) em4Var.c;
                                if (er4Var2 == null) {
                                    return;
                                }
                                kkbVar.r = er4Var2.y;
                                kkbVar.e();
                                z2 = this.O & (!kkbVar.isKeyFrame());
                                this.O = z2;
                            }
                            if (!z2) {
                                fkb fkbVar7 = this.Q;
                                fkbVar7.getClass();
                                fkbVar7.e(kkbVar);
                                this.R = null;
                            }
                        } else if (A3 == -3) {
                            return;
                        }
                        i = 5;
                    } catch (gkb e2) {
                        amd.d("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.a0, e2);
                        L();
                        Q();
                        fkb fkbVar8 = this.Q;
                        fkbVar8.getClass();
                        fkbVar8.release();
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
    public final int G(er4 er4Var) {
        boolean equals = Objects.equals(er4Var.t, "application/x-media3-cues");
        String str = er4Var.t;
        if (!equals) {
            yt8 yt8Var = this.N;
            yt8Var.getClass();
            if (!((lpf) yt8Var.b).k(er4Var) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                return jk7.l(str) ? x07.a(1, 0, 0, 0) : x07.a(0, 0, 0, 0);
            }
        }
        return x07.a(er4Var.X == 0 ? 4 : 2, 0, 0, 0);
    }

    public final void K() {
        boolean z = Objects.equals(this.a0.t, "application/cea-608") || Objects.equals(this.a0.t, "application/x-mp4-cea-608") || Objects.equals(this.a0.t, "application/cea-708");
        String str = this.a0.t;
        if (z) {
            return;
        }
        knb.g(a6f.a("Legacy decoding is disabled, can't handle %s samples (expected %s).", str, "application/x-media3-cues"));
    }

    public final void L() {
        is5 is5Var = ks5.b;
        n63 n63Var = new n63(N(this.b0), te9.e);
        Handler handler = this.V;
        if (handler != null) {
            handler.obtainMessage(1, n63Var).sendToTarget();
        } else {
            P(n63Var);
        }
    }

    public final long M() {
        if (this.U == -1) {
            return Long.MAX_VALUE;
        }
        this.S.getClass();
        if (this.U >= this.S.g()) {
            return Long.MAX_VALUE;
        }
        return this.S.d(this.U);
    }

    public final long N(long j) {
        v2f.p(j != -9223372036854775807L);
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
        fkb eg3Var;
        char c = 1;
        this.O = true;
        er4 er4Var = this.a0;
        er4Var.getClass();
        lpf lpfVar = (lpf) this.N.b;
        String str = er4Var.t;
        int i = er4Var.T;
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
                    eg3Var = new xe1(str, i);
                    break;
                case 2:
                    eg3Var = new bf1(i, er4Var.w);
                    break;
            }
            this.Q = eg3Var;
            eg3Var.a(this.x);
        }
        if (!lpfVar.k(er4Var)) {
            pf6.i(a10.i("Attempted to create decoder for unsupported MIME type: ", str));
            return;
        }
        okb w = lpfVar.w(er4Var);
        eg3Var = new eg3(w.getClass().getSimpleName().concat("Decoder"), w);
        this.Q = eg3Var;
        eg3Var.a(this.x);
    }

    public final void P(n63 n63Var) {
        te9 te9Var = n63Var.a;
        p84 p84Var = this.W;
        p84Var.a.m.e(27, new jw3(te9Var, (byte) 14));
        u84 u84Var = p84Var.a;
        u84Var.e0 = n63Var;
        u84Var.m.e(27, new jw3(n63Var, (byte) 11));
    }

    public final void Q() {
        this.R = null;
        this.U = -1;
        lkb lkbVar = this.S;
        if (lkbVar != null) {
            lkbVar.release();
            this.S = null;
        }
        lkb lkbVar2 = this.T;
        if (lkbVar2 != null) {
            lkbVar2.release();
            this.T = null;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            P((n63) message.obj);
            return true;
        }
        knb.c();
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
        er4 er4Var = this.a0;
        if (er4Var != null) {
            if (Objects.equals(er4Var.t, "application/x-media3-cues")) {
                o63 o63Var = this.M;
                o63Var.getClass();
                if (o63Var.a(this.b0) == Long.MIN_VALUE) {
                    try {
                        ky9 ky9Var = this.r;
                        ky9Var.getClass();
                        ky9Var.g();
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
                    lkb lkbVar = this.S;
                    long j = this.b0;
                    if (lkbVar == null || lkbVar.g() <= 0 || lkbVar.d(lkbVar.g() - 1) <= j) {
                        lkb lkbVar2 = this.T;
                        long j2 = this.b0;
                        if ((lkbVar2 == null || lkbVar2.g() <= 0 || lkbVar2.d(lkbVar2.g() - 1) <= j2) && this.R != null) {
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
            fkb fkbVar = this.Q;
            fkbVar.getClass();
            fkbVar.release();
            this.Q = null;
            this.P = (byte) 0;
        }
    }

    @Override // th0
    public final void s(long j, boolean z, boolean z2) {
        this.b0 = j;
        o63 o63Var = this.M;
        if (o63Var != null) {
            o63Var.clear();
        }
        L();
        this.Y = false;
        this.Z = false;
        this.c0 = -9223372036854775807L;
        er4 er4Var = this.a0;
        if (er4Var == null || Objects.equals(er4Var.t, "application/x-media3-cues")) {
            return;
        }
        if (this.P == 0) {
            Q();
            fkb fkbVar = this.Q;
            fkbVar.getClass();
            fkbVar.flush();
            fkbVar.a(this.x);
            return;
        }
        Q();
        fkb fkbVar2 = this.Q;
        fkbVar2.getClass();
        fkbVar2.release();
        this.Q = null;
        this.P = (byte) 0;
        O();
    }

    @Override // th0
    public final void y(er4[] er4VarArr, long j, long j2, t37 t37Var) {
        er4 er4Var = er4VarArr[0];
        this.a0 = er4Var;
        if (Objects.equals(er4Var.t, "application/x-media3-cues")) {
            this.M = this.a0.U == 1 ? new d77() : new gj2((byte) 3);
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
