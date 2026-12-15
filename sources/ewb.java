// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import j$.util.Objects;
import java.io.IOException;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ewb extends ei0 implements Handler.Callback {
    public final cff K;
    public final nc3 L;
    public j73 M;
    public final nx8 N;
    public boolean O;
    public byte P;
    public pob Q;
    public uob R;
    public vob S;
    public vob T;
    public int U;
    public final Handler V;
    public final m94 W;
    public final rq4 X;
    public boolean Y;
    public boolean Z;
    public is4 a0;
    public long b0;
    public long c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ewb(m94 m94Var, Looper looper) {
        super(3);
        Handler handler;
        nx8 nx8Var = rob.A;
        this.W = m94Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = smc.a;
            handler = new Handler(looper, this);
        }
        this.V = handler;
        this.N = nx8Var;
        this.K = new cff((byte) 16);
        this.L = new nc3(1, 0);
        this.X = new rq4((byte) 2);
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
        r10 = new k73(r11, r5.getLong("d"), n41.b(new y41((byte) 1), r6));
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
        nc3 nc3Var;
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
        is4 is4Var = this.a0;
        is4Var.getClass();
        boolean equals = Objects.equals(is4Var.t, "application/x-media3-cues");
        Handler handler = this.V;
        int i = 5;
        boolean z3 = false;
        rq4 rq4Var = this.X;
        if (equals) {
            this.M.getClass();
            if (!this.Y && ((A = A(rq4Var, (nc3Var = this.L), 5)) != -3 || nc3Var.isEndOfStream())) {
                if (A == -4) {
                    if (!nc3Var.isEndOfStream()) {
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
                bv5 c = this.M.c(j);
                long d = this.M.d(j);
                i73 i73Var = new i73(N(d), c);
                if (handler != null) {
                    handler.obtainMessage(1, i73Var).sendToTarget();
                } else {
                    P(i73Var);
                }
                this.M.e(d);
            }
            this.b0 = j;
            return;
        }
        K();
        this.b0 = j;
        if (this.T == null) {
            pob pobVar = this.Q;
            pobVar.getClass();
            pobVar.b(j);
            try {
                pob pobVar2 = this.Q;
                pobVar2.getClass();
                this.T = (vob) pobVar2.c();
            } catch (qob e) {
                nqd.d("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.a0, e);
                L();
                Q();
                pob pobVar3 = this.Q;
                pobVar3.getClass();
                pobVar3.release();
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
            vob vobVar = this.T;
            if (vobVar != null) {
                if (vobVar.isEndOfStream()) {
                    if (!z && M() == Long.MAX_VALUE) {
                        if (this.P == 2) {
                            Q();
                            pob pobVar4 = this.Q;
                            pobVar4.getClass();
                            pobVar4.release();
                            this.Q = null;
                            this.P = (byte) 0;
                            O();
                        } else {
                            Q();
                            this.Z = true;
                        }
                    }
                } else if (vobVar.timeUs <= j) {
                    vob vobVar2 = this.S;
                    if (vobVar2 != null) {
                        vobVar2.release();
                    }
                    this.U = vobVar.b(j);
                    this.S = vobVar;
                    this.T = null;
                    z = true;
                }
            }
            if (z) {
                this.S.getClass();
                int b = this.S.b(j);
                if (b == 0 || this.S.h() == 0) {
                    j3 = this.S.timeUs;
                } else {
                    vob vobVar3 = this.S;
                    j3 = b == -1 ? vobVar3.d(vobVar3.h() - 1) : vobVar3.d(b - 1);
                }
                i73 i73Var2 = new i73(N(j3), this.S.g(j));
                if (handler != null) {
                    handler.obtainMessage(1, i73Var2).sendToTarget();
                } else {
                    P(i73Var2);
                }
            }
            if (this.P != 2) {
                while (!this.Y) {
                    try {
                        uob uobVar = this.R;
                        if (uobVar == null) {
                            pob pobVar5 = this.Q;
                            pobVar5.getClass();
                            uobVar = (uob) pobVar5.d();
                            if (uobVar == null) {
                                return;
                            } else {
                                this.R = uobVar;
                            }
                        }
                        if (this.P == 1) {
                            uobVar.setFlags(4);
                            pob pobVar6 = this.Q;
                            pobVar6.getClass();
                            pobVar6.e(uobVar);
                            this.R = null;
                            this.P = (byte) 2;
                            return;
                        }
                        int A2 = A(rq4Var, uobVar, i);
                        if (A2 == -3 && !uobVar.isEndOfStream()) {
                            return;
                        }
                        if (A2 == -4) {
                            if (!uobVar.isEndOfStream()) {
                                if (j < uobVar.e - 1000000) {
                                    return;
                                }
                            }
                            long j7 = this.I;
                            long j8 = j - this.w;
                            if (j7 == -9223372036854775807L || j8 < j7 - 1000000) {
                                return;
                            }
                        }
                        int A3 = A(rq4Var, uobVar, 0);
                        if (A3 == -4) {
                            if (uobVar.isEndOfStream()) {
                                this.Y = true;
                                this.O = false;
                                z2 = false;
                            } else {
                                is4 is4Var2 = (is4) rq4Var.c;
                                if (is4Var2 == null) {
                                    return;
                                }
                                uobVar.r = is4Var2.y;
                                uobVar.e();
                                z2 = this.O & (!uobVar.isKeyFrame());
                                this.O = z2;
                            }
                            if (!z2) {
                                pob pobVar7 = this.Q;
                                pobVar7.getClass();
                                pobVar7.e(uobVar);
                                this.R = null;
                            }
                        } else if (A3 == -3) {
                            return;
                        }
                        i = 5;
                    } catch (qob e2) {
                        nqd.d("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.a0, e2);
                        L();
                        Q();
                        pob pobVar8 = this.Q;
                        pobVar8.getClass();
                        pobVar8.release();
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
    public final int G(is4 is4Var) {
        boolean equals = Objects.equals(is4Var.t, "application/x-media3-cues");
        String str = is4Var.t;
        if (!equals) {
            nx8 nx8Var = this.N;
            nx8Var.getClass();
            if (!((ytf) nx8Var.b).g(is4Var) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                return wm7.l(str) ? g37.a(1, 0, 0, 0) : g37.a(0, 0, 0, 0);
            }
        }
        return g37.a(is4Var.X == 0 ? 4 : 2, 0, 0, 0);
    }

    public final void K() {
        boolean z = Objects.equals(this.a0.t, "application/cea-608") || Objects.equals(this.a0.t, "application/x-mp4-cea-608") || Objects.equals(this.a0.t, "application/cea-708");
        String str = this.a0.t;
        if (z) {
            return;
        }
        vrb.b(uaf.a("Legacy decoding is disabled, can't handle %s samples (expected %s).", str, "application/x-media3-cues"));
    }

    public final void L() {
        zu5 zu5Var = bv5.b;
        i73 i73Var = new i73(N(this.b0), li9.e);
        Handler handler = this.V;
        if (handler != null) {
            handler.obtainMessage(1, i73Var).sendToTarget();
        } else {
            P(i73Var);
        }
    }

    public final long M() {
        if (this.U == -1) {
            return Long.MAX_VALUE;
        }
        this.S.getClass();
        if (this.U >= this.S.h()) {
            return Long.MAX_VALUE;
        }
        return this.S.d(this.U);
    }

    public final long N(long j) {
        o7f.p(j != -9223372036854775807L);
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
        pob zg3Var;
        char c = 1;
        this.O = true;
        is4 is4Var = this.a0;
        is4Var.getClass();
        ytf ytfVar = (ytf) this.N.b;
        String str = is4Var.t;
        int i = is4Var.T;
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
                    zg3Var = new kf1(str, i);
                    break;
                case 2:
                    zg3Var = new of1(i, is4Var.w);
                    break;
            }
            this.Q = zg3Var;
            zg3Var.a(this.x);
        }
        if (!ytfVar.g(is4Var)) {
            ji6.j(o40.j("Attempted to create decoder for unsupported MIME type: ", str));
            return;
        }
        yob p = ytfVar.p(is4Var);
        zg3Var = new zg3(p.getClass().getSimpleName().concat("Decoder"), p);
        this.Q = zg3Var;
        zg3Var.a(this.x);
    }

    public final void P(i73 i73Var) {
        li9 li9Var = i73Var.a;
        m94 m94Var = this.W;
        m94Var.a.m.e(27, new hx3(li9Var, (byte) 14));
        r94 r94Var = m94Var.a;
        r94Var.e0 = i73Var;
        r94Var.m.e(27, new hx3(i73Var, (byte) 11));
    }

    public final void Q() {
        this.R = null;
        this.U = -1;
        vob vobVar = this.S;
        if (vobVar != null) {
            vobVar.release();
            this.S = null;
        }
        vob vobVar2 = this.T;
        if (vobVar2 != null) {
            vobVar2.release();
            this.T = null;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            P((i73) message.obj);
            return true;
        }
        vrb.a();
        return false;
    }

    @Override // ei0
    public final String l() {
        return "TextRenderer";
    }

    @Override // ei0
    public final boolean n() {
        return this.Z;
    }

    @Override // ei0
    public final boolean o() {
        is4 is4Var = this.a0;
        if (is4Var != null) {
            if (Objects.equals(is4Var.t, "application/x-media3-cues")) {
                j73 j73Var = this.M;
                j73Var.getClass();
                if (j73Var.a(this.b0) == Long.MIN_VALUE) {
                    try {
                        a2a a2aVar = this.r;
                        a2aVar.getClass();
                        a2aVar.b();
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
                    vob vobVar = this.S;
                    long j = this.b0;
                    if (vobVar == null || vobVar.h() <= 0 || vobVar.d(vobVar.h() - 1) <= j) {
                        vob vobVar2 = this.T;
                        long j2 = this.b0;
                        if ((vobVar2 == null || vobVar2.h() <= 0 || vobVar2.d(vobVar2.h() - 1) <= j2) && this.R != null) {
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
            pob pobVar = this.Q;
            pobVar.getClass();
            pobVar.release();
            this.Q = null;
            this.P = (byte) 0;
        }
    }

    @Override // ei0
    public final void s(long j, boolean z, boolean z2) {
        this.b0 = j;
        j73 j73Var = this.M;
        if (j73Var != null) {
            j73Var.clear();
        }
        L();
        this.Y = false;
        this.Z = false;
        this.c0 = -9223372036854775807L;
        is4 is4Var = this.a0;
        if (is4Var == null || Objects.equals(is4Var.t, "application/x-media3-cues")) {
            return;
        }
        if (this.P == 0) {
            Q();
            pob pobVar = this.Q;
            pobVar.getClass();
            pobVar.flush();
            pobVar.a(this.x);
            return;
        }
        Q();
        pob pobVar2 = this.Q;
        pobVar2.getClass();
        pobVar2.release();
        this.Q = null;
        this.P = (byte) 0;
        O();
    }

    @Override // ei0
    public final void y(is4[] is4VarArr, long j, long j2, c67 c67Var) {
        is4 is4Var = is4VarArr[0];
        this.a0 = is4Var;
        if (Objects.equals(is4Var.t, "application/x-media3-cues")) {
            this.M = this.a0.U == 1 ? new m97() : new zq7((byte) 2);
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
