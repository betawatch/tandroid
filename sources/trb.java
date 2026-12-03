// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import j$.util.Objects;
import java.io.IOException;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class trb extends sh0 implements Handler.Callback {
    public final qaf K;
    public final rb3 L;
    public n63 M;
    public final xt8 N;
    public boolean O;
    public byte P;
    public ekb Q;
    public jkb R;
    public kkb S;
    public kkb T;
    public int U;
    public final Handler V;
    public final o84 W;
    public final dm4 X;
    public boolean Y;
    public boolean Z;
    public cr4 a0;
    public long b0;
    public long c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public trb(o84 o84Var, Looper looper) {
        super(3);
        Handler handler;
        xt8 xt8Var = gkb.A;
        byte b = 3;
        this.W = o84Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = gic.a;
            handler = new Handler(looper, this);
        }
        this.V = handler;
        this.N = xt8Var;
        this.K = new qaf((byte) 16);
        this.L = new rb3(1, 0);
        this.X = new dm4(b, false);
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
        r10 = new o63(r11, r5.getLong("d"), c41.b(new n41((byte) 1), r6));
        r0.clear();
        r9 = r22.M.b(r10, r23);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0075, code lost:
    
        if (r13 >= (r5 - 1000000)) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0063, code lost:
    
        if (r8 == (-3)) goto L26;
     */
    @Override // sh0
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
        cr4 cr4Var = this.a0;
        cr4Var.getClass();
        boolean equals = Objects.equals(cr4Var.t, "application/x-media3-cues");
        Handler handler = this.V;
        int i = 5;
        boolean z3 = false;
        dm4 dm4Var = this.X;
        if (equals) {
            this.M.getClass();
            if (!this.Y && ((A = A(dm4Var, (rb3Var = this.L), 5)) != -3 || rb3Var.isEndOfStream())) {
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
                is5 c = this.M.c(j);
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
            ekb ekbVar = this.Q;
            ekbVar.getClass();
            ekbVar.b(j);
            try {
                ekb ekbVar2 = this.Q;
                ekbVar2.getClass();
                this.T = (kkb) ekbVar2.c();
            } catch (fkb e) {
                amd.d("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.a0, e);
                L();
                Q();
                ekb ekbVar3 = this.Q;
                ekbVar3.getClass();
                ekbVar3.release();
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
            kkb kkbVar = this.T;
            if (kkbVar != null) {
                if (kkbVar.isEndOfStream()) {
                    if (!z && M() == Long.MAX_VALUE) {
                        if (this.P == 2) {
                            Q();
                            ekb ekbVar4 = this.Q;
                            ekbVar4.getClass();
                            ekbVar4.release();
                            this.Q = null;
                            this.P = (byte) 0;
                            O();
                        } else {
                            Q();
                            this.Z = true;
                        }
                    }
                } else if (kkbVar.timeUs <= j) {
                    kkb kkbVar2 = this.S;
                    if (kkbVar2 != null) {
                        kkbVar2.release();
                    }
                    this.U = kkbVar.a(j);
                    this.S = kkbVar;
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
                    kkb kkbVar3 = this.S;
                    j3 = a2 == -1 ? kkbVar3.d(kkbVar3.g() - 1) : kkbVar3.d(a2 - 1);
                }
                m63 m63Var2 = new m63(N(j3), this.S.f(j));
                if (handler != null) {
                    handler.obtainMessage(1, m63Var2).sendToTarget();
                } else {
                    P(m63Var2);
                }
            }
            if (this.P != 2) {
                while (!this.Y) {
                    try {
                        jkb jkbVar = this.R;
                        if (jkbVar == null) {
                            ekb ekbVar5 = this.Q;
                            ekbVar5.getClass();
                            jkbVar = (jkb) ekbVar5.d();
                            if (jkbVar == null) {
                                return;
                            } else {
                                this.R = jkbVar;
                            }
                        }
                        if (this.P == 1) {
                            jkbVar.setFlags(4);
                            ekb ekbVar6 = this.Q;
                            ekbVar6.getClass();
                            ekbVar6.e(jkbVar);
                            this.R = null;
                            this.P = (byte) 2;
                            return;
                        }
                        int A2 = A(dm4Var, jkbVar, i);
                        if (A2 == -3 && !jkbVar.isEndOfStream()) {
                            return;
                        }
                        if (A2 == -4) {
                            if (!jkbVar.isEndOfStream()) {
                                if (j < jkbVar.e - 1000000) {
                                    return;
                                }
                            }
                            long j7 = this.I;
                            long j8 = j - this.w;
                            if (j7 == -9223372036854775807L || j8 < j7 - 1000000) {
                                return;
                            }
                        }
                        int A3 = A(dm4Var, jkbVar, 0);
                        if (A3 == -4) {
                            if (jkbVar.isEndOfStream()) {
                                this.Y = true;
                                this.O = false;
                                z2 = false;
                            } else {
                                cr4 cr4Var2 = (cr4) dm4Var.c;
                                if (cr4Var2 == null) {
                                    return;
                                }
                                jkbVar.r = cr4Var2.y;
                                jkbVar.e();
                                z2 = this.O & (!jkbVar.isKeyFrame());
                                this.O = z2;
                            }
                            if (!z2) {
                                ekb ekbVar7 = this.Q;
                                ekbVar7.getClass();
                                ekbVar7.e(jkbVar);
                                this.R = null;
                            }
                        } else if (A3 == -3) {
                            return;
                        }
                        i = 5;
                    } catch (fkb e2) {
                        amd.d("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.a0, e2);
                        L();
                        Q();
                        ekb ekbVar8 = this.Q;
                        ekbVar8.getClass();
                        ekbVar8.release();
                        this.Q = null;
                        this.P = (byte) 0;
                        O();
                        return;
                    }
                }
            }
        }
    }

    @Override // sh0
    public final int G(cr4 cr4Var) {
        boolean equals = Objects.equals(cr4Var.t, "application/x-media3-cues");
        String str = cr4Var.t;
        if (!equals) {
            xt8 xt8Var = this.N;
            xt8Var.getClass();
            if (!((lpf) xt8Var.b).k(cr4Var) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                return ik7.l(str) ? my6.a(1, 0, 0, 0) : my6.a(0, 0, 0, 0);
            }
        }
        return my6.a(cr4Var.X == 0 ? 4 : 2, 0, 0, 0);
    }

    public final void K() {
        boolean z = Objects.equals(this.a0.t, "application/cea-608") || Objects.equals(this.a0.t, "application/x-mp4-cea-608") || Objects.equals(this.a0.t, "application/cea-708");
        String str = this.a0.t;
        if (z) {
            return;
        }
        jnb.g(a6f.a("Legacy decoding is disabled, can't handle %s samples (expected %s).", str, "application/x-media3-cues"));
    }

    public final void L() {
        gs5 gs5Var = is5.b;
        m63 m63Var = new m63(N(this.b0), se9.e);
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
        ekb dg3Var;
        char c = 1;
        this.O = true;
        cr4 cr4Var = this.a0;
        cr4Var.getClass();
        lpf lpfVar = (lpf) this.N.b;
        String str = cr4Var.t;
        int i = cr4Var.T;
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
                    dg3Var = new we1(str, i);
                    break;
                case 2:
                    dg3Var = new af1(i, cr4Var.w);
                    break;
            }
            this.Q = dg3Var;
            dg3Var.a(this.x);
        }
        if (!lpfVar.k(cr4Var)) {
            nf6.i(z00.i("Attempted to create decoder for unsupported MIME type: ", str));
            return;
        }
        nkb w = lpfVar.w(cr4Var);
        dg3Var = new dg3(w.getClass().getSimpleName().concat("Decoder"), w);
        this.Q = dg3Var;
        dg3Var.a(this.x);
    }

    public final void P(m63 m63Var) {
        se9 se9Var = m63Var.a;
        o84 o84Var = this.W;
        o84Var.a.m.e(27, new iw3(se9Var, (byte) 14));
        t84 t84Var = o84Var.a;
        t84Var.e0 = m63Var;
        t84Var.m.e(27, new iw3(m63Var, (byte) 11));
    }

    public final void Q() {
        this.R = null;
        this.U = -1;
        kkb kkbVar = this.S;
        if (kkbVar != null) {
            kkbVar.release();
            this.S = null;
        }
        kkb kkbVar2 = this.T;
        if (kkbVar2 != null) {
            kkbVar2.release();
            this.T = null;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            P((m63) message.obj);
            return true;
        }
        jnb.c();
        return false;
    }

    @Override // sh0
    public final String l() {
        return "TextRenderer";
    }

    @Override // sh0
    public final boolean n() {
        return this.Z;
    }

    @Override // sh0
    public final boolean o() {
        cr4 cr4Var = this.a0;
        if (cr4Var != null) {
            if (Objects.equals(cr4Var.t, "application/x-media3-cues")) {
                n63 n63Var = this.M;
                n63Var.getClass();
                if (n63Var.a(this.b0) == Long.MIN_VALUE) {
                    try {
                        jy9 jy9Var = this.r;
                        jy9Var.getClass();
                        jy9Var.g();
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
                    kkb kkbVar = this.S;
                    long j = this.b0;
                    if (kkbVar == null || kkbVar.g() <= 0 || kkbVar.d(kkbVar.g() - 1) <= j) {
                        kkb kkbVar2 = this.T;
                        long j2 = this.b0;
                        if ((kkbVar2 == null || kkbVar2.g() <= 0 || kkbVar2.d(kkbVar2.g() - 1) <= j2) && this.R != null) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    @Override // sh0
    public final void q() {
        this.a0 = null;
        this.c0 = -9223372036854775807L;
        L();
        this.b0 = -9223372036854775807L;
        if (this.Q != null) {
            Q();
            ekb ekbVar = this.Q;
            ekbVar.getClass();
            ekbVar.release();
            this.Q = null;
            this.P = (byte) 0;
        }
    }

    @Override // sh0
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
        cr4 cr4Var = this.a0;
        if (cr4Var == null || Objects.equals(cr4Var.t, "application/x-media3-cues")) {
            return;
        }
        if (this.P == 0) {
            Q();
            ekb ekbVar = this.Q;
            ekbVar.getClass();
            ekbVar.flush();
            ekbVar.a(this.x);
            return;
        }
        Q();
        ekb ekbVar2 = this.Q;
        ekbVar2.getClass();
        ekbVar2.release();
        this.Q = null;
        this.P = (byte) 0;
        O();
    }

    @Override // sh0
    public final void y(cr4[] cr4VarArr, long j, long j2, r37 r37Var) {
        cr4 cr4Var = cr4VarArr[0];
        this.a0 = cr4Var;
        if (Objects.equals(cr4Var.t, "application/x-media3-cues")) {
            this.M = this.a0.U == 1 ? new b77() : new fj2((byte) 3);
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
