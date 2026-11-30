// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import j$.util.Objects;
import java.io.IOException;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class tpb extends vg0 implements Handler.Callback {
    public final o8f K;
    public final ea3 L;
    public z43 M;
    public final es8 N;
    public boolean O;
    public byte P;
    public gib Q;
    public lib R;
    public mib S;
    public mib T;
    public int U;
    public final Handler V;
    public final y64 W;
    public final ao4 X;
    public boolean Y;
    public boolean Z;
    public np4 a0;
    public long b0;
    public long c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tpb(y64 y64Var, Looper looper) {
        super(3);
        Handler handler;
        es8 es8Var = iib.A;
        this.W = y64Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = egc.a;
            handler = new Handler(looper, this);
        }
        this.V = handler;
        this.N = es8Var;
        this.K = new o8f((byte) 16);
        this.L = new ea3(1, 0);
        this.X = new ao4((byte) 1, false);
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
    
        r0.d();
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
        r10 = new a53(r11, r5.getLong("d"), f31.b(new q31((byte) 1), r6));
        r0.clear();
        r9 = r22.M.b(r10, r23);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0075, code lost:
    
        if (r13 >= (r5 - 1000000)) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0063, code lost:
    
        if (r8 == (-3)) goto L26;
     */
    @Override // vg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(long j, long j2) {
        boolean z;
        boolean z2;
        long j3;
        ea3 ea3Var;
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
        np4 np4Var = this.a0;
        np4Var.getClass();
        boolean equals = Objects.equals(np4Var.t, "application/x-media3-cues");
        Handler handler = this.V;
        int i = 5;
        boolean z3 = false;
        ao4 ao4Var = this.X;
        if (equals) {
            this.M.getClass();
            if (!this.Y && ((A = A(ao4Var, (ea3Var = this.L), 5)) != -3 || ea3Var.isEndOfStream())) {
                if (A == -4) {
                    if (!ea3Var.isEndOfStream()) {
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
                sq5 c = this.M.c(j);
                long d = this.M.d(j);
                y43 y43Var = new y43(N(d), c);
                if (handler != null) {
                    handler.obtainMessage(1, y43Var).sendToTarget();
                } else {
                    P(y43Var);
                }
                this.M.e(d);
            }
            this.b0 = j;
            return;
        }
        K();
        this.b0 = j;
        if (this.T == null) {
            gib gibVar = this.Q;
            gibVar.getClass();
            gibVar.b(j);
            try {
                gib gibVar2 = this.Q;
                gibVar2.getClass();
                this.T = (mib) gibVar2.c();
            } catch (hib e) {
                xjd.d("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.a0, e);
                L();
                Q();
                gib gibVar3 = this.Q;
                gibVar3.getClass();
                gibVar3.release();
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
            mib mibVar = this.T;
            if (mibVar != null) {
                if (mibVar.isEndOfStream()) {
                    if (!z && M() == Long.MAX_VALUE) {
                        if (this.P == 2) {
                            Q();
                            gib gibVar4 = this.Q;
                            gibVar4.getClass();
                            gibVar4.release();
                            this.Q = null;
                            this.P = (byte) 0;
                            O();
                        } else {
                            Q();
                            this.Z = true;
                        }
                    }
                } else if (mibVar.timeUs <= j) {
                    mib mibVar2 = this.S;
                    if (mibVar2 != null) {
                        mibVar2.release();
                    }
                    this.U = mibVar.b(j);
                    this.S = mibVar;
                    this.T = null;
                    z = true;
                }
            }
            if (z) {
                this.S.getClass();
                int b = this.S.b(j);
                if (b == 0 || this.S.q() == 0) {
                    j3 = this.S.timeUs;
                } else {
                    mib mibVar3 = this.S;
                    j3 = b == -1 ? mibVar3.i(mibVar3.q() - 1) : mibVar3.i(b - 1);
                }
                y43 y43Var2 = new y43(N(j3), this.S.m(j));
                if (handler != null) {
                    handler.obtainMessage(1, y43Var2).sendToTarget();
                } else {
                    P(y43Var2);
                }
            }
            if (this.P != 2) {
                while (!this.Y) {
                    try {
                        lib libVar = this.R;
                        if (libVar == null) {
                            gib gibVar5 = this.Q;
                            gibVar5.getClass();
                            libVar = (lib) gibVar5.d();
                            if (libVar == null) {
                                return;
                            } else {
                                this.R = libVar;
                            }
                        }
                        if (this.P == 1) {
                            libVar.setFlags(4);
                            gib gibVar6 = this.Q;
                            gibVar6.getClass();
                            gibVar6.e(libVar);
                            this.R = null;
                            this.P = (byte) 2;
                            return;
                        }
                        int A2 = A(ao4Var, libVar, i);
                        if (A2 == -3 && !libVar.isEndOfStream()) {
                            return;
                        }
                        if (A2 == -4) {
                            if (!libVar.isEndOfStream()) {
                                if (j < libVar.e - 1000000) {
                                    return;
                                }
                            }
                            long j7 = this.I;
                            long j8 = j - this.w;
                            if (j7 == -9223372036854775807L || j8 < j7 - 1000000) {
                                return;
                            }
                        }
                        int A3 = A(ao4Var, libVar, 0);
                        if (A3 == -4) {
                            if (libVar.isEndOfStream()) {
                                this.Y = true;
                                this.O = false;
                                z2 = false;
                            } else {
                                np4 np4Var2 = (np4) ao4Var.c;
                                if (np4Var2 == null) {
                                    return;
                                }
                                libVar.r = np4Var2.y;
                                libVar.d();
                                z2 = this.O & (!libVar.isKeyFrame());
                                this.O = z2;
                            }
                            if (!z2) {
                                gib gibVar7 = this.Q;
                                gibVar7.getClass();
                                gibVar7.e(libVar);
                                this.R = null;
                            }
                        } else if (A3 == -3) {
                            return;
                        }
                        i = 5;
                    } catch (hib e2) {
                        xjd.d("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.a0, e2);
                        L();
                        Q();
                        gib gibVar8 = this.Q;
                        gibVar8.getClass();
                        gibVar8.release();
                        this.Q = null;
                        this.P = (byte) 0;
                        O();
                        return;
                    }
                }
            }
        }
    }

    @Override // vg0
    public final int G(np4 np4Var) {
        boolean equals = Objects.equals(np4Var.t, "application/x-media3-cues");
        String str = np4Var.t;
        if (!equals) {
            es8 es8Var = this.N;
            es8Var.getClass();
            if (!((jnf) es8Var.b).j(np4Var) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                return oi7.l(str) ? uv6.a(1, 0, 0, 0) : uv6.a(0, 0, 0, 0);
            }
        }
        return uv6.a(np4Var.X == 0 ? 4 : 2, 0, 0, 0);
    }

    public final void K() {
        boolean z = Objects.equals(this.a0.t, "application/cea-608") || Objects.equals(this.a0.t, "application/x-mp4-cea-608") || Objects.equals(this.a0.t, "application/cea-708");
        String str = this.a0.t;
        if (z) {
            return;
        }
        llb.g(y3f.a("Legacy decoding is disabled, can't handle %s samples (expected %s).", str, "application/x-media3-cues"));
    }

    public final void L() {
        qq5 qq5Var = sq5.b;
        y43 y43Var = new y43(N(this.b0), yc9.e);
        Handler handler = this.V;
        if (handler != null) {
            handler.obtainMessage(1, y43Var).sendToTarget();
        } else {
            P(y43Var);
        }
    }

    public final long M() {
        if (this.U == -1) {
            return Long.MAX_VALUE;
        }
        this.S.getClass();
        if (this.U >= this.S.q()) {
            return Long.MAX_VALUE;
        }
        return this.S.i(this.U);
    }

    public final long N(long j) {
        u0f.p(j != -9223372036854775807L);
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
        gib qe3Var;
        char c = 1;
        this.O = true;
        np4 np4Var = this.a0;
        np4Var.getClass();
        jnf jnfVar = (jnf) this.N.b;
        String str = np4Var.t;
        int i = np4Var.T;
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
                    qe3Var = new xd1(str, i);
                    break;
                case 2:
                    qe3Var = new be1(i, np4Var.w);
                    break;
            }
            this.Q = qe3Var;
            qe3Var.a(this.x);
        }
        if (!jnfVar.j(np4Var)) {
            wd6.i(b00.i("Attempted to create decoder for unsupported MIME type: ", str));
            return;
        }
        pib r = jnfVar.r(np4Var);
        qe3Var = new qe3(r.getClass().getSimpleName().concat("Decoder"), r);
        this.Q = qe3Var;
        qe3Var.a(this.x);
    }

    public final void P(y43 y43Var) {
        yc9 yc9Var = y43Var.a;
        y64 y64Var = this.W;
        y64Var.a.m.e(27, new yu3(yc9Var, (byte) 13));
        d74 d74Var = y64Var.a;
        d74Var.e0 = y43Var;
        d74Var.m.e(27, new yu3(y43Var, (byte) 10));
    }

    public final void Q() {
        this.R = null;
        this.U = -1;
        mib mibVar = this.S;
        if (mibVar != null) {
            mibVar.release();
            this.S = null;
        }
        mib mibVar2 = this.T;
        if (mibVar2 != null) {
            mibVar2.release();
            this.T = null;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            P((y43) message.obj);
            return true;
        }
        llb.c();
        return false;
    }

    @Override // vg0
    public final String l() {
        return "TextRenderer";
    }

    @Override // vg0
    public final boolean n() {
        return this.Z;
    }

    @Override // vg0
    public final boolean o() {
        np4 np4Var = this.a0;
        if (np4Var != null) {
            if (Objects.equals(np4Var.t, "application/x-media3-cues")) {
                z43 z43Var = this.M;
                z43Var.getClass();
                if (z43Var.a(this.b0) == Long.MIN_VALUE) {
                    try {
                        rw9 rw9Var = this.r;
                        rw9Var.getClass();
                        rw9Var.g();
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
                    mib mibVar = this.S;
                    long j = this.b0;
                    if (mibVar == null || mibVar.q() <= 0 || mibVar.i(mibVar.q() - 1) <= j) {
                        mib mibVar2 = this.T;
                        long j2 = this.b0;
                        if ((mibVar2 == null || mibVar2.q() <= 0 || mibVar2.i(mibVar2.q() - 1) <= j2) && this.R != null) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    @Override // vg0
    public final void q() {
        this.a0 = null;
        this.c0 = -9223372036854775807L;
        L();
        this.b0 = -9223372036854775807L;
        if (this.Q != null) {
            Q();
            gib gibVar = this.Q;
            gibVar.getClass();
            gibVar.release();
            this.Q = null;
            this.P = (byte) 0;
        }
    }

    @Override // vg0
    public final void s(long j, boolean z, boolean z2) {
        this.b0 = j;
        z43 z43Var = this.M;
        if (z43Var != null) {
            z43Var.clear();
        }
        L();
        this.Y = false;
        this.Z = false;
        this.c0 = -9223372036854775807L;
        np4 np4Var = this.a0;
        if (np4Var == null || Objects.equals(np4Var.t, "application/x-media3-cues")) {
            return;
        }
        if (this.P == 0) {
            Q();
            gib gibVar = this.Q;
            gibVar.getClass();
            gibVar.flush();
            gibVar.a(this.x);
            return;
        }
        Q();
        gib gibVar2 = this.Q;
        gibVar2.getClass();
        gibVar2.release();
        this.Q = null;
        this.P = (byte) 0;
        O();
    }

    @Override // vg0
    public final void y(np4[] np4VarArr, long j, long j2, a27 a27Var) {
        np4 np4Var = np4VarArr[0];
        this.a0 = np4Var;
        if (Objects.equals(np4Var.t, "application/x-media3-cues")) {
            this.M = this.a0.U == 1 ? new k57() : new oe9((byte) 0);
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
