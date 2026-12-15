// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import j$.util.Objects;
import java.io.IOException;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class tvb extends ei0 implements Handler.Callback {
    public final oef K;
    public final nc3 L;
    public j73 M;
    public final hx8 N;
    public boolean O;
    public byte P;
    public dob Q;
    public iob R;
    public job S;
    public job T;
    public int U;
    public final Handler V;
    public final j94 W;
    public final oq4 X;
    public boolean Y;
    public boolean Z;
    public fs4 a0;
    public long b0;
    public long c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tvb(j94 j94Var, Looper looper) {
        super(3);
        Handler handler;
        hx8 hx8Var = fob.A;
        this.W = j94Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = gmc.a;
            handler = new Handler(looper, this);
        }
        this.V = handler;
        this.N = hx8Var;
        this.K = new oef((byte) 16);
        this.L = new nc3(1, 0);
        this.X = new oq4((byte) 2);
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
        fs4 fs4Var = this.a0;
        fs4Var.getClass();
        boolean equals = Objects.equals(fs4Var.t, "application/x-media3-cues");
        Handler handler = this.V;
        int i = 5;
        boolean z3 = false;
        oq4 oq4Var = this.X;
        if (equals) {
            this.M.getClass();
            if (!this.Y && ((A = A(oq4Var, (nc3Var = this.L), 5)) != -3 || nc3Var.isEndOfStream())) {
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
                wu5 c = this.M.c(j);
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
            dob dobVar = this.Q;
            dobVar.getClass();
            dobVar.b(j);
            try {
                dob dobVar2 = this.Q;
                dobVar2.getClass();
                this.T = (job) dobVar2.c();
            } catch (eob e) {
                zpd.d("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.a0, e);
                L();
                Q();
                dob dobVar3 = this.Q;
                dobVar3.getClass();
                dobVar3.release();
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
            job jobVar = this.T;
            if (jobVar != null) {
                if (jobVar.isEndOfStream()) {
                    if (!z && M() == Long.MAX_VALUE) {
                        if (this.P == 2) {
                            Q();
                            dob dobVar4 = this.Q;
                            dobVar4.getClass();
                            dobVar4.release();
                            this.Q = null;
                            this.P = (byte) 0;
                            O();
                        } else {
                            Q();
                            this.Z = true;
                        }
                    }
                } else if (jobVar.timeUs <= j) {
                    job jobVar2 = this.S;
                    if (jobVar2 != null) {
                        jobVar2.release();
                    }
                    this.U = jobVar.b(j);
                    this.S = jobVar;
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
                    job jobVar3 = this.S;
                    j3 = b == -1 ? jobVar3.d(jobVar3.h() - 1) : jobVar3.d(b - 1);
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
                        iob iobVar = this.R;
                        if (iobVar == null) {
                            dob dobVar5 = this.Q;
                            dobVar5.getClass();
                            iobVar = (iob) dobVar5.d();
                            if (iobVar == null) {
                                return;
                            } else {
                                this.R = iobVar;
                            }
                        }
                        if (this.P == 1) {
                            iobVar.setFlags(4);
                            dob dobVar6 = this.Q;
                            dobVar6.getClass();
                            dobVar6.e(iobVar);
                            this.R = null;
                            this.P = (byte) 2;
                            return;
                        }
                        int A2 = A(oq4Var, iobVar, i);
                        if (A2 == -3 && !iobVar.isEndOfStream()) {
                            return;
                        }
                        if (A2 == -4) {
                            if (!iobVar.isEndOfStream()) {
                                if (j < iobVar.e - 1000000) {
                                    return;
                                }
                            }
                            long j7 = this.I;
                            long j8 = j - this.w;
                            if (j7 == -9223372036854775807L || j8 < j7 - 1000000) {
                                return;
                            }
                        }
                        int A3 = A(oq4Var, iobVar, 0);
                        if (A3 == -4) {
                            if (iobVar.isEndOfStream()) {
                                this.Y = true;
                                this.O = false;
                                z2 = false;
                            } else {
                                fs4 fs4Var2 = (fs4) oq4Var.c;
                                if (fs4Var2 == null) {
                                    return;
                                }
                                iobVar.r = fs4Var2.y;
                                iobVar.e();
                                z2 = this.O & (!iobVar.isKeyFrame());
                                this.O = z2;
                            }
                            if (!z2) {
                                dob dobVar7 = this.Q;
                                dobVar7.getClass();
                                dobVar7.e(iobVar);
                                this.R = null;
                            }
                        } else if (A3 == -3) {
                            return;
                        }
                        i = 5;
                    } catch (eob e2) {
                        zpd.d("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.a0, e2);
                        L();
                        Q();
                        dob dobVar8 = this.Q;
                        dobVar8.getClass();
                        dobVar8.release();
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
    public final int G(fs4 fs4Var) {
        boolean equals = Objects.equals(fs4Var.t, "application/x-media3-cues");
        String str = fs4Var.t;
        if (!equals) {
            hx8 hx8Var = this.N;
            hx8Var.getClass();
            if (!((ktf) hx8Var.b).g(fs4Var) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                return qm7.l(str) ? a37.a(1, 0, 0, 0) : a37.a(0, 0, 0, 0);
            }
        }
        return a37.a(fs4Var.X == 0 ? 4 : 2, 0, 0, 0);
    }

    public final void K() {
        boolean z = Objects.equals(this.a0.t, "application/cea-608") || Objects.equals(this.a0.t, "application/x-mp4-cea-608") || Objects.equals(this.a0.t, "application/cea-708");
        String str = this.a0.t;
        if (z) {
            return;
        }
        irb.b(gaf.a("Legacy decoding is disabled, can't handle %s samples (expected %s).", str, "application/x-media3-cues"));
    }

    public final void L() {
        uu5 uu5Var = wu5.b;
        i73 i73Var = new i73(N(this.b0), fi9.e);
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
        a7f.p(j != -9223372036854775807L);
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
        dob zg3Var;
        char c = 1;
        this.O = true;
        fs4 fs4Var = this.a0;
        fs4Var.getClass();
        ktf ktfVar = (ktf) this.N.b;
        String str = fs4Var.t;
        int i = fs4Var.T;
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
                    zg3Var = new of1(i, fs4Var.w);
                    break;
            }
            this.Q = zg3Var;
            zg3Var.a(this.x);
        }
        if (!ktfVar.g(fs4Var)) {
            ei6.j(o40.j("Attempted to create decoder for unsupported MIME type: ", str));
            return;
        }
        mob p = ktfVar.p(fs4Var);
        zg3Var = new zg3(p.getClass().getSimpleName().concat("Decoder"), p);
        this.Q = zg3Var;
        zg3Var.a(this.x);
    }

    public final void P(i73 i73Var) {
        fi9 fi9Var = i73Var.a;
        j94 j94Var = this.W;
        j94Var.a.m.e(27, new ex3(fi9Var, (byte) 14));
        o94 o94Var = j94Var.a;
        o94Var.e0 = i73Var;
        o94Var.m.e(27, new ex3(i73Var, (byte) 11));
    }

    public final void Q() {
        this.R = null;
        this.U = -1;
        job jobVar = this.S;
        if (jobVar != null) {
            jobVar.release();
            this.S = null;
        }
        job jobVar2 = this.T;
        if (jobVar2 != null) {
            jobVar2.release();
            this.T = null;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            P((i73) message.obj);
            return true;
        }
        irb.a();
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
        fs4 fs4Var = this.a0;
        if (fs4Var != null) {
            if (Objects.equals(fs4Var.t, "application/x-media3-cues")) {
                j73 j73Var = this.M;
                j73Var.getClass();
                if (j73Var.a(this.b0) == Long.MIN_VALUE) {
                    try {
                        u1a u1aVar = this.r;
                        u1aVar.getClass();
                        u1aVar.b();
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
                    job jobVar = this.S;
                    long j = this.b0;
                    if (jobVar == null || jobVar.h() <= 0 || jobVar.d(jobVar.h() - 1) <= j) {
                        job jobVar2 = this.T;
                        long j2 = this.b0;
                        if ((jobVar2 == null || jobVar2.h() <= 0 || jobVar2.d(jobVar2.h() - 1) <= j2) && this.R != null) {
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
            dob dobVar = this.Q;
            dobVar.getClass();
            dobVar.release();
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
        fs4 fs4Var = this.a0;
        if (fs4Var == null || Objects.equals(fs4Var.t, "application/x-media3-cues")) {
            return;
        }
        if (this.P == 0) {
            Q();
            dob dobVar = this.Q;
            dobVar.getClass();
            dobVar.flush();
            dobVar.a(this.x);
            return;
        }
        Q();
        dob dobVar2 = this.Q;
        dobVar2.getClass();
        dobVar2.release();
        this.Q = null;
        this.P = (byte) 0;
        O();
    }

    @Override // ei0
    public final void y(fs4[] fs4VarArr, long j, long j2, w57 w57Var) {
        fs4 fs4Var = fs4VarArr[0];
        this.a0 = fs4Var;
        if (Objects.equals(fs4Var.t, "application/x-media3-cues")) {
            this.M = this.a0.U == 1 ? new g97() : new tq7((byte) 2);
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
