// default package

import android.graphics.Bitmap;
import android.os.Trace;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class cu5 extends ei0 {
    public final gl0 K;
    public final nc3 L;
    public final ArrayDeque M;
    public boolean N;
    public boolean O;
    public bu5 P;
    public long Q;
    public long R;
    public byte S;
    public int T;
    public hs4 U;
    public hl0 V;
    public nc3 W;
    public t94 X;
    public Bitmap Y;
    public boolean Z;
    public gf1 a0;
    public gf1 b0;
    public int c0;
    public boolean d0;

    public cu5(gl0 gl0Var) {
        super(4);
        this.K = gl0Var;
        this.L = new nc3(0, 0);
        this.P = bu5.c;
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
            qq4 qq4Var = this.c;
            qq4Var.h();
            nc3 nc3Var = this.L;
            nc3Var.clear();
            int A = A(qq4Var, nc3Var, 2);
            if (A != -5) {
                if (A == -4) {
                    k7f.p(nc3Var.isEndOfStream());
                    this.N = true;
                    this.O = true;
                    return;
                }
                return;
            }
            hs4 hs4Var = (hs4) qq4Var.c;
            hs4Var.getClass();
            this.U = hs4Var;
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
        } catch (os5 e) {
            throw h(e, null, false, 4003);
        }
    }

    @Override // ei0
    public final int G(hs4 hs4Var) {
        return gl0.c(hs4Var);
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
                        k7f.l(fl0Var.a, "Non-EOS buffer came back from the decoder without bitmap.");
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
                hs4 hs4Var = this.U;
                int i = hs4Var.V;
                int i2 = hs4Var.W;
                boolean z = ((i == 1 && i2 == 1) || i == -1 || i2 == -1) ? false : true;
                gf1 gf1Var = this.a0;
                if (((Bitmap) gf1Var.c) == null) {
                    if (z) {
                        int i3 = gf1Var.a;
                        this.Y.getClass();
                        int width = this.Y.getWidth();
                        hs4 hs4Var2 = this.U;
                        hs4Var2.getClass();
                        int i4 = width / hs4Var2.V;
                        int height = this.Y.getHeight();
                        hs4 hs4Var3 = this.U;
                        hs4Var3.getClass();
                        int i5 = height / hs4Var3.W;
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
                            prb.a();
                            return false;
                        }
                        z2 = false;
                    }
                }
                if (z2 || j2 < 30000) {
                    t94 t94Var = this.X;
                    if (t94Var != null) {
                        long j3 = this.P.b;
                        this.U.getClass();
                        aa4 aa4Var = t94Var.a;
                        if (aa4Var.V) {
                            aa4Var.h.a(37).b();
                        }
                    }
                    long j4 = this.P.b;
                    gf1 gf1Var2 = this.a0;
                    gf1Var2.getClass();
                    long j5 = gf1Var2.b;
                    this.Q = j5;
                    while (!arrayDeque.isEmpty() && j5 >= ((bu5) arrayDeque.peek()).a) {
                        this.P = (bu5) arrayDeque.removeFirst();
                    }
                    this.T = 3;
                    if (z) {
                        gf1 gf1Var3 = this.a0;
                        gf1Var3.getClass();
                        int i8 = gf1Var3.a;
                        hs4 hs4Var4 = this.U;
                        hs4Var4.getClass();
                        int i9 = hs4Var4.W;
                        hs4 hs4Var5 = this.U;
                        hs4Var5.getClass();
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
        hs4 hs4Var;
        int i;
        nc3 nc3Var2;
        if (!this.Z || this.a0 == null) {
            qq4 qq4Var = this.c;
            qq4Var.h();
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
                int A = A(qq4Var, nc3Var3, 0);
                if (A == -5) {
                    hs4 hs4Var2 = (hs4) qq4Var.c;
                    hs4Var2.getClass();
                    this.U = hs4Var2;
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
                                    hs4 hs4Var3 = this.U;
                                    hs4Var3.getClass();
                                    this.Z = z2 || z3 || (hs4Var3.V == -1 || (i = (hs4Var = this.U).W) == -1 || i2 == (i * hs4Var.V) - 1);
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
                    prb.a();
                    return false;
                }
            }
        }
        return false;
    }

    public final void M() {
        if (this.d0) {
            hs4 hs4Var = this.U;
            hs4Var.getClass();
            int c = gl0.c(hs4Var);
            if (c != d37.a(4, 0, 0, 0) && c != d37.a(3, 0, 0, 0)) {
                throw h(new os5("Provided decoder factory can't create decoder for format."), this.U, false, 4005);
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

    @Override // ei0, fp8
    public final void d(int i, Object obj) {
        if (i == 15 || i != 23) {
            return;
        }
        this.X = (t94) obj;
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
        this.P = bu5.c;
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
    public final void y(hs4[] hs4VarArr, long j, long j2, z57 z57Var) {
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
            arrayDeque.add(new bu5(this.R, j2));
            return;
        }
        this.P = new bu5(-9223372036854775807L, j2);
    }
}
