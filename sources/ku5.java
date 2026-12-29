// default package

import android.graphics.Bitmap;
import android.os.Trace;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ku5 extends ui0 {
    public final sl0 N;
    public final xb3 O;
    public final ArrayDeque P;
    public boolean Q;
    public boolean R;
    public ju5 S;
    public long T;
    public long U;
    public byte V;
    public int W;
    public et4 X;
    public tl0 Y;
    public xb3 Z;
    public ia4 a0;
    public Bitmap b0;
    public boolean c0;
    public if1 d0;
    public if1 e0;
    public int f0;
    public boolean g0;

    public ku5(sl0 sl0Var) {
        super(4);
        this.N = sl0Var;
        this.O = new xb3(0, 0);
        this.S = ju5.c;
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
            ey3 ey3Var = this.c;
            ey3Var.b();
            xb3 xb3Var = this.O;
            xb3Var.clear();
            int A = A(ey3Var, xb3Var, 2);
            if (A != -5) {
                if (A == -4) {
                    wyh.q(xb3Var.isEndOfStream());
                    this.Q = true;
                    this.R = true;
                    return;
                }
                return;
            }
            et4 et4Var = (et4) ey3Var.c;
            et4Var.getClass();
            this.X = et4Var;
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
        } catch (xs5 e) {
            throw e(e, null, false, 4003);
        }
    }

    @Override // ui0
    public final int G(et4 et4Var) {
        return sl0.d(et4Var);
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
                        wyh.l(rl0Var.a, "Non-EOS buffer came back from the decoder without bitmap.");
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
                et4 et4Var = this.X;
                int i = et4Var.V;
                int i2 = et4Var.W;
                boolean z = ((i == 1 && i2 == 1) || i == -1 || i2 == -1) ? false : true;
                if1 if1Var = this.d0;
                if (((Bitmap) if1Var.c) == null) {
                    if (z) {
                        int i3 = if1Var.a;
                        this.b0.getClass();
                        int width = this.b0.getWidth();
                        et4 et4Var2 = this.X;
                        et4Var2.getClass();
                        int i4 = width / et4Var2.V;
                        int height = this.b0.getHeight();
                        et4 et4Var3 = this.X;
                        et4Var3.getClass();
                        int i5 = height / et4Var3.W;
                        int i6 = this.X.V;
                        bitmap = Bitmap.createBitmap(this.b0, (i3 % i6) * i4, (i3 / i6) * i5, i4, i5);
                    } else {
                        bitmap = this.b0;
                        bitmap.getClass();
                    }
                    if1Var.c = bitmap;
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
                            rfe.a();
                            return false;
                        }
                        z2 = false;
                    }
                }
                if (z2 || j2 < 30000) {
                    ia4 ia4Var = this.a0;
                    if (ia4Var != null) {
                        long j3 = this.S.b;
                        this.X.getClass();
                        pa4 pa4Var = ia4Var.a;
                        if (pa4Var.Y) {
                            pa4Var.h.a(37).b();
                        }
                    }
                    long j4 = this.S.b;
                    if1 if1Var2 = this.d0;
                    if1Var2.getClass();
                    long j5 = if1Var2.b;
                    this.T = j5;
                    while (!arrayDeque.isEmpty() && j5 >= ((ju5) arrayDeque.peek()).a) {
                        this.S = (ju5) arrayDeque.removeFirst();
                    }
                    this.W = 3;
                    if (z) {
                        if1 if1Var3 = this.d0;
                        if1Var3.getClass();
                        int i8 = if1Var3.a;
                        et4 et4Var4 = this.X;
                        et4Var4.getClass();
                        int i9 = et4Var4.W;
                        et4 et4Var5 = this.X;
                        et4Var5.getClass();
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
        xb3 xb3Var;
        et4 et4Var;
        int i;
        xb3 xb3Var2;
        if (!this.c0 || this.d0 == null) {
            ey3 ey3Var = this.c;
            ey3Var.b();
            tl0 tl0Var = this.Y;
            if (tl0Var != null && this.V != 3 && !this.Q) {
                xb3 xb3Var3 = this.Z;
                if (xb3Var3 == null) {
                    xb3Var3 = (xb3) tl0Var.d();
                    this.Z = xb3Var3;
                }
                xb3 xb3Var4 = xb3Var3;
                if (this.V == 2) {
                    xb3Var4.setFlags(4);
                    tl0 tl0Var2 = this.Y;
                    tl0Var2.getClass();
                    tl0Var2.e(this.Z);
                    this.Z = null;
                    this.V = (byte) 3;
                    return false;
                }
                int A = A(ey3Var, xb3Var3, 0);
                if (A == -5) {
                    et4 et4Var2 = (et4) ey3Var.c;
                    et4Var2.getClass();
                    this.X = et4Var2;
                    this.g0 = true;
                    this.V = (byte) 2;
                    return true;
                }
                if (A == -4) {
                    this.Z.c();
                    ByteBuffer byteBuffer = this.Z.c;
                    if (byteBuffer == null || byteBuffer.remaining() <= 0) {
                        xb3 xb3Var5 = this.Z;
                        xb3Var5.getClass();
                        if (!xb3Var5.isEndOfStream()) {
                            z = false;
                            if (z) {
                                xb3 xb3Var6 = this.Z;
                                xb3Var6.getClass();
                                xb3Var6.a = this.X;
                                tl0 tl0Var3 = this.Y;
                                tl0Var3.getClass();
                                xb3 xb3Var7 = this.Z;
                                xb3Var7.getClass();
                                tl0Var3.e(xb3Var7);
                                this.f0 = 0;
                            }
                            xb3Var = this.Z;
                            xb3Var.getClass();
                            if (xb3Var.isEndOfStream()) {
                                int i2 = this.f0;
                                long j2 = xb3Var.e;
                                if1 if1Var = new if1();
                                if1Var.a = i2;
                                if1Var.b = j2;
                                this.e0 = if1Var;
                                this.f0 = i2 + 1;
                                if (!this.c0) {
                                    boolean z2 = j2 - 30000 <= j && j <= 30000 + j2;
                                    if1 if1Var2 = this.d0;
                                    boolean z3 = if1Var2 != null && if1Var2.b <= j && j < j2;
                                    et4 et4Var3 = this.X;
                                    et4Var3.getClass();
                                    this.c0 = z2 || z3 || (et4Var3.V == -1 || (i = (et4Var = this.X).W) == -1 || i2 == (i * et4Var.V) - 1);
                                    if (z3) {
                                    }
                                }
                                this.d0 = this.e0;
                                this.e0 = null;
                            } else {
                                this.c0 = true;
                            }
                            xb3Var2 = this.Z;
                            xb3Var2.getClass();
                            if (!xb3Var2.isEndOfStream()) {
                                this.Q = true;
                                this.Z = null;
                                return false;
                            }
                            long j3 = this.U;
                            xb3 xb3Var8 = this.Z;
                            xb3Var8.getClass();
                            this.U = Math.max(j3, xb3Var8.e);
                            if (z) {
                                this.Z = null;
                            } else {
                                xb3 xb3Var9 = this.Z;
                                xb3Var9.getClass();
                                xb3Var9.clear();
                            }
                            return !this.c0;
                        }
                    }
                    z = true;
                    if (z) {
                    }
                    xb3Var = this.Z;
                    xb3Var.getClass();
                    if (xb3Var.isEndOfStream()) {
                    }
                    xb3Var2 = this.Z;
                    xb3Var2.getClass();
                    if (!xb3Var2.isEndOfStream()) {
                    }
                } else if (A != -3) {
                    rfe.a();
                    return false;
                }
            }
        }
        return false;
    }

    public final void M() {
        if (this.g0) {
            et4 et4Var = this.X;
            et4Var.getClass();
            int d = sl0.d(et4Var);
            if (d != y69.b(4, 0, 0, 0) && d != y69.b(3, 0, 0, 0)) {
                throw e(new xs5("Provided decoder factory can't create decoder for format."), this.X, false, 4005);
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

    @Override // ui0, pq8
    public final void d(int i, Object obj) {
        if (i == 15 || i != 23) {
            return;
        }
        this.a0 = (ia4) obj;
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
        this.S = ju5.c;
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
    public final void y(et4[] et4VarArr, long j, long j2, h77 h77Var) {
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
            arrayDeque.add(new ju5(this.U, j2));
            return;
        }
        this.S = new ju5(-9223372036854775807L, j2);
    }
}
