// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import j$.util.Objects;
import java.io.IOException;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class awb extends ei0 implements Handler.Callback {
    public final yef K;
    public final nc3 L;
    public j73 M;
    public final kx8 N;
    public boolean O;
    public byte P;
    public kob Q;
    public pob R;
    public qob S;
    public qob T;
    public int U;
    public final Handler V;
    public final l94 W;
    public final qq4 X;
    public boolean Y;
    public boolean Z;
    public hs4 a0;
    public long b0;
    public long c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public awb(l94 l94Var, Looper looper) {
        super(3);
        Handler handler;
        kx8 kx8Var = mob.A;
        this.W = l94Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = nmc.a;
            handler = new Handler(looper, this);
        }
        this.V = handler;
        this.N = kx8Var;
        this.K = new yef((byte) 16);
        this.L = new nc3(1, 0);
        this.X = new qq4((byte) 2);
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
        hs4 hs4Var = this.a0;
        hs4Var.getClass();
        boolean equals = Objects.equals(hs4Var.t, "application/x-media3-cues");
        Handler handler = this.V;
        int i = 5;
        boolean z3 = false;
        qq4 qq4Var = this.X;
        if (equals) {
            this.M.getClass();
            if (!this.Y && ((A = A(qq4Var, (nc3Var = this.L), 5)) != -3 || nc3Var.isEndOfStream())) {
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
                yu5 c = this.M.c(j);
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
            kob kobVar = this.Q;
            kobVar.getClass();
            kobVar.b(j);
            try {
                kob kobVar2 = this.Q;
                kobVar2.getClass();
                this.T = (qob) kobVar2.c();
            } catch (lob e) {
                jqd.d("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.a0, e);
                L();
                Q();
                kob kobVar3 = this.Q;
                kobVar3.getClass();
                kobVar3.release();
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
            qob qobVar = this.T;
            if (qobVar != null) {
                if (qobVar.isEndOfStream()) {
                    if (!z && M() == Long.MAX_VALUE) {
                        if (this.P == 2) {
                            Q();
                            kob kobVar4 = this.Q;
                            kobVar4.getClass();
                            kobVar4.release();
                            this.Q = null;
                            this.P = (byte) 0;
                            O();
                        } else {
                            Q();
                            this.Z = true;
                        }
                    }
                } else if (qobVar.timeUs <= j) {
                    qob qobVar2 = this.S;
                    if (qobVar2 != null) {
                        qobVar2.release();
                    }
                    this.U = qobVar.b(j);
                    this.S = qobVar;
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
                    qob qobVar3 = this.S;
                    j3 = b == -1 ? qobVar3.d(qobVar3.h() - 1) : qobVar3.d(b - 1);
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
                        pob pobVar = this.R;
                        if (pobVar == null) {
                            kob kobVar5 = this.Q;
                            kobVar5.getClass();
                            pobVar = (pob) kobVar5.d();
                            if (pobVar == null) {
                                return;
                            } else {
                                this.R = pobVar;
                            }
                        }
                        if (this.P == 1) {
                            pobVar.setFlags(4);
                            kob kobVar6 = this.Q;
                            kobVar6.getClass();
                            kobVar6.e(pobVar);
                            this.R = null;
                            this.P = (byte) 2;
                            return;
                        }
                        int A2 = A(qq4Var, pobVar, i);
                        if (A2 == -3 && !pobVar.isEndOfStream()) {
                            return;
                        }
                        if (A2 == -4) {
                            if (!pobVar.isEndOfStream()) {
                                if (j < pobVar.e - 1000000) {
                                    return;
                                }
                            }
                            long j7 = this.I;
                            long j8 = j - this.w;
                            if (j7 == -9223372036854775807L || j8 < j7 - 1000000) {
                                return;
                            }
                        }
                        int A3 = A(qq4Var, pobVar, 0);
                        if (A3 == -4) {
                            if (pobVar.isEndOfStream()) {
                                this.Y = true;
                                this.O = false;
                                z2 = false;
                            } else {
                                hs4 hs4Var2 = (hs4) qq4Var.c;
                                if (hs4Var2 == null) {
                                    return;
                                }
                                pobVar.r = hs4Var2.y;
                                pobVar.e();
                                z2 = this.O & (!pobVar.isKeyFrame());
                                this.O = z2;
                            }
                            if (!z2) {
                                kob kobVar7 = this.Q;
                                kobVar7.getClass();
                                kobVar7.e(pobVar);
                                this.R = null;
                            }
                        } else if (A3 == -3) {
                            return;
                        }
                        i = 5;
                    } catch (lob e2) {
                        jqd.d("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.a0, e2);
                        L();
                        Q();
                        kob kobVar8 = this.Q;
                        kobVar8.getClass();
                        kobVar8.release();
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
    public final int G(hs4 hs4Var) {
        boolean equals = Objects.equals(hs4Var.t, "application/x-media3-cues");
        String str = hs4Var.t;
        if (!equals) {
            kx8 kx8Var = this.N;
            kx8Var.getClass();
            if (!((utf) kx8Var.b).g(hs4Var) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                return tm7.l(str) ? d37.a(1, 0, 0, 0) : d37.a(0, 0, 0, 0);
            }
        }
        return d37.a(hs4Var.X == 0 ? 4 : 2, 0, 0, 0);
    }

    public final void K() {
        boolean z = Objects.equals(this.a0.t, "application/cea-608") || Objects.equals(this.a0.t, "application/x-mp4-cea-608") || Objects.equals(this.a0.t, "application/cea-708");
        String str = this.a0.t;
        if (z) {
            return;
        }
        prb.b(qaf.a("Legacy decoding is disabled, can't handle %s samples (expected %s).", str, "application/x-media3-cues"));
    }

    public final void L() {
        wu5 wu5Var = yu5.b;
        i73 i73Var = new i73(N(this.b0), ii9.e);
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
        k7f.p(j != -9223372036854775807L);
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
        kob zg3Var;
        char c = 1;
        this.O = true;
        hs4 hs4Var = this.a0;
        hs4Var.getClass();
        utf utfVar = (utf) this.N.b;
        String str = hs4Var.t;
        int i = hs4Var.T;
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
                    zg3Var = new of1(i, hs4Var.w);
                    break;
            }
            this.Q = zg3Var;
            zg3Var.a(this.x);
        }
        if (!utfVar.g(hs4Var)) {
            gi6.j(o40.j("Attempted to create decoder for unsupported MIME type: ", str));
            return;
        }
        tob p = utfVar.p(hs4Var);
        zg3Var = new zg3(p.getClass().getSimpleName().concat("Decoder"), p);
        this.Q = zg3Var;
        zg3Var.a(this.x);
    }

    public final void P(i73 i73Var) {
        ii9 ii9Var = i73Var.a;
        l94 l94Var = this.W;
        l94Var.a.m.e(27, new gx3(ii9Var, (byte) 14));
        q94 q94Var = l94Var.a;
        q94Var.e0 = i73Var;
        q94Var.m.e(27, new gx3(i73Var, (byte) 11));
    }

    public final void Q() {
        this.R = null;
        this.U = -1;
        qob qobVar = this.S;
        if (qobVar != null) {
            qobVar.release();
            this.S = null;
        }
        qob qobVar2 = this.T;
        if (qobVar2 != null) {
            qobVar2.release();
            this.T = null;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            P((i73) message.obj);
            return true;
        }
        prb.a();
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
        hs4 hs4Var = this.a0;
        if (hs4Var != null) {
            if (Objects.equals(hs4Var.t, "application/x-media3-cues")) {
                j73 j73Var = this.M;
                j73Var.getClass();
                if (j73Var.a(this.b0) == Long.MIN_VALUE) {
                    try {
                        x1a x1aVar = this.r;
                        x1aVar.getClass();
                        x1aVar.b();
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
                    qob qobVar = this.S;
                    long j = this.b0;
                    if (qobVar == null || qobVar.h() <= 0 || qobVar.d(qobVar.h() - 1) <= j) {
                        qob qobVar2 = this.T;
                        long j2 = this.b0;
                        if ((qobVar2 == null || qobVar2.h() <= 0 || qobVar2.d(qobVar2.h() - 1) <= j2) && this.R != null) {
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
            kob kobVar = this.Q;
            kobVar.getClass();
            kobVar.release();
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
        hs4 hs4Var = this.a0;
        if (hs4Var == null || Objects.equals(hs4Var.t, "application/x-media3-cues")) {
            return;
        }
        if (this.P == 0) {
            Q();
            kob kobVar = this.Q;
            kobVar.getClass();
            kobVar.flush();
            kobVar.a(this.x);
            return;
        }
        Q();
        kob kobVar2 = this.Q;
        kobVar2.getClass();
        kobVar2.release();
        this.Q = null;
        this.P = (byte) 0;
        O();
    }

    @Override // ei0
    public final void y(hs4[] hs4VarArr, long j, long j2, z57 z57Var) {
        hs4 hs4Var = hs4VarArr[0];
        this.a0 = hs4Var;
        if (Objects.equals(hs4Var.t, "application/x-media3-cues")) {
            this.M = this.a0.U == 1 ? new j97() : new wq7((byte) 2);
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
