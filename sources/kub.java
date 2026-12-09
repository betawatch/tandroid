// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import j$.util.Objects;
import java.io.IOException;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class kub extends di0 implements Handler.Callback {
    public final edf K;
    public final bc3 L;
    public x63 M;
    public final sm9 N;
    public boolean O;
    public byte P;
    public wmb Q;
    public bnb R;
    public cnb S;
    public cnb T;
    public int U;
    public final Handler V;
    public final w84 W;
    public final dq4 X;
    public boolean Y;
    public boolean Z;
    public ur4 a0;
    public long b0;
    public long c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kub(w84 w84Var, Looper looper) {
        super(3);
        Handler handler;
        sm9 sm9Var = ymb.A;
        this.W = w84Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = wkc.a;
            handler = new Handler(looper, this);
        }
        this.V = handler;
        this.N = sm9Var;
        this.K = new edf((byte) 16);
        this.L = new bc3(1, 0);
        this.X = new dq4((byte) 2);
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
        r10 = new y63(r11, r5.getLong("d"), n41.b(new y41((byte) 1), r6));
        r0.clear();
        r9 = r22.M.b(r10, r23);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0075, code lost:
    
        if (r13 >= (r5 - 1000000)) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0063, code lost:
    
        if (r8 == (-3)) goto L26;
     */
    @Override // di0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(long j, long j2) {
        boolean z;
        boolean z2;
        long j3;
        bc3 bc3Var;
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
        ur4 ur4Var = this.a0;
        ur4Var.getClass();
        boolean equals = Objects.equals(ur4Var.t, "application/x-media3-cues");
        Handler handler = this.V;
        int i = 5;
        boolean z3 = false;
        dq4 dq4Var = this.X;
        if (equals) {
            this.M.getClass();
            if (!this.Y && ((A = A(dq4Var, (bc3Var = this.L), 5)) != -3 || bc3Var.isEndOfStream())) {
                if (A == -4) {
                    if (!bc3Var.isEndOfStream()) {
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
                cu5 c = this.M.c(j);
                long d = this.M.d(j);
                w63 w63Var = new w63(N(d), c);
                if (handler != null) {
                    handler.obtainMessage(1, w63Var).sendToTarget();
                } else {
                    P(w63Var);
                }
                this.M.e(d);
            }
            this.b0 = j;
            return;
        }
        K();
        this.b0 = j;
        if (this.T == null) {
            wmb wmbVar = this.Q;
            wmbVar.getClass();
            wmbVar.b(j);
            try {
                wmb wmbVar2 = this.Q;
                wmbVar2.getClass();
                this.T = (cnb) wmbVar2.c();
            } catch (xmb e) {
                ood.d("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.a0, e);
                L();
                Q();
                wmb wmbVar3 = this.Q;
                wmbVar3.getClass();
                wmbVar3.release();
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
            cnb cnbVar = this.T;
            if (cnbVar != null) {
                if (cnbVar.isEndOfStream()) {
                    if (!z && M() == Long.MAX_VALUE) {
                        if (this.P == 2) {
                            Q();
                            wmb wmbVar4 = this.Q;
                            wmbVar4.getClass();
                            wmbVar4.release();
                            this.Q = null;
                            this.P = (byte) 0;
                            O();
                        } else {
                            Q();
                            this.Z = true;
                        }
                    }
                } else if (cnbVar.timeUs <= j) {
                    cnb cnbVar2 = this.S;
                    if (cnbVar2 != null) {
                        cnbVar2.release();
                    }
                    this.U = cnbVar.g(j);
                    this.S = cnbVar;
                    this.T = null;
                    z = true;
                }
            }
            if (z) {
                this.S.getClass();
                int g = this.S.g(j);
                if (g == 0 || this.S.q() == 0) {
                    j3 = this.S.timeUs;
                } else {
                    cnb cnbVar3 = this.S;
                    j3 = g == -1 ? cnbVar3.i(cnbVar3.q() - 1) : cnbVar3.i(g - 1);
                }
                w63 w63Var2 = new w63(N(j3), this.S.m(j));
                if (handler != null) {
                    handler.obtainMessage(1, w63Var2).sendToTarget();
                } else {
                    P(w63Var2);
                }
            }
            if (this.P != 2) {
                while (!this.Y) {
                    try {
                        bnb bnbVar = this.R;
                        if (bnbVar == null) {
                            wmb wmbVar5 = this.Q;
                            wmbVar5.getClass();
                            bnbVar = (bnb) wmbVar5.d();
                            if (bnbVar == null) {
                                return;
                            } else {
                                this.R = bnbVar;
                            }
                        }
                        if (this.P == 1) {
                            bnbVar.setFlags(4);
                            wmb wmbVar6 = this.Q;
                            wmbVar6.getClass();
                            wmbVar6.e(bnbVar);
                            this.R = null;
                            this.P = (byte) 2;
                            return;
                        }
                        int A2 = A(dq4Var, bnbVar, i);
                        if (A2 == -3 && !bnbVar.isEndOfStream()) {
                            return;
                        }
                        if (A2 == -4) {
                            if (!bnbVar.isEndOfStream()) {
                                if (j < bnbVar.e - 1000000) {
                                    return;
                                }
                            }
                            long j7 = this.I;
                            long j8 = j - this.w;
                            if (j7 == -9223372036854775807L || j8 < j7 - 1000000) {
                                return;
                            }
                        }
                        int A3 = A(dq4Var, bnbVar, 0);
                        if (A3 == -4) {
                            if (bnbVar.isEndOfStream()) {
                                this.Y = true;
                                this.O = false;
                                z2 = false;
                            } else {
                                ur4 ur4Var2 = (ur4) dq4Var.c;
                                if (ur4Var2 == null) {
                                    return;
                                }
                                bnbVar.r = ur4Var2.y;
                                bnbVar.c();
                                z2 = this.O & (!bnbVar.isKeyFrame());
                                this.O = z2;
                            }
                            if (!z2) {
                                wmb wmbVar7 = this.Q;
                                wmbVar7.getClass();
                                wmbVar7.e(bnbVar);
                                this.R = null;
                            }
                        } else if (A3 == -3) {
                            return;
                        }
                        i = 5;
                    } catch (xmb e2) {
                        ood.d("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.a0, e2);
                        L();
                        Q();
                        wmb wmbVar8 = this.Q;
                        wmbVar8.getClass();
                        wmbVar8.release();
                        this.Q = null;
                        this.P = (byte) 0;
                        O();
                        return;
                    }
                }
            }
        }
    }

    @Override // di0
    public final int G(ur4 ur4Var) {
        boolean equals = Objects.equals(ur4Var.t, "application/x-media3-cues");
        String str = ur4Var.t;
        if (!equals) {
            sm9 sm9Var = this.N;
            sm9Var.getClass();
            if (!((zrf) sm9Var.b).j(ur4Var) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                return gm7.l(str) ? j07.a(1, 0, 0, 0) : j07.a(0, 0, 0, 0);
            }
        }
        return j07.a(ur4Var.X == 0 ? 4 : 2, 0, 0, 0);
    }

    public final void K() {
        boolean z = Objects.equals(this.a0.t, "application/cea-608") || Objects.equals(this.a0.t, "application/x-mp4-cea-608") || Objects.equals(this.a0.t, "application/cea-708");
        String str = this.a0.t;
        if (z) {
            return;
        }
        bqb.d(t8f.a("Legacy decoding is disabled, can't handle %s samples (expected %s).", str, "application/x-media3-cues"));
    }

    public final void L() {
        au5 au5Var = cu5.b;
        w63 w63Var = new w63(N(this.b0), mh9.e);
        Handler handler = this.V;
        if (handler != null) {
            handler.obtainMessage(1, w63Var).sendToTarget();
        } else {
            P(w63Var);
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
        p5f.p(j != -9223372036854775807L);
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
        wmb og3Var;
        char c = 1;
        this.O = true;
        ur4 ur4Var = this.a0;
        ur4Var.getClass();
        zrf zrfVar = (zrf) this.N.b;
        String str = ur4Var.t;
        int i = ur4Var.T;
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
                    og3Var = new hf1(str, i);
                    break;
                case 2:
                    og3Var = new lf1(i, ur4Var.w);
                    break;
            }
            this.Q = og3Var;
            og3Var.a(this.x);
        }
        if (!zrfVar.j(ur4Var)) {
            jh6.j(k10.i("Attempted to create decoder for unsupported MIME type: ", str));
            return;
        }
        fnb v = zrfVar.v(ur4Var);
        og3Var = new og3(v.getClass().getSimpleName().concat("Decoder"), v);
        this.Q = og3Var;
        og3Var.a(this.x);
    }

    public final void P(w63 w63Var) {
        mh9 mh9Var = w63Var.a;
        w84 w84Var = this.W;
        w84Var.a.m.e(27, new nw3(mh9Var, (byte) 15));
        b94 b94Var = w84Var.a;
        b94Var.e0 = w63Var;
        b94Var.m.e(27, new nw3(w63Var, (byte) 12));
    }

    public final void Q() {
        this.R = null;
        this.U = -1;
        cnb cnbVar = this.S;
        if (cnbVar != null) {
            cnbVar.release();
            this.S = null;
        }
        cnb cnbVar2 = this.T;
        if (cnbVar2 != null) {
            cnbVar2.release();
            this.T = null;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            P((w63) message.obj);
            return true;
        }
        bqb.b();
        return false;
    }

    @Override // di0
    public final String i() {
        return "TextRenderer";
    }

    @Override // di0
    public final boolean n() {
        return this.Z;
    }

    @Override // di0
    public final boolean o() {
        ur4 ur4Var = this.a0;
        if (ur4Var != null) {
            if (Objects.equals(ur4Var.t, "application/x-media3-cues")) {
                x63 x63Var = this.M;
                x63Var.getClass();
                if (x63Var.a(this.b0) == Long.MIN_VALUE) {
                    try {
                        x0a x0aVar = this.r;
                        x0aVar.getClass();
                        x0aVar.f();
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
                    cnb cnbVar = this.S;
                    long j = this.b0;
                    if (cnbVar == null || cnbVar.q() <= 0 || cnbVar.i(cnbVar.q() - 1) <= j) {
                        cnb cnbVar2 = this.T;
                        long j2 = this.b0;
                        if ((cnbVar2 == null || cnbVar2.q() <= 0 || cnbVar2.i(cnbVar2.q() - 1) <= j2) && this.R != null) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    @Override // di0
    public final void q() {
        this.a0 = null;
        this.c0 = -9223372036854775807L;
        L();
        this.b0 = -9223372036854775807L;
        if (this.Q != null) {
            Q();
            wmb wmbVar = this.Q;
            wmbVar.getClass();
            wmbVar.release();
            this.Q = null;
            this.P = (byte) 0;
        }
    }

    @Override // di0
    public final void s(long j, boolean z, boolean z2) {
        this.b0 = j;
        x63 x63Var = this.M;
        if (x63Var != null) {
            x63Var.clear();
        }
        L();
        this.Y = false;
        this.Z = false;
        this.c0 = -9223372036854775807L;
        ur4 ur4Var = this.a0;
        if (ur4Var == null || Objects.equals(ur4Var.t, "application/x-media3-cues")) {
            return;
        }
        if (this.P == 0) {
            Q();
            wmb wmbVar = this.Q;
            wmbVar.getClass();
            wmbVar.flush();
            wmbVar.a(this.x);
            return;
        }
        Q();
        wmb wmbVar2 = this.Q;
        wmbVar2.getClass();
        wmbVar2.release();
        this.Q = null;
        this.P = (byte) 0;
        O();
    }

    @Override // di0
    public final void y(ur4[] ur4VarArr, long j, long j2, n57 n57Var) {
        ur4 ur4Var = ur4VarArr[0];
        this.a0 = ur4Var;
        if (Objects.equals(ur4Var.t, "application/x-media3-cues")) {
            this.M = this.a0.U == 1 ? new x87() : new kq7((byte) 2);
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
