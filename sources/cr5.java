// default package

import android.graphics.Bitmap;
import android.os.Trace;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class cr5 extends oi0 {
    public final ml0 N;
    public final ia3 O;
    public final ArrayDeque P;
    public boolean Q;
    public boolean R;
    public br5 S;
    public long T;
    public long U;
    public byte V;
    public int W;
    public qq4 X;
    public nl0 Y;
    public ia3 Z;
    public h84 a0;
    public Bitmap b0;
    public boolean c0;
    public te1 d0;
    public te1 e0;
    public int f0;
    public boolean g0;

    public cr5(ml0 ml0Var) {
        super(4);
        this.N = ml0Var;
        this.O = new ia3(0, 0);
        this.S = br5.c;
        this.P = new ArrayDeque();
        this.U = -9223372036854775807L;
        this.T = -9223372036854775807L;
        this.V = (byte) 0;
        this.W = 1;
    }

    @Override // oi0
    public final void B(long j, long j2) {
        if (this.R) {
            return;
        }
        if (this.X == null) {
            oj3 oj3Var = this.c;
            oj3Var.j();
            ia3 ia3Var = this.O;
            ia3Var.clear();
            int A = A(oj3Var, ia3Var, 2);
            if (A != -5) {
                if (A == -4) {
                    a7i.q(ia3Var.isEndOfStream());
                    this.Q = true;
                    this.R = true;
                    return;
                }
                return;
            }
            qq4 qq4Var = (qq4) oj3Var.c;
            qq4Var.getClass();
            this.X = qq4Var;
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
        } catch (qp5 e) {
            throw e(e, null, false, 4003);
        }
    }

    @Override // oi0
    public final int G(qq4 qq4Var) {
        return ml0.c(qq4Var);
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
                ll0 ll0Var = (ll0) this.Y.c();
                if (ll0Var != null) {
                    if (!ll0Var.isEndOfStream()) {
                        a7i.l(ll0Var.a, "Non-EOS buffer came back from the decoder without bitmap.");
                        this.b0 = ll0Var.a;
                        ll0Var.release();
                    } else {
                        if (this.V == 3) {
                            N();
                            this.X.getClass();
                            M();
                            return false;
                        }
                        ll0Var.release();
                        if (arrayDeque.isEmpty()) {
                            this.R = true;
                            return false;
                        }
                    }
                }
            }
            if (this.c0 && this.b0 != null && this.d0 != null) {
                this.X.getClass();
                qq4 qq4Var = this.X;
                int i = qq4Var.V;
                int i2 = qq4Var.W;
                boolean z = ((i == 1 && i2 == 1) || i == -1 || i2 == -1) ? false : true;
                te1 te1Var = this.d0;
                if (((Bitmap) te1Var.c) == null) {
                    if (z) {
                        int i3 = te1Var.a;
                        this.b0.getClass();
                        int width = this.b0.getWidth();
                        qq4 qq4Var2 = this.X;
                        qq4Var2.getClass();
                        int i4 = width / qq4Var2.V;
                        int height = this.b0.getHeight();
                        qq4 qq4Var3 = this.X;
                        qq4Var3.getClass();
                        int i5 = height / qq4Var3.W;
                        int i6 = this.X.V;
                        bitmap = Bitmap.createBitmap(this.b0, (i3 % i6) * i4, (i3 / i6) * i5, i4, i5);
                    } else {
                        bitmap = this.b0;
                        bitmap.getClass();
                    }
                    te1Var.c = bitmap;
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
                            une.a();
                            return false;
                        }
                        z2 = false;
                    }
                }
                if (z2 || j2 < 30000) {
                    h84 h84Var = this.a0;
                    if (h84Var != null) {
                        long j3 = this.S.b;
                        this.X.getClass();
                        o84 o84Var = h84Var.a;
                        if (o84Var.Y) {
                            o84Var.h.a(37).b();
                        }
                    }
                    long j4 = this.S.b;
                    te1 te1Var2 = this.d0;
                    te1Var2.getClass();
                    long j5 = te1Var2.b;
                    this.T = j5;
                    while (!arrayDeque.isEmpty() && j5 >= ((br5) arrayDeque.peek()).a) {
                        this.S = (br5) arrayDeque.removeFirst();
                    }
                    this.W = 3;
                    if (z) {
                        te1 te1Var3 = this.d0;
                        te1Var3.getClass();
                        int i8 = te1Var3.a;
                        qq4 qq4Var4 = this.X;
                        qq4Var4.getClass();
                        int i9 = qq4Var4.W;
                        qq4 qq4Var5 = this.X;
                        qq4Var5.getClass();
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
        ia3 ia3Var;
        qq4 qq4Var;
        int i;
        ia3 ia3Var2;
        if (!this.c0 || this.d0 == null) {
            oj3 oj3Var = this.c;
            oj3Var.j();
            nl0 nl0Var = this.Y;
            if (nl0Var != null && this.V != 3 && !this.Q) {
                ia3 ia3Var3 = this.Z;
                if (ia3Var3 == null) {
                    ia3Var3 = (ia3) nl0Var.d();
                    this.Z = ia3Var3;
                }
                ia3 ia3Var4 = ia3Var3;
                if (this.V == 2) {
                    ia3Var4.setFlags(4);
                    nl0 nl0Var2 = this.Y;
                    nl0Var2.getClass();
                    nl0Var2.e(this.Z);
                    this.Z = null;
                    this.V = (byte) 3;
                    return false;
                }
                int A = A(oj3Var, ia3Var3, 0);
                if (A == -5) {
                    qq4 qq4Var2 = (qq4) oj3Var.c;
                    qq4Var2.getClass();
                    this.X = qq4Var2;
                    this.g0 = true;
                    this.V = (byte) 2;
                    return true;
                }
                if (A == -4) {
                    this.Z.c();
                    ByteBuffer byteBuffer = this.Z.c;
                    if (byteBuffer == null || byteBuffer.remaining() <= 0) {
                        ia3 ia3Var5 = this.Z;
                        ia3Var5.getClass();
                        if (!ia3Var5.isEndOfStream()) {
                            z = false;
                            if (z) {
                                ia3 ia3Var6 = this.Z;
                                ia3Var6.getClass();
                                ia3Var6.a = this.X;
                                nl0 nl0Var3 = this.Y;
                                nl0Var3.getClass();
                                ia3 ia3Var7 = this.Z;
                                ia3Var7.getClass();
                                nl0Var3.e(ia3Var7);
                                this.f0 = 0;
                            }
                            ia3Var = this.Z;
                            ia3Var.getClass();
                            if (ia3Var.isEndOfStream()) {
                                int i2 = this.f0;
                                long j2 = ia3Var.e;
                                te1 te1Var = new te1();
                                te1Var.a = i2;
                                te1Var.b = j2;
                                this.e0 = te1Var;
                                this.f0 = i2 + 1;
                                if (!this.c0) {
                                    boolean z2 = j2 - 30000 <= j && j <= 30000 + j2;
                                    te1 te1Var2 = this.d0;
                                    boolean z3 = te1Var2 != null && te1Var2.b <= j && j < j2;
                                    qq4 qq4Var3 = this.X;
                                    qq4Var3.getClass();
                                    this.c0 = z2 || z3 || (qq4Var3.V == -1 || (i = (qq4Var = this.X).W) == -1 || i2 == (i * qq4Var.V) - 1);
                                    if (z3) {
                                    }
                                }
                                this.d0 = this.e0;
                                this.e0 = null;
                            } else {
                                this.c0 = true;
                            }
                            ia3Var2 = this.Z;
                            ia3Var2.getClass();
                            if (!ia3Var2.isEndOfStream()) {
                                this.Q = true;
                                this.Z = null;
                                return false;
                            }
                            long j3 = this.U;
                            ia3 ia3Var8 = this.Z;
                            ia3Var8.getClass();
                            this.U = Math.max(j3, ia3Var8.e);
                            if (z) {
                                this.Z = null;
                            } else {
                                ia3 ia3Var9 = this.Z;
                                ia3Var9.getClass();
                                ia3Var9.clear();
                            }
                            return !this.c0;
                        }
                    }
                    z = true;
                    if (z) {
                    }
                    ia3Var = this.Z;
                    ia3Var.getClass();
                    if (ia3Var.isEndOfStream()) {
                    }
                    ia3Var2 = this.Z;
                    ia3Var2.getClass();
                    if (!ia3Var2.isEndOfStream()) {
                    }
                } else if (A != -3) {
                    une.a();
                    return false;
                }
            }
        }
        return false;
    }

    public final void M() {
        if (this.g0) {
            qq4 qq4Var = this.X;
            qq4Var.getClass();
            int c = ml0.c(qq4Var);
            if (c != dd8.b(4, 0, 0, 0) && c != dd8.b(3, 0, 0, 0)) {
                throw e(new qp5("Provided decoder factory can't create decoder for format."), this.X, false, 4005);
            }
            nl0 nl0Var = this.Y;
            if (nl0Var != null) {
                nl0Var.release();
            }
            this.Y = new nl0(this.N.a);
            this.g0 = false;
        }
    }

    public final void N() {
        this.Z = null;
        this.V = (byte) 0;
        this.U = -9223372036854775807L;
        nl0 nl0Var = this.Y;
        if (nl0Var != null) {
            nl0Var.release();
            this.Y = null;
        }
    }

    @Override // oi0, vl8
    public final void d(int i, Object obj) {
        if (i == 15 || i != 23) {
            return;
        }
        this.a0 = (h84) obj;
    }

    @Override // oi0
    public final String i() {
        return "ImageRenderer";
    }

    @Override // oi0
    public final boolean l() {
        return this.R;
    }

    @Override // oi0
    public final boolean m() {
        int i = this.W;
        if (i != 3) {
            return i == 0 && this.c0;
        }
        return true;
    }

    @Override // oi0
    public final void o() {
        this.X = null;
        this.S = br5.c;
        this.P.clear();
        N();
    }

    @Override // oi0
    public final void p(boolean z, boolean z2) {
        this.W = z2 ? 1 : 0;
    }

    @Override // oi0
    public final void r(long j, boolean z, boolean z2) {
        this.W = Math.min(this.W, 1);
        this.R = false;
        this.Q = false;
        this.b0 = null;
        this.d0 = null;
        this.e0 = null;
        this.c0 = false;
        this.Z = null;
        nl0 nl0Var = this.Y;
        if (nl0Var != null) {
            nl0Var.flush();
        }
        this.P.clear();
    }

    @Override // oi0
    public final void t() {
        N();
    }

    @Override // oi0
    public final void v() {
        N();
        this.W = Math.min(this.W, 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0023, code lost:
    
        if (r2 >= r6) goto L14;
     */
    @Override // oi0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(qq4[] qq4VarArr, long j, long j2, k37 k37Var) {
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
            arrayDeque.add(new br5(this.U, j2));
            return;
        }
        this.S = new br5(-9223372036854775807L, j2);
    }
}
