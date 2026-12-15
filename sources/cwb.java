// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import j$.util.Objects;
import java.io.IOException;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class cwb extends ei0 implements Handler.Callback {
    public final aff K;
    public final nc3 L;
    public j73 M;
    public final lx8 N;
    public boolean O;
    public byte P;
    public nob Q;
    public sob R;
    public tob S;
    public tob T;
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
    public cwb(m94 m94Var, Looper looper) {
        super(3);
        Handler handler;
        lx8 lx8Var = pob.A;
        this.W = m94Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = pmc.a;
            handler = new Handler(looper, this);
        }
        this.V = handler;
        this.N = lx8Var;
        this.K = new aff((byte) 16);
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
                zu5 c = this.M.c(j);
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
            nob nobVar = this.Q;
            nobVar.getClass();
            nobVar.b(j);
            try {
                nob nobVar2 = this.Q;
                nobVar2.getClass();
                this.T = (tob) nobVar2.c();
            } catch (oob e) {
                lqd.d("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.a0, e);
                L();
                Q();
                nob nobVar3 = this.Q;
                nobVar3.getClass();
                nobVar3.release();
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
            tob tobVar = this.T;
            if (tobVar != null) {
                if (tobVar.isEndOfStream()) {
                    if (!z && M() == Long.MAX_VALUE) {
                        if (this.P == 2) {
                            Q();
                            nob nobVar4 = this.Q;
                            nobVar4.getClass();
                            nobVar4.release();
                            this.Q = null;
                            this.P = (byte) 0;
                            O();
                        } else {
                            Q();
                            this.Z = true;
                        }
                    }
                } else if (tobVar.timeUs <= j) {
                    tob tobVar2 = this.S;
                    if (tobVar2 != null) {
                        tobVar2.release();
                    }
                    this.U = tobVar.b(j);
                    this.S = tobVar;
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
                    tob tobVar3 = this.S;
                    j3 = b == -1 ? tobVar3.d(tobVar3.h() - 1) : tobVar3.d(b - 1);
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
                        sob sobVar = this.R;
                        if (sobVar == null) {
                            nob nobVar5 = this.Q;
                            nobVar5.getClass();
                            sobVar = (sob) nobVar5.d();
                            if (sobVar == null) {
                                return;
                            } else {
                                this.R = sobVar;
                            }
                        }
                        if (this.P == 1) {
                            sobVar.setFlags(4);
                            nob nobVar6 = this.Q;
                            nobVar6.getClass();
                            nobVar6.e(sobVar);
                            this.R = null;
                            this.P = (byte) 2;
                            return;
                        }
                        int A2 = A(rq4Var, sobVar, i);
                        if (A2 == -3 && !sobVar.isEndOfStream()) {
                            return;
                        }
                        if (A2 == -4) {
                            if (!sobVar.isEndOfStream()) {
                                if (j < sobVar.e - 1000000) {
                                    return;
                                }
                            }
                            long j7 = this.I;
                            long j8 = j - this.w;
                            if (j7 == -9223372036854775807L || j8 < j7 - 1000000) {
                                return;
                            }
                        }
                        int A3 = A(rq4Var, sobVar, 0);
                        if (A3 == -4) {
                            if (sobVar.isEndOfStream()) {
                                this.Y = true;
                                this.O = false;
                                z2 = false;
                            } else {
                                is4 is4Var2 = (is4) rq4Var.c;
                                if (is4Var2 == null) {
                                    return;
                                }
                                sobVar.r = is4Var2.y;
                                sobVar.e();
                                z2 = this.O & (!sobVar.isKeyFrame());
                                this.O = z2;
                            }
                            if (!z2) {
                                nob nobVar7 = this.Q;
                                nobVar7.getClass();
                                nobVar7.e(sobVar);
                                this.R = null;
                            }
                        } else if (A3 == -3) {
                            return;
                        }
                        i = 5;
                    } catch (oob e2) {
                        lqd.d("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.a0, e2);
                        L();
                        Q();
                        nob nobVar8 = this.Q;
                        nobVar8.getClass();
                        nobVar8.release();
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
            lx8 lx8Var = this.N;
            lx8Var.getClass();
            if (!((wtf) lx8Var.b).g(is4Var) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                return um7.l(str) ? e37.a(1, 0, 0, 0) : e37.a(0, 0, 0, 0);
            }
        }
        return e37.a(is4Var.X == 0 ? 4 : 2, 0, 0, 0);
    }

    public final void K() {
        boolean z = Objects.equals(this.a0.t, "application/cea-608") || Objects.equals(this.a0.t, "application/x-mp4-cea-608") || Objects.equals(this.a0.t, "application/cea-708");
        String str = this.a0.t;
        if (z) {
            return;
        }
        trb.b(saf.a("Legacy decoding is disabled, can't handle %s samples (expected %s).", str, "application/x-media3-cues"));
    }

    public final void L() {
        xu5 xu5Var = zu5.b;
        i73 i73Var = new i73(N(this.b0), ji9.e);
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
        m7f.p(j != -9223372036854775807L);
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
        nob zg3Var;
        char c = 1;
        this.O = true;
        is4 is4Var = this.a0;
        is4Var.getClass();
        wtf wtfVar = (wtf) this.N.b;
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
        if (!wtfVar.g(is4Var)) {
            hi6.j(o40.j("Attempted to create decoder for unsupported MIME type: ", str));
            return;
        }
        wob p = wtfVar.p(is4Var);
        zg3Var = new zg3(p.getClass().getSimpleName().concat("Decoder"), p);
        this.Q = zg3Var;
        zg3Var.a(this.x);
    }

    public final void P(i73 i73Var) {
        ji9 ji9Var = i73Var.a;
        m94 m94Var = this.W;
        m94Var.a.m.e(27, new hx3(ji9Var, (byte) 14));
        r94 r94Var = m94Var.a;
        r94Var.e0 = i73Var;
        r94Var.m.e(27, new hx3(i73Var, (byte) 11));
    }

    public final void Q() {
        this.R = null;
        this.U = -1;
        tob tobVar = this.S;
        if (tobVar != null) {
            tobVar.release();
            this.S = null;
        }
        tob tobVar2 = this.T;
        if (tobVar2 != null) {
            tobVar2.release();
            this.T = null;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            P((i73) message.obj);
            return true;
        }
        trb.a();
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
                        y1a y1aVar = this.r;
                        y1aVar.getClass();
                        y1aVar.b();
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
                    tob tobVar = this.S;
                    long j = this.b0;
                    if (tobVar == null || tobVar.h() <= 0 || tobVar.d(tobVar.h() - 1) <= j) {
                        tob tobVar2 = this.T;
                        long j2 = this.b0;
                        if ((tobVar2 == null || tobVar2.h() <= 0 || tobVar2.d(tobVar2.h() - 1) <= j2) && this.R != null) {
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
            nob nobVar = this.Q;
            nobVar.getClass();
            nobVar.release();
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
            nob nobVar = this.Q;
            nobVar.getClass();
            nobVar.flush();
            nobVar.a(this.x);
            return;
        }
        Q();
        nob nobVar2 = this.Q;
        nobVar2.getClass();
        nobVar2.release();
        this.Q = null;
        this.P = (byte) 0;
        O();
    }

    @Override // ei0
    public final void y(is4[] is4VarArr, long j, long j2, a67 a67Var) {
        is4 is4Var = is4VarArr[0];
        this.a0 = is4Var;
        if (Objects.equals(is4Var.t, "application/x-media3-cues")) {
            this.M = this.a0.U == 1 ? new k97() : new xq7((byte) 2);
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
