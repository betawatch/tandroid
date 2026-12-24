// default package

import android.graphics.Bitmap;
import android.os.Trace;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class pu5 extends ei0 {
    public final fl0 K;
    public final ic3 L;
    public final ArrayDeque M;
    public boolean N;
    public boolean O;
    public ou5 P;
    public long Q;
    public long R;
    public byte S;
    public int T;
    public is4 U;
    public gl0 V;
    public ic3 W;
    public r94 X;
    public Bitmap Y;
    public boolean Z;
    public cf1 a0;
    public cf1 b0;
    public int c0;
    public boolean d0;

    public pu5(fl0 fl0Var) {
        super(4);
        this.K = fl0Var;
        this.L = new ic3(0, 0);
        this.P = ou5.c;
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
            fn4 fn4Var = this.c;
            fn4Var.k();
            ic3 ic3Var = this.L;
            ic3Var.clear();
            int A = A(fn4Var, ic3Var, 2);
            if (A != -5) {
                if (A == -4) {
                    uaf.p(ic3Var.isEndOfStream());
                    this.N = true;
                    this.O = true;
                    return;
                }
                return;
            }
            is4 is4Var = (is4) fn4Var.c;
            is4Var.getClass();
            this.U = is4Var;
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
        } catch (ct5 e) {
            throw e(e, null, false, 4003);
        }
    }

    @Override // ei0
    public final int G(is4 is4Var) {
        return fl0.c(is4Var);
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
                        uaf.l(el0Var.a, "Non-EOS buffer came back from the decoder without bitmap.");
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
                is4 is4Var = this.U;
                int i = is4Var.V;
                int i2 = is4Var.W;
                boolean z = ((i == 1 && i2 == 1) || i == -1 || i2 == -1) ? false : true;
                cf1 cf1Var = this.a0;
                if (((Bitmap) cf1Var.c) == null) {
                    if (z) {
                        int i3 = cf1Var.a;
                        this.Y.getClass();
                        int width = this.Y.getWidth();
                        is4 is4Var2 = this.U;
                        is4Var2.getClass();
                        int i4 = width / is4Var2.V;
                        int height = this.Y.getHeight();
                        is4 is4Var3 = this.U;
                        is4Var3.getClass();
                        int i5 = height / is4Var3.W;
                        int i6 = this.U.V;
                        bitmap = Bitmap.createBitmap(this.Y, (i3 % i6) * i4, (i3 / i6) * i5, i4, i5);
                    } else {
                        bitmap = this.Y;
                        bitmap.getClass();
                    }
                    cf1Var.c = bitmap;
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
                            cub.a();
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
                    cf1 cf1Var2 = this.a0;
                    cf1Var2.getClass();
                    long j5 = cf1Var2.b;
                    this.Q = j5;
                    while (!arrayDeque.isEmpty() && j5 >= ((ou5) arrayDeque.peek()).a) {
                        this.P = (ou5) arrayDeque.removeFirst();
                    }
                    this.T = 3;
                    if (z) {
                        cf1 cf1Var3 = this.a0;
                        cf1Var3.getClass();
                        int i8 = cf1Var3.a;
                        is4 is4Var4 = this.U;
                        is4Var4.getClass();
                        int i9 = is4Var4.W;
                        is4 is4Var5 = this.U;
                        is4Var5.getClass();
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
        ic3 ic3Var;
        is4 is4Var;
        int i;
        ic3 ic3Var2;
        if (!this.Z || this.a0 == null) {
            fn4 fn4Var = this.c;
            fn4Var.k();
            gl0 gl0Var = this.V;
            if (gl0Var != null && this.S != 3 && !this.N) {
                ic3 ic3Var3 = this.W;
                if (ic3Var3 == null) {
                    ic3Var3 = (ic3) gl0Var.d();
                    this.W = ic3Var3;
                }
                ic3 ic3Var4 = ic3Var3;
                if (this.S == 2) {
                    ic3Var4.setFlags(4);
                    gl0 gl0Var2 = this.V;
                    gl0Var2.getClass();
                    gl0Var2.e(this.W);
                    this.W = null;
                    this.S = (byte) 3;
                    return false;
                }
                int A = A(fn4Var, ic3Var3, 0);
                if (A == -5) {
                    is4 is4Var2 = (is4) fn4Var.c;
                    is4Var2.getClass();
                    this.U = is4Var2;
                    this.d0 = true;
                    this.S = (byte) 2;
                    return true;
                }
                if (A == -4) {
                    this.W.d();
                    ByteBuffer byteBuffer = this.W.c;
                    if (byteBuffer == null || byteBuffer.remaining() <= 0) {
                        ic3 ic3Var5 = this.W;
                        ic3Var5.getClass();
                        if (!ic3Var5.isEndOfStream()) {
                            z = false;
                            if (z) {
                                ic3 ic3Var6 = this.W;
                                ic3Var6.getClass();
                                ic3Var6.a = this.U;
                                gl0 gl0Var3 = this.V;
                                gl0Var3.getClass();
                                ic3 ic3Var7 = this.W;
                                ic3Var7.getClass();
                                gl0Var3.e(ic3Var7);
                                this.c0 = 0;
                            }
                            ic3Var = this.W;
                            ic3Var.getClass();
                            if (ic3Var.isEndOfStream()) {
                                int i2 = this.c0;
                                long j2 = ic3Var.e;
                                cf1 cf1Var = new cf1();
                                cf1Var.a = i2;
                                cf1Var.b = j2;
                                this.b0 = cf1Var;
                                this.c0 = i2 + 1;
                                if (!this.Z) {
                                    boolean z2 = j2 - 30000 <= j && j <= 30000 + j2;
                                    cf1 cf1Var2 = this.a0;
                                    boolean z3 = cf1Var2 != null && cf1Var2.b <= j && j < j2;
                                    is4 is4Var3 = this.U;
                                    is4Var3.getClass();
                                    this.Z = z2 || z3 || (is4Var3.V == -1 || (i = (is4Var = this.U).W) == -1 || i2 == (i * is4Var.V) - 1);
                                    if (z3) {
                                    }
                                }
                                this.a0 = this.b0;
                                this.b0 = null;
                            } else {
                                this.Z = true;
                            }
                            ic3Var2 = this.W;
                            ic3Var2.getClass();
                            if (!ic3Var2.isEndOfStream()) {
                                this.N = true;
                                this.W = null;
                                return false;
                            }
                            long j3 = this.R;
                            ic3 ic3Var8 = this.W;
                            ic3Var8.getClass();
                            this.R = Math.max(j3, ic3Var8.e);
                            if (z) {
                                this.W = null;
                            } else {
                                ic3 ic3Var9 = this.W;
                                ic3Var9.getClass();
                                ic3Var9.clear();
                            }
                            return !this.Z;
                        }
                    }
                    z = true;
                    if (z) {
                    }
                    ic3Var = this.W;
                    ic3Var.getClass();
                    if (ic3Var.isEndOfStream()) {
                    }
                    ic3Var2 = this.W;
                    ic3Var2.getClass();
                    if (!ic3Var2.isEndOfStream()) {
                    }
                } else if (A != -3) {
                    cub.a();
                    return false;
                }
            }
        }
        return false;
    }

    public final void M() {
        if (this.d0) {
            is4 is4Var = this.U;
            is4Var.getClass();
            int c = fl0.c(is4Var);
            if (c != j47.a(4, 0, 0, 0) && c != j47.a(3, 0, 0, 0)) {
                throw e(new ct5("Provided decoder factory can't create decoder for format."), this.U, false, 4005);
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

    @Override // ei0, yq8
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
        this.P = ou5.c;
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
        gl0 gl0Var = this.V;
        if (gl0Var != null) {
            gl0Var.flush();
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
    public final void y(is4[] is4VarArr, long j, long j2, f77 f77Var) {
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
            arrayDeque.add(new ou5(this.R, j2));
            return;
        }
        this.P = new ou5(-9223372036854775807L, j2);
    }
}
