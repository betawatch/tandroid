// default package

import android.graphics.Bitmap;
import android.os.Trace;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class iu5 extends ui0 {
    public final sl0 N;
    public final wb3 O;
    public final ArrayDeque P;
    public boolean Q;
    public boolean R;
    public hu5 S;
    public long T;
    public long U;
    public byte V;
    public int W;
    public dt4 X;
    public tl0 Y;
    public wb3 Z;
    public ha4 a0;
    public Bitmap b0;
    public boolean c0;
    public hf1 d0;
    public hf1 e0;
    public int f0;
    public boolean g0;

    public iu5(sl0 sl0Var) {
        super(4);
        this.N = sl0Var;
        this.O = new wb3(0, 0);
        this.S = hu5.c;
        this.P = new ArrayDeque();
        this.U = -9223372036854775807L;
        this.T = -9223372036854775807L;
        this.V = (byte) 0;
        this.W = 1;
    }

    @Override // ui0
    public final void B(long j, long j2) {
        if (this.R) {
            return;
        }
        if (this.X == null) {
            dy3 dy3Var = this.c;
            dy3Var.b();
            wb3 wb3Var = this.O;
            wb3Var.clear();
            int A = A(dy3Var, wb3Var, 2);
            if (A != -5) {
                if (A == -4) {
                    evh.q(wb3Var.isEndOfStream());
                    this.Q = true;
                    this.R = true;
                    return;
                }
                return;
            }
            dt4 dt4Var = (dt4) dy3Var.c;
            dt4Var.getClass();
            this.X = dt4Var;
            this.g0 = true;
        }
        if (this.Y == null) {
            M();
        }
        try {
            Trace.beginSection("drainAndFeedDecoder");
            while (K(j)) {
            }
            while (L(j)) {
            }
            Trace.endSection();
        } catch (vs5 e) {
            throw e(e, null, false, 4003);
        }
    }

    @Override // ui0
    public final int G(dt4 dt4Var) {
        return sl0.d(dt4Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:71:0x014c, code lost:
    
        if (r14 == ((r0 * r1.V) - 1)) goto L75;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean K(long j) {
        Bitmap bitmap;
        Bitmap bitmap2 = this.b0;
        if ((bitmap2 == null || this.d0 != null) && (this.W != 0 || this.n == 2)) {
            ArrayDeque arrayDeque = this.P;
            if (bitmap2 == null) {
                this.Y.getClass();
                rl0 rl0Var = (rl0) this.Y.c();
                if (rl0Var != null) {
                    if (!rl0Var.isEndOfStream()) {
                        evh.l(rl0Var.a, "Non-EOS buffer came back from the decoder without bitmap.");
                        this.b0 = rl0Var.a;
                        rl0Var.release();
                    } else {
                        if (this.V == 3) {
                            N();
                            this.X.getClass();
                            M();
                            return false;
                        }
                        rl0Var.release();
                        if (arrayDeque.isEmpty()) {
                            this.R = true;
                            return false;
                        }
                    }
                }
            }
            if (this.c0 && this.b0 != null && this.d0 != null) {
                this.X.getClass();
                dt4 dt4Var = this.X;
                int i = dt4Var.V;
                int i2 = dt4Var.W;
                boolean z = ((i == 1 && i2 == 1) || i == -1 || i2 == -1) ? false : true;
                hf1 hf1Var = this.d0;
                if (((Bitmap) hf1Var.c) == null) {
                    if (z) {
                        int i3 = hf1Var.a;
                        this.b0.getClass();
                        int width = this.b0.getWidth();
                        dt4 dt4Var2 = this.X;
                        dt4Var2.getClass();
                        int i4 = width / dt4Var2.V;
                        int height = this.b0.getHeight();
                        dt4 dt4Var3 = this.X;
                        dt4Var3.getClass();
                        int i5 = height / dt4Var3.W;
                        int i6 = this.X.V;
                        bitmap = Bitmap.createBitmap(this.b0, (i3 % i6) * i4, (i3 / i6) * i5, i4, i5);
                    } else {
                        bitmap = this.b0;
                        bitmap.getClass();
                    }
                    hf1Var.c = bitmap;
                }
                ((Bitmap) this.d0.c).getClass();
                long j2 = this.d0.b - j;
                boolean z2 = this.n == 2;
                int i7 = this.W;
                if (i7 != 0) {
                    if (i7 == 1) {
                        z2 = true;
                    } else {
                        if (i7 != 3) {
                            vce.a();
                            return false;
                        }
                        z2 = false;
                    }
                }
                if (z2 || j2 < 30000) {
                    ha4 ha4Var = this.a0;
                    if (ha4Var != null) {
                        long j3 = this.S.b;
                        this.X.getClass();
                        oa4 oa4Var = ha4Var.a;
                        if (oa4Var.Y) {
                            oa4Var.h.a(37).b();
                        }
                    }
                    long j4 = this.S.b;
                    hf1 hf1Var2 = this.d0;
                    hf1Var2.getClass();
                    long j5 = hf1Var2.b;
                    this.T = j5;
                    while (!arrayDeque.isEmpty() && j5 >= ((hu5) arrayDeque.peek()).a) {
                        this.S = (hu5) arrayDeque.removeFirst();
                    }
                    this.W = 3;
                    if (z) {
                        hf1 hf1Var3 = this.d0;
                        hf1Var3.getClass();
                        int i8 = hf1Var3.a;
                        dt4 dt4Var4 = this.X;
                        dt4Var4.getClass();
                        int i9 = dt4Var4.W;
                        dt4 dt4Var5 = this.X;
                        dt4Var5.getClass();
                    }
                    this.b0 = null;
                    this.d0 = this.e0;
                    this.e0 = null;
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
        wb3 wb3Var;
        dt4 dt4Var;
        int i;
        wb3 wb3Var2;
        if (!this.c0 || this.d0 == null) {
            dy3 dy3Var = this.c;
            dy3Var.b();
            tl0 tl0Var = this.Y;
            if (tl0Var != null && this.V != 3 && !this.Q) {
                wb3 wb3Var3 = this.Z;
                if (wb3Var3 == null) {
                    wb3Var3 = (wb3) tl0Var.d();
                    this.Z = wb3Var3;
                }
                wb3 wb3Var4 = wb3Var3;
                if (this.V == 2) {
                    wb3Var4.setFlags(4);
                    tl0 tl0Var2 = this.Y;
                    tl0Var2.getClass();
                    tl0Var2.e(this.Z);
                    this.Z = null;
                    this.V = (byte) 3;
                    return false;
                }
                int A = A(dy3Var, wb3Var3, 0);
                if (A == -5) {
                    dt4 dt4Var2 = (dt4) dy3Var.c;
                    dt4Var2.getClass();
                    this.X = dt4Var2;
                    this.g0 = true;
                    this.V = (byte) 2;
                    return true;
                }
                if (A == -4) {
                    this.Z.c();
                    ByteBuffer byteBuffer = this.Z.c;
                    if (byteBuffer == null || byteBuffer.remaining() <= 0) {
                        wb3 wb3Var5 = this.Z;
                        wb3Var5.getClass();
                        if (!wb3Var5.isEndOfStream()) {
                            z = false;
                            if (z) {
                                wb3 wb3Var6 = this.Z;
                                wb3Var6.getClass();
                                wb3Var6.a = this.X;
                                tl0 tl0Var3 = this.Y;
                                tl0Var3.getClass();
                                wb3 wb3Var7 = this.Z;
                                wb3Var7.getClass();
                                tl0Var3.e(wb3Var7);
                                this.f0 = 0;
                            }
                            wb3Var = this.Z;
                            wb3Var.getClass();
                            if (wb3Var.isEndOfStream()) {
                                int i2 = this.f0;
                                long j2 = wb3Var.e;
                                hf1 hf1Var = new hf1();
                                hf1Var.a = i2;
                                hf1Var.b = j2;
                                this.e0 = hf1Var;
                                this.f0 = i2 + 1;
                                if (!this.c0) {
                                    boolean z2 = j2 - 30000 <= j && j <= 30000 + j2;
                                    hf1 hf1Var2 = this.d0;
                                    boolean z3 = hf1Var2 != null && hf1Var2.b <= j && j < j2;
                                    dt4 dt4Var3 = this.X;
                                    dt4Var3.getClass();
                                    this.c0 = z2 || z3 || (dt4Var3.V == -1 || (i = (dt4Var = this.X).W) == -1 || i2 == (i * dt4Var.V) - 1);
                                    if (z3) {
                                    }
                                }
                                this.d0 = this.e0;
                                this.e0 = null;
                            } else {
                                this.c0 = true;
                            }
                            wb3Var2 = this.Z;
                            wb3Var2.getClass();
                            if (!wb3Var2.isEndOfStream()) {
                                this.Q = true;
                                this.Z = null;
                                return false;
                            }
                            long j3 = this.U;
                            wb3 wb3Var8 = this.Z;
                            wb3Var8.getClass();
                            this.U = Math.max(j3, wb3Var8.e);
                            if (z) {
                                this.Z = null;
                            } else {
                                wb3 wb3Var9 = this.Z;
                                wb3Var9.getClass();
                                wb3Var9.clear();
                            }
                            return !this.c0;
                        }
                    }
                    z = true;
                    if (z) {
                    }
                    wb3Var = this.Z;
                    wb3Var.getClass();
                    if (wb3Var.isEndOfStream()) {
                    }
                    wb3Var2 = this.Z;
                    wb3Var2.getClass();
                    if (!wb3Var2.isEndOfStream()) {
                    }
                } else if (A != -3) {
                    vce.a();
                    return false;
                }
            }
        }
        return false;
    }

    public final void M() {
        if (this.g0) {
            dt4 dt4Var = this.X;
            dt4Var.getClass();
            int d = sl0.d(dt4Var);
            if (d != g59.b(4, 0, 0, 0) && d != g59.b(3, 0, 0, 0)) {
                throw e(new vs5("Provided decoder factory can't create decoder for format."), this.X, false, 4005);
            }
            tl0 tl0Var = this.Y;
            if (tl0Var != null) {
                tl0Var.release();
            }
            this.Y = new tl0(this.N.a);
            this.g0 = false;
        }
    }

    public final void N() {
        this.Z = null;
        this.V = (byte) 0;
        this.U = -9223372036854775807L;
        tl0 tl0Var = this.Y;
        if (tl0Var != null) {
            tl0Var.release();
            this.Y = null;
        }
    }

    @Override // ui0, xo8
    public final void d(int i, Object obj) {
        if (i == 15 || i != 23) {
            return;
        }
        this.a0 = (ha4) obj;
    }

    @Override // ui0
    public final String i() {
        return "ImageRenderer";
    }

    @Override // ui0
    public final boolean l() {
        return this.R;
    }

    @Override // ui0
    public final boolean m() {
        int i = this.W;
        if (i != 3) {
            return i == 0 && this.c0;
        }
        return true;
    }

    @Override // ui0
    public final void p() {
        this.X = null;
        this.S = hu5.c;
        this.P.clear();
        N();
    }

    @Override // ui0
    public final void q(boolean z, boolean z2) {
        this.W = z2 ? 1 : 0;
    }

    @Override // ui0
    public final void r(long j, boolean z, boolean z2) {
        this.W = Math.min(this.W, 1);
        this.R = false;
        this.Q = false;
        this.b0 = null;
        this.d0 = null;
        this.e0 = null;
        this.c0 = false;
        this.Z = null;
        tl0 tl0Var = this.Y;
        if (tl0Var != null) {
            tl0Var.flush();
        }
        this.P.clear();
    }

    @Override // ui0
    public final void t() {
        N();
    }

    @Override // ui0
    public final void v() {
        N();
        this.W = Math.min(this.W, 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0023, code lost:
    
        if (r2 >= r6) goto L14;
     */
    @Override // ui0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(dt4[] dt4VarArr, long j, long j2, a67 a67Var) {
        if (this.S.b != -9223372036854775807L) {
            ArrayDeque arrayDeque = this.P;
            if (arrayDeque.isEmpty()) {
                long j3 = this.U;
                if (j3 != -9223372036854775807L) {
                    long j4 = this.T;
                    if (j4 != -9223372036854775807L) {
                    }
                }
            }
            arrayDeque.add(new hu5(this.U, j2));
            return;
        }
        this.S = new hu5(-9223372036854775807L, j2);
    }
}
