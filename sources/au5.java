// default package

import android.graphics.Bitmap;
import android.os.Trace;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class au5 extends ei0 {
    public final gl0 K;
    public final nc3 L;
    public final ArrayDeque M;
    public boolean N;
    public boolean O;
    public zt5 P;
    public long Q;
    public long R;
    public byte S;
    public int T;
    public fs4 U;
    public hl0 V;
    public nc3 W;
    public r94 X;
    public Bitmap Y;
    public boolean Z;
    public gf1 a0;
    public gf1 b0;
    public int c0;
    public boolean d0;

    public au5(gl0 gl0Var) {
        super(4);
        this.K = gl0Var;
        this.L = new nc3(0, 0);
        this.P = zt5.c;
        this.M = new ArrayDeque();
        this.R = -9223372036854775807L;
        this.Q = -9223372036854775807L;
        this.S = (byte) 0;
        this.T = 1;
    }

    @Override // ei0
    public final void B(long j, long j2) {
        if (this.O) {
            return;
        }
        if (this.U == null) {
            oq4 oq4Var = this.c;
            oq4Var.c();
            nc3 nc3Var = this.L;
            nc3Var.clear();
            int A = A(oq4Var, nc3Var, 2);
            if (A != -5) {
                if (A == -4) {
                    a7f.p(nc3Var.isEndOfStream());
                    this.N = true;
                    this.O = true;
                    return;
                }
                return;
            }
            fs4 fs4Var = (fs4) oq4Var.c;
            fs4Var.getClass();
            this.U = fs4Var;
            this.d0 = true;
        }
        if (this.V == null) {
            M();
        }
        try {
            Trace.beginSection("drainAndFeedDecoder");
            while (K(j)) {
            }
            while (L(j)) {
            }
            Trace.endSection();
        } catch (ms5 e) {
            throw h(e, null, false, 4003);
        }
    }

    @Override // ei0
    public final int G(fs4 fs4Var) {
        return gl0.c(fs4Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:71:0x014c, code lost:
    
        if (r14 == ((r0 * r1.V) - 1)) goto L75;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean K(long j) {
        Bitmap bitmap;
        Bitmap bitmap2 = this.Y;
        if ((bitmap2 == null || this.a0 != null) && (this.T != 0 || this.n == 2)) {
            ArrayDeque arrayDeque = this.M;
            if (bitmap2 == null) {
                this.V.getClass();
                fl0 fl0Var = (fl0) this.V.c();
                if (fl0Var != null) {
                    if (!fl0Var.isEndOfStream()) {
                        a7f.l(fl0Var.a, "Non-EOS buffer came back from the decoder without bitmap.");
                        this.Y = fl0Var.a;
                        fl0Var.release();
                    } else {
                        if (this.S == 3) {
                            N();
                            this.U.getClass();
                            M();
                            return false;
                        }
                        fl0Var.release();
                        if (arrayDeque.isEmpty()) {
                            this.O = true;
                            return false;
                        }
                    }
                }
            }
            if (this.Z && this.Y != null && this.a0 != null) {
                this.U.getClass();
                fs4 fs4Var = this.U;
                int i = fs4Var.V;
                int i2 = fs4Var.W;
                boolean z = ((i == 1 && i2 == 1) || i == -1 || i2 == -1) ? false : true;
                gf1 gf1Var = this.a0;
                if (((Bitmap) gf1Var.c) == null) {
                    if (z) {
                        int i3 = gf1Var.a;
                        this.Y.getClass();
                        int width = this.Y.getWidth();
                        fs4 fs4Var2 = this.U;
                        fs4Var2.getClass();
                        int i4 = width / fs4Var2.V;
                        int height = this.Y.getHeight();
                        fs4 fs4Var3 = this.U;
                        fs4Var3.getClass();
                        int i5 = height / fs4Var3.W;
                        int i6 = this.U.V;
                        bitmap = Bitmap.createBitmap(this.Y, (i3 % i6) * i4, (i3 / i6) * i5, i4, i5);
                    } else {
                        bitmap = this.Y;
                        bitmap.getClass();
                    }
                    gf1Var.c = bitmap;
                }
                ((Bitmap) this.a0.c).getClass();
                long j2 = this.a0.b - j;
                boolean z2 = this.n == 2;
                int i7 = this.T;
                if (i7 != 0) {
                    if (i7 == 1) {
                        z2 = true;
                    } else {
                        if (i7 != 3) {
                            irb.a();
                            return false;
                        }
                        z2 = false;
                    }
                }
                if (z2 || j2 < 30000) {
                    r94 r94Var = this.X;
                    if (r94Var != null) {
                        long j3 = this.P.b;
                        this.U.getClass();
                        y94 y94Var = r94Var.a;
                        if (y94Var.V) {
                            y94Var.h.a(37).b();
                        }
                    }
                    long j4 = this.P.b;
                    gf1 gf1Var2 = this.a0;
                    gf1Var2.getClass();
                    long j5 = gf1Var2.b;
                    this.Q = j5;
                    while (!arrayDeque.isEmpty() && j5 >= ((zt5) arrayDeque.peek()).a) {
                        this.P = (zt5) arrayDeque.removeFirst();
                    }
                    this.T = 3;
                    if (z) {
                        gf1 gf1Var3 = this.a0;
                        gf1Var3.getClass();
                        int i8 = gf1Var3.a;
                        fs4 fs4Var4 = this.U;
                        fs4Var4.getClass();
                        int i9 = fs4Var4.W;
                        fs4 fs4Var5 = this.U;
                        fs4Var5.getClass();
                    }
                    this.Y = null;
                    this.a0 = this.b0;
                    this.b0 = null;
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0028, code lost:
    
        if (r3 != null) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00fc, code lost:
    
        if (r2 == false) goto L74;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean L(long j) {
        boolean z;
        nc3 nc3Var;
        fs4 fs4Var;
        int i;
        nc3 nc3Var2;
        if (!this.Z || this.a0 == null) {
            oq4 oq4Var = this.c;
            oq4Var.c();
            hl0 hl0Var = this.V;
            if (hl0Var != null && this.S != 3 && !this.N) {
                nc3 nc3Var3 = this.W;
                if (nc3Var3 == null) {
                    nc3Var3 = (nc3) hl0Var.d();
                    this.W = nc3Var3;
                }
                nc3 nc3Var4 = nc3Var3;
                if (this.S == 2) {
                    nc3Var4.setFlags(4);
                    hl0 hl0Var2 = this.V;
                    hl0Var2.getClass();
                    hl0Var2.e(this.W);
                    this.W = null;
                    this.S = (byte) 3;
                    return false;
                }
                int A = A(oq4Var, nc3Var3, 0);
                if (A == -5) {
                    fs4 fs4Var2 = (fs4) oq4Var.c;
                    fs4Var2.getClass();
                    this.U = fs4Var2;
                    this.d0 = true;
                    this.S = (byte) 2;
                    return true;
                }
                if (A == -4) {
                    this.W.e();
                    ByteBuffer byteBuffer = this.W.c;
                    if (byteBuffer == null || byteBuffer.remaining() <= 0) {
                        nc3 nc3Var5 = this.W;
                        nc3Var5.getClass();
                        if (!nc3Var5.isEndOfStream()) {
                            z = false;
                            if (z) {
                                nc3 nc3Var6 = this.W;
                                nc3Var6.getClass();
                                nc3Var6.a = this.U;
                                hl0 hl0Var3 = this.V;
                                hl0Var3.getClass();
                                nc3 nc3Var7 = this.W;
                                nc3Var7.getClass();
                                hl0Var3.e(nc3Var7);
                                this.c0 = 0;
                            }
                            nc3Var = this.W;
                            nc3Var.getClass();
                            if (nc3Var.isEndOfStream()) {
                                int i2 = this.c0;
                                long j2 = nc3Var.e;
                                gf1 gf1Var = new gf1();
                                gf1Var.a = i2;
                                gf1Var.b = j2;
                                this.b0 = gf1Var;
                                this.c0 = i2 + 1;
                                if (!this.Z) {
                                    boolean z2 = j2 - 30000 <= j && j <= 30000 + j2;
                                    gf1 gf1Var2 = this.a0;
                                    boolean z3 = gf1Var2 != null && gf1Var2.b <= j && j < j2;
                                    fs4 fs4Var3 = this.U;
                                    fs4Var3.getClass();
                                    this.Z = z2 || z3 || (fs4Var3.V == -1 || (i = (fs4Var = this.U).W) == -1 || i2 == (i * fs4Var.V) - 1);
                                    if (z3) {
                                    }
                                }
                                this.a0 = this.b0;
                                this.b0 = null;
                            } else {
                                this.Z = true;
                            }
                            nc3Var2 = this.W;
                            nc3Var2.getClass();
                            if (!nc3Var2.isEndOfStream()) {
                                this.N = true;
                                this.W = null;
                                return false;
                            }
                            long j3 = this.R;
                            nc3 nc3Var8 = this.W;
                            nc3Var8.getClass();
                            this.R = Math.max(j3, nc3Var8.e);
                            if (z) {
                                this.W = null;
                            } else {
                                nc3 nc3Var9 = this.W;
                                nc3Var9.getClass();
                                nc3Var9.clear();
                            }
                            return !this.Z;
                        }
                    }
                    z = true;
                    if (z) {
                    }
                    nc3Var = this.W;
                    nc3Var.getClass();
                    if (nc3Var.isEndOfStream()) {
                    }
                    nc3Var2 = this.W;
                    nc3Var2.getClass();
                    if (!nc3Var2.isEndOfStream()) {
                    }
                } else if (A != -3) {
                    irb.a();
                    return false;
                }
            }
        }
        return false;
    }

    public final void M() {
        if (this.d0) {
            fs4 fs4Var = this.U;
            fs4Var.getClass();
            int c = gl0.c(fs4Var);
            if (c != a37.a(4, 0, 0, 0) && c != a37.a(3, 0, 0, 0)) {
                throw h(new ms5("Provided decoder factory can't create decoder for format."), this.U, false, 4005);
            }
            hl0 hl0Var = this.V;
            if (hl0Var != null) {
                hl0Var.release();
            }
            this.V = new hl0(this.K.a);
            this.d0 = false;
        }
    }

    public final void N() {
        this.W = null;
        this.S = (byte) 0;
        this.R = -9223372036854775807L;
        hl0 hl0Var = this.V;
        if (hl0Var != null) {
            hl0Var.release();
            this.V = null;
        }
    }

    @Override // ei0, cp8
    public final void d(int i, Object obj) {
        if (i == 15 || i != 23) {
            return;
        }
        this.X = (r94) obj;
    }

    @Override // ei0
    public final String l() {
        return "ImageRenderer";
    }

    @Override // ei0
    public final boolean n() {
        return this.O;
    }

    @Override // ei0
    public final boolean o() {
        int i = this.T;
        if (i != 3) {
            return i == 0 && this.Z;
        }
        return true;
    }

    @Override // ei0
    public final void q() {
        this.U = null;
        this.P = zt5.c;
        this.M.clear();
        N();
    }

    @Override // ei0
    public final void r(boolean z, boolean z2) {
        this.T = z2 ? 1 : 0;
    }

    @Override // ei0
    public final void s(long j, boolean z, boolean z2) {
        this.T = Math.min(this.T, 1);
        this.O = false;
        this.N = false;
        this.Y = null;
        this.a0 = null;
        this.b0 = null;
        this.Z = false;
        this.W = null;
        hl0 hl0Var = this.V;
        if (hl0Var != null) {
            hl0Var.flush();
        }
        this.M.clear();
    }

    @Override // ei0
    public final void t() {
        N();
    }

    @Override // ei0
    public final void v() {
        N();
        this.T = Math.min(this.T, 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0023, code lost:
    
        if (r2 >= r6) goto L14;
     */
    @Override // ei0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(fs4[] fs4VarArr, long j, long j2, w57 w57Var) {
        if (this.P.b != -9223372036854775807L) {
            ArrayDeque arrayDeque = this.M;
            if (arrayDeque.isEmpty()) {
                long j3 = this.R;
                if (j3 != -9223372036854775807L) {
                    long j4 = this.Q;
                    if (j4 != -9223372036854775807L) {
                    }
                }
            }
            arrayDeque.add(new zt5(this.R, j2));
            return;
        }
        this.P = new zt5(-9223372036854775807L, j2);
    }
}
