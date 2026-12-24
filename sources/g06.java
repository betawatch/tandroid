// default package

import android.graphics.Bitmap;
import android.os.Trace;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class g06 extends qj0 {
    public final rm0 N;
    public final bf3 O;
    public final ArrayDeque P;
    public boolean Q;
    public boolean R;
    public f06 S;
    public long T;
    public long U;
    public byte V;
    public int W;
    public ix4 X;
    public sm0 Y;
    public bf3 Z;
    public de4 a0;
    public Bitmap b0;
    public boolean c0;
    public wg1 d0;
    public wg1 e0;
    public int f0;
    public boolean g0;

    public g06(rm0 rm0Var) {
        super(4);
        this.N = rm0Var;
        this.O = new bf3(0, 0);
        this.S = f06.c;
        this.P = new ArrayDeque();
        this.U = -9223372036854775807L;
        this.T = -9223372036854775807L;
        this.V = (byte) 0;
        this.W = 1;
    }

    @Override // qj0
    public final void B(long j, long j2) {
        if (this.R) {
            return;
        }
        if (this.X == null) {
            aj4 aj4Var = this.c;
            aj4Var.k();
            bf3 bf3Var = this.O;
            bf3Var.clear();
            int A = A(aj4Var, bf3Var, 2);
            if (A != -5) {
                if (A == -4) {
                    alf.q(bf3Var.isEndOfStream());
                    this.Q = true;
                    this.R = true;
                    return;
                }
                return;
            }
            ix4 ix4Var = (ix4) aj4Var.c;
            ix4Var.getClass();
            this.X = ix4Var;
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
        } catch (ty5 e) {
            throw e(e, null, false, 4003);
        }
    }

    @Override // qj0
    public final int G(ix4 ix4Var) {
        return rm0.b(ix4Var);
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
                qm0 qm0Var = (qm0) this.Y.c();
                if (qm0Var != null) {
                    if (!qm0Var.isEndOfStream()) {
                        alf.l(qm0Var.a, "Non-EOS buffer came back from the decoder without bitmap.");
                        this.b0 = qm0Var.a;
                        qm0Var.release();
                    } else {
                        if (this.V == 3) {
                            N();
                            this.X.getClass();
                            M();
                            return false;
                        }
                        qm0Var.release();
                        if (arrayDeque.isEmpty()) {
                            this.R = true;
                            return false;
                        }
                    }
                }
            }
            if (this.c0 && this.b0 != null && this.d0 != null) {
                this.X.getClass();
                ix4 ix4Var = this.X;
                int i = ix4Var.V;
                int i2 = ix4Var.W;
                boolean z = ((i == 1 && i2 == 1) || i == -1 || i2 == -1) ? false : true;
                wg1 wg1Var = this.d0;
                if (((Bitmap) wg1Var.c) == null) {
                    if (z) {
                        int i3 = wg1Var.a;
                        this.b0.getClass();
                        int width = this.b0.getWidth();
                        ix4 ix4Var2 = this.X;
                        ix4Var2.getClass();
                        int i4 = width / ix4Var2.V;
                        int height = this.b0.getHeight();
                        ix4 ix4Var3 = this.X;
                        ix4Var3.getClass();
                        int i5 = height / ix4Var3.W;
                        int i6 = this.X.V;
                        bitmap = Bitmap.createBitmap(this.b0, (i3 % i6) * i4, (i3 / i6) * i5, i4, i5);
                    } else {
                        bitmap = this.b0;
                        bitmap.getClass();
                    }
                    wg1Var.c = bitmap;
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
                            w5c.e();
                            return false;
                        }
                        z2 = false;
                    }
                }
                if (z2 || j2 < 30000) {
                    de4 de4Var = this.a0;
                    if (de4Var != null) {
                        long j3 = this.S.b;
                        this.X.getClass();
                        ke4 ke4Var = de4Var.a;
                        if (ke4Var.Y) {
                            ke4Var.h.a(37).b();
                        }
                    }
                    long j4 = this.S.b;
                    wg1 wg1Var2 = this.d0;
                    wg1Var2.getClass();
                    long j5 = wg1Var2.b;
                    this.T = j5;
                    while (!arrayDeque.isEmpty() && j5 >= ((f06) arrayDeque.peek()).a) {
                        this.S = (f06) arrayDeque.removeFirst();
                    }
                    this.W = 3;
                    if (z) {
                        wg1 wg1Var3 = this.d0;
                        wg1Var3.getClass();
                        int i8 = wg1Var3.a;
                        ix4 ix4Var4 = this.X;
                        ix4Var4.getClass();
                        int i9 = ix4Var4.W;
                        ix4 ix4Var5 = this.X;
                        ix4Var5.getClass();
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
        bf3 bf3Var;
        ix4 ix4Var;
        int i;
        bf3 bf3Var2;
        if (!this.c0 || this.d0 == null) {
            aj4 aj4Var = this.c;
            aj4Var.k();
            sm0 sm0Var = this.Y;
            if (sm0Var != null && this.V != 3 && !this.Q) {
                bf3 bf3Var3 = this.Z;
                if (bf3Var3 == null) {
                    bf3Var3 = (bf3) sm0Var.d();
                    this.Z = bf3Var3;
                }
                bf3 bf3Var4 = bf3Var3;
                if (this.V == 2) {
                    bf3Var4.setFlags(4);
                    sm0 sm0Var2 = this.Y;
                    sm0Var2.getClass();
                    sm0Var2.e(this.Z);
                    this.Z = null;
                    this.V = (byte) 3;
                    return false;
                }
                int A = A(aj4Var, bf3Var3, 0);
                if (A == -5) {
                    ix4 ix4Var2 = (ix4) aj4Var.c;
                    ix4Var2.getClass();
                    this.X = ix4Var2;
                    this.g0 = true;
                    this.V = (byte) 2;
                    return true;
                }
                if (A == -4) {
                    this.Z.c();
                    ByteBuffer byteBuffer = this.Z.c;
                    if (byteBuffer == null || byteBuffer.remaining() <= 0) {
                        bf3 bf3Var5 = this.Z;
                        bf3Var5.getClass();
                        if (!bf3Var5.isEndOfStream()) {
                            z = false;
                            if (z) {
                                bf3 bf3Var6 = this.Z;
                                bf3Var6.getClass();
                                bf3Var6.a = this.X;
                                sm0 sm0Var3 = this.Y;
                                sm0Var3.getClass();
                                bf3 bf3Var7 = this.Z;
                                bf3Var7.getClass();
                                sm0Var3.e(bf3Var7);
                                this.f0 = 0;
                            }
                            bf3Var = this.Z;
                            bf3Var.getClass();
                            if (bf3Var.isEndOfStream()) {
                                int i2 = this.f0;
                                long j2 = bf3Var.e;
                                wg1 wg1Var = new wg1();
                                wg1Var.a = i2;
                                wg1Var.b = j2;
                                this.e0 = wg1Var;
                                this.f0 = i2 + 1;
                                if (!this.c0) {
                                    boolean z2 = j2 - 30000 <= j && j <= 30000 + j2;
                                    wg1 wg1Var2 = this.d0;
                                    boolean z3 = wg1Var2 != null && wg1Var2.b <= j && j < j2;
                                    ix4 ix4Var3 = this.X;
                                    ix4Var3.getClass();
                                    this.c0 = z2 || z3 || (ix4Var3.V == -1 || (i = (ix4Var = this.X).W) == -1 || i2 == (i * ix4Var.V) - 1);
                                    if (z3) {
                                    }
                                }
                                this.d0 = this.e0;
                                this.e0 = null;
                            } else {
                                this.c0 = true;
                            }
                            bf3Var2 = this.Z;
                            bf3Var2.getClass();
                            if (!bf3Var2.isEndOfStream()) {
                                this.Q = true;
                                this.Z = null;
                                return false;
                            }
                            long j3 = this.U;
                            bf3 bf3Var8 = this.Z;
                            bf3Var8.getClass();
                            this.U = Math.max(j3, bf3Var8.e);
                            if (z) {
                                this.Z = null;
                            } else {
                                bf3 bf3Var9 = this.Z;
                                bf3Var9.getClass();
                                bf3Var9.clear();
                            }
                            return !this.c0;
                        }
                    }
                    z = true;
                    if (z) {
                    }
                    bf3Var = this.Z;
                    bf3Var.getClass();
                    if (bf3Var.isEndOfStream()) {
                    }
                    bf3Var2 = this.Z;
                    bf3Var2.getClass();
                    if (!bf3Var2.isEndOfStream()) {
                    }
                } else if (A != -3) {
                    w5c.e();
                    return false;
                }
            }
        }
        return false;
    }

    public final void M() {
        if (this.g0) {
            ix4 ix4Var = this.X;
            ix4Var.getClass();
            int b = rm0.b(ix4Var);
            if (b != dg9.b(4, 0, 0, 0) && b != dg9.b(3, 0, 0, 0)) {
                throw e(new ty5("Provided decoder factory can't create decoder for format."), this.X, false, 4005);
            }
            sm0 sm0Var = this.Y;
            if (sm0Var != null) {
                sm0Var.release();
            }
            this.Y = new sm0(this.N.a);
            this.g0 = false;
        }
    }

    public final void N() {
        this.Z = null;
        this.V = (byte) 0;
        this.U = -9223372036854775807L;
        sm0 sm0Var = this.Y;
        if (sm0Var != null) {
            sm0Var.release();
            this.Y = null;
        }
    }

    @Override // qj0, mx8
    public final void d(int i, Object obj) {
        if (i == 15 || i != 23) {
            return;
        }
        this.a0 = (de4) obj;
    }

    @Override // qj0
    public final String i() {
        return "ImageRenderer";
    }

    @Override // qj0
    public final boolean l() {
        return this.R;
    }

    @Override // qj0
    public final boolean m() {
        int i = this.W;
        if (i != 3) {
            return i == 0 && this.c0;
        }
        return true;
    }

    @Override // qj0
    public final void o() {
        this.X = null;
        this.S = f06.c;
        this.P.clear();
        N();
    }

    @Override // qj0
    public final void q(boolean z, boolean z2) {
        this.W = z2 ? 1 : 0;
    }

    @Override // qj0
    public final void r(long j, boolean z, boolean z2) {
        this.W = Math.min(this.W, 1);
        this.R = false;
        this.Q = false;
        this.b0 = null;
        this.d0 = null;
        this.e0 = null;
        this.c0 = false;
        this.Z = null;
        sm0 sm0Var = this.Y;
        if (sm0Var != null) {
            sm0Var.flush();
        }
        this.P.clear();
    }

    @Override // qj0
    public final void t() {
        N();
    }

    @Override // qj0
    public final void v() {
        N();
        this.W = Math.min(this.W, 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0023, code lost:
    
        if (r2 >= r6) goto L14;
     */
    @Override // qj0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(ix4[] ix4VarArr, long j, long j2, fd7 fd7Var) {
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
            arrayDeque.add(new f06(this.U, j2));
            return;
        }
        this.S = new f06(-9223372036854775807L, j2);
    }
}
