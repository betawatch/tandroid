// default package

import android.graphics.Bitmap;
import android.os.Trace;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class or5 extends th0 {
    public final uk0 K;
    public final sb3 L;
    public final ArrayDeque M;
    public boolean N;
    public boolean O;
    public nr5 P;
    public long Q;
    public long R;
    public byte S;
    public int T;
    public er4 U;
    public vk0 V;
    public sb3 W;
    public x84 X;
    public Bitmap Y;
    public boolean Z;
    public te1 a0;
    public te1 b0;
    public int c0;
    public boolean d0;

    public or5(uk0 uk0Var) {
        super(4);
        this.K = uk0Var;
        this.L = new sb3(0, 0);
        this.P = nr5.c;
        this.M = new ArrayDeque();
        this.R = -9223372036854775807L;
        this.Q = -9223372036854775807L;
        this.S = (byte) 0;
        this.T = 1;
    }

    @Override // th0
    public final void B(long j, long j2) {
        if (this.O) {
            return;
        }
        if (this.U == null) {
            em4 em4Var = this.c;
            em4Var.i();
            sb3 sb3Var = this.L;
            sb3Var.clear();
            int A = A(em4Var, sb3Var, 2);
            if (A != -5) {
                if (A == -4) {
                    v2f.p(sb3Var.isEndOfStream());
                    this.N = true;
                    this.O = true;
                    return;
                }
                return;
            }
            er4 er4Var = (er4) em4Var.c;
            er4Var.getClass();
            this.U = er4Var;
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
        } catch (aq5 e) {
            throw e(e, null, false, 4003);
        }
    }

    @Override // th0
    public final int G(er4 er4Var) {
        return uk0.b(er4Var);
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
                tk0 tk0Var = (tk0) this.V.c();
                if (tk0Var != null) {
                    if (!tk0Var.isEndOfStream()) {
                        v2f.l(tk0Var.a, "Non-EOS buffer came back from the decoder without bitmap.");
                        this.Y = tk0Var.a;
                        tk0Var.release();
                    } else {
                        if (this.S == 3) {
                            N();
                            this.U.getClass();
                            M();
                            return false;
                        }
                        tk0Var.release();
                        if (arrayDeque.isEmpty()) {
                            this.O = true;
                            return false;
                        }
                    }
                }
            }
            if (this.Z && this.Y != null && this.a0 != null) {
                this.U.getClass();
                er4 er4Var = this.U;
                int i = er4Var.V;
                int i2 = er4Var.W;
                boolean z = ((i == 1 && i2 == 1) || i == -1 || i2 == -1) ? false : true;
                te1 te1Var = this.a0;
                if (((Bitmap) te1Var.c) == null) {
                    if (z) {
                        int i3 = te1Var.a;
                        this.Y.getClass();
                        int width = this.Y.getWidth();
                        er4 er4Var2 = this.U;
                        er4Var2.getClass();
                        int i4 = width / er4Var2.V;
                        int height = this.Y.getHeight();
                        er4 er4Var3 = this.U;
                        er4Var3.getClass();
                        int i5 = height / er4Var3.W;
                        int i6 = this.U.V;
                        bitmap = Bitmap.createBitmap(this.Y, (i3 % i6) * i4, (i3 / i6) * i5, i4, i5);
                    } else {
                        bitmap = this.Y;
                        bitmap.getClass();
                    }
                    te1Var.c = bitmap;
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
                            knb.c();
                            return false;
                        }
                        z2 = false;
                    }
                }
                if (z2 || j2 < 30000) {
                    x84 x84Var = this.X;
                    if (x84Var != null) {
                        long j3 = this.P.b;
                        this.U.getClass();
                        e94 e94Var = x84Var.a;
                        if (e94Var.V) {
                            e94Var.h.a(37).b();
                        }
                    }
                    long j4 = this.P.b;
                    te1 te1Var2 = this.a0;
                    te1Var2.getClass();
                    long j5 = te1Var2.b;
                    this.Q = j5;
                    while (!arrayDeque.isEmpty() && j5 >= ((nr5) arrayDeque.peek()).a) {
                        this.P = (nr5) arrayDeque.removeFirst();
                    }
                    this.T = 3;
                    if (z) {
                        te1 te1Var3 = this.a0;
                        te1Var3.getClass();
                        int i8 = te1Var3.a;
                        er4 er4Var4 = this.U;
                        er4Var4.getClass();
                        int i9 = er4Var4.W;
                        er4 er4Var5 = this.U;
                        er4Var5.getClass();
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
        sb3 sb3Var;
        er4 er4Var;
        int i;
        sb3 sb3Var2;
        if (!this.Z || this.a0 == null) {
            em4 em4Var = this.c;
            em4Var.i();
            vk0 vk0Var = this.V;
            if (vk0Var != null && this.S != 3 && !this.N) {
                sb3 sb3Var3 = this.W;
                if (sb3Var3 == null) {
                    sb3Var3 = (sb3) vk0Var.d();
                    this.W = sb3Var3;
                }
                sb3 sb3Var4 = sb3Var3;
                if (this.S == 2) {
                    sb3Var4.setFlags(4);
                    vk0 vk0Var2 = this.V;
                    vk0Var2.getClass();
                    vk0Var2.e(this.W);
                    this.W = null;
                    this.S = (byte) 3;
                    return false;
                }
                int A = A(em4Var, sb3Var3, 0);
                if (A == -5) {
                    er4 er4Var2 = (er4) em4Var.c;
                    er4Var2.getClass();
                    this.U = er4Var2;
                    this.d0 = true;
                    this.S = (byte) 2;
                    return true;
                }
                if (A == -4) {
                    this.W.e();
                    ByteBuffer byteBuffer = this.W.c;
                    if (byteBuffer == null || byteBuffer.remaining() <= 0) {
                        sb3 sb3Var5 = this.W;
                        sb3Var5.getClass();
                        if (!sb3Var5.isEndOfStream()) {
                            z = false;
                            if (z) {
                                sb3 sb3Var6 = this.W;
                                sb3Var6.getClass();
                                sb3Var6.a = this.U;
                                vk0 vk0Var3 = this.V;
                                vk0Var3.getClass();
                                sb3 sb3Var7 = this.W;
                                sb3Var7.getClass();
                                vk0Var3.e(sb3Var7);
                                this.c0 = 0;
                            }
                            sb3Var = this.W;
                            sb3Var.getClass();
                            if (sb3Var.isEndOfStream()) {
                                int i2 = this.c0;
                                long j2 = sb3Var.e;
                                te1 te1Var = new te1();
                                te1Var.a = i2;
                                te1Var.b = j2;
                                this.b0 = te1Var;
                                this.c0 = i2 + 1;
                                if (!this.Z) {
                                    boolean z2 = j2 - 30000 <= j && j <= 30000 + j2;
                                    te1 te1Var2 = this.a0;
                                    boolean z3 = te1Var2 != null && te1Var2.b <= j && j < j2;
                                    er4 er4Var3 = this.U;
                                    er4Var3.getClass();
                                    this.Z = z2 || z3 || (er4Var3.V == -1 || (i = (er4Var = this.U).W) == -1 || i2 == (i * er4Var.V) - 1);
                                    if (z3) {
                                    }
                                }
                                this.a0 = this.b0;
                                this.b0 = null;
                            } else {
                                this.Z = true;
                            }
                            sb3Var2 = this.W;
                            sb3Var2.getClass();
                            if (!sb3Var2.isEndOfStream()) {
                                this.N = true;
                                this.W = null;
                                return false;
                            }
                            long j3 = this.R;
                            sb3 sb3Var8 = this.W;
                            sb3Var8.getClass();
                            this.R = Math.max(j3, sb3Var8.e);
                            if (z) {
                                this.W = null;
                            } else {
                                sb3 sb3Var9 = this.W;
                                sb3Var9.getClass();
                                sb3Var9.clear();
                            }
                            return !this.Z;
                        }
                    }
                    z = true;
                    if (z) {
                    }
                    sb3Var = this.W;
                    sb3Var.getClass();
                    if (sb3Var.isEndOfStream()) {
                    }
                    sb3Var2 = this.W;
                    sb3Var2.getClass();
                    if (!sb3Var2.isEndOfStream()) {
                    }
                } else if (A != -3) {
                    knb.c();
                    return false;
                }
            }
        }
        return false;
    }

    public final void M() {
        if (this.d0) {
            er4 er4Var = this.U;
            er4Var.getClass();
            int b = uk0.b(er4Var);
            if (b != x07.a(4, 0, 0, 0) && b != x07.a(3, 0, 0, 0)) {
                throw e(new aq5("Provided decoder factory can't create decoder for format."), this.U, false, 4005);
            }
            vk0 vk0Var = this.V;
            if (vk0Var != null) {
                vk0Var.release();
            }
            this.V = new vk0(this.K.a);
            this.d0 = false;
        }
    }

    public final void N() {
        this.W = null;
        this.S = (byte) 0;
        this.R = -9223372036854775807L;
        vk0 vk0Var = this.V;
        if (vk0Var != null) {
            vk0Var.release();
            this.V = null;
        }
    }

    @Override // th0, rl8
    public final void d(int i, Object obj) {
        if (i == 15 || i != 23) {
            return;
        }
        this.X = (x84) obj;
    }

    @Override // th0
    public final String l() {
        return "ImageRenderer";
    }

    @Override // th0
    public final boolean n() {
        return this.O;
    }

    @Override // th0
    public final boolean o() {
        int i = this.T;
        if (i != 3) {
            return i == 0 && this.Z;
        }
        return true;
    }

    @Override // th0
    public final void q() {
        this.U = null;
        this.P = nr5.c;
        this.M.clear();
        N();
    }

    @Override // th0
    public final void r(boolean z, boolean z2) {
        this.T = z2 ? 1 : 0;
    }

    @Override // th0
    public final void s(long j, boolean z, boolean z2) {
        this.T = Math.min(this.T, 1);
        this.O = false;
        this.N = false;
        this.Y = null;
        this.a0 = null;
        this.b0 = null;
        this.Z = false;
        this.W = null;
        vk0 vk0Var = this.V;
        if (vk0Var != null) {
            vk0Var.flush();
        }
        this.M.clear();
    }

    @Override // th0
    public final void t() {
        N();
    }

    @Override // th0
    public final void v() {
        N();
        this.T = Math.min(this.T, 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0023, code lost:
    
        if (r2 >= r6) goto L14;
     */
    @Override // th0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(er4[] er4VarArr, long j, long j2, t37 t37Var) {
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
            arrayDeque.add(new nr5(this.R, j2));
            return;
        }
        this.P = new nr5(-9223372036854775807L, j2);
    }
}
