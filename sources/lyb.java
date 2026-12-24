// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import j$.util.Objects;
import java.io.IOException;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class lyb extends ei0 implements Handler.Callback {
    public final lif K;
    public final ic3 L;
    public e73 M;
    public final wh8 N;
    public boolean O;
    public byte P;
    public wqb Q;
    public brb R;
    public crb S;
    public crb T;
    public int U;
    public final Handler V;
    public final j94 W;
    public final fn4 X;
    public boolean Y;
    public boolean Z;
    public is4 a0;
    public long b0;
    public long c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lyb(j94 j94Var, Looper looper) {
        super(3);
        Handler handler;
        wh8 wh8Var = yqb.A;
        this.W = j94Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = spc.a;
            handler = new Handler(looper, this);
        }
        this.V = handler;
        this.N = wh8Var;
        this.K = new lif((byte) 16);
        this.L = new ic3(1, 0);
        this.X = new fn4((byte) 3, false);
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
        r10 = new f73(r11, r5.getLong("d"), k41.b(new v41((byte) 1), r6));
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
        ic3 ic3Var;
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
        fn4 fn4Var = this.X;
        if (equals) {
            this.M.getClass();
            if (!this.Y && ((A = A(fn4Var, (ic3Var = this.L), 5)) != -3 || ic3Var.isEndOfStream())) {
                if (A == -4) {
                    if (!ic3Var.isEndOfStream()) {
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
                lv5 c = this.M.c(j);
                long d = this.M.d(j);
                d73 d73Var = new d73(N(d), c);
                if (handler != null) {
                    handler.obtainMessage(1, d73Var).sendToTarget();
                } else {
                    P(d73Var);
                }
                this.M.e(d);
            }
            this.b0 = j;
            return;
        }
        K();
        this.b0 = j;
        if (this.T == null) {
            wqb wqbVar = this.Q;
            wqbVar.getClass();
            wqbVar.b(j);
            try {
                wqb wqbVar2 = this.Q;
                wqbVar2.getClass();
                this.T = (crb) wqbVar2.c();
            } catch (xqb e) {
                rtd.d("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.a0, e);
                L();
                Q();
                wqb wqbVar3 = this.Q;
                wqbVar3.getClass();
                wqbVar3.release();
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
            crb crbVar = this.T;
            if (crbVar != null) {
                if (crbVar.isEndOfStream()) {
                    if (!z && M() == Long.MAX_VALUE) {
                        if (this.P == 2) {
                            Q();
                            wqb wqbVar4 = this.Q;
                            wqbVar4.getClass();
                            wqbVar4.release();
                            this.Q = null;
                            this.P = (byte) 0;
                            O();
                        } else {
                            Q();
                            this.Z = true;
                        }
                    }
                } else if (crbVar.timeUs <= j) {
                    crb crbVar2 = this.S;
                    if (crbVar2 != null) {
                        crbVar2.release();
                    }
                    this.U = crbVar.a(j);
                    this.S = crbVar;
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
                    crb crbVar3 = this.S;
                    j3 = a2 == -1 ? crbVar3.e(crbVar3.g() - 1) : crbVar3.e(a2 - 1);
                }
                d73 d73Var2 = new d73(N(j3), this.S.f(j));
                if (handler != null) {
                    handler.obtainMessage(1, d73Var2).sendToTarget();
                } else {
                    P(d73Var2);
                }
            }
            if (this.P != 2) {
                while (!this.Y) {
                    try {
                        brb brbVar = this.R;
                        if (brbVar == null) {
                            wqb wqbVar5 = this.Q;
                            wqbVar5.getClass();
                            brbVar = (brb) wqbVar5.d();
                            if (brbVar == null) {
                                return;
                            } else {
                                this.R = brbVar;
                            }
                        }
                        if (this.P == 1) {
                            brbVar.setFlags(4);
                            wqb wqbVar6 = this.Q;
                            wqbVar6.getClass();
                            wqbVar6.e(brbVar);
                            this.R = null;
                            this.P = (byte) 2;
                            return;
                        }
                        int A2 = A(fn4Var, brbVar, i);
                        if (A2 == -3 && !brbVar.isEndOfStream()) {
                            return;
                        }
                        if (A2 == -4) {
                            if (!brbVar.isEndOfStream()) {
                                if (j < brbVar.e - 1000000) {
                                    return;
                                }
                            }
                            long j7 = this.I;
                            long j8 = j - this.w;
                            if (j7 == -9223372036854775807L || j8 < j7 - 1000000) {
                                return;
                            }
                        }
                        int A3 = A(fn4Var, brbVar, 0);
                        if (A3 == -4) {
                            if (brbVar.isEndOfStream()) {
                                this.Y = true;
                                this.O = false;
                                z2 = false;
                            } else {
                                is4 is4Var2 = (is4) fn4Var.c;
                                if (is4Var2 == null) {
                                    return;
                                }
                                brbVar.r = is4Var2.y;
                                brbVar.d();
                                z2 = this.O & (!brbVar.isKeyFrame());
                                this.O = z2;
                            }
                            if (!z2) {
                                wqb wqbVar7 = this.Q;
                                wqbVar7.getClass();
                                wqbVar7.e(brbVar);
                                this.R = null;
                            }
                        } else if (A3 == -3) {
                            return;
                        }
                        i = 5;
                    } catch (xqb e2) {
                        rtd.d("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.a0, e2);
                        L();
                        Q();
                        wqb wqbVar8 = this.Q;
                        wqbVar8.getClass();
                        wqbVar8.release();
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
            wh8 wh8Var = this.N;
            wh8Var.getClass();
            if (!((gxf) wh8Var.b).g(is4Var) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                return yn7.l(str) ? j47.a(1, 0, 0, 0) : j47.a(0, 0, 0, 0);
            }
        }
        return j47.a(is4Var.X == 0 ? 4 : 2, 0, 0, 0);
    }

    public final void K() {
        boolean z = Objects.equals(this.a0.t, "application/cea-608") || Objects.equals(this.a0.t, "application/x-mp4-cea-608") || Objects.equals(this.a0.t, "application/cea-708");
        String str = this.a0.t;
        if (z) {
            return;
        }
        cub.b(zdf.a("Legacy decoding is disabled, can't handle %s samples (expected %s).", str, "application/x-media3-cues"));
    }

    public final void L() {
        jv5 jv5Var = lv5.b;
        d73 d73Var = new d73(N(this.b0), gk9.e);
        Handler handler = this.V;
        if (handler != null) {
            handler.obtainMessage(1, d73Var).sendToTarget();
        } else {
            P(d73Var);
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
        return this.S.e(this.U);
    }

    public final long N(long j) {
        vaf.p(j != -9223372036854775807L);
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
        wqb wg3Var;
        char c = 1;
        this.O = true;
        is4 is4Var = this.a0;
        is4Var.getClass();
        gxf gxfVar = (gxf) this.N.b;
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
                    wg3Var = new gf1(str, i);
                    break;
                case 2:
                    wg3Var = new kf1(i, is4Var.w);
                    break;
            }
            this.Q = wg3Var;
            wg3Var.a(this.x);
        }
        if (!gxfVar.g(is4Var)) {
            vi6.i(o40.j("Attempted to create decoder for unsupported MIME type: ", str));
            return;
        }
        frb n = gxfVar.n(is4Var);
        wg3Var = new wg3(n.getClass().getSimpleName().concat("Decoder"), n);
        this.Q = wg3Var;
        wg3Var.a(this.x);
    }

    public final void P(d73 d73Var) {
        gk9 gk9Var = d73Var.a;
        j94 j94Var = this.W;
        j94Var.a.m.e(27, new dx3(gk9Var, (byte) 15));
        o94 o94Var = j94Var.a;
        o94Var.e0 = d73Var;
        o94Var.m.e(27, new dx3(d73Var, (byte) 12));
    }

    public final void Q() {
        this.R = null;
        this.U = -1;
        crb crbVar = this.S;
        if (crbVar != null) {
            crbVar.release();
            this.S = null;
        }
        crb crbVar2 = this.T;
        if (crbVar2 != null) {
            crbVar2.release();
            this.T = null;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            P((d73) message.obj);
            return true;
        }
        cub.a();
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
                e73 e73Var = this.M;
                e73Var.getClass();
                if (e73Var.a(this.b0) == Long.MIN_VALUE) {
                    try {
                        t3a t3aVar = this.r;
                        t3aVar.getClass();
                        t3aVar.f();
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
                    crb crbVar = this.S;
                    long j = this.b0;
                    if (crbVar == null || crbVar.g() <= 0 || crbVar.e(crbVar.g() - 1) <= j) {
                        crb crbVar2 = this.T;
                        long j2 = this.b0;
                        if ((crbVar2 == null || crbVar2.g() <= 0 || crbVar2.e(crbVar2.g() - 1) <= j2) && this.R != null) {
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
            wqb wqbVar = this.Q;
            wqbVar.getClass();
            wqbVar.release();
            this.Q = null;
            this.P = (byte) 0;
        }
    }

    @Override // ei0
    public final void s(long j, boolean z, boolean z2) {
        this.b0 = j;
        e73 e73Var = this.M;
        if (e73Var != null) {
            e73Var.clear();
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
            wqb wqbVar = this.Q;
            wqbVar.getClass();
            wqbVar.flush();
            wqbVar.a(this.x);
            return;
        }
        Q();
        wqb wqbVar2 = this.Q;
        wqbVar2.getClass();
        wqbVar2.release();
        this.Q = null;
        this.P = (byte) 0;
        O();
    }

    @Override // ei0
    public final void y(is4[] is4VarArr, long j, long j2, f77 f77Var) {
        is4 is4Var = is4VarArr[0];
        this.a0 = is4Var;
        if (Objects.equals(is4Var.t, "application/x-media3-cues")) {
            this.M = this.a0.U == 1 ? new oa7() : new wl9((byte) 0);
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
