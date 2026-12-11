// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import j$.util.Objects;
import java.io.IOException;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class fub extends ei0 implements Handler.Callback {
    public final wcf K;
    public final zb3 L;
    public v63 M;
    public final q79 N;
    public boolean O;
    public byte P;
    public smb Q;
    public xmb R;
    public ymb S;
    public ymb T;
    public int U;
    public final Handler V;
    public final v84 W;
    public final bq4 X;
    public boolean Y;
    public boolean Z;
    public sr4 a0;
    public long b0;
    public long c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fub(v84 v84Var, Looper looper) {
        super(3);
        Handler handler;
        q79 q79Var = umb.A;
        this.W = v84Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = nkc.a;
            handler = new Handler(looper, this);
        }
        this.V = handler;
        this.N = q79Var;
        this.K = new wcf((byte) 16);
        this.L = new zb3(1, 0);
        this.X = new bq4((byte) 2);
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
        r10 = new w63(r11, r5.getLong("d"), n41.b(new y41((byte) 1), r6));
        r0.clear();
        r9 = r22.M.b(r10, r23);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0075, code lost:
    
        if (r13 >= (r5 - 1000000)) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0063, code lost:
    
        if (r8 == (-3)) goto L26;
     */
    @Override // ei0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(long j, long j2) {
        boolean z;
        boolean z2;
        long j3;
        zb3 zb3Var;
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
        sr4 sr4Var = this.a0;
        sr4Var.getClass();
        boolean equals = Objects.equals(sr4Var.t, "application/x-media3-cues");
        Handler handler = this.V;
        int i = 5;
        boolean z3 = false;
        bq4 bq4Var = this.X;
        if (equals) {
            this.M.getClass();
            if (!this.Y && ((A = A(bq4Var, (zb3Var = this.L), 5)) != -3 || zb3Var.isEndOfStream())) {
                if (A == -4) {
                    if (!zb3Var.isEndOfStream()) {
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
                bu5 c = this.M.c(j);
                long d = this.M.d(j);
                u63 u63Var = new u63(N(d), c);
                if (handler != null) {
                    handler.obtainMessage(1, u63Var).sendToTarget();
                } else {
                    P(u63Var);
                }
                this.M.e(d);
            }
            this.b0 = j;
            return;
        }
        K();
        this.b0 = j;
        if (this.T == null) {
            smb smbVar = this.Q;
            smbVar.getClass();
            smbVar.b(j);
            try {
                smb smbVar2 = this.Q;
                smbVar2.getClass();
                this.T = (ymb) smbVar2.c();
            } catch (tmb e) {
                hod.d("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.a0, e);
                L();
                Q();
                smb smbVar3 = this.Q;
                smbVar3.getClass();
                smbVar3.release();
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
            ymb ymbVar = this.T;
            if (ymbVar != null) {
                if (ymbVar.isEndOfStream()) {
                    if (!z && M() == Long.MAX_VALUE) {
                        if (this.P == 2) {
                            Q();
                            smb smbVar4 = this.Q;
                            smbVar4.getClass();
                            smbVar4.release();
                            this.Q = null;
                            this.P = (byte) 0;
                            O();
                        } else {
                            Q();
                            this.Z = true;
                        }
                    }
                } else if (ymbVar.timeUs <= j) {
                    ymb ymbVar2 = this.S;
                    if (ymbVar2 != null) {
                        ymbVar2.release();
                    }
                    this.U = ymbVar.g(j);
                    this.S = ymbVar;
                    this.T = null;
                    z = true;
                }
            }
            if (z) {
                this.S.getClass();
                int g = this.S.g(j);
                if (g == 0 || this.S.s() == 0) {
                    j3 = this.S.timeUs;
                } else {
                    ymb ymbVar3 = this.S;
                    j3 = g == -1 ? ymbVar3.i(ymbVar3.s() - 1) : ymbVar3.i(g - 1);
                }
                u63 u63Var2 = new u63(N(j3), this.S.n(j));
                if (handler != null) {
                    handler.obtainMessage(1, u63Var2).sendToTarget();
                } else {
                    P(u63Var2);
                }
            }
            if (this.P != 2) {
                while (!this.Y) {
                    try {
                        xmb xmbVar = this.R;
                        if (xmbVar == null) {
                            smb smbVar5 = this.Q;
                            smbVar5.getClass();
                            xmbVar = (xmb) smbVar5.d();
                            if (xmbVar == null) {
                                return;
                            } else {
                                this.R = xmbVar;
                            }
                        }
                        if (this.P == 1) {
                            xmbVar.setFlags(4);
                            smb smbVar6 = this.Q;
                            smbVar6.getClass();
                            smbVar6.e(xmbVar);
                            this.R = null;
                            this.P = (byte) 2;
                            return;
                        }
                        int A2 = A(bq4Var, xmbVar, i);
                        if (A2 == -3 && !xmbVar.isEndOfStream()) {
                            return;
                        }
                        if (A2 == -4) {
                            if (!xmbVar.isEndOfStream()) {
                                if (j < xmbVar.e - 1000000) {
                                    return;
                                }
                            }
                            long j7 = this.I;
                            long j8 = j - this.w;
                            if (j7 == -9223372036854775807L || j8 < j7 - 1000000) {
                                return;
                            }
                        }
                        int A3 = A(bq4Var, xmbVar, 0);
                        if (A3 == -4) {
                            if (xmbVar.isEndOfStream()) {
                                this.Y = true;
                                this.O = false;
                                z2 = false;
                            } else {
                                sr4 sr4Var2 = (sr4) bq4Var.c;
                                if (sr4Var2 == null) {
                                    return;
                                }
                                xmbVar.r = sr4Var2.y;
                                xmbVar.c();
                                z2 = this.O & (!xmbVar.isKeyFrame());
                                this.O = z2;
                            }
                            if (!z2) {
                                smb smbVar7 = this.Q;
                                smbVar7.getClass();
                                smbVar7.e(xmbVar);
                                this.R = null;
                            }
                        } else if (A3 == -3) {
                            return;
                        }
                        i = 5;
                    } catch (tmb e2) {
                        hod.d("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.a0, e2);
                        L();
                        Q();
                        smb smbVar8 = this.Q;
                        smbVar8.getClass();
                        smbVar8.release();
                        this.Q = null;
                        this.P = (byte) 0;
                        O();
                        return;
                    }
                }
            }
        }
    }

    @Override // ei0
    public final int G(sr4 sr4Var) {
        boolean equals = Objects.equals(sr4Var.t, "application/x-media3-cues");
        String str = sr4Var.t;
        if (!equals) {
            q79 q79Var = this.N;
            q79Var.getClass();
            if (!((rrf) q79Var.b).j(sr4Var) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                return tl7.l(str) ? xz6.a(1, 0, 0, 0) : xz6.a(0, 0, 0, 0);
            }
        }
        return xz6.a(sr4Var.X == 0 ? 4 : 2, 0, 0, 0);
    }

    public final void K() {
        boolean z = Objects.equals(this.a0.t, "application/cea-608") || Objects.equals(this.a0.t, "application/x-mp4-cea-608") || Objects.equals(this.a0.t, "application/cea-708");
        String str = this.a0.t;
        if (z) {
            return;
        }
        xpb.d(k8f.a("Legacy decoding is disabled, can't handle %s samples (expected %s).", str, "application/x-media3-cues"));
    }

    public final void L() {
        zt5 zt5Var = bu5.b;
        u63 u63Var = new u63(N(this.b0), dh9.e);
        Handler handler = this.V;
        if (handler != null) {
            handler.obtainMessage(1, u63Var).sendToTarget();
        } else {
            P(u63Var);
        }
    }

    public final long M() {
        if (this.U == -1) {
            return Long.MAX_VALUE;
        }
        this.S.getClass();
        if (this.U >= this.S.s()) {
            return Long.MAX_VALUE;
        }
        return this.S.i(this.U);
    }

    public final long N(long j) {
        g5f.p(j != -9223372036854775807L);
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
        smb ng3Var;
        char c = 1;
        this.O = true;
        sr4 sr4Var = this.a0;
        sr4Var.getClass();
        rrf rrfVar = (rrf) this.N.b;
        String str = sr4Var.t;
        int i = sr4Var.T;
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
                    ng3Var = new gf1(str, i);
                    break;
                case 2:
                    ng3Var = new kf1(i, sr4Var.w);
                    break;
            }
            this.Q = ng3Var;
            ng3Var.a(this.x);
        }
        if (!rrfVar.j(sr4Var)) {
            ih6.i(j10.i("Attempted to create decoder for unsupported MIME type: ", str));
            return;
        }
        bnb v = rrfVar.v(sr4Var);
        ng3Var = new ng3(v.getClass().getSimpleName().concat("Decoder"), v);
        this.Q = ng3Var;
        ng3Var.a(this.x);
    }

    public final void P(u63 u63Var) {
        dh9 dh9Var = u63Var.a;
        v84 v84Var = this.W;
        v84Var.a.m.e(27, new lw3(dh9Var, (byte) 15));
        a94 a94Var = v84Var.a;
        a94Var.e0 = u63Var;
        a94Var.m.e(27, new lw3(u63Var, (byte) 12));
    }

    public final void Q() {
        this.R = null;
        this.U = -1;
        ymb ymbVar = this.S;
        if (ymbVar != null) {
            ymbVar.release();
            this.S = null;
        }
        ymb ymbVar2 = this.T;
        if (ymbVar2 != null) {
            ymbVar2.release();
            this.T = null;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            P((u63) message.obj);
            return true;
        }
        xpb.b();
        return false;
    }

    @Override // ei0
    public final String i() {
        return "TextRenderer";
    }

    @Override // ei0
    public final boolean n() {
        return this.Z;
    }

    @Override // ei0
    public final boolean o() {
        sr4 sr4Var = this.a0;
        if (sr4Var != null) {
            if (Objects.equals(sr4Var.t, "application/x-media3-cues")) {
                v63 v63Var = this.M;
                v63Var.getClass();
                if (v63Var.a(this.b0) == Long.MIN_VALUE) {
                    try {
                        o0a o0aVar = this.r;
                        o0aVar.getClass();
                        o0aVar.f();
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
                    ymb ymbVar = this.S;
                    long j = this.b0;
                    if (ymbVar == null || ymbVar.s() <= 0 || ymbVar.i(ymbVar.s() - 1) <= j) {
                        ymb ymbVar2 = this.T;
                        long j2 = this.b0;
                        if ((ymbVar2 == null || ymbVar2.s() <= 0 || ymbVar2.i(ymbVar2.s() - 1) <= j2) && this.R != null) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    @Override // ei0
    public final void q() {
        this.a0 = null;
        this.c0 = -9223372036854775807L;
        L();
        this.b0 = -9223372036854775807L;
        if (this.Q != null) {
            Q();
            smb smbVar = this.Q;
            smbVar.getClass();
            smbVar.release();
            this.Q = null;
            this.P = (byte) 0;
        }
    }

    @Override // ei0
    public final void s(long j, boolean z, boolean z2) {
        this.b0 = j;
        v63 v63Var = this.M;
        if (v63Var != null) {
            v63Var.clear();
        }
        L();
        this.Y = false;
        this.Z = false;
        this.c0 = -9223372036854775807L;
        sr4 sr4Var = this.a0;
        if (sr4Var == null || Objects.equals(sr4Var.t, "application/x-media3-cues")) {
            return;
        }
        if (this.P == 0) {
            Q();
            smb smbVar = this.Q;
            smbVar.getClass();
            smbVar.flush();
            smbVar.a(this.x);
            return;
        }
        Q();
        smb smbVar2 = this.Q;
        smbVar2.getClass();
        smbVar2.release();
        this.Q = null;
        this.P = (byte) 0;
        O();
    }

    @Override // ei0
    public final void y(sr4[] sr4VarArr, long j, long j2, b57 b57Var) {
        sr4 sr4Var = sr4VarArr[0];
        this.a0 = sr4Var;
        if (Objects.equals(sr4Var.t, "application/x-media3-cues")) {
            this.M = this.a0.U == 1 ? new l87() : new xp7((byte) 2);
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
