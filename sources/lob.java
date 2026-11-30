// default package

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import j$.util.Objects;
import java.io.IOException;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class lob extends vg0 implements Handler.Callback {
    public final w6f K;
    public final ba3 L;
    public x43 M;
    public final gh9 N;
    public boolean O;
    public byte P;
    public zgb Q;
    public ehb R;
    public fhb S;
    public fhb T;
    public int U;
    public final Handler V;
    public final w64 W;
    public final vn4 X;
    public boolean Y;
    public boolean Z;
    public ip4 a0;
    public long b0;
    public long c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lob(w64 w64Var, Looper looper) {
        super(3);
        Handler handler;
        gh9 gh9Var = bhb.A;
        this.W = w64Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = xec.a;
            handler = new Handler(looper, this);
        }
        this.V = handler;
        this.N = gh9Var;
        this.K = new w6f((byte) 16);
        this.L = new ba3(1, 0);
        this.X = new vn4((byte) 1, false);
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
        r10 = new y43(r11, r5.getLong("d"), f31.b(new q31((byte) 1), r6));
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
        ba3 ba3Var;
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
        ip4 ip4Var = this.a0;
        ip4Var.getClass();
        boolean equals = Objects.equals(ip4Var.t, "application/x-media3-cues");
        Handler handler = this.V;
        int i = 5;
        boolean z3 = false;
        vn4 vn4Var = this.X;
        if (equals) {
            this.M.getClass();
            if (!this.Y && ((A = A(vn4Var, (ba3Var = this.L), 5)) != -3 || ba3Var.isEndOfStream())) {
                if (A == -4) {
                    if (!ba3Var.isEndOfStream()) {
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
                op5 c = this.M.c(j);
                long d = this.M.d(j);
                w43 w43Var = new w43(N(d), c);
                if (handler != null) {
                    handler.obtainMessage(1, w43Var).sendToTarget();
                } else {
                    P(w43Var);
                }
                this.M.e(d);
            }
            this.b0 = j;
            return;
        }
        K();
        this.b0 = j;
        if (this.T == null) {
            zgb zgbVar = this.Q;
            zgbVar.getClass();
            zgbVar.b(j);
            try {
                zgb zgbVar2 = this.Q;
                zgbVar2.getClass();
                this.T = (fhb) zgbVar2.c();
            } catch (ahb e) {
                bid.d("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.a0, e);
                L();
                Q();
                zgb zgbVar3 = this.Q;
                zgbVar3.getClass();
                zgbVar3.release();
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
            fhb fhbVar = this.T;
            if (fhbVar != null) {
                if (fhbVar.isEndOfStream()) {
                    if (!z && M() == Long.MAX_VALUE) {
                        if (this.P == 2) {
                            Q();
                            zgb zgbVar4 = this.Q;
                            zgbVar4.getClass();
                            zgbVar4.release();
                            this.Q = null;
                            this.P = (byte) 0;
                            O();
                        } else {
                            Q();
                            this.Z = true;
                        }
                    }
                } else if (fhbVar.timeUs <= j) {
                    fhb fhbVar2 = this.S;
                    if (fhbVar2 != null) {
                        fhbVar2.release();
                    }
                    this.U = fhbVar.b(j);
                    this.S = fhbVar;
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
                    fhb fhbVar3 = this.S;
                    j3 = b == -1 ? fhbVar3.i(fhbVar3.q() - 1) : fhbVar3.i(b - 1);
                }
                w43 w43Var2 = new w43(N(j3), this.S.l(j));
                if (handler != null) {
                    handler.obtainMessage(1, w43Var2).sendToTarget();
                } else {
                    P(w43Var2);
                }
            }
            if (this.P != 2) {
                while (!this.Y) {
                    try {
                        ehb ehbVar = this.R;
                        if (ehbVar == null) {
                            zgb zgbVar5 = this.Q;
                            zgbVar5.getClass();
                            ehbVar = (ehb) zgbVar5.d();
                            if (ehbVar == null) {
                                return;
                            } else {
                                this.R = ehbVar;
                            }
                        }
                        if (this.P == 1) {
                            ehbVar.setFlags(4);
                            zgb zgbVar6 = this.Q;
                            zgbVar6.getClass();
                            zgbVar6.e(ehbVar);
                            this.R = null;
                            this.P = (byte) 2;
                            return;
                        }
                        int A2 = A(vn4Var, ehbVar, i);
                        if (A2 == -3 && !ehbVar.isEndOfStream()) {
                            return;
                        }
                        if (A2 == -4) {
                            if (!ehbVar.isEndOfStream()) {
                                if (j < ehbVar.e - 1000000) {
                                    return;
                                }
                            }
                            long j7 = this.I;
                            long j8 = j - this.w;
                            if (j7 == -9223372036854775807L || j8 < j7 - 1000000) {
                                return;
                            }
                        }
                        int A3 = A(vn4Var, ehbVar, 0);
                        if (A3 == -4) {
                            if (ehbVar.isEndOfStream()) {
                                this.Y = true;
                                this.O = false;
                                z2 = false;
                            } else {
                                ip4 ip4Var2 = (ip4) vn4Var.c;
                                if (ip4Var2 == null) {
                                    return;
                                }
                                ehbVar.r = ip4Var2.y;
                                ehbVar.d();
                                z2 = this.O & (!ehbVar.isKeyFrame());
                                this.O = z2;
                            }
                            if (!z2) {
                                zgb zgbVar7 = this.Q;
                                zgbVar7.getClass();
                                zgbVar7.e(ehbVar);
                                this.R = null;
                            }
                        } else if (A3 == -3) {
                            return;
                        }
                        i = 5;
                    } catch (ahb e2) {
                        bid.d("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.a0, e2);
                        L();
                        Q();
                        zgb zgbVar8 = this.Q;
                        zgbVar8.getClass();
                        zgbVar8.release();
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
    public final int G(ip4 ip4Var) {
        boolean equals = Objects.equals(ip4Var.t, "application/x-media3-cues");
        String str = ip4Var.t;
        if (!equals) {
            gh9 gh9Var = this.N;
            gh9Var.getClass();
            if (!((rlf) gh9Var.b).j(ip4Var) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                return lh7.l(str) ? uv6.a(1, 0, 0, 0) : uv6.a(0, 0, 0, 0);
            }
        }
        return uv6.a(ip4Var.X == 0 ? 4 : 2, 0, 0, 0);
    }

    public final void K() {
        boolean z = Objects.equals(this.a0.t, "application/cea-608") || Objects.equals(this.a0.t, "application/x-mp4-cea-608") || Objects.equals(this.a0.t, "application/cea-708");
        String str = this.a0.t;
        if (z) {
            return;
        }
        wtb.i(d2f.a("Legacy decoding is disabled, can't handle %s samples (expected %s).", str, "application/x-media3-cues"));
    }

    public final void L() {
        mp5 mp5Var = op5.b;
        w43 w43Var = new w43(N(this.b0), rb9.e);
        Handler handler = this.V;
        if (handler != null) {
            handler.obtainMessage(1, w43Var).sendToTarget();
        } else {
            P(w43Var);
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
        yye.p(j != -9223372036854775807L);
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
        zgb ne3Var;
        char c = 1;
        this.O = true;
        ip4 ip4Var = this.a0;
        ip4Var.getClass();
        rlf rlfVar = (rlf) this.N.b;
        String str = ip4Var.t;
        int i = ip4Var.T;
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
                    ne3Var = new yd1(str, i);
                    break;
                case 2:
                    ne3Var = new ce1(i, ip4Var.w);
                    break;
            }
            this.Q = ne3Var;
            ne3Var.a(this.x);
        }
        if (!rlfVar.j(ip4Var)) {
            kr5.i(b00.i("Attempted to create decoder for unsupported MIME type: ", str));
            return;
        }
        ihb s = rlfVar.s(ip4Var);
        ne3Var = new ne3(s.getClass().getSimpleName().concat("Decoder"), s);
        this.Q = ne3Var;
        ne3Var.a(this.x);
    }

    public final void P(w43 w43Var) {
        rb9 rb9Var = w43Var.a;
        w64 w64Var = this.W;
        w64Var.a.m.e(27, new ou3(rb9Var, (byte) 14));
        b74 b74Var = w64Var.a;
        b74Var.e0 = w43Var;
        b74Var.m.e(27, new ou3(w43Var, (byte) 11));
    }

    public final void Q() {
        this.R = null;
        this.U = -1;
        fhb fhbVar = this.S;
        if (fhbVar != null) {
            fhbVar.release();
            this.S = null;
        }
        fhb fhbVar2 = this.T;
        if (fhbVar2 != null) {
            fhbVar2.release();
            this.T = null;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            P((w43) message.obj);
            return true;
        }
        wtb.g();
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
        ip4 ip4Var = this.a0;
        if (ip4Var != null) {
            if (Objects.equals(ip4Var.t, "application/x-media3-cues")) {
                x43 x43Var = this.M;
                x43Var.getClass();
                if (x43Var.a(this.b0) == Long.MIN_VALUE) {
                    try {
                        jv9 jv9Var = this.r;
                        jv9Var.getClass();
                        jv9Var.g();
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
                    fhb fhbVar = this.S;
                    long j = this.b0;
                    if (fhbVar == null || fhbVar.q() <= 0 || fhbVar.i(fhbVar.q() - 1) <= j) {
                        fhb fhbVar2 = this.T;
                        long j2 = this.b0;
                        if ((fhbVar2 == null || fhbVar2.q() <= 0 || fhbVar2.i(fhbVar2.q() - 1) <= j2) && this.R != null) {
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
            zgb zgbVar = this.Q;
            zgbVar.getClass();
            zgbVar.release();
            this.Q = null;
            this.P = (byte) 0;
        }
    }

    @Override // vg0
    public final void s(long j, boolean z, boolean z2) {
        this.b0 = j;
        x43 x43Var = this.M;
        if (x43Var != null) {
            x43Var.clear();
        }
        L();
        this.Y = false;
        this.Z = false;
        this.c0 = -9223372036854775807L;
        ip4 ip4Var = this.a0;
        if (ip4Var == null || Objects.equals(ip4Var.t, "application/x-media3-cues")) {
            return;
        }
        if (this.P == 0) {
            Q();
            zgb zgbVar = this.Q;
            zgbVar.getClass();
            zgbVar.flush();
            zgbVar.a(this.x);
            return;
        }
        Q();
        zgb zgbVar2 = this.Q;
        zgbVar2.getClass();
        zgbVar2.release();
        this.Q = null;
        this.P = (byte) 0;
        O();
    }

    @Override // vg0
    public final void y(ip4[] ip4VarArr, long j, long j2, z07 z07Var) {
        ip4 ip4Var = ip4VarArr[0];
        this.a0 = ip4Var;
        if (Objects.equals(ip4Var.t, "application/x-media3-cues")) {
            this.M = this.a0.U == 1 ? new i47() : new yh2((byte) 2);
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
