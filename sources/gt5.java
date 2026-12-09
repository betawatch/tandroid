// default package

import android.graphics.Bitmap;
import android.os.Trace;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class gt5 extends di0 {
    public final fl0 K;
    public final bc3 L;
    public final ArrayDeque M;
    public boolean N;
    public boolean O;
    public ft5 P;
    public long Q;
    public long R;
    public byte S;
    public int T;
    public ur4 U;
    public gl0 V;
    public bc3 W;
    public e94 X;
    public Bitmap Y;
    public boolean Z;
    public df1 a0;
    public df1 b0;
    public int c0;
    public boolean d0;

    public gt5(fl0 fl0Var) {
        super(4);
        this.K = fl0Var;
        this.L = new bc3(0, 0);
        this.P = ft5.c;
        this.M = new ArrayDeque();
        this.R = -9223372036854775807L;
        this.Q = -9223372036854775807L;
        this.S = (byte) 0;
        this.T = 1;
    }

    @Override // di0
    public final void B(long j, long j2) {
        if (this.O) {
            return;
        }
        if (this.U == null) {
            dq4 dq4Var = this.c;
            dq4Var.b();
            bc3 bc3Var = this.L;
            bc3Var.clear();
            int A = A(dq4Var, bc3Var, 2);
            if (A != -5) {
                if (A == -4) {
                    p5f.p(bc3Var.isEndOfStream());
                    this.N = true;
                    this.O = true;
                    return;
                }
                return;
            }
            ur4 ur4Var = (ur4) dq4Var.c;
            ur4Var.getClass();
            this.U = ur4Var;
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
        } catch (sr5 e) {
            throw e(e, null, false, 4003);
        }
    }

    @Override // di0
    public final int G(ur4 ur4Var) {
        return fl0.a(ur4Var);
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
                el0 el0Var = (el0) this.V.c();
                if (el0Var != null) {
                    if (!el0Var.isEndOfStream()) {
                        p5f.l(el0Var.a, "Non-EOS buffer came back from the decoder without bitmap.");
                        this.Y = el0Var.a;
                        el0Var.release();
                    } else {
                        if (this.S == 3) {
                            N();
                            this.U.getClass();
                            M();
                            return false;
                        }
                        el0Var.release();
                        if (arrayDeque.isEmpty()) {
                            this.O = true;
                            return false;
                        }
                    }
                }
            }
            if (this.Z && this.Y != null && this.a0 != null) {
                this.U.getClass();
                ur4 ur4Var = this.U;
                int i = ur4Var.V;
                int i2 = ur4Var.W;
                boolean z = ((i == 1 && i2 == 1) || i == -1 || i2 == -1) ? false : true;
                df1 df1Var = this.a0;
                if (((Bitmap) df1Var.c) == null) {
                    if (z) {
                        int i3 = df1Var.a;
                        this.Y.getClass();
                        int width = this.Y.getWidth();
                        ur4 ur4Var2 = this.U;
                        ur4Var2.getClass();
                        int i4 = width / ur4Var2.V;
                        int height = this.Y.getHeight();
                        ur4 ur4Var3 = this.U;
                        ur4Var3.getClass();
                        int i5 = height / ur4Var3.W;
                        int i6 = this.U.V;
                        bitmap = Bitmap.createBitmap(this.Y, (i3 % i6) * i4, (i3 / i6) * i5, i4, i5);
                    } else {
                        bitmap = this.Y;
                        bitmap.getClass();
                    }
                    df1Var.c = bitmap;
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
                            bqb.b();
                            return false;
                        }
                        z2 = false;
                    }
                }
                if (z2 || j2 < 30000) {
                    e94 e94Var = this.X;
                    if (e94Var != null) {
                        long j3 = this.P.b;
                        this.U.getClass();
                        l94 l94Var = e94Var.a;
                        if (l94Var.V) {
                            l94Var.h.a(37).b();
                        }
                    }
                    long j4 = this.P.b;
                    df1 df1Var2 = this.a0;
                    df1Var2.getClass();
                    long j5 = df1Var2.b;
                    this.Q = j5;
                    while (!arrayDeque.isEmpty() && j5 >= ((ft5) arrayDeque.peek()).a) {
                        this.P = (ft5) arrayDeque.removeFirst();
                    }
                    this.T = 3;
                    if (z) {
                        df1 df1Var3 = this.a0;
                        df1Var3.getClass();
                        int i8 = df1Var3.a;
                        ur4 ur4Var4 = this.U;
                        ur4Var4.getClass();
                        int i9 = ur4Var4.W;
                        ur4 ur4Var5 = this.U;
                        ur4Var5.getClass();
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
        bc3 bc3Var;
        ur4 ur4Var;
        int i;
        bc3 bc3Var2;
        if (!this.Z || this.a0 == null) {
            dq4 dq4Var = this.c;
            dq4Var.b();
            gl0 gl0Var = this.V;
            if (gl0Var != null && this.S != 3 && !this.N) {
                bc3 bc3Var3 = this.W;
                if (bc3Var3 == null) {
                    bc3Var3 = (bc3) gl0Var.d();
                    this.W = bc3Var3;
                }
                bc3 bc3Var4 = bc3Var3;
                if (this.S == 2) {
                    bc3Var4.setFlags(4);
                    gl0 gl0Var2 = this.V;
                    gl0Var2.getClass();
                    gl0Var2.e(this.W);
                    this.W = null;
                    this.S = (byte) 3;
                    return false;
                }
                int A = A(dq4Var, bc3Var3, 0);
                if (A == -5) {
                    ur4 ur4Var2 = (ur4) dq4Var.c;
                    ur4Var2.getClass();
                    this.U = ur4Var2;
                    this.d0 = true;
                    this.S = (byte) 2;
                    return true;
                }
                if (A == -4) {
                    this.W.c();
                    ByteBuffer byteBuffer = this.W.c;
                    if (byteBuffer == null || byteBuffer.remaining() <= 0) {
                        bc3 bc3Var5 = this.W;
                        bc3Var5.getClass();
                        if (!bc3Var5.isEndOfStream()) {
                            z = false;
                            if (z) {
                                bc3 bc3Var6 = this.W;
                                bc3Var6.getClass();
                                bc3Var6.a = this.U;
                                gl0 gl0Var3 = this.V;
                                gl0Var3.getClass();
                                bc3 bc3Var7 = this.W;
                                bc3Var7.getClass();
                                gl0Var3.e(bc3Var7);
                                this.c0 = 0;
                            }
                            bc3Var = this.W;
                            bc3Var.getClass();
                            if (bc3Var.isEndOfStream()) {
                                int i2 = this.c0;
                                long j2 = bc3Var.e;
                                df1 df1Var = new df1();
                                df1Var.a = i2;
                                df1Var.b = j2;
                                this.b0 = df1Var;
                                this.c0 = i2 + 1;
                                if (!this.Z) {
                                    boolean z2 = j2 - 30000 <= j && j <= 30000 + j2;
                                    df1 df1Var2 = this.a0;
                                    boolean z3 = df1Var2 != null && df1Var2.b <= j && j < j2;
                                    ur4 ur4Var3 = this.U;
                                    ur4Var3.getClass();
                                    this.Z = z2 || z3 || (ur4Var3.V == -1 || (i = (ur4Var = this.U).W) == -1 || i2 == (i * ur4Var.V) - 1);
                                    if (z3) {
                                    }
                                }
                                this.a0 = this.b0;
                                this.b0 = null;
                            } else {
                                this.Z = true;
                            }
                            bc3Var2 = this.W;
                            bc3Var2.getClass();
                            if (!bc3Var2.isEndOfStream()) {
                                this.N = true;
                                this.W = null;
                                return false;
                            }
                            long j3 = this.R;
                            bc3 bc3Var8 = this.W;
                            bc3Var8.getClass();
                            this.R = Math.max(j3, bc3Var8.e);
                            if (z) {
                                this.W = null;
                            } else {
                                bc3 bc3Var9 = this.W;
                                bc3Var9.getClass();
                                bc3Var9.clear();
                            }
                            return !this.Z;
                        }
                    }
                    z = true;
                    if (z) {
                    }
                    bc3Var = this.W;
                    bc3Var.getClass();
                    if (bc3Var.isEndOfStream()) {
                    }
                    bc3Var2 = this.W;
                    bc3Var2.getClass();
                    if (!bc3Var2.isEndOfStream()) {
                    }
                } else if (A != -3) {
                    bqb.b();
                    return false;
                }
            }
        }
        return false;
    }

    public final void M() {
        if (this.d0) {
            ur4 ur4Var = this.U;
            ur4Var.getClass();
            int a = fl0.a(ur4Var);
            if (a != j07.a(4, 0, 0, 0) && a != j07.a(3, 0, 0, 0)) {
                throw e(new sr5("Provided decoder factory can't create decoder for format."), this.U, false, 4005);
            }
            gl0 gl0Var = this.V;
            if (gl0Var != null) {
                gl0Var.release();
            }
            this.V = new gl0(this.K.a);
            this.d0 = false;
        }
    }

    public final void N() {
        this.W = null;
        this.S = (byte) 0;
        this.R = -9223372036854775807L;
        gl0 gl0Var = this.V;
        if (gl0Var != null) {
            gl0Var.release();
            this.V = null;
        }
    }

    @Override // di0, mo8
    public final void d(int i, Object obj) {
        if (i == 15 || i != 23) {
            return;
        }
        this.X = (e94) obj;
    }

    @Override // di0
    public final String i() {
        return "ImageRenderer";
    }

    @Override // di0
    public final boolean n() {
        return this.O;
    }

    @Override // di0
    public final boolean o() {
        int i = this.T;
        if (i != 3) {
            return i == 0 && this.Z;
        }
        return true;
    }

    @Override // di0
    public final void q() {
        this.U = null;
        this.P = ft5.c;
        this.M.clear();
        N();
    }

    @Override // di0
    public final void r(boolean z, boolean z2) {
        this.T = z2 ? 1 : 0;
    }

    @Override // di0
    public final void s(long j, boolean z, boolean z2) {
        this.T = Math.min(this.T, 1);
        this.O = false;
        this.N = false;
        this.Y = null;
        this.a0 = null;
        this.b0 = null;
        this.Z = false;
        this.W = null;
        gl0 gl0Var = this.V;
        if (gl0Var != null) {
            gl0Var.flush();
        }
        this.M.clear();
    }

    @Override // di0
    public final void t() {
        N();
    }

    @Override // di0
    public final void v() {
        N();
        this.T = Math.min(this.T, 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0023, code lost:
    
        if (r2 >= r6) goto L14;
     */
    @Override // di0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(ur4[] ur4VarArr, long j, long j2, n57 n57Var) {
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
            arrayDeque.add(new ft5(this.R, j2));
            return;
        }
        this.P = new ft5(-9223372036854775807L, j2);
    }
}
