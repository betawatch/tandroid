// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import j$.util.Objects;
import java.io.IOException;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class otb extends yh0 implements Handler.Callback {
    public final lcf K;
    public final wb3 L;
    public r63 M;
    public final cp8 N;
    public boolean O;
    public byte P;
    public amb Q;
    public fmb R;
    public gmb S;
    public gmb T;
    public int U;
    public final Handler V;
    public final s84 W;
    public final xp4 X;
    public boolean Y;
    public boolean Z;
    public or4 a0;
    public long b0;
    public long c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public otb(s84 s84Var, Looper looper) {
        super(3);
        Handler handler;
        cp8 cp8Var = cmb.A;
        this.W = s84Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = dkc.a;
            handler = new Handler(looper, this);
        }
        this.V = handler;
        this.N = cp8Var;
        this.K = new lcf((byte) 16);
        this.L = new wb3(1, 0);
        this.X = new xp4((byte) 2);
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
        r10 = new s63(r11, r5.getLong("d"), i41.b(new t41((byte) 1), r6));
        r0.clear();
        r9 = r22.M.b(r10, r23);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0075, code lost:
    
        if (r13 >= (r5 - 1000000)) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0063, code lost:
    
        if (r8 == (-3)) goto L26;
     */
    @Override // yh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(long j, long j2) {
        boolean z;
        boolean z2;
        long j3;
        wb3 wb3Var;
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
        or4 or4Var = this.a0;
        or4Var.getClass();
        boolean equals = Objects.equals(or4Var.t, "application/x-media3-cues");
        Handler handler = this.V;
        int i = 5;
        boolean z3 = false;
        xp4 xp4Var = this.X;
        if (equals) {
            this.M.getClass();
            if (!this.Y && ((A = A(xp4Var, (wb3Var = this.L), 5)) != -3 || wb3Var.isEndOfStream())) {
                if (A == -4) {
                    if (!wb3Var.isEndOfStream()) {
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
                ys5 c = this.M.c(j);
                long d = this.M.d(j);
                q63 q63Var = new q63(N(d), c);
                if (handler != null) {
                    handler.obtainMessage(1, q63Var).sendToTarget();
                } else {
                    P(q63Var);
                }
                this.M.e(d);
            }
            this.b0 = j;
            return;
        }
        K();
        this.b0 = j;
        if (this.T == null) {
            amb ambVar = this.Q;
            ambVar.getClass();
            ambVar.b(j);
            try {
                amb ambVar2 = this.Q;
                ambVar2.getClass();
                this.T = (gmb) ambVar2.c();
            } catch (bmb e) {
                vnd.d("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.a0, e);
                L();
                Q();
                amb ambVar3 = this.Q;
                ambVar3.getClass();
                ambVar3.release();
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
            gmb gmbVar = this.T;
            if (gmbVar != null) {
                if (gmbVar.isEndOfStream()) {
                    if (!z && M() == Long.MAX_VALUE) {
                        if (this.P == 2) {
                            Q();
                            amb ambVar4 = this.Q;
                            ambVar4.getClass();
                            ambVar4.release();
                            this.Q = null;
                            this.P = (byte) 0;
                            O();
                        } else {
                            Q();
                            this.Z = true;
                        }
                    }
                } else if (gmbVar.timeUs <= j) {
                    gmb gmbVar2 = this.S;
                    if (gmbVar2 != null) {
                        gmbVar2.release();
                    }
                    this.U = gmbVar.a(j);
                    this.S = gmbVar;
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
                    gmb gmbVar3 = this.S;
                    j3 = a2 == -1 ? gmbVar3.d(gmbVar3.g() - 1) : gmbVar3.d(a2 - 1);
                }
                q63 q63Var2 = new q63(N(j3), this.S.f(j));
                if (handler != null) {
                    handler.obtainMessage(1, q63Var2).sendToTarget();
                } else {
                    P(q63Var2);
                }
            }
            if (this.P != 2) {
                while (!this.Y) {
                    try {
                        fmb fmbVar = this.R;
                        if (fmbVar == null) {
                            amb ambVar5 = this.Q;
                            ambVar5.getClass();
                            fmbVar = (fmb) ambVar5.d();
                            if (fmbVar == null) {
                                return;
                            } else {
                                this.R = fmbVar;
                            }
                        }
                        if (this.P == 1) {
                            fmbVar.setFlags(4);
                            amb ambVar6 = this.Q;
                            ambVar6.getClass();
                            ambVar6.e(fmbVar);
                            this.R = null;
                            this.P = (byte) 2;
                            return;
                        }
                        int A2 = A(xp4Var, fmbVar, i);
                        if (A2 == -3 && !fmbVar.isEndOfStream()) {
                            return;
                        }
                        if (A2 == -4) {
                            if (!fmbVar.isEndOfStream()) {
                                if (j < fmbVar.e - 1000000) {
                                    return;
                                }
                            }
                            long j7 = this.I;
                            long j8 = j - this.w;
                            if (j7 == -9223372036854775807L || j8 < j7 - 1000000) {
                                return;
                            }
                        }
                        int A3 = A(xp4Var, fmbVar, 0);
                        if (A3 == -4) {
                            if (fmbVar.isEndOfStream()) {
                                this.Y = true;
                                this.O = false;
                                z2 = false;
                            } else {
                                or4 or4Var2 = (or4) xp4Var.c;
                                if (or4Var2 == null) {
                                    return;
                                }
                                fmbVar.r = or4Var2.y;
                                fmbVar.e();
                                z2 = this.O & (!fmbVar.isKeyFrame());
                                this.O = z2;
                            }
                            if (!z2) {
                                amb ambVar7 = this.Q;
                                ambVar7.getClass();
                                ambVar7.e(fmbVar);
                                this.R = null;
                            }
                        } else if (A3 == -3) {
                            return;
                        }
                        i = 5;
                    } catch (bmb e2) {
                        vnd.d("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.a0, e2);
                        L();
                        Q();
                        amb ambVar8 = this.Q;
                        ambVar8.getClass();
                        ambVar8.release();
                        this.Q = null;
                        this.P = (byte) 0;
                        O();
                        return;
                    }
                }
            }
        }
    }

    @Override // yh0
    public final int G(or4 or4Var) {
        boolean equals = Objects.equals(or4Var.t, "application/x-media3-cues");
        String str = or4Var.t;
        if (!equals) {
            cp8 cp8Var = this.N;
            cp8Var.getClass();
            if (!((grf) cp8Var.b).j(or4Var) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                return al7.l(str) ? ez6.a(1, 0, 0, 0) : ez6.a(0, 0, 0, 0);
            }
        }
        return ez6.a(or4Var.X == 0 ? 4 : 2, 0, 0, 0);
    }

    public final void K() {
        boolean z = Objects.equals(this.a0.t, "application/cea-608") || Objects.equals(this.a0.t, "application/x-mp4-cea-608") || Objects.equals(this.a0.t, "application/cea-708");
        String str = this.a0.t;
        if (z) {
            return;
        }
        fpb.c(y7f.a("Legacy decoding is disabled, can't handle %s samples (expected %s).", str, "application/x-media3-cues"));
    }

    public final void L() {
        ws5 ws5Var = ys5.b;
        q63 q63Var = new q63(N(this.b0), ig9.e);
        Handler handler = this.V;
        if (handler != null) {
            handler.obtainMessage(1, q63Var).sendToTarget();
        } else {
            P(q63Var);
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
        u4f.p(j != -9223372036854775807L);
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
        amb jg3Var;
        char c = 1;
        this.O = true;
        or4 or4Var = this.a0;
        or4Var.getClass();
        grf grfVar = (grf) this.N.b;
        String str = or4Var.t;
        int i = or4Var.T;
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
                    jg3Var = new bf1(str, i);
                    break;
                case 2:
                    jg3Var = new ff1(i, or4Var.w);
                    break;
            }
            this.Q = jg3Var;
            jg3Var.a(this.x);
        }
        if (!grfVar.j(or4Var)) {
            eg6.i(f10.i("Attempted to create decoder for unsupported MIME type: ", str));
            return;
        }
        jmb v = grfVar.v(or4Var);
        jg3Var = new jg3(v.getClass().getSimpleName().concat("Decoder"), v);
        this.Q = jg3Var;
        jg3Var.a(this.x);
    }

    public final void P(q63 q63Var) {
        ig9 ig9Var = q63Var.a;
        s84 s84Var = this.W;
        s84Var.a.m.e(27, new ow3(ig9Var, (byte) 14));
        x84 x84Var = s84Var.a;
        x84Var.e0 = q63Var;
        x84Var.m.e(27, new ow3(q63Var, (byte) 11));
    }

    public final void Q() {
        this.R = null;
        this.U = -1;
        gmb gmbVar = this.S;
        if (gmbVar != null) {
            gmbVar.release();
            this.S = null;
        }
        gmb gmbVar2 = this.T;
        if (gmbVar2 != null) {
            gmbVar2.release();
            this.T = null;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            P((q63) message.obj);
            return true;
        }
        fpb.b();
        return false;
    }

    @Override // yh0
    public final String i() {
        return "TextRenderer";
    }

    @Override // yh0
    public final boolean n() {
        return this.Z;
    }

    @Override // yh0
    public final boolean o() {
        or4 or4Var = this.a0;
        if (or4Var != null) {
            if (Objects.equals(or4Var.t, "application/x-media3-cues")) {
                r63 r63Var = this.M;
                r63Var.getClass();
                if (r63Var.a(this.b0) == Long.MIN_VALUE) {
                    try {
                        c0a c0aVar = this.r;
                        c0aVar.getClass();
                        c0aVar.f();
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
                    gmb gmbVar = this.S;
                    long j = this.b0;
                    if (gmbVar == null || gmbVar.g() <= 0 || gmbVar.d(gmbVar.g() - 1) <= j) {
                        gmb gmbVar2 = this.T;
                        long j2 = this.b0;
                        if ((gmbVar2 == null || gmbVar2.g() <= 0 || gmbVar2.d(gmbVar2.g() - 1) <= j2) && this.R != null) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    @Override // yh0
    public final void q() {
        this.a0 = null;
        this.c0 = -9223372036854775807L;
        L();
        this.b0 = -9223372036854775807L;
        if (this.Q != null) {
            Q();
            amb ambVar = this.Q;
            ambVar.getClass();
            ambVar.release();
            this.Q = null;
            this.P = (byte) 0;
        }
    }

    @Override // yh0
    public final void s(long j, boolean z, boolean z2) {
        this.b0 = j;
        r63 r63Var = this.M;
        if (r63Var != null) {
            r63Var.clear();
        }
        L();
        this.Y = false;
        this.Z = false;
        this.c0 = -9223372036854775807L;
        or4 or4Var = this.a0;
        if (or4Var == null || Objects.equals(or4Var.t, "application/x-media3-cues")) {
            return;
        }
        if (this.P == 0) {
            Q();
            amb ambVar = this.Q;
            ambVar.getClass();
            ambVar.flush();
            ambVar.a(this.x);
            return;
        }
        Q();
        amb ambVar2 = this.Q;
        ambVar2.getClass();
        ambVar2.release();
        this.Q = null;
        this.P = (byte) 0;
        O();
    }

    @Override // yh0
    public final void y(or4[] or4VarArr, long j, long j2, j47 j47Var) {
        or4 or4Var = or4VarArr[0];
        this.a0 = or4Var;
        if (Objects.equals(or4Var.t, "application/x-media3-cues")) {
            this.M = this.a0.U == 1 ? new t77() : new kj2((byte) 4);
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
