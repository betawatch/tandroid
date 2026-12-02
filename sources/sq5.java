// default package

import android.graphics.Bitmap;
import android.os.Trace;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class sq5 extends fh0 {
    public final gk0 K;
    public final ya3 L;
    public final ArrayDeque M;
    public boolean N;
    public boolean O;
    public rq5 P;
    public long Q;
    public long R;
    public byte S;
    public int T;
    public jq4 U;
    public hk0 V;
    public ya3 W;
    public b84 X;
    public Bitmap Y;
    public boolean Z;
    public ge1 a0;
    public ge1 b0;
    public int c0;
    public boolean d0;

    public sq5(gk0 gk0Var) {
        super(4);
        this.K = gk0Var;
        this.L = new ya3(0, 0);
        this.P = rq5.c;
        this.M = new ArrayDeque();
        this.R = -9223372036854775807L;
        this.Q = -9223372036854775807L;
        this.S = (byte) 0;
        this.T = 1;
    }

    @Override // fh0
    public final void B(long j, long j2) {
        if (this.O) {
            return;
        }
        if (this.U == null) {
            jl4 jl4Var = this.c;
            jl4Var.g();
            ya3 ya3Var = this.L;
            ya3Var.clear();
            int A = A(jl4Var, ya3Var, 2);
            if (A != -5) {
                if (A == -4) {
                    y1f.p(ya3Var.isEndOfStream());
                    this.N = true;
                    this.O = true;
                    return;
                }
                return;
            }
            jq4 jq4Var = (jq4) jl4Var.c;
            jq4Var.getClass();
            this.U = jq4Var;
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
        } catch (ep5 e) {
            throw e(e, null, false, 4003);
        }
    }

    @Override // fh0
    public final int G(jq4 jq4Var) {
        return gk0.b(jq4Var);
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
                fk0 fk0Var = (fk0) this.V.c();
                if (fk0Var != null) {
                    if (!fk0Var.isEndOfStream()) {
                        y1f.l(fk0Var.a, "Non-EOS buffer came back from the decoder without bitmap.");
                        this.Y = fk0Var.a;
                        fk0Var.release();
                    } else {
                        if (this.S == 3) {
                            N();
                            this.U.getClass();
                            M();
                            return false;
                        }
                        fk0Var.release();
                        if (arrayDeque.isEmpty()) {
                            this.O = true;
                            return false;
                        }
                    }
                }
            }
            if (this.Z && this.Y != null && this.a0 != null) {
                this.U.getClass();
                jq4 jq4Var = this.U;
                int i = jq4Var.V;
                int i2 = jq4Var.W;
                boolean z = ((i == 1 && i2 == 1) || i == -1 || i2 == -1) ? false : true;
                ge1 ge1Var = this.a0;
                if (((Bitmap) ge1Var.c) == null) {
                    if (z) {
                        int i3 = ge1Var.a;
                        this.Y.getClass();
                        int width = this.Y.getWidth();
                        jq4 jq4Var2 = this.U;
                        jq4Var2.getClass();
                        int i4 = width / jq4Var2.V;
                        int height = this.Y.getHeight();
                        jq4 jq4Var3 = this.U;
                        jq4Var3.getClass();
                        int i5 = height / jq4Var3.W;
                        int i6 = this.U.V;
                        bitmap = Bitmap.createBitmap(this.Y, (i3 % i6) * i4, (i3 / i6) * i5, i4, i5);
                    } else {
                        bitmap = this.Y;
                        bitmap.getClass();
                    }
                    ge1Var.c = bitmap;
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
                            rmb.c();
                            return false;
                        }
                        z2 = false;
                    }
                }
                if (z2 || j2 < 30000) {
                    b84 b84Var = this.X;
                    if (b84Var != null) {
                        long j3 = this.P.b;
                        this.U.getClass();
                        i84 i84Var = b84Var.a;
                        if (i84Var.V) {
                            i84Var.h.a(37).b();
                        }
                    }
                    long j4 = this.P.b;
                    ge1 ge1Var2 = this.a0;
                    ge1Var2.getClass();
                    long j5 = ge1Var2.b;
                    this.Q = j5;
                    while (!arrayDeque.isEmpty() && j5 >= ((rq5) arrayDeque.peek()).a) {
                        this.P = (rq5) arrayDeque.removeFirst();
                    }
                    this.T = 3;
                    if (z) {
                        ge1 ge1Var3 = this.a0;
                        ge1Var3.getClass();
                        int i8 = ge1Var3.a;
                        jq4 jq4Var4 = this.U;
                        jq4Var4.getClass();
                        int i9 = jq4Var4.W;
                        jq4 jq4Var5 = this.U;
                        jq4Var5.getClass();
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
        ya3 ya3Var;
        jq4 jq4Var;
        int i;
        ya3 ya3Var2;
        if (!this.Z || this.a0 == null) {
            jl4 jl4Var = this.c;
            jl4Var.g();
            hk0 hk0Var = this.V;
            if (hk0Var != null && this.S != 3 && !this.N) {
                ya3 ya3Var3 = this.W;
                if (ya3Var3 == null) {
                    ya3Var3 = (ya3) hk0Var.d();
                    this.W = ya3Var3;
                }
                ya3 ya3Var4 = ya3Var3;
                if (this.S == 2) {
                    ya3Var4.setFlags(4);
                    hk0 hk0Var2 = this.V;
                    hk0Var2.getClass();
                    hk0Var2.e(this.W);
                    this.W = null;
                    this.S = (byte) 3;
                    return false;
                }
                int A = A(jl4Var, ya3Var3, 0);
                if (A == -5) {
                    jq4 jq4Var2 = (jq4) jl4Var.c;
                    jq4Var2.getClass();
                    this.U = jq4Var2;
                    this.d0 = true;
                    this.S = (byte) 2;
                    return true;
                }
                if (A == -4) {
                    this.W.c();
                    ByteBuffer byteBuffer = this.W.c;
                    if (byteBuffer == null || byteBuffer.remaining() <= 0) {
                        ya3 ya3Var5 = this.W;
                        ya3Var5.getClass();
                        if (!ya3Var5.isEndOfStream()) {
                            z = false;
                            if (z) {
                                ya3 ya3Var6 = this.W;
                                ya3Var6.getClass();
                                ya3Var6.a = this.U;
                                hk0 hk0Var3 = this.V;
                                hk0Var3.getClass();
                                ya3 ya3Var7 = this.W;
                                ya3Var7.getClass();
                                hk0Var3.e(ya3Var7);
                                this.c0 = 0;
                            }
                            ya3Var = this.W;
                            ya3Var.getClass();
                            if (ya3Var.isEndOfStream()) {
                                int i2 = this.c0;
                                long j2 = ya3Var.e;
                                ge1 ge1Var = new ge1();
                                ge1Var.a = i2;
                                ge1Var.b = j2;
                                this.b0 = ge1Var;
                                this.c0 = i2 + 1;
                                if (!this.Z) {
                                    boolean z2 = j2 - 30000 <= j && j <= 30000 + j2;
                                    ge1 ge1Var2 = this.a0;
                                    boolean z3 = ge1Var2 != null && ge1Var2.b <= j && j < j2;
                                    jq4 jq4Var3 = this.U;
                                    jq4Var3.getClass();
                                    this.Z = z2 || z3 || (jq4Var3.V == -1 || (i = (jq4Var = this.U).W) == -1 || i2 == (i * jq4Var.V) - 1);
                                    if (z3) {
                                    }
                                }
                                this.a0 = this.b0;
                                this.b0 = null;
                            } else {
                                this.Z = true;
                            }
                            ya3Var2 = this.W;
                            ya3Var2.getClass();
                            if (!ya3Var2.isEndOfStream()) {
                                this.N = true;
                                this.W = null;
                                return false;
                            }
                            long j3 = this.R;
                            ya3 ya3Var8 = this.W;
                            ya3Var8.getClass();
                            this.R = Math.max(j3, ya3Var8.e);
                            if (z) {
                                this.W = null;
                            } else {
                                ya3 ya3Var9 = this.W;
                                ya3Var9.getClass();
                                ya3Var9.clear();
                            }
                            return !this.Z;
                        }
                    }
                    z = true;
                    if (z) {
                    }
                    ya3Var = this.W;
                    ya3Var.getClass();
                    if (ya3Var.isEndOfStream()) {
                    }
                    ya3Var2 = this.W;
                    ya3Var2.getClass();
                    if (!ya3Var2.isEndOfStream()) {
                    }
                } else if (A != -3) {
                    rmb.c();
                    return false;
                }
            }
        }
        return false;
    }

    public final void M() {
        if (this.d0) {
            jq4 jq4Var = this.U;
            jq4Var.getClass();
            int b = gk0.b(jq4Var);
            if (b != rw6.a(4, 0, 0, 0) && b != rw6.a(3, 0, 0, 0)) {
                throw e(new ep5("Provided decoder factory can't create decoder for format."), this.U, false, 4005);
            }
            hk0 hk0Var = this.V;
            if (hk0Var != null) {
                hk0Var.release();
            }
            this.V = new hk0(this.K.a);
            this.d0 = false;
        }
    }

    public final void N() {
        this.W = null;
        this.S = (byte) 0;
        this.R = -9223372036854775807L;
        hk0 hk0Var = this.V;
        if (hk0Var != null) {
            hk0Var.release();
            this.V = null;
        }
    }

    @Override // fh0, bl8
    public final void d(int i, Object obj) {
        if (i == 15 || i != 23) {
            return;
        }
        this.X = (b84) obj;
    }

    @Override // fh0
    public final String l() {
        return "ImageRenderer";
    }

    @Override // fh0
    public final boolean n() {
        return this.O;
    }

    @Override // fh0
    public final boolean o() {
        int i = this.T;
        if (i != 3) {
            return i == 0 && this.Z;
        }
        return true;
    }

    @Override // fh0
    public final void q() {
        this.U = null;
        this.P = rq5.c;
        this.M.clear();
        N();
    }

    @Override // fh0
    public final void r(boolean z, boolean z2) {
        this.T = z2 ? 1 : 0;
    }

    @Override // fh0
    public final void s(long j, boolean z, boolean z2) {
        this.T = Math.min(this.T, 1);
        this.O = false;
        this.N = false;
        this.Y = null;
        this.a0 = null;
        this.b0 = null;
        this.Z = false;
        this.W = null;
        hk0 hk0Var = this.V;
        if (hk0Var != null) {
            hk0Var.flush();
        }
        this.M.clear();
    }

    @Override // fh0
    public final void t() {
        N();
    }

    @Override // fh0
    public final void v() {
        N();
        this.T = Math.min(this.T, 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0023, code lost:
    
        if (r2 >= r6) goto L14;
     */
    @Override // fh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(jq4[] jq4VarArr, long j, long j2, y27 y27Var) {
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
            arrayDeque.add(new rq5(this.R, j2));
            return;
        }
        this.P = new rq5(-9223372036854775807L, j2);
    }
}
