// default package

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Pair;
import j$.util.Objects;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class hr6 extends yh0 {
    public static final byte[] Z0 = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};
    public boolean A0;
    public byte B0;
    public byte C0;
    public byte D0;
    public boolean E0;
    public boolean F0;
    public boolean G0;
    public long H0;
    public long I0;
    public boolean J0;
    public final Context K;
    public boolean K0;
    public final zq6 L;
    public boolean L0;
    public final wb3 M;
    public boolean M0;
    public final wb3 N;
    public j84 N0;
    public final wb3 O;
    public tb3 O0;
    public final di0 P;
    public gr6 P0;
    public final MediaCodec.BufferInfo Q;
    public long Q0;
    public final ArrayDeque R;
    public boolean R0;
    public final wx7 S;
    public boolean S0;
    public final AtomicInteger T;
    public boolean T0;
    public or4 U;
    public long U0;
    public or4 V;
    public long V0;
    public qt3 W;
    public km2 W0;
    public qt3 X;
    public km2 X0;
    public b94 Y;
    public kt5 Y0;
    public MediaCrypto Z;
    public float a0;
    public float b0;
    public ar6 c0;
    public or4 d0;
    public MediaFormat e0;
    public boolean f0;
    public float g0;
    public ArrayDeque h0;
    public fr6 i0;
    public er6 j0;
    public byte k0;
    public boolean l0;
    public boolean m0;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public long q0;
    public boolean r0;
    public long s0;
    public int t0;
    public int u0;
    public ByteBuffer v0;
    public boolean w0;
    public boolean x0;
    public boolean y0;
    public boolean z0;

    public hr6(Context context, int i, zq6 zq6Var) {
        super(i);
        this.K = context.getApplicationContext();
        this.L = zq6Var;
        this.T = new AtomicInteger();
        this.M = new wb3(0, 0);
        this.N = new wb3(0, 0);
        this.O = new wb3(2, 0);
        di0 di0Var = new di0(2, 0);
        di0Var.w = (byte) 32;
        this.P = di0Var;
        this.Q = new MediaCodec.BufferInfo();
        this.a0 = 1.0f;
        this.b0 = 1.0f;
        this.R = new ArrayDeque();
        this.P0 = gr6.i;
        di0Var.c(0);
        di0Var.c.order(ByteOrder.nativeOrder());
        wx7 wx7Var = new wx7();
        wx7Var.a = s30.a;
        wx7Var.c = 0;
        wx7Var.b = 2;
        this.S = wx7Var;
        this.g0 = -1.0f;
        this.k0 = (byte) 0;
        this.B0 = (byte) 0;
        this.t0 = -1;
        this.u0 = -1;
        this.s0 = -9223372036854775807L;
        this.H0 = -9223372036854775807L;
        this.I0 = -9223372036854775807L;
        this.Q0 = -9223372036854775807L;
        this.q0 = -9223372036854775807L;
        this.C0 = (byte) 0;
        this.D0 = (byte) 0;
        this.O0 = new tb3();
        this.T0 = false;
        this.U0 = 0L;
        this.V0 = -9223372036854775807L;
        int i2 = kt5.c;
        this.Y0 = pg9.s;
        km2 km2Var = km2.b;
        this.W0 = km2Var;
        this.X0 = km2Var;
    }

    public boolean A0(wb3 wb3Var) {
        return false;
    }

    @Override // yh0
    public void B(long j, long j2) {
        boolean z = false;
        if (this.M0) {
            this.M0 = false;
            q0();
        }
        j84 j84Var = this.N0;
        if (j84Var != null) {
            this.N0 = null;
            throw j84Var;
        }
        try {
            if (this.K0) {
                u0();
                return;
            }
            if (this.U != null || s0(2)) {
                d0();
                if (this.x0) {
                    Trace.beginSection("bypassRender");
                    while (L(j, j2)) {
                    }
                    Trace.endSection();
                } else if (this.c0 != null) {
                    this.h.getClass();
                    SystemClock.elapsedRealtime();
                    Trace.beginSection("drainAndFeed");
                    while (P(j, j2)) {
                    }
                    while (Q()) {
                    }
                    Trace.endSection();
                } else {
                    this.O0.d += F(j);
                    s0(1);
                }
                synchronized (this.O0) {
                }
            }
        } catch (MediaCodec.CryptoException e) {
            throw e(e, this.U, false, dkc.A(e.getErrorCode()));
        } catch (IllegalStateException e2) {
            boolean z2 = e2 instanceof MediaCodec.CodecException;
            if (!z2) {
                StackTraceElement[] stackTrace = e2.getStackTrace();
                if (stackTrace.length <= 0 || !stackTrace[0].getClassName().equals("android.media.MediaCodec")) {
                    throw e2;
                }
            }
            g0(e2);
            if (z2 && ((MediaCodec.CodecException) e2).isRecoverable()) {
                z = true;
            }
            if (z) {
                t0();
            }
            dr6 N = N(e2, this.j0);
            throw e(N, this.U, z, N.a == 1101 ? 4006 : 4003);
        }
    }

    public boolean B0() {
        return this.E0;
    }

    public boolean C0(er6 er6Var) {
        return true;
    }

    public boolean D0() {
        byte b = this.D0;
        if (b == 3 || ((this.l0 && !this.G0) || (this.m0 && (this.F0 || this.C0 == 1)))) {
            return true;
        }
        if (b != 2) {
            return false;
        }
        try {
            H0();
            return false;
        } catch (j84 e) {
            vnd.g("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e);
            return true;
        }
    }

    @Override // yh0
    public void E(float f, float f2) {
        this.a0 = f;
        this.b0 = f2;
        G0(this.d0);
    }

    public boolean E0(or4 or4Var) {
        return false;
    }

    public abstract int F0(or4 or4Var);

    @Override // yh0
    public final int G(or4 or4Var) {
        try {
            return F0(or4Var);
        } catch (kr6 e) {
            throw this.e(e, or4Var, false, 4002);
        }
    }

    public final void G0(or4 or4Var) {
        if (this.c0 == null || this.D0 == 3 || this.n == 0) {
            return;
        }
        float f = this.b0;
        or4Var.getClass();
        or4[] or4VarArr = this.s;
        or4VarArr.getClass();
        float V = V(f, or4Var, or4VarArr);
        float f2 = this.g0;
        if (f2 == V || V == -1.0f) {
            return;
        }
        if (f2 != -1.0f || V > 0.0f) {
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", V);
            ar6 ar6Var = this.c0;
            ar6Var.getClass();
            ar6Var.setParameters(bundle);
            this.g0 = V;
        }
    }

    @Override // yh0
    public final int H() {
        return 8;
    }

    public final void H0() {
        qt3 qt3Var = this.X;
        qt3Var.getClass();
        tu4 h = qt3Var.h();
        if (h != null) {
            try {
                MediaCrypto mediaCrypto = this.Z;
                mediaCrypto.getClass();
                mediaCrypto.setMediaDrmSession(h.b);
            } catch (MediaCryptoException e) {
                throw e(e, this.U, false, 6006);
            }
        }
        y0(this.X);
        this.C0 = (byte) 0;
        this.D0 = (byte) 0;
    }

    public final void I0(long j) {
        or4 or4Var = (or4) this.P0.d.m(j);
        if (or4Var == null && this.R0 && this.e0 != null) {
            or4Var = (or4) this.P0.d.l();
        }
        if (or4Var != null) {
            this.V = or4Var;
        } else if (!this.f0 || (or4Var = this.V) == null) {
            return;
        }
        l0(or4Var, this.e0);
        this.f0 = false;
        this.R0 = false;
    }

    public final void K(MediaFormat mediaFormat) {
        if (Build.VERSION.SDK_INT >= 29) {
            for (Map.Entry entry : this.W0.a.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (value == null) {
                    mediaFormat.setString(str, null);
                } else if (value instanceof Integer) {
                    mediaFormat.setInteger(str, ((Integer) value).intValue());
                } else if (value instanceof Long) {
                    mediaFormat.setLong(str, ((Long) value).longValue());
                } else if (value instanceof Float) {
                    mediaFormat.setFloat(str, ((Float) value).floatValue());
                } else if (value instanceof String) {
                    mediaFormat.setString(str, (String) value);
                } else if (value instanceof ByteBuffer) {
                    mediaFormat.setByteBuffer(str, (ByteBuffer) value);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [boolean, int] */
    public final boolean L(long j, long j2) {
        di0 di0Var;
        int i;
        int i2;
        int i3;
        u4f.p(!this.K0);
        di0 di0Var2 = this.P;
        if (di0Var2.i()) {
            ByteBuffer byteBuffer = di0Var2.c;
            int i4 = this.u0;
            int i5 = di0Var2.s;
            long j3 = di0Var2.e;
            boolean c0 = c0(this.x, di0Var2.r);
            boolean isEndOfStream = di0Var2.isEndOfStream();
            or4 or4Var = this.V;
            or4Var.getClass();
            di0Var = di0Var2;
            if (r0(j, j2, null, byteBuffer, i4, 0, i5, j3, c0, isEndOfStream, or4Var)) {
                n0(di0Var.r);
                di0Var.clear();
            }
        }
        di0Var = di0Var2;
        if (this.J0) {
            this.K0 = true;
            return false;
        }
        ?? r1 = 0;
        boolean z = this.y0;
        wb3 wb3Var = this.O;
        if (z) {
            u4f.p(di0Var.h(wb3Var));
            this.y0 = false;
        }
        if (this.z0) {
            if (di0Var.i()) {
                return true;
            }
            this.x0 = false;
            v0();
            this.z0 = false;
            d0();
            if (!this.x0) {
                return false;
            }
        }
        u4f.p(!this.J0);
        xp4 xp4Var = this.c;
        xp4Var.b();
        wb3Var.clear();
        while (true) {
            wb3Var.clear();
            int A = A(xp4Var, wb3Var, r1);
            if (A == -5) {
                k0(xp4Var);
                break;
            }
            if (A != -4) {
                if (A != -3) {
                    fpb.b();
                    return r1;
                }
                if (m()) {
                    Y().h = this.H0;
                }
            } else {
                if (wb3Var.isEndOfStream()) {
                    this.J0 = true;
                    Y().h = this.H0;
                    break;
                }
                this.H0 = Math.max(this.H0, wb3Var.e);
                if (m() || this.N.isLastSample()) {
                    Y().h = this.H0;
                }
                byte[] bArr = null;
                if (this.L0) {
                    or4 or4Var2 = this.U;
                    or4Var2.getClass();
                    this.V = or4Var2;
                    if (Objects.equals(or4Var2.t, "audio/opus") && !this.V.w.isEmpty()) {
                        byte[] bArr2 = (byte[]) this.V.w.get(r1);
                        int i6 = ((bArr2[11] & 255) << 8) | (bArr2[10] & 255);
                        nr4 a = this.V.a();
                        a.Q = i6;
                        this.V = new or4(a);
                    }
                    l0(this.V, null);
                    this.L0 = r1;
                }
                wb3Var.e();
                or4 or4Var3 = this.V;
                if (or4Var3 != null && Objects.equals(or4Var3.t, "audio/opus")) {
                    if (wb3Var.hasSupplementalData()) {
                        wb3Var.a = this.V;
                        a0(wb3Var);
                    }
                    if (this.x - wb3Var.e <= 80000) {
                        List list = this.V.w;
                        wb3Var.c.getClass();
                        if (wb3Var.c.limit() - wb3Var.c.position() != 0) {
                            wx7 wx7Var = this.S;
                            if (wx7Var.b == 2 && (list.size() == 1 || list.size() == 3)) {
                                bArr = (byte[]) list.get(r1);
                            }
                            ByteBuffer byteBuffer2 = wb3Var.c;
                            int position = byteBuffer2.position();
                            int limit = byteBuffer2.limit();
                            int i7 = limit - position;
                            int i8 = (i7 + yt7.d4) / yt7.d4;
                            int i9 = i8 + 27 + i7;
                            if (wx7Var.b == 2) {
                                i = bArr != null ? bArr.length + 28 : 47;
                                i9 = i + 44 + i9;
                            } else {
                                i = r1;
                            }
                            if (wx7Var.a.capacity() < i9) {
                                wx7Var.a = ByteBuffer.allocate(i9).order(ByteOrder.LITTLE_ENDIAN);
                            } else {
                                wx7Var.a.clear();
                            }
                            ByteBuffer byteBuffer3 = wx7Var.a;
                            if (wx7Var.b == 2) {
                                if (bArr != null) {
                                    wx7.d(byteBuffer3, 0L, 0, 1, true);
                                    i3 = limit;
                                    byteBuffer3.put(xaf.a(bArr.length));
                                    byteBuffer3.put(bArr);
                                    i2 = position;
                                    byteBuffer3.putInt(22, dkc.p(byteBuffer3.arrayOffset(), bArr.length + 28, 0, byteBuffer3.array()));
                                    byteBuffer3.position(bArr.length + 28);
                                } else {
                                    i2 = position;
                                    i3 = limit;
                                    byteBuffer3.put(wx7.d);
                                }
                                byteBuffer3.put(wx7.e);
                            } else {
                                i2 = position;
                                i3 = limit;
                            }
                            int b = wx7Var.c + ((int) ((u3f.b(byteBuffer2.get(0), byteBuffer2.limit() > 1 ? byteBuffer2.get(1) : (byte) 0) * 48000) / 1000000));
                            wx7Var.c = b;
                            wx7.d(byteBuffer3, b, wx7Var.b, i8, false);
                            for (int i10 = 0; i10 < i8; i10++) {
                                if (i7 >= 255) {
                                    byteBuffer3.put((byte) -1);
                                    i7 -= 255;
                                } else {
                                    byteBuffer3.put((byte) i7);
                                    i7 = 0;
                                }
                            }
                            int i11 = i3;
                            for (int i12 = i2; i12 < i11; i12++) {
                                byteBuffer3.put(byteBuffer2.get(i12));
                            }
                            byteBuffer2.position(byteBuffer2.limit());
                            byteBuffer3.flip();
                            if (wx7Var.b == 2) {
                                byteBuffer3.putInt(i + 66, dkc.p(byteBuffer3.arrayOffset() + i + 44, byteBuffer3.limit() - byteBuffer3.position(), 0, byteBuffer3.array()));
                            } else {
                                byteBuffer3.putInt(22, dkc.p(byteBuffer3.arrayOffset(), byteBuffer3.limit() - byteBuffer3.position(), 0, byteBuffer3.array()));
                            }
                            wx7Var.b++;
                            wx7Var.a = byteBuffer3;
                            wb3Var.clear();
                            wb3Var.c(wx7Var.a.remaining());
                            wb3Var.c.put(wx7Var.a);
                            wb3Var.e();
                        }
                    }
                }
                if (di0Var.i()) {
                    long j4 = this.x;
                    if (c0(j4, di0Var.r) != c0(j4, wb3Var.e)) {
                        break;
                    }
                }
                if (!di0Var.h(wb3Var)) {
                    break;
                }
                r1 = 0;
            }
        }
        this.y0 = true;
        if (di0Var.i()) {
            di0Var.e();
        }
        return di0Var.i() || this.J0 || this.z0;
    }

    public abstract ac3 M(er6 er6Var, or4 or4Var, or4 or4Var2, boolean z);

    public dr6 N(IllegalStateException illegalStateException, er6 er6Var) {
        return new dr6(illegalStateException, er6Var);
    }

    public final boolean O() {
        if (!this.E0) {
            H0();
            return true;
        }
        this.C0 = (byte) 1;
        if (D0()) {
            this.D0 = (byte) 3;
            return false;
        }
        this.D0 = (byte) 2;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean P(long j, long j2) {
        boolean z;
        boolean z2;
        boolean z3;
        ByteBuffer byteBuffer;
        int i;
        int i2;
        long j3;
        or4 or4Var;
        ar6 ar6Var = this.c0;
        ar6Var.getClass();
        int i3 = this.u0;
        MediaCodec.BufferInfo bufferInfo = this.Q;
        if (i3 < 0) {
            int h = ar6Var.h(bufferInfo);
            if (h < 0) {
                if (h != -2) {
                    if (this.p0 && (this.J0 || this.C0 == 2)) {
                        q0();
                    }
                    long j4 = this.q0;
                    if (j4 != -9223372036854775807L) {
                        long j5 = j4 + 100;
                        this.h.getClass();
                        if (j5 < System.currentTimeMillis()) {
                            q0();
                            return false;
                        }
                    }
                    return false;
                }
                this.G0 = true;
                ar6 ar6Var2 = this.c0;
                ar6Var2.getClass();
                MediaFormat outputFormat = ar6Var2.getOutputFormat();
                if (this.k0 != 0 && outputFormat.getInteger("width") == 32 && outputFormat.getInteger("height") == 32) {
                    this.o0 = true;
                    return true;
                }
                if (Build.VERSION.SDK_INT >= 29 && !this.Y0.isEmpty()) {
                    km2 km2Var = new km2((HashMap) km2.a(outputFormat, this.Y0).a);
                    if (!km2Var.equals(this.X0)) {
                        this.X0 = km2Var;
                        i0(km2Var);
                    }
                }
                this.e0 = outputFormat;
                this.f0 = true;
                return true;
            }
            long j6 = this.V0;
            this.w0 = j6 != -9223372036854775807L && bufferInfo.presentationTimeUs <= j6;
            bufferInfo.presentationTimeUs -= this.U0;
            if (this.o0) {
                this.o0 = false;
                ar6Var.c(h);
                return true;
            }
            if (bufferInfo.size == 0 && (bufferInfo.flags & 4) != 0) {
                q0();
                return false;
            }
            this.u0 = h;
            ByteBuffer outputBuffer = ar6Var.getOutputBuffer(h);
            this.v0 = outputBuffer;
            if (outputBuffer != null) {
                outputBuffer.position(bufferInfo.offset);
                this.v0.limit(bufferInfo.offset + bufferInfo.size);
            }
            I0(bufferInfo.presentationTimeUs);
        }
        gr6 gr6Var = this.P0;
        gr6 gr6Var2 = gr6.i;
        if ((gr6Var.f & 1) != 0) {
            long j7 = gr6Var.e;
            if (j7 != -9223372036854775807L && bufferInfo.presentationTimeUs - gr6Var.c >= j7) {
                z = true;
                z2 = !this.w0 || this.T0 || bufferInfo.presentationTimeUs < this.x || z;
                long j8 = gr6Var.h;
                z3 = j8 == -9223372036854775807L && j8 <= bufferInfo.presentationTimeUs && !z;
                byteBuffer = this.v0;
                i = this.u0;
                i2 = bufferInfo.flags;
                j3 = bufferInfo.presentationTimeUs;
                or4Var = this.V;
                or4Var.getClass();
                if (r0(j, j2, ar6Var, byteBuffer, i, i2, 1, j3, z2, z3, or4Var)) {
                    return false;
                }
                n0(bufferInfo.presentationTimeUs);
                boolean z4 = (bufferInfo.flags & 4) != 0;
                if (!z4 && this.F0 && z3) {
                    this.h.getClass();
                    this.q0 = System.currentTimeMillis();
                }
                this.u0 = -1;
                this.v0 = null;
                if (!z4) {
                    return true;
                }
                q0();
                return false;
            }
        }
        z = false;
        if (this.w0) {
        }
        long j82 = gr6Var.h;
        if (j82 == -9223372036854775807L) {
        }
        byteBuffer = this.v0;
        i = this.u0;
        i2 = bufferInfo.flags;
        j3 = bufferInfo.presentationTimeUs;
        or4Var = this.V;
        or4Var.getClass();
        if (r0(j, j2, ar6Var, byteBuffer, i, i2, 1, j3, z2, z3, or4Var)) {
        }
    }

    public final boolean Q() {
        gr6 Y = Y();
        c0a c0aVar = this.r;
        c0aVar.getClass();
        Y.f = c0aVar.a();
        ar6 ar6Var = this.c0;
        if (ar6Var != null && this.C0 != 2 && !this.J0) {
            int i = this.t0;
            wb3 wb3Var = this.N;
            if (i < 0) {
                int f = ar6Var.f();
                this.t0 = f;
                if (f >= 0) {
                    wb3Var.c = ar6Var.getInputBuffer(f);
                    wb3Var.clear();
                }
            }
            if (this.C0 == 1) {
                if (!this.p0) {
                    this.F0 = true;
                    ar6Var.b(this.t0, 0, 4, 0L);
                    this.t0 = -1;
                    wb3Var.c = null;
                }
                this.C0 = (byte) 2;
                return false;
            }
            if (this.n0) {
                this.n0 = false;
                ByteBuffer byteBuffer = wb3Var.c;
                byteBuffer.getClass();
                byteBuffer.put(Z0);
                ar6Var.b(this.t0, 38, 0, 0L);
                this.t0 = -1;
                wb3Var.c = null;
                this.E0 = true;
                return true;
            }
            if (this.B0 == 1) {
                int i2 = 0;
                while (true) {
                    or4 or4Var = this.d0;
                    or4Var.getClass();
                    if (i2 >= or4Var.w.size()) {
                        break;
                    }
                    byte[] bArr = (byte[]) this.d0.w.get(i2);
                    ByteBuffer byteBuffer2 = wb3Var.c;
                    byteBuffer2.getClass();
                    byteBuffer2.put(bArr);
                    i2++;
                }
                this.B0 = (byte) 2;
            }
            ByteBuffer byteBuffer3 = wb3Var.c;
            byteBuffer3.getClass();
            int position = byteBuffer3.position();
            xp4 xp4Var = this.c;
            xp4Var.b();
            try {
                ar6Var.i(new c64(this, xp4Var, (byte) 29));
                int i3 = this.T.get();
                if (i3 == -3) {
                    if (m()) {
                        gr6 Y2 = Y();
                        gr6 Y3 = Y();
                        gr6 gr6Var = gr6.i;
                        Y2.h = (Y3.f & 1) != 0 ? this.I0 : this.H0;
                        return false;
                    }
                } else {
                    if (i3 == -5) {
                        if (this.B0 == 2) {
                            wb3Var.clear();
                            this.B0 = (byte) 1;
                        }
                        k0(xp4Var);
                        return true;
                    }
                    if (!wb3Var.isEndOfStream()) {
                        if (this.E0 || wb3Var.isKeyFrame()) {
                            long j = wb3Var.e;
                            if (!A0(wb3Var)) {
                                boolean flag = wb3Var.getFlag(TLObject.FLAG_30);
                                if (flag) {
                                    j63 j63Var = wb3Var.b;
                                    if (position == 0) {
                                        j63Var.getClass();
                                    } else {
                                        int[] iArr = j63Var.d;
                                        if (iArr == null) {
                                            iArr = new int[1];
                                            j63Var.d = iArr;
                                            j63Var.i.numBytesOfClearData = iArr;
                                        }
                                        iArr[0] = iArr[0] + position;
                                    }
                                }
                                if (this.L0) {
                                    gr6 Y4 = Y();
                                    ar arVar = Y4.d;
                                    or4 or4Var2 = this.U;
                                    or4Var2.getClass();
                                    arVar.b(j, or4Var2);
                                    Y4.g = true;
                                    this.L0 = false;
                                }
                                if (this.T0) {
                                    long j2 = this.H0;
                                    long j3 = this.U0;
                                    this.V0 = j2 + j3;
                                    if (j <= j2) {
                                        this.U0 = (j2 - j) + 1 + j3;
                                    }
                                    this.H0 = j;
                                    this.I0 = j;
                                    this.T0 = false;
                                }
                                this.H0 = Math.max(this.H0, j);
                                long j4 = this.I;
                                if (j4 == -9223372036854775807L || j - Y().c < j4) {
                                    this.I0 = Math.max(this.I0, j);
                                }
                                if (m() || wb3Var.isLastSample()) {
                                    gr6 Y5 = Y();
                                    gr6 Y6 = Y();
                                    gr6 gr6Var2 = gr6.i;
                                    Y5.h = (Y6.f & 1) != 0 ? this.I0 : this.H0;
                                }
                                wb3Var.e();
                                if (wb3Var.hasSupplementalData()) {
                                    a0(wb3Var);
                                }
                                p0(wb3Var);
                                int U = U(wb3Var);
                                long j5 = j + this.U0;
                                int i4 = this.t0;
                                if (flag) {
                                    ar6Var.a(i4, wb3Var.b, j5, U);
                                } else {
                                    ByteBuffer byteBuffer4 = wb3Var.c;
                                    byteBuffer4.getClass();
                                    ar6Var.b(i4, byteBuffer4.limit(), U, j5);
                                }
                                this.t0 = -1;
                                wb3Var.c = null;
                                this.E0 = true;
                                this.B0 = (byte) 0;
                                this.O0.c++;
                                return true;
                            }
                        } else {
                            wb3Var.clear();
                            this.O0.d++;
                            if (this.B0 == 2) {
                                this.B0 = (byte) 1;
                                return true;
                            }
                        }
                        return true;
                    }
                    gr6 Y7 = Y();
                    gr6 Y8 = Y();
                    gr6 gr6Var3 = gr6.i;
                    Y7.h = (Y8.f & 1) != 0 ? this.I0 : this.H0;
                    if (this.B0 == 2) {
                        wb3Var.clear();
                        this.B0 = (byte) 1;
                    }
                    this.J0 = true;
                    if (!this.E0) {
                        q0();
                        return false;
                    }
                    if (!this.p0) {
                        this.F0 = true;
                        ar6Var.b(this.t0, 0, 4, 0L);
                        this.t0 = -1;
                        wb3Var.c = null;
                        return false;
                    }
                }
            } catch (vb3 e) {
                g0(e);
                s0(0);
                R();
                return true;
            }
        }
        return false;
    }

    public final void R() {
        try {
            ar6 ar6Var = this.c0;
            ar6Var.getClass();
            ar6Var.flush();
        } finally {
            w0();
        }
    }

    public final boolean S() {
        if (this.c0 != null) {
            if (D0()) {
                t0();
                return true;
            }
            if (B0()) {
                R();
                return false;
            }
            if (this.E0) {
                this.T0 = true;
            }
        }
        return false;
    }

    public final List T(boolean z) {
        or4 or4Var = this.U;
        or4Var.getClass();
        ArrayList W = W(or4Var, z);
        if (!W.isEmpty() || !z) {
            return W;
        }
        ArrayList W2 = W(or4Var, false);
        if (!W2.isEmpty()) {
            vnd.f("MediaCodecRenderer", "Drm session requires secure decoder for " + or4Var.t + ", but no secure decoder available. Trying to proceed with " + W2 + ".");
        }
        return W2;
    }

    public int U(wb3 wb3Var) {
        return 0;
    }

    public float V(float f, or4 or4Var, or4[] or4VarArr) {
        MediaFormat mediaFormat;
        int i = -1;
        for (or4 or4Var2 : or4VarArr) {
            int i2 = or4Var2.P;
            if (i2 != -1) {
                i = Math.max(i, i2);
            }
        }
        if (i == -1 && (mediaFormat = this.e0) != null && mediaFormat.containsKey("sample-rate")) {
            i = mediaFormat.getInteger("sample-rate");
        }
        if (i == -1) {
            return -1.0f;
        }
        return i * f;
    }

    public abstract ArrayList W(or4 or4Var, boolean z);

    public long X(long j, long j2, boolean z) {
        return super.g(j, j2);
    }

    public final gr6 Y() {
        ArrayDeque arrayDeque = this.R;
        return !arrayDeque.isEmpty() ? (gr6) arrayDeque.getLast() : this.P0;
    }

    public abstract wp Z(er6 er6Var, or4 or4Var, MediaCrypto mediaCrypto, float f);

    public abstract void a0(wb3 wb3Var);

    /* JADX WARN: Removed duplicated region for block: B:27:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0195  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b0(er6 er6Var, MediaCrypto mediaCrypto) {
        byte b;
        this.j0 = er6Var;
        or4 or4Var = this.U;
        or4Var.getClass();
        String str = er6Var.a;
        float f = this.b0;
        or4[] or4VarArr = this.s;
        or4VarArr.getClass();
        float V = V(f, or4Var, or4VarArr);
        if (V <= 0.0f) {
            V = -1.0f;
        }
        this.h.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        wp Z = Z(er6Var, or4Var, mediaCrypto, V);
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            cn8 cn8Var = this.f;
            cn8Var.getClass();
            az.A(Z, cn8Var);
        }
        try {
            Trace.beginSection("createCodec:" + str);
            ar6 a = this.L.a(Z);
            this.c0 = a;
            this.r0 = a.g(new pm4(this));
            Trace.endSection();
            this.h.getClass();
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            if (!er6Var.e(this.K, or4Var)) {
                String c = or4.c(or4Var);
                Locale locale = Locale.US;
                vnd.f("MediaCodecRenderer", f10.j("Format exceeds selected codec's capabilities [", c, ", ", str, "]"));
            }
            this.g0 = V;
            this.d0 = or4Var;
            HashSet hashSet = ux6.a;
            boolean z = false;
            if (i <= 25 && "OMX.Exynos.avc.dec.secure".equals(str)) {
                String str2 = Build.MODEL;
                if (str2.startsWith("SM-T585") || str2.startsWith("SM-A510") || str2.startsWith("SM-A520") || str2.startsWith("SM-J700")) {
                    b = 2;
                    this.k0 = b;
                    this.l0 = i != 29 && "c2.android.aac.decoder".equals(str);
                    this.m0 = i != 23 && "OMX.google.vorbis.decoder".equals(str);
                    String str3 = er6Var.a;
                    if ((i <= 25 && "OMX.rk.video_decoder.avc".equals(str3)) || ((i <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str3) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str3) || "OMX.bcm.vdec.avc.tunnel".equals(str3) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str3) || "OMX.bcm.vdec.hevc.tunnel".equals(str3) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str3))) || ("Amazon".equals(Build.MANUFACTURER) && "AFTS".equals(Build.MODEL) && er6Var.f))) {
                        z = true;
                    }
                    this.p0 = z;
                    this.c0.getClass();
                    if (this.n == 2) {
                        this.h.getClass();
                        this.s0 = SystemClock.elapsedRealtime() + 1000;
                    }
                    this.O0.a++;
                    long j = elapsedRealtime2 - elapsedRealtime;
                    if (i >= 31 && !this.Y0.isEmpty()) {
                        ar6 ar6Var = this.c0;
                        ar6Var.getClass();
                        ar6Var.l(new ArrayList(this.Y0));
                    }
                    h0(elapsedRealtime2, j, str);
                }
            }
            if (i < 24 && ("OMX.Nvidia.h264.decode".equals(str) || "OMX.Nvidia.h264.decode.secure".equals(str))) {
                String str4 = Build.DEVICE;
                if ("flounder".equals(str4) || "flounder_lte".equals(str4) || "grouper".equals(str4) || "tilapia".equals(str4)) {
                    b = 1;
                    this.k0 = b;
                    this.l0 = i != 29 && "c2.android.aac.decoder".equals(str);
                    this.m0 = i != 23 && "OMX.google.vorbis.decoder".equals(str);
                    String str32 = er6Var.a;
                    if (i <= 25) {
                        z = true;
                        this.p0 = z;
                        this.c0.getClass();
                        if (this.n == 2) {
                        }
                        this.O0.a++;
                        long j2 = elapsedRealtime2 - elapsedRealtime;
                        if (i >= 31) {
                            ar6 ar6Var2 = this.c0;
                            ar6Var2.getClass();
                            ar6Var2.l(new ArrayList(this.Y0));
                        }
                        h0(elapsedRealtime2, j2, str);
                    }
                    z = true;
                    this.p0 = z;
                    this.c0.getClass();
                    if (this.n == 2) {
                    }
                    this.O0.a++;
                    long j22 = elapsedRealtime2 - elapsedRealtime;
                    if (i >= 31) {
                    }
                    h0(elapsedRealtime2, j22, str);
                }
            }
            b = 0;
            this.k0 = b;
            this.l0 = i != 29 && "c2.android.aac.decoder".equals(str);
            this.m0 = i != 23 && "OMX.google.vorbis.decoder".equals(str);
            String str322 = er6Var.a;
            if (i <= 25) {
            }
            z = true;
            this.p0 = z;
            this.c0.getClass();
            if (this.n == 2) {
            }
            this.O0.a++;
            long j222 = elapsedRealtime2 - elapsedRealtime;
            if (i >= 31) {
            }
            h0(elapsedRealtime2, j222, str);
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final boolean c0(long j, long j2) {
        if (j2 >= j) {
            return false;
        }
        or4 or4Var = this.V;
        return or4Var == null || !Objects.equals(or4Var.t, "audio/opus") || j - j2 > 80000;
    }

    @Override // yh0, fn8
    public void d(int i, Object obj) {
        int i2;
        if (i == 11) {
            b94 b94Var = (b94) obj;
            b94Var.getClass();
            this.Y = b94Var;
            return;
        }
        if (i != 21) {
            if (i != 22 || (i2 = Build.VERSION.SDK_INT) < 29) {
                return;
            }
            obj.getClass();
            kt5 kt5Var = (kt5) obj;
            if (this.Y0.equals(kt5Var)) {
                return;
            }
            if (i2 >= 31) {
                HashSet hashSet = new HashSet(kt5Var);
                HashSet hashSet2 = new HashSet();
                rhc it = this.Y0.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (!hashSet.remove(str)) {
                        hashSet2.add(str);
                    }
                }
                ar6 ar6Var = this.c0;
                if (ar6Var != null) {
                    if (!hashSet2.isEmpty()) {
                        ar6Var.n(new ArrayList(hashSet2));
                    }
                    if (!hashSet.isEmpty()) {
                        ar6Var.l(new ArrayList(hashSet));
                    }
                }
            }
            this.Y0 = kt5Var;
            return;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            obj.getClass();
            km2 km2Var = (km2) obj;
            this.W0 = km2Var;
            ar6 ar6Var2 = this.c0;
            if (ar6Var2 != null) {
                Bundle bundle = new Bundle();
                for (Map.Entry entry : km2Var.a.entrySet()) {
                    String str2 = (String) entry.getKey();
                    Object value = entry.getValue();
                    if (value != null) {
                        if (value instanceof Integer) {
                            bundle.putInt(str2, ((Integer) value).intValue());
                        } else if (value instanceof Long) {
                            bundle.putLong(str2, ((Long) value).longValue());
                        } else if (value instanceof Float) {
                            bundle.putFloat(str2, ((Float) value).floatValue());
                        } else if (value instanceof String) {
                            bundle.putString(str2, (String) value);
                        } else if (value instanceof ByteBuffer) {
                            ByteBuffer byteBuffer = (ByteBuffer) value;
                            byte[] bArr = new byte[byteBuffer.remaining()];
                            byteBuffer.duplicate().get(bArr);
                            bundle.putByteArray(str2, bArr);
                        }
                    }
                }
                ar6Var2.setParameters(bundle);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x006b, code lost:
    
        if (r7 != 4) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0084, code lost:
    
        if (r2.g() != null) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00b9, code lost:
    
        if (r2.f(r1) == false) goto L54;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d0() {
        or4 or4Var;
        if (this.c0 != null || this.x0 || (or4Var = this.U) == null) {
            return;
        }
        String str = or4Var.t;
        boolean z = true;
        if (this.X == null && E0(or4Var)) {
            this.x0 = false;
            v0();
            boolean equals = "audio/mp4a-latm".equals(str);
            di0 di0Var = this.P;
            if (equals || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
                di0Var.w = (byte) 32;
            } else {
                di0Var.w = (byte) 1;
            }
            this.x0 = true;
            return;
        }
        y0(this.X);
        if (this.W != null) {
            u4f.p(this.Z == null);
            qt3 qt3Var = this.W;
            tu4 h = qt3Var.h();
            HashSet hashSet = ux6.a;
            if (tu4.c && h != null) {
                int e = qt3Var.e();
                if (e == 1) {
                    pt3 g = qt3Var.g();
                    g.getClass();
                    throw e(g, this.U, false, g.a);
                }
            }
            if (h != null) {
                try {
                    this.Z = new MediaCrypto(h.a, h.b);
                } catch (MediaCryptoException e2) {
                    throw e(e2, this.U, false, 6006);
                }
            }
        }
        try {
            qt3 qt3Var2 = this.W;
            if (qt3Var2 != null && (qt3Var2.e() == 3 || this.W.e() == 4)) {
                qt3 qt3Var3 = this.W;
                str.getClass();
            }
            z = false;
            e0(this.Z, z);
            MediaCrypto mediaCrypto = this.Z;
            if (mediaCrypto == null || this.c0 != null) {
                return;
            }
            mediaCrypto.release();
            this.Z = null;
        } catch (fr6 e3) {
            throw e(e3, or4Var, false, 4001);
        }
    }

    public final void e0(MediaCrypto mediaCrypto, boolean z) {
        or4 or4Var = this.U;
        or4Var.getClass();
        if (this.h0 == null) {
            try {
                List T = T(z);
                this.h0 = new ArrayDeque();
                ArrayList arrayList = (ArrayList) T;
                if (!arrayList.isEmpty()) {
                    this.h0.add((er6) arrayList.get(0));
                }
                this.i0 = null;
            } catch (kr6 e) {
                throw new fr6(or4Var, e, z, -49998);
            }
        }
        if (this.h0.isEmpty()) {
            throw new fr6(or4Var, null, z, -49999);
        }
        ArrayDeque arrayDeque = this.h0;
        arrayDeque.getClass();
        while (this.c0 == null) {
            er6 er6Var = (er6) arrayDeque.peekFirst();
            er6Var.getClass();
            if (!f0(or4Var) || !C0(er6Var)) {
                return;
            }
            try {
                b0(er6Var, mediaCrypto);
            } catch (Exception e2) {
                vnd.g("MediaCodecRenderer", "Failed to initialize decoder: " + er6Var, e2);
                arrayDeque.removeFirst();
                fr6 fr6Var = new fr6("Decoder init failed: " + er6Var.a + ", " + or4Var, e2, or4Var.t, z, er6Var, e2 instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) e2).getDiagnosticInfo() : null);
                g0(fr6Var);
                fr6 fr6Var2 = this.i0;
                if (fr6Var2 == null) {
                    this.i0 = fr6Var;
                } else {
                    this.i0 = new fr6(fr6Var2.getMessage(), fr6Var2.getCause(), fr6Var2.a, fr6Var2.b, fr6Var2.c, fr6Var2.d);
                }
                if (arrayDeque.isEmpty()) {
                    throw this.i0;
                }
            }
        }
        this.h0 = null;
    }

    public boolean f0(or4 or4Var) {
        return true;
    }

    @Override // yh0
    public final long g(long j, long j2) {
        return X(j, j2, this.r0);
    }

    public abstract void g0(Exception exc);

    public abstract void h0(long j, long j2, String str);

    public abstract void i0(km2 km2Var);

    public abstract void j0(String str);

    /* JADX WARN: Code restructure failed: missing block: B:106:0x0158, code lost:
    
        if (O() == false) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0166, code lost:
    
        if (O() == false) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005f, code lost:
    
        if (j$.util.Objects.equals(r2, "video/av01") == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0103, code lost:
    
        if (r4.f(r2) == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x012d, code lost:
    
        if (O() == false) goto L101;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ac3 k0(xp4 xp4Var) {
        or4 or4Var;
        int i;
        String str;
        Pair b;
        boolean z = true;
        this.L0 = true;
        or4 or4Var2 = (or4) xp4Var.c;
        or4Var2.getClass();
        String str2 = or4Var2.t;
        if (str2 == null) {
            throw e(new IllegalArgumentException("Sample MIME type is null."), or4Var2, false, 4005);
        }
        if (!str2.equals("video/av01") && !str2.equals("video/x-vnd.on2.vp9")) {
            if (str2.equals("video/dolby-vision")) {
                byte[] bArr = mm2.a;
                if (str2.equals("video/dolby-vision") && (b = mm2.b(or4Var2)) != null) {
                    int intValue = ((Integer) b.first).intValue();
                    if (intValue == 16 || intValue == 32 || intValue == 256) {
                        str = "video/hevc";
                    } else if (intValue == 512) {
                        str = "video/avc";
                    } else if (intValue == 1024) {
                        str = "video/av01";
                    }
                }
                str = null;
            }
            or4Var = or4Var2;
            qt3 qt3Var = (qt3) xp4Var.b;
            gu2.C(this.X, qt3Var);
            this.X = qt3Var;
            this.U = or4Var;
            if (this.x0) {
                this.z0 = true;
                return null;
            }
            ar6 ar6Var = this.c0;
            if (ar6Var == null) {
                this.h0 = null;
                d0();
                return null;
            }
            er6 er6Var = this.j0;
            er6Var.getClass();
            or4 or4Var3 = this.d0;
            or4Var3.getClass();
            qt3 qt3Var2 = this.W;
            qt3 qt3Var3 = this.X;
            if (qt3Var2 != qt3Var3) {
                if (qt3Var3 != null && qt3Var2 != null && qt3Var3.h() != null && qt3Var2.h() != null && tu4.class.equals(tu4.class) && qt3Var3.a().equals(qt3Var2.a())) {
                    UUID uuid = s61.f;
                    if (!uuid.equals(qt3Var2.a()) && !uuid.equals(qt3Var3.a())) {
                        if (!er6Var.f) {
                            if (qt3Var3.e() != 2) {
                                if (qt3Var3.e() == 3 || qt3Var3.e() == 4) {
                                    String str3 = or4Var.t;
                                    str3.getClass();
                                }
                            }
                        }
                    }
                }
                if (this.E0) {
                    this.C0 = (byte) 1;
                    this.D0 = (byte) 3;
                } else {
                    t0();
                    d0();
                }
                return new ac3(er6Var.a, or4Var3, or4Var, 0, 128);
            }
            boolean z2 = this.X != this.W;
            ac3 M = M(er6Var, or4Var3, or4Var, Y().g);
            byte b2 = M.d;
            if (b2 != 0) {
                if (b2 == 1) {
                    G0(or4Var);
                    this.d0 = or4Var;
                    if (!z2) {
                        if (this.E0) {
                            this.C0 = (byte) 1;
                            if (D0()) {
                                this.D0 = (byte) 3;
                                i = 2;
                            } else {
                                this.D0 = (byte) 1;
                            }
                        }
                    }
                } else if (b2 == 2) {
                    G0(or4Var);
                    this.A0 = true;
                    this.B0 = (byte) 1;
                    byte b3 = this.k0;
                    if (b3 != 2 && (b3 != 1 || or4Var.A != or4Var3.A || or4Var.B != or4Var3.B)) {
                        z = false;
                    }
                    this.n0 = z;
                    this.d0 = or4Var;
                    if (z2) {
                    }
                } else {
                    if (b2 != 3) {
                        fpb.b();
                        return null;
                    }
                    G0(or4Var);
                    this.d0 = or4Var;
                    if (z2) {
                    }
                }
                return (b2 != 0 || (this.c0 == ar6Var && this.D0 != 3)) ? M : new ac3(er6Var.a, or4Var3, or4Var, 0, i);
            }
            if (this.E0) {
                this.C0 = (byte) 1;
                this.D0 = (byte) 3;
            } else {
                t0();
                d0();
            }
            i = 0;
            if (b2 != 0) {
            }
        }
        if (!or4Var2.w.isEmpty()) {
            nr4 a = or4Var2.a();
            a.v = null;
            or4Var = new or4(a);
            qt3 qt3Var4 = (qt3) xp4Var.b;
            gu2.C(this.X, qt3Var4);
            this.X = qt3Var4;
            this.U = or4Var;
            if (this.x0) {
            }
        }
        or4Var = or4Var2;
        qt3 qt3Var42 = (qt3) xp4Var.b;
        gu2.C(this.X, qt3Var42);
        this.X = qt3Var42;
        this.U = or4Var;
        if (this.x0) {
        }
    }

    public abstract void l0(or4 or4Var, MediaFormat mediaFormat);

    public void n0(long j) {
        this.Q0 = Math.max(j, this.Q0);
        while (true) {
            ArrayDeque arrayDeque = this.R;
            if (arrayDeque.isEmpty() || j < ((gr6) arrayDeque.peek()).a) {
                return;
            }
            gr6 gr6Var = (gr6) arrayDeque.poll();
            gr6Var.getClass();
            z0(gr6Var);
            o0();
        }
    }

    public abstract void o0();

    @Override // yh0
    public void q() {
        this.U = null;
        z0(gr6.i);
        this.R.clear();
        if (!this.x0) {
            S();
        } else {
            this.x0 = false;
            v0();
        }
    }

    public final void q0() {
        byte b = this.D0;
        if (b == 1) {
            R();
            return;
        }
        if (b == 2) {
            R();
            H0();
        } else if (b != 3) {
            this.K0 = true;
            u0();
        } else {
            t0();
            d0();
        }
    }

    public abstract boolean r0(long j, long j2, ar6 ar6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, or4 or4Var);

    @Override // yh0
    public void s(long j, boolean z, boolean z2) {
        ArrayDeque arrayDeque = this.R;
        if (!arrayDeque.isEmpty()) {
            this.P0 = (gr6) arrayDeque.getLast();
        }
        arrayDeque.clear();
        if (z2) {
            this.J0 = false;
            this.K0 = false;
            this.M0 = false;
            if (this.x0) {
                v0();
            } else if (S()) {
                d0();
            }
            if (this.P0.d.s() > 0) {
                this.L0 = true;
            }
            this.P0.d.f();
            this.P0.g = false;
        }
    }

    public final boolean s0(int i) {
        xp4 xp4Var = this.c;
        xp4Var.b();
        wb3 wb3Var = this.M;
        wb3Var.clear();
        int A = A(xp4Var, wb3Var, i | 4);
        if (A == -5) {
            k0(xp4Var);
            return true;
        }
        if (A != -4 || !wb3Var.isEndOfStream()) {
            return false;
        }
        this.J0 = true;
        q0();
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x003f, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0040, code lost:
    
        r3.Z = null;
        y0(null);
        x0();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0048, code lost:
    
        throw r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t0() {
        try {
            ar6 ar6Var = this.c0;
            if (ar6Var != null) {
                ar6Var.release();
                this.O0.b++;
                er6 er6Var = this.j0;
                er6Var.getClass();
                j0(er6Var.a);
            }
        } finally {
            this.c0 = null;
            MediaCrypto mediaCrypto = this.Z;
            if (mediaCrypto != null) {
                mediaCrypto.release();
            }
        }
    }

    public abstract void u0();

    public final void v0() {
        this.H0 = -9223372036854775807L;
        this.I0 = -9223372036854775807L;
        Y().h = -9223372036854775807L;
        this.Q0 = -9223372036854775807L;
        this.z0 = false;
        this.P.clear();
        this.O.clear();
        this.y0 = false;
        ByteBuffer byteBuffer = s30.a;
        wx7 wx7Var = this.S;
        wx7Var.a = byteBuffer;
        wx7Var.c = 0;
        wx7Var.b = 2;
    }

    public void w0() {
        this.t0 = -1;
        this.N.c = null;
        this.u0 = -1;
        this.v0 = null;
        this.H0 = -9223372036854775807L;
        this.I0 = -9223372036854775807L;
        Y().h = -9223372036854775807L;
        this.Q0 = -9223372036854775807L;
        this.s0 = -9223372036854775807L;
        this.F0 = false;
        this.q0 = -9223372036854775807L;
        this.E0 = false;
        this.n0 = false;
        this.o0 = false;
        this.w0 = false;
        this.C0 = (byte) 0;
        this.D0 = (byte) 0;
        this.B0 = this.A0 ? (byte) 1 : (byte) 0;
        this.T0 = false;
        this.U0 = 0L;
        this.V0 = -9223372036854775807L;
    }

    public final void x0() {
        w0();
        this.N0 = null;
        this.h0 = null;
        this.j0 = null;
        this.d0 = null;
        this.e0 = null;
        this.f0 = false;
        this.G0 = false;
        this.g0 = -1.0f;
        this.k0 = (byte) 0;
        this.l0 = false;
        this.m0 = false;
        this.p0 = false;
        this.r0 = false;
        this.A0 = false;
        this.B0 = (byte) 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0046, code lost:
    
        if (r2 >= r0) goto L16;
     */
    @Override // yh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void y(or4[] or4VarArr, long j, long j2, j47 j47Var) {
        long j3 = this.I;
        c0a c0aVar = this.r;
        c0aVar.getClass();
        int a = c0aVar.a();
        if (this.P0.c == -9223372036854775807L) {
            z0(new gr6(-9223372036854775807L, j, j2, j3, a));
            if (this.S0) {
                o0();
                return;
            }
            return;
        }
        ArrayDeque arrayDeque = this.R;
        if (arrayDeque.isEmpty()) {
            long j4 = this.H0;
            if (j4 != -9223372036854775807L) {
                long j5 = this.Q0;
                if (j5 != -9223372036854775807L) {
                }
            }
            z0(new gr6(-9223372036854775807L, j, j2, j3, a));
            if (this.P0.c != -9223372036854775807L) {
                o0();
                return;
            }
            return;
        }
        arrayDeque.add(new gr6(this.H0, j, j2, j3, a));
    }

    public final void y0(qt3 qt3Var) {
        gu2.C(this.W, qt3Var);
        this.W = qt3Var;
    }

    @Override // yh0
    public final void z() {
        Y().e = this.I;
    }

    public final void z0(gr6 gr6Var) {
        this.P0 = gr6Var;
        long j = gr6Var.c;
        if (j != -9223372036854775807L) {
            this.R0 = true;
            m0(j);
        }
    }

    public void m0(long j) {
    }

    public void p0(wb3 wb3Var) {
    }
}
