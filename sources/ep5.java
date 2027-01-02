// default package

import android.graphics.Bitmap;
import android.os.Trace;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ep5 extends ni0 {
    public final jl0 N;
    public final d93 O;
    public final ArrayDeque P;
    public boolean Q;
    public boolean R;
    public dp5 S;
    public long T;
    public long U;
    public byte V;
    public int W;
    public wo4 X;
    public kl0 Y;
    public d93 Z;
    public p64 a0;
    public Bitmap b0;
    public boolean c0;
    public ne1 d0;
    public ne1 e0;
    public int f0;
    public boolean g0;

    public ep5(jl0 jl0Var) {
        super(4);
        this.N = jl0Var;
        this.O = new d93(0, 0);
        this.S = dp5.c;
        this.P = new ArrayDeque();
        this.U = -9223372036854775807L;
        this.T = -9223372036854775807L;
        this.V = (byte) 0;
        this.W = 1;
    }

    @Override // ni0
    public final void B(long j, long j2) {
        if (this.R) {
            return;
        }
        if (this.X == null) {
            nf3 nf3Var = this.c;
            nf3Var.t();
            d93 d93Var = this.O;
            d93Var.clear();
            int A = A(nf3Var, d93Var, 2);
            if (A != -5) {
                if (A == -4) {
                    d7i.q(d93Var.isEndOfStream());
                    this.Q = true;
                    this.R = true;
                    return;
                }
                return;
            }
            wo4 wo4Var = (wo4) nf3Var.c;
            wo4Var.getClass();
            this.X = wo4Var;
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
        } catch (sn5 e) {
            throw d(e, null, false, 4003);
        }
    }

    @Override // ni0
    public final int G(wo4 wo4Var) {
        return jl0.d(wo4Var);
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
                il0 il0Var = (il0) this.Y.c();
                if (il0Var != null) {
                    if (!il0Var.isEndOfStream()) {
                        d7i.l(il0Var.a, "Non-EOS buffer came back from the decoder without bitmap.");
                        this.b0 = il0Var.a;
                        il0Var.release();
                    } else {
                        if (this.V == 3) {
                            N();
                            this.X.getClass();
                            M();
                            return false;
                        }
                        il0Var.release();
                        if (arrayDeque.isEmpty()) {
                            this.R = true;
                            return false;
                        }
                    }
                }
            }
            if (this.c0 && this.b0 != null && this.d0 != null) {
                this.X.getClass();
                wo4 wo4Var = this.X;
                int i = wo4Var.V;
                int i2 = wo4Var.W;
                boolean z = ((i == 1 && i2 == 1) || i == -1 || i2 == -1) ? false : true;
                ne1 ne1Var = this.d0;
                if (((Bitmap) ne1Var.c) == null) {
                    if (z) {
                        int i3 = ne1Var.a;
                        this.b0.getClass();
                        int width = this.b0.getWidth();
                        wo4 wo4Var2 = this.X;
                        wo4Var2.getClass();
                        int i4 = width / wo4Var2.V;
                        int height = this.b0.getHeight();
                        wo4 wo4Var3 = this.X;
                        wo4Var3.getClass();
                        int i5 = height / wo4Var3.W;
                        int i6 = this.X.V;
                        bitmap = Bitmap.createBitmap(this.b0, (i3 % i6) * i4, (i3 / i6) * i5, i4, i5);
                    } else {
                        bitmap = this.b0;
                        bitmap.getClass();
                    }
                    ne1Var.c = bitmap;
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
                            fce.a();
                            return false;
                        }
                        z2 = false;
                    }
                }
                if (z2 || j2 < 30000) {
                    p64 p64Var = this.a0;
                    if (p64Var != null) {
                        long j3 = this.S.b;
                        this.X.getClass();
                        w64 w64Var = p64Var.a;
                        if (w64Var.Y) {
                            w64Var.h.a(37).b();
                        }
                    }
                    long j4 = this.S.b;
                    ne1 ne1Var2 = this.d0;
                    ne1Var2.getClass();
                    long j5 = ne1Var2.b;
                    this.T = j5;
                    while (!arrayDeque.isEmpty() && j5 >= ((dp5) arrayDeque.peek()).a) {
                        this.S = (dp5) arrayDeque.removeFirst();
                    }
                    this.W = 3;
                    if (z) {
                        ne1 ne1Var3 = this.d0;
                        ne1Var3.getClass();
                        int i8 = ne1Var3.a;
                        wo4 wo4Var4 = this.X;
                        wo4Var4.getClass();
                        int i9 = wo4Var4.W;
                        wo4 wo4Var5 = this.X;
                        wo4Var5.getClass();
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
        d93 d93Var;
        wo4 wo4Var;
        int i;
        d93 d93Var2;
        if (!this.c0 || this.d0 == null) {
            nf3 nf3Var = this.c;
            nf3Var.t();
            kl0 kl0Var = this.Y;
            if (kl0Var != null && this.V != 3 && !this.Q) {
                d93 d93Var3 = this.Z;
                if (d93Var3 == null) {
                    d93Var3 = (d93) kl0Var.d();
                    this.Z = d93Var3;
                }
                d93 d93Var4 = d93Var3;
                if (this.V == 2) {
                    d93Var4.setFlags(4);
                    kl0 kl0Var2 = this.Y;
                    kl0Var2.getClass();
                    kl0Var2.e(this.Z);
                    this.Z = null;
                    this.V = (byte) 3;
                    return false;
                }
                int A = A(nf3Var, d93Var3, 0);
                if (A == -5) {
                    wo4 wo4Var2 = (wo4) nf3Var.c;
                    wo4Var2.getClass();
                    this.X = wo4Var2;
                    this.g0 = true;
                    this.V = (byte) 2;
                    return true;
                }
                if (A == -4) {
                    this.Z.d();
                    ByteBuffer byteBuffer = this.Z.c;
                    if (byteBuffer == null || byteBuffer.remaining() <= 0) {
                        d93 d93Var5 = this.Z;
                        d93Var5.getClass();
                        if (!d93Var5.isEndOfStream()) {
                            z = false;
                            if (z) {
                                d93 d93Var6 = this.Z;
                                d93Var6.getClass();
                                d93Var6.a = this.X;
                                kl0 kl0Var3 = this.Y;
                                kl0Var3.getClass();
                                d93 d93Var7 = this.Z;
                                d93Var7.getClass();
                                kl0Var3.e(d93Var7);
                                this.f0 = 0;
                            }
                            d93Var = this.Z;
                            d93Var.getClass();
                            if (d93Var.isEndOfStream()) {
                                int i2 = this.f0;
                                long j2 = d93Var.e;
                                ne1 ne1Var = new ne1();
                                ne1Var.a = i2;
                                ne1Var.b = j2;
                                this.e0 = ne1Var;
                                this.f0 = i2 + 1;
                                if (!this.c0) {
                                    boolean z2 = j2 - 30000 <= j && j <= 30000 + j2;
                                    ne1 ne1Var2 = this.d0;
                                    boolean z3 = ne1Var2 != null && ne1Var2.b <= j && j < j2;
                                    wo4 wo4Var3 = this.X;
                                    wo4Var3.getClass();
                                    this.c0 = z2 || z3 || (wo4Var3.V == -1 || (i = (wo4Var = this.X).W) == -1 || i2 == (i * wo4Var.V) - 1);
                                    if (z3) {
                                    }
                                }
                                this.d0 = this.e0;
                                this.e0 = null;
                            } else {
                                this.c0 = true;
                            }
                            d93Var2 = this.Z;
                            d93Var2.getClass();
                            if (!d93Var2.isEndOfStream()) {
                                this.Q = true;
                                this.Z = null;
                                return false;
                            }
                            long j3 = this.U;
                            d93 d93Var8 = this.Z;
                            d93Var8.getClass();
                            this.U = Math.max(j3, d93Var8.e);
                            if (z) {
                                this.Z = null;
                            } else {
                                d93 d93Var9 = this.Z;
                                d93Var9.getClass();
                                d93Var9.clear();
                            }
                            return !this.c0;
                        }
                    }
                    z = true;
                    if (z) {
                    }
                    d93Var = this.Z;
                    d93Var.getClass();
                    if (d93Var.isEndOfStream()) {
                    }
                    d93Var2 = this.Z;
                    d93Var2.getClass();
                    if (!d93Var2.isEndOfStream()) {
                    }
                } else if (A != -3) {
                    fce.a();
                    return false;
                }
            }
        }
        return false;
    }

    public final void M() {
        if (this.g0) {
            wo4 wo4Var = this.X;
            wo4Var.getClass();
            int d = jl0.d(wo4Var);
            if (d != s98.b(4, 0, 0, 0) && d != s98.b(3, 0, 0, 0)) {
                throw d(new sn5("Provided decoder factory can't create decoder for format."), this.X, false, 4005);
            }
            kl0 kl0Var = this.Y;
            if (kl0Var != null) {
                kl0Var.release();
            }
            this.Y = new kl0(this.N.a);
            this.g0 = false;
        }
    }

    public final void N() {
        this.Z = null;
        this.V = (byte) 0;
        this.U = -9223372036854775807L;
        kl0 kl0Var = this.Y;
        if (kl0Var != null) {
            kl0Var.release();
            this.Y = null;
        }
    }

    @Override // ni0, bj8
    public final void c(int i, Object obj) {
        if (i == 15 || i != 23) {
            return;
        }
        this.a0 = (p64) obj;
    }

    @Override // ni0
    public final String j() {
        return "ImageRenderer";
    }

    @Override // ni0
    public final boolean l() {
        return this.R;
    }

    @Override // ni0
    public final boolean m() {
        int i = this.W;
        if (i != 3) {
            return i == 0 && this.c0;
        }
        return true;
    }

    @Override // ni0
    public final void o() {
        this.X = null;
        this.S = dp5.c;
        this.P.clear();
        N();
    }

    @Override // ni0
    public final void p(boolean z, boolean z2) {
        this.W = z2 ? 1 : 0;
    }

    @Override // ni0
    public final void q(long j, boolean z, boolean z2) {
        this.W = Math.min(this.W, 1);
        this.R = false;
        this.Q = false;
        this.b0 = null;
        this.d0 = null;
        this.e0 = null;
        this.c0 = false;
        this.Z = null;
        kl0 kl0Var = this.Y;
        if (kl0Var != null) {
            kl0Var.flush();
        }
        this.P.clear();
    }

    @Override // ni0
    public final void s() {
        N();
    }

    @Override // ni0
    public final void v() {
        N();
        this.W = Math.min(this.W, 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0023, code lost:
    
        if (r2 >= r6) goto L14;
     */
    @Override // ni0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(wo4[] wo4VarArr, long j, long j2, c17 c17Var) {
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
            arrayDeque.add(new dp5(this.U, j2));
            return;
        }
        this.S = new dp5(-9223372036854775807L, j2);
    }
}
