// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import j$.util.Objects;
import java.io.IOException;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class brb extends fh0 implements Handler.Callback {
    public final r9f K;
    public final ya3 L;
    public u53 M;
    public final jc9 N;
    public boolean O;
    public byte P;
    public mjb Q;
    public rjb R;
    public sjb S;
    public sjb T;
    public int U;
    public final Handler V;
    public final t74 W;
    public final jl4 X;
    public boolean Y;
    public boolean Z;
    public jq4 a0;
    public long b0;
    public long c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public brb(t74 t74Var, Looper looper) {
        super(3);
        Handler handler;
        jc9 jc9Var = ojb.A;
        byte b = 3;
        this.W = t74Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = mhc.a;
            handler = new Handler(looper, this);
        }
        this.V = handler;
        this.N = jc9Var;
        this.K = new r9f((byte) 16);
        this.L = new ya3(1, 0);
        this.X = new jl4(b, false);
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
        r10 = new v53(r11, r5.getLong("d"), q31.b(new b41((byte) 1), r6));
        r0.clear();
        r9 = r22.M.b(r10, r23);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0075, code lost:
    
        if (r13 >= (r5 - 1000000)) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0063, code lost:
    
        if (r8 == (-3)) goto L26;
     */
    @Override // fh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(long j, long j2) {
        boolean z;
        boolean z2;
        long j3;
        ya3 ya3Var;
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
        jq4 jq4Var = this.a0;
        jq4Var.getClass();
        boolean equals = Objects.equals(jq4Var.t, "application/x-media3-cues");
        Handler handler = this.V;
        int i = 5;
        boolean z3 = false;
        jl4 jl4Var = this.X;
        if (equals) {
            this.M.getClass();
            if (!this.Y && ((A = A(jl4Var, (ya3Var = this.L), 5)) != -3 || ya3Var.isEndOfStream())) {
                if (A == -4) {
                    if (!ya3Var.isEndOfStream()) {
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
                or5 c = this.M.c(j);
                long d = this.M.d(j);
                t53 t53Var = new t53(N(d), c);
                if (handler != null) {
                    handler.obtainMessage(1, t53Var).sendToTarget();
                } else {
                    P(t53Var);
                }
                this.M.e(d);
            }
            this.b0 = j;
            return;
        }
        K();
        this.b0 = j;
        if (this.T == null) {
            mjb mjbVar = this.Q;
            mjbVar.getClass();
            mjbVar.b(j);
            try {
                mjb mjbVar2 = this.Q;
                mjbVar2.getClass();
                this.T = (sjb) mjbVar2.c();
            } catch (njb e) {
                bld.d("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.a0, e);
                L();
                Q();
                mjb mjbVar3 = this.Q;
                mjbVar3.getClass();
                mjbVar3.release();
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
            sjb sjbVar = this.T;
            if (sjbVar != null) {
                if (sjbVar.isEndOfStream()) {
                    if (!z && M() == Long.MAX_VALUE) {
                        if (this.P == 2) {
                            Q();
                            mjb mjbVar4 = this.Q;
                            mjbVar4.getClass();
                            mjbVar4.release();
                            this.Q = null;
                            this.P = (byte) 0;
                            O();
                        } else {
                            Q();
                            this.Z = true;
                        }
                    }
                } else if (sjbVar.timeUs <= j) {
                    sjb sjbVar2 = this.S;
                    if (sjbVar2 != null) {
                        sjbVar2.release();
                    }
                    this.U = sjbVar.h(j);
                    this.S = sjbVar;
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
                    sjb sjbVar3 = this.S;
                    j3 = h == -1 ? sjbVar3.u(sjbVar3.y() - 1) : sjbVar3.u(h - 1);
                }
                t53 t53Var2 = new t53(N(j3), this.S.w(j));
                if (handler != null) {
                    handler.obtainMessage(1, t53Var2).sendToTarget();
                } else {
                    P(t53Var2);
                }
            }
            if (this.P != 2) {
                while (!this.Y) {
                    try {
                        rjb rjbVar = this.R;
                        if (rjbVar == null) {
                            mjb mjbVar5 = this.Q;
                            mjbVar5.getClass();
                            rjbVar = (rjb) mjbVar5.d();
                            if (rjbVar == null) {
                                return;
                            } else {
                                this.R = rjbVar;
                            }
                        }
                        if (this.P == 1) {
                            rjbVar.setFlags(4);
                            mjb mjbVar6 = this.Q;
                            mjbVar6.getClass();
                            mjbVar6.e(rjbVar);
                            this.R = null;
                            this.P = (byte) 2;
                            return;
                        }
                        int A2 = A(jl4Var, rjbVar, i);
                        if (A2 == -3 && !rjbVar.isEndOfStream()) {
                            return;
                        }
                        if (A2 == -4) {
                            if (!rjbVar.isEndOfStream()) {
                                if (j < rjbVar.e - 1000000) {
                                    return;
                                }
                            }
                            long j7 = this.I;
                            long j8 = j - this.w;
                            if (j7 == -9223372036854775807L || j8 < j7 - 1000000) {
                                return;
                            }
                        }
                        int A3 = A(jl4Var, rjbVar, 0);
                        if (A3 == -4) {
                            if (rjbVar.isEndOfStream()) {
                                this.Y = true;
                                this.O = false;
                                z2 = false;
                            } else {
                                jq4 jq4Var2 = (jq4) jl4Var.c;
                                if (jq4Var2 == null) {
                                    return;
                                }
                                rjbVar.r = jq4Var2.y;
                                rjbVar.c();
                                z2 = this.O & (!rjbVar.isKeyFrame());
                                this.O = z2;
                            }
                            if (!z2) {
                                mjb mjbVar7 = this.Q;
                                mjbVar7.getClass();
                                mjbVar7.e(rjbVar);
                                this.R = null;
                            }
                        } else if (A3 == -3) {
                            return;
                        }
                        i = 5;
                    } catch (njb e2) {
                        bld.d("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.a0, e2);
                        L();
                        Q();
                        mjb mjbVar8 = this.Q;
                        mjbVar8.getClass();
                        mjbVar8.release();
                        this.Q = null;
                        this.P = (byte) 0;
                        O();
                        return;
                    }
                }
            }
        }
    }

    @Override // fh0
    public final int G(jq4 jq4Var) {
        boolean equals = Objects.equals(jq4Var.t, "application/x-media3-cues");
        String str = jq4Var.t;
        if (!equals) {
            jc9 jc9Var = this.N;
            jc9Var.getClass();
            if (!((mof) jc9Var.b).i(jq4Var) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                return pj7.l(str) ? rw6.a(1, 0, 0, 0) : rw6.a(0, 0, 0, 0);
            }
        }
        return rw6.a(jq4Var.X == 0 ? 4 : 2, 0, 0, 0);
    }

    public final void K() {
        boolean z = Objects.equals(this.a0.t, "application/cea-608") || Objects.equals(this.a0.t, "application/x-mp4-cea-608") || Objects.equals(this.a0.t, "application/cea-708");
        String str = this.a0.t;
        if (z) {
            return;
        }
        rmb.g(c5f.a("Legacy decoding is disabled, can't handle %s samples (expected %s).", str, "application/x-media3-cues"));
    }

    public final void L() {
        mr5 mr5Var = or5.b;
        t53 t53Var = new t53(N(this.b0), de9.e);
        Handler handler = this.V;
        if (handler != null) {
            handler.obtainMessage(1, t53Var).sendToTarget();
        } else {
            P(t53Var);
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
        return this.S.u(this.U);
    }

    public final long N(long j) {
        y1f.p(j != -9223372036854775807L);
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
        mjb kf3Var;
        char c = 1;
        this.O = true;
        jq4 jq4Var = this.a0;
        jq4Var.getClass();
        mof mofVar = (mof) this.N.b;
        String str = jq4Var.t;
        int i = jq4Var.T;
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
                    kf3Var = new ke1(str, i);
                    break;
                case 2:
                    kf3Var = new oe1(i, jq4Var.w);
                    break;
            }
            this.Q = kf3Var;
            kf3Var.a(this.x);
        }
        if (!mofVar.i(jq4Var)) {
            te6.i(m00.i("Attempted to create decoder for unsupported MIME type: ", str));
            return;
        }
        vjb v = mofVar.v(jq4Var);
        kf3Var = new kf3(v.getClass().getSimpleName().concat("Decoder"), v);
        this.Q = kf3Var;
        kf3Var.a(this.x);
    }

    public final void P(t53 t53Var) {
        de9 de9Var = t53Var.a;
        t74 t74Var = this.W;
        t74Var.a.m.e(27, new ov3(de9Var, (byte) 14));
        y74 y74Var = t74Var.a;
        y74Var.e0 = t53Var;
        y74Var.m.e(27, new ov3(t53Var, (byte) 11));
    }

    public final void Q() {
        this.R = null;
        this.U = -1;
        sjb sjbVar = this.S;
        if (sjbVar != null) {
            sjbVar.release();
            this.S = null;
        }
        sjb sjbVar2 = this.T;
        if (sjbVar2 != null) {
            sjbVar2.release();
            this.T = null;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            P((t53) message.obj);
            return true;
        }
        rmb.c();
        return false;
    }

    @Override // fh0
    public final String l() {
        return "TextRenderer";
    }

    @Override // fh0
    public final boolean n() {
        return this.Z;
    }

    @Override // fh0
    public final boolean o() {
        jq4 jq4Var = this.a0;
        if (jq4Var != null) {
            if (Objects.equals(jq4Var.t, "application/x-media3-cues")) {
                u53 u53Var = this.M;
                u53Var.getClass();
                if (u53Var.a(this.b0) == Long.MIN_VALUE) {
                    try {
                        ux9 ux9Var = this.r;
                        ux9Var.getClass();
                        ux9Var.g();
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
                    sjb sjbVar = this.S;
                    long j = this.b0;
                    if (sjbVar == null || sjbVar.y() <= 0 || sjbVar.u(sjbVar.y() - 1) <= j) {
                        sjb sjbVar2 = this.T;
                        long j2 = this.b0;
                        if ((sjbVar2 == null || sjbVar2.y() <= 0 || sjbVar2.u(sjbVar2.y() - 1) <= j2) && this.R != null) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    @Override // fh0
    public final void q() {
        this.a0 = null;
        this.c0 = -9223372036854775807L;
        L();
        this.b0 = -9223372036854775807L;
        if (this.Q != null) {
            Q();
            mjb mjbVar = this.Q;
            mjbVar.getClass();
            mjbVar.release();
            this.Q = null;
            this.P = (byte) 0;
        }
    }

    @Override // fh0
    public final void s(long j, boolean z, boolean z2) {
        this.b0 = j;
        u53 u53Var = this.M;
        if (u53Var != null) {
            u53Var.clear();
        }
        L();
        this.Y = false;
        this.Z = false;
        this.c0 = -9223372036854775807L;
        jq4 jq4Var = this.a0;
        if (jq4Var == null || Objects.equals(jq4Var.t, "application/x-media3-cues")) {
            return;
        }
        if (this.P == 0) {
            Q();
            mjb mjbVar = this.Q;
            mjbVar.getClass();
            mjbVar.flush();
            mjbVar.a(this.x);
            return;
        }
        Q();
        mjb mjbVar2 = this.Q;
        mjbVar2.getClass();
        mjbVar2.release();
        this.Q = null;
        this.P = (byte) 0;
        O();
    }

    @Override // fh0
    public final void y(jq4[] jq4VarArr, long j, long j2, y27 y27Var) {
        jq4 jq4Var = jq4VarArr[0];
        this.a0 = jq4Var;
        if (Objects.equals(jq4Var.t, "application/x-media3-cues")) {
            this.M = this.a0.U == 1 ? new i67() : new hm4((byte) 1);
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
