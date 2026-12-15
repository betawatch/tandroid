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
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class jt6 extends ei0 {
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
    public final at6 L;
    public boolean L0;
    public final nc3 M;
    public boolean M0;
    public final nc3 N;
    public c94 N0;
    public final nc3 O;
    public kc3 O0;
    public final ji0 P;
    public it6 P0;
    public final MediaCodec.BufferInfo Q;
    public long Q0;
    public final ArrayDeque R;
    public boolean R0;
    public final qz7 S;
    public boolean S0;
    public final AtomicInteger T;
    public boolean T0;
    public hs4 U;
    public long U0;
    public hs4 V;
    public long V0;
    public iu3 W;
    public bn2 W0;
    public iu3 X;
    public bn2 X0;
    public u94 Y;
    public kv5 Y0;
    public MediaCrypto Z;
    public float a0;
    public float b0;
    public bt6 c0;
    public hs4 d0;
    public MediaFormat e0;
    public boolean f0;
    public float g0;
    public ArrayDeque h0;
    public ht6 i0;
    public ft6 j0;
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

    public jt6(Context context, int i, at6 at6Var) {
        super(i);
        this.K = context.getApplicationContext();
        this.L = at6Var;
        this.T = new AtomicInteger();
        this.M = new nc3(0, 0);
        this.N = new nc3(0, 0);
        this.O = new nc3(2, 0);
        ji0 ji0Var = new ji0(2, 0);
        ji0Var.w = (byte) 32;
        this.P = ji0Var;
        this.Q = new MediaCodec.BufferInfo();
        this.a0 = 1.0f;
        this.b0 = 1.0f;
        this.R = new ArrayDeque();
        this.P0 = it6.i;
        ji0Var.c(0);
        ji0Var.c.order(ByteOrder.nativeOrder());
        qz7 qz7Var = new qz7();
        qz7Var.a = w30.a;
        qz7Var.c = 0;
        qz7Var.b = 2;
        this.S = qz7Var;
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
        this.O0 = new kc3();
        this.T0 = false;
        this.U0 = 0L;
        this.V0 = -9223372036854775807L;
        int i2 = kv5.c;
        this.Y0 = pi9.s;
        bn2 bn2Var = bn2.b;
        this.W0 = bn2Var;
        this.X0 = bn2Var;
    }

    public boolean A0(nc3 nc3Var) {
        return false;
    }

    @Override // ei0
    public void B(long j, long j2) {
        boolean z = false;
        if (this.M0) {
            this.M0 = false;
            q0();
        }
        c94 c94Var = this.N0;
        if (c94Var != null) {
            this.N0 = null;
            throw c94Var;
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
            throw h(e, this.U, false, nmc.A(e.getErrorCode()));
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
            et6 N = N(e2, this.j0);
            throw h(N, this.U, z, N.a == 1101 ? 4006 : 4003);
        }
    }

    public boolean B0() {
        return this.E0;
    }

    public boolean C0(ft6 ft6Var) {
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
        } catch (c94 e) {
            jqd.g("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e);
            return true;
        }
    }

    @Override // ei0
    public void E(float f, float f2) {
        this.a0 = f;
        this.b0 = f2;
        G0(this.d0);
    }

    public boolean E0(hs4 hs4Var) {
        return false;
    }

    public abstract int F0(hs4 hs4Var);

    @Override // ei0
    public final int G(hs4 hs4Var) {
        try {
            return F0(hs4Var);
        } catch (lt6 e) {
            throw this.h(e, hs4Var, false, 4002);
        }
    }

    public final void G0(hs4 hs4Var) {
        if (this.c0 == null || this.D0 == 3 || this.n == 0) {
            return;
        }
        float f = this.b0;
        hs4Var.getClass();
        hs4[] hs4VarArr = this.s;
        hs4VarArr.getClass();
        float V = V(f, hs4Var, hs4VarArr);
        float f2 = this.g0;
        if (f2 == V || V == -1.0f) {
            return;
        }
        if (f2 != -1.0f || V > 0.0f) {
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", V);
            bt6 bt6Var = this.c0;
            bt6Var.getClass();
            bt6Var.setParameters(bundle);
            this.g0 = V;
        }
    }

    @Override // ei0
    public final int H() {
        return 8;
    }

    public final void H0() {
        iu3 iu3Var = this.X;
        iu3Var.getClass();
        mv4 h = iu3Var.h();
        if (h != null) {
            try {
                MediaCrypto mediaCrypto = this.Z;
                mediaCrypto.getClass();
                mediaCrypto.setMediaDrmSession(h.b);
            } catch (MediaCryptoException e) {
                throw h(e, this.U, false, 6006);
            }
        }
        y0(this.X);
        this.C0 = (byte) 0;
        this.D0 = (byte) 0;
    }

    public final void I0(long j) {
        hs4 hs4Var = (hs4) this.P0.d.m(j);
        if (hs4Var == null && this.R0 && this.e0 != null) {
            hs4Var = (hs4) this.P0.d.l();
        }
        if (hs4Var != null) {
            this.V = hs4Var;
        } else if (!this.f0 || (hs4Var = this.V) == null) {
            return;
        }
        l0(hs4Var, this.e0);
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
        ji0 ji0Var;
        int i;
        int i2;
        int i3;
        k7f.p(!this.K0);
        ji0 ji0Var2 = this.P;
        if (ji0Var2.i()) {
            ByteBuffer byteBuffer = ji0Var2.c;
            int i4 = this.u0;
            int i5 = ji0Var2.s;
            long j3 = ji0Var2.e;
            boolean c0 = c0(this.x, ji0Var2.r);
            boolean isEndOfStream = ji0Var2.isEndOfStream();
            hs4 hs4Var = this.V;
            hs4Var.getClass();
            ji0Var = ji0Var2;
            if (r0(j, j2, null, byteBuffer, i4, 0, i5, j3, c0, isEndOfStream, hs4Var)) {
                n0(ji0Var.r);
                ji0Var.clear();
            }
        }
        ji0Var = ji0Var2;
        if (this.J0) {
            this.K0 = true;
            return false;
        }
        ?? r1 = 0;
        boolean z = this.y0;
        nc3 nc3Var = this.O;
        if (z) {
            k7f.p(ji0Var.f(nc3Var));
            this.y0 = false;
        }
        if (this.z0) {
            if (ji0Var.i()) {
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
        k7f.p(!this.J0);
        qq4 qq4Var = this.c;
        qq4Var.h();
        nc3Var.clear();
        while (true) {
            nc3Var.clear();
            int A = A(qq4Var, nc3Var, r1);
            if (A == -5) {
                k0(qq4Var);
                break;
            }
            if (A != -4) {
                if (A != -3) {
                    prb.a();
                    return r1;
                }
                if (m()) {
                    Y().h = this.H0;
                }
            } else {
                if (nc3Var.isEndOfStream()) {
                    this.J0 = true;
                    Y().h = this.H0;
                    break;
                }
                this.H0 = Math.max(this.H0, nc3Var.e);
                if (m() || this.N.isLastSample()) {
                    Y().h = this.H0;
                }
                byte[] bArr = null;
                if (this.L0) {
                    hs4 hs4Var2 = this.U;
                    hs4Var2.getClass();
                    this.V = hs4Var2;
                    if (Objects.equals(hs4Var2.t, "audio/opus") && !this.V.w.isEmpty()) {
                        byte[] bArr2 = (byte[]) this.V.w.get(r1);
                        int i6 = ((bArr2[11] & 255) << 8) | (bArr2[10] & 255);
                        gs4 a = this.V.a();
                        a.Q = i6;
                        this.V = new hs4(a);
                    }
                    l0(this.V, null);
                    this.L0 = r1;
                }
                nc3Var.e();
                hs4 hs4Var3 = this.V;
                if (hs4Var3 != null && Objects.equals(hs4Var3.t, "audio/opus")) {
                    if (nc3Var.hasSupplementalData()) {
                        nc3Var.a = this.V;
                        a0(nc3Var);
                    }
                    if (this.x - nc3Var.e <= 80000) {
                        List list = this.V.w;
                        nc3Var.c.getClass();
                        if (nc3Var.c.limit() - nc3Var.c.position() != 0) {
                            qz7 qz7Var = this.S;
                            if (qz7Var.b == 2 && (list.size() == 1 || list.size() == 3)) {
                                bArr = (byte[]) list.get(r1);
                            }
                            ByteBuffer byteBuffer2 = nc3Var.c;
                            int position = byteBuffer2.position();
                            int limit = byteBuffer2.limit();
                            int i7 = limit - position;
                            int i8 = (i7 + rv7.d4) / rv7.d4;
                            int i9 = i8 + 27 + i7;
                            if (qz7Var.b == 2) {
                                i = bArr != null ? bArr.length + 28 : 47;
                                i9 = i + 44 + i9;
                            } else {
                                i = r1;
                            }
                            if (qz7Var.a.capacity() < i9) {
                                qz7Var.a = ByteBuffer.allocate(i9).order(ByteOrder.LITTLE_ENDIAN);
                            } else {
                                qz7Var.a.clear();
                            }
                            ByteBuffer byteBuffer3 = qz7Var.a;
                            if (qz7Var.b == 2) {
                                if (bArr != null) {
                                    qz7.d(byteBuffer3, 0L, 0, 1, true);
                                    i3 = limit;
                                    byteBuffer3.put(ndf.a(bArr.length));
                                    byteBuffer3.put(bArr);
                                    i2 = position;
                                    byteBuffer3.putInt(22, nmc.p(byteBuffer3.arrayOffset(), bArr.length + 28, 0, byteBuffer3.array()));
                                    byteBuffer3.position(bArr.length + 28);
                                } else {
                                    i2 = position;
                                    i3 = limit;
                                    byteBuffer3.put(qz7.d);
                                }
                                byteBuffer3.put(qz7.e);
                            } else {
                                i2 = position;
                                i3 = limit;
                            }
                            int b = qz7Var.c + ((int) ((n6f.b(byteBuffer2.get(0), byteBuffer2.limit() > 1 ? byteBuffer2.get(1) : (byte) 0) * 48000) / 1000000));
                            qz7Var.c = b;
                            qz7.d(byteBuffer3, b, qz7Var.b, i8, false);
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
                            if (qz7Var.b == 2) {
                                byteBuffer3.putInt(i + 66, nmc.p(byteBuffer3.arrayOffset() + i + 44, byteBuffer3.limit() - byteBuffer3.position(), 0, byteBuffer3.array()));
                            } else {
                                byteBuffer3.putInt(22, nmc.p(byteBuffer3.arrayOffset(), byteBuffer3.limit() - byteBuffer3.position(), 0, byteBuffer3.array()));
                            }
                            qz7Var.b++;
                            qz7Var.a = byteBuffer3;
                            nc3Var.clear();
                            nc3Var.c(qz7Var.a.remaining());
                            nc3Var.c.put(qz7Var.a);
                            nc3Var.e();
                        }
                    }
                }
                if (ji0Var.i()) {
                    long j4 = this.x;
                    if (c0(j4, ji0Var.r) != c0(j4, nc3Var.e)) {
                        break;
                    }
                }
                if (!ji0Var.f(nc3Var)) {
                    break;
                }
                r1 = 0;
            }
        }
        this.y0 = true;
        if (ji0Var.i()) {
            ji0Var.e();
        }
        return ji0Var.i() || this.J0 || this.z0;
    }

    public abstract rc3 M(ft6 ft6Var, hs4 hs4Var, hs4 hs4Var2, boolean z);

    public et6 N(IllegalStateException illegalStateException, ft6 ft6Var) {
        return new et6(illegalStateException, ft6Var);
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

    /* JADX WARN: Removed duplicated region for block: B:83:0x0149  */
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
        hs4 hs4Var;
        bt6 bt6Var = this.c0;
        bt6Var.getClass();
        int i3 = this.u0;
        MediaCodec.BufferInfo bufferInfo = this.Q;
        if (i3 < 0) {
            int o = bt6Var.o(bufferInfo);
            if (o < 0) {
                if (o != -2) {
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
                bt6 bt6Var2 = this.c0;
                bt6Var2.getClass();
                MediaFormat outputFormat = bt6Var2.getOutputFormat();
                if (this.k0 != 0 && outputFormat.getInteger("width") == 32 && outputFormat.getInteger("height") == 32) {
                    this.o0 = true;
                    return true;
                }
                if (Build.VERSION.SDK_INT >= 29 && !this.Y0.isEmpty()) {
                    bn2 bn2Var = new bn2(bn2.a(outputFormat, this.Y0).a);
                    if (!bn2Var.equals(this.X0)) {
                        this.X0 = bn2Var;
                        i0(bn2Var);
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
                bt6Var.k(o);
                return true;
            }
            if (bufferInfo.size == 0 && (bufferInfo.flags & 4) != 0) {
                q0();
                return false;
            }
            this.u0 = o;
            ByteBuffer outputBuffer = bt6Var.getOutputBuffer(o);
            this.v0 = outputBuffer;
            if (outputBuffer != null) {
                outputBuffer.position(bufferInfo.offset);
                this.v0.limit(bufferInfo.offset + bufferInfo.size);
            }
            I0(bufferInfo.presentationTimeUs);
        }
        it6 it6Var = this.P0;
        it6 it6Var2 = it6.i;
        if ((it6Var.f & 1) != 0) {
            long j7 = it6Var.e;
            if (j7 != -9223372036854775807L && bufferInfo.presentationTimeUs - it6Var.c >= j7) {
                z = true;
                z2 = !this.w0 || this.T0 || bufferInfo.presentationTimeUs < this.x || z;
                long j8 = it6Var.h;
                z3 = j8 == -9223372036854775807L && j8 <= bufferInfo.presentationTimeUs && !z;
                byteBuffer = this.v0;
                i = this.u0;
                i2 = bufferInfo.flags;
                j3 = bufferInfo.presentationTimeUs;
                hs4Var = this.V;
                hs4Var.getClass();
                if (r0(j, j2, bt6Var, byteBuffer, i, i2, 1, j3, z2, z3, hs4Var)) {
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
        long j82 = it6Var.h;
        if (j82 == -9223372036854775807L) {
        }
        byteBuffer = this.v0;
        i = this.u0;
        i2 = bufferInfo.flags;
        j3 = bufferInfo.presentationTimeUs;
        hs4Var = this.V;
        hs4Var.getClass();
        if (r0(j, j2, bt6Var, byteBuffer, i, i2, 1, j3, z2, z3, hs4Var)) {
        }
    }

    public final boolean Q() {
        it6 Y = Y();
        x1a x1aVar = this.r;
        x1aVar.getClass();
        Y.f = x1aVar.a();
        bt6 bt6Var = this.c0;
        byte b = 0;
        if (bt6Var != null && this.C0 != 2 && !this.J0) {
            int i = this.t0;
            nc3 nc3Var = this.N;
            if (i < 0) {
                int n = bt6Var.n();
                this.t0 = n;
                if (n >= 0) {
                    nc3Var.c = bt6Var.getInputBuffer(n);
                    nc3Var.clear();
                }
            }
            if (this.C0 == 1) {
                if (!this.p0) {
                    this.F0 = true;
                    bt6Var.j(this.t0, 0, 4, 0L);
                    this.t0 = -1;
                    nc3Var.c = null;
                }
                this.C0 = (byte) 2;
                return false;
            }
            if (this.n0) {
                this.n0 = false;
                ByteBuffer byteBuffer = nc3Var.c;
                byteBuffer.getClass();
                byteBuffer.put(Z0);
                bt6Var.j(this.t0, 38, 0, 0L);
                this.t0 = -1;
                nc3Var.c = null;
                this.E0 = true;
                return true;
            }
            if (this.B0 == 1) {
                int i2 = 0;
                while (true) {
                    hs4 hs4Var = this.d0;
                    hs4Var.getClass();
                    if (i2 >= hs4Var.w.size()) {
                        break;
                    }
                    byte[] bArr = (byte[]) this.d0.w.get(i2);
                    ByteBuffer byteBuffer2 = nc3Var.c;
                    byteBuffer2.getClass();
                    byteBuffer2.put(bArr);
                    i2++;
                }
                this.B0 = (byte) 2;
            }
            ByteBuffer byteBuffer3 = nc3Var.c;
            byteBuffer3.getClass();
            int position = byteBuffer3.position();
            qq4 qq4Var = this.c;
            qq4Var.h();
            try {
                bt6Var.q(new gt6(this, qq4Var, b));
                int i3 = this.T.get();
                if (i3 == -3) {
                    if (m()) {
                        it6 Y2 = Y();
                        it6 Y3 = Y();
                        it6 it6Var = it6.i;
                        Y2.h = (Y3.f & 1) != 0 ? this.I0 : this.H0;
                        return false;
                    }
                } else {
                    if (i3 == -5) {
                        if (this.B0 == 2) {
                            nc3Var.clear();
                            this.B0 = (byte) 1;
                        }
                        k0(qq4Var);
                        return true;
                    }
                    if (!nc3Var.isEndOfStream()) {
                        if (this.E0 || nc3Var.isKeyFrame()) {
                            long j = nc3Var.e;
                            if (!A0(nc3Var)) {
                                boolean flag = nc3Var.getFlag(TLObject.FLAG_30);
                                if (flag) {
                                    b73 b73Var = nc3Var.b;
                                    if (position == 0) {
                                        b73Var.getClass();
                                    } else {
                                        int[] iArr = b73Var.d;
                                        if (iArr == null) {
                                            iArr = new int[1];
                                            b73Var.d = iArr;
                                            b73Var.i.numBytesOfClearData = iArr;
                                        }
                                        iArr[0] = iArr[0] + position;
                                    }
                                }
                                if (this.L0) {
                                    it6 Y4 = Y();
                                    ir irVar = Y4.d;
                                    hs4 hs4Var2 = this.U;
                                    hs4Var2.getClass();
                                    irVar.b(j, hs4Var2);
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
                                if (m() || nc3Var.isLastSample()) {
                                    it6 Y5 = Y();
                                    it6 Y6 = Y();
                                    it6 it6Var2 = it6.i;
                                    Y5.h = (Y6.f & 1) != 0 ? this.I0 : this.H0;
                                }
                                nc3Var.e();
                                if (nc3Var.hasSupplementalData()) {
                                    a0(nc3Var);
                                }
                                p0(nc3Var);
                                int U = U(nc3Var);
                                long j5 = j + this.U0;
                                int i4 = this.t0;
                                if (flag) {
                                    bt6Var.e(i4, nc3Var.b, j5, U);
                                } else {
                                    ByteBuffer byteBuffer4 = nc3Var.c;
                                    byteBuffer4.getClass();
                                    bt6Var.j(i4, byteBuffer4.limit(), U, j5);
                                }
                                this.t0 = -1;
                                nc3Var.c = null;
                                this.E0 = true;
                                this.B0 = (byte) 0;
                                this.O0.c++;
                                return true;
                            }
                        } else {
                            nc3Var.clear();
                            this.O0.d++;
                            if (this.B0 == 2) {
                                this.B0 = (byte) 1;
                                return true;
                            }
                        }
                        return true;
                    }
                    it6 Y7 = Y();
                    it6 Y8 = Y();
                    it6 it6Var3 = it6.i;
                    Y7.h = (Y8.f & 1) != 0 ? this.I0 : this.H0;
                    if (this.B0 == 2) {
                        nc3Var.clear();
                        this.B0 = (byte) 1;
                    }
                    this.J0 = true;
                    if (!this.E0) {
                        q0();
                        return false;
                    }
                    if (!this.p0) {
                        this.F0 = true;
                        bt6Var.j(this.t0, 0, 4, 0L);
                        this.t0 = -1;
                        nc3Var.c = null;
                        return false;
                    }
                }
            } catch (mc3 e) {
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
            bt6 bt6Var = this.c0;
            bt6Var.getClass();
            bt6Var.flush();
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
        hs4 hs4Var = this.U;
        hs4Var.getClass();
        ArrayList W = W(hs4Var, z);
        if (!W.isEmpty() || !z) {
            return W;
        }
        ArrayList W2 = W(hs4Var, false);
        if (!W2.isEmpty()) {
            jqd.f("MediaCodecRenderer", "Drm session requires secure decoder for " + hs4Var.t + ", but no secure decoder available. Trying to proceed with " + W2 + ".");
        }
        return W2;
    }

    public int U(nc3 nc3Var) {
        return 0;
    }

    public float V(float f, hs4 hs4Var, hs4[] hs4VarArr) {
        MediaFormat mediaFormat;
        int i = -1;
        for (hs4 hs4Var2 : hs4VarArr) {
            int i2 = hs4Var2.P;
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

    public abstract ArrayList W(hs4 hs4Var, boolean z);

    public long X(long j, long j2, boolean z) {
        return super.j(j, j2);
    }

    public final it6 Y() {
        ArrayDeque arrayDeque = this.R;
        return !arrayDeque.isEmpty() ? (it6) arrayDeque.getLast() : this.P0;
    }

    public abstract eq Z(ft6 ft6Var, hs4 hs4Var, MediaCrypto mediaCrypto, float f);

    public abstract void a0(nc3 nc3Var);

    /* JADX WARN: Removed duplicated region for block: B:27:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0195  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b0(ft6 ft6Var, MediaCrypto mediaCrypto) {
        byte b;
        this.j0 = ft6Var;
        hs4 hs4Var = this.U;
        hs4Var.getClass();
        String str = ft6Var.a;
        float f = this.b0;
        hs4[] hs4VarArr = this.s;
        hs4VarArr.getClass();
        float V = V(f, hs4Var, hs4VarArr);
        if (V <= 0.0f) {
            V = -1.0f;
        }
        this.h.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        eq Z = Z(ft6Var, hs4Var, mediaCrypto, V);
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            cp8 cp8Var = this.f;
            cp8Var.getClass();
            fz.A(Z, cp8Var);
        }
        try {
            Trace.beginSection("createCodec:" + str);
            bt6 a = this.L.a(Z);
            this.c0 = a;
            this.r0 = a.p(new v64(this));
            Trace.endSection();
            this.h.getClass();
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            if (!ft6Var.e(this.K, hs4Var)) {
                String c = hs4.c(hs4Var);
                Locale locale = Locale.US;
                jqd.f("MediaCodecRenderer", o40.k("Format exceeds selected codec's capabilities [", c, ", ", str, "]"));
            }
            this.g0 = V;
            this.d0 = hs4Var;
            HashSet hashSet = lz6.a;
            boolean z = false;
            if (i <= 25 && "OMX.Exynos.avc.dec.secure".equals(str)) {
                String str2 = Build.MODEL;
                if (str2.startsWith("SM-T585") || str2.startsWith("SM-A510") || str2.startsWith("SM-A520") || str2.startsWith("SM-J700")) {
                    b = 2;
                    this.k0 = b;
                    this.l0 = i != 29 && "c2.android.aac.decoder".equals(str);
                    this.m0 = i != 23 && "OMX.google.vorbis.decoder".equals(str);
                    String str3 = ft6Var.a;
                    if ((i <= 25 && "OMX.rk.video_decoder.avc".equals(str3)) || ((i <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str3) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str3) || "OMX.bcm.vdec.avc.tunnel".equals(str3) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str3) || "OMX.bcm.vdec.hevc.tunnel".equals(str3) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str3))) || ("Amazon".equals(Build.MANUFACTURER) && "AFTS".equals(Build.MODEL) && ft6Var.f))) {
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
                        bt6 bt6Var = this.c0;
                        bt6Var.getClass();
                        bt6Var.t(new ArrayList(this.Y0));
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
                    String str32 = ft6Var.a;
                    if (i <= 25) {
                        z = true;
                        this.p0 = z;
                        this.c0.getClass();
                        if (this.n == 2) {
                        }
                        this.O0.a++;
                        long j2 = elapsedRealtime2 - elapsedRealtime;
                        if (i >= 31) {
                            bt6 bt6Var2 = this.c0;
                            bt6Var2.getClass();
                            bt6Var2.t(new ArrayList(this.Y0));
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
            String str322 = ft6Var.a;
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
        hs4 hs4Var = this.V;
        return hs4Var == null || !Objects.equals(hs4Var.t, "audio/opus") || j - j2 > 80000;
    }

    @Override // ei0, fp8
    public void d(int i, Object obj) {
        int i2;
        if (i == 11) {
            u94 u94Var = (u94) obj;
            u94Var.getClass();
            this.Y = u94Var;
            return;
        }
        if (i != 21) {
            if (i != 22 || (i2 = Build.VERSION.SDK_INT) < 29) {
                return;
            }
            obj.getClass();
            kv5 kv5Var = (kv5) obj;
            if (this.Y0.equals(kv5Var)) {
                return;
            }
            if (i2 >= 31) {
                HashSet hashSet = new HashSet(kv5Var);
                HashSet hashSet2 = new HashSet();
                bkc it = this.Y0.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (!hashSet.remove(str)) {
                        hashSet2.add(str);
                    }
                }
                bt6 bt6Var = this.c0;
                if (bt6Var != null) {
                    if (!hashSet2.isEmpty()) {
                        bt6Var.v(new ArrayList(hashSet2));
                    }
                    if (!hashSet.isEmpty()) {
                        bt6Var.t(new ArrayList(hashSet));
                    }
                }
            }
            this.Y0 = kv5Var;
            return;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            obj.getClass();
            bn2 bn2Var = (bn2) obj;
            this.W0 = bn2Var;
            bt6 bt6Var2 = this.c0;
            if (bt6Var2 != null) {
                Bundle bundle = new Bundle();
                for (Map.Entry entry : bn2Var.a.entrySet()) {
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
                bt6Var2.setParameters(bundle);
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
        hs4 hs4Var;
        if (this.c0 != null || this.x0 || (hs4Var = this.U) == null) {
            return;
        }
        String str = hs4Var.t;
        boolean z = true;
        if (this.X == null && E0(hs4Var)) {
            this.x0 = false;
            v0();
            boolean equals = "audio/mp4a-latm".equals(str);
            ji0 ji0Var = this.P;
            if (equals || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
                ji0Var.w = (byte) 32;
            } else {
                ji0Var.w = (byte) 1;
            }
            this.x0 = true;
            return;
        }
        y0(this.X);
        if (this.W != null) {
            k7f.p(this.Z == null);
            iu3 iu3Var = this.W;
            mv4 h = iu3Var.h();
            HashSet hashSet = lz6.a;
            if (mv4.c && h != null) {
                int e = iu3Var.e();
                if (e == 1) {
                    hu3 g = iu3Var.g();
                    g.getClass();
                    throw h(g, this.U, false, g.a);
                }
            }
            if (h != null) {
                try {
                    this.Z = new MediaCrypto(h.a, h.b);
                } catch (MediaCryptoException e2) {
                    throw h(e2, this.U, false, 6006);
                }
            }
        }
        try {
            iu3 iu3Var2 = this.W;
            if (iu3Var2 != null && (iu3Var2.e() == 3 || this.W.e() == 4)) {
                iu3 iu3Var3 = this.W;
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
        } catch (ht6 e3) {
            throw h(e3, hs4Var, false, 4001);
        }
    }

    public final void e0(MediaCrypto mediaCrypto, boolean z) {
        hs4 hs4Var = this.U;
        hs4Var.getClass();
        if (this.h0 == null) {
            try {
                List T = T(z);
                this.h0 = new ArrayDeque();
                ArrayList arrayList = (ArrayList) T;
                if (!arrayList.isEmpty()) {
                    this.h0.add((ft6) arrayList.get(0));
                }
                this.i0 = null;
            } catch (lt6 e) {
                throw new ht6(hs4Var, e, z, -49998);
            }
        }
        if (this.h0.isEmpty()) {
            throw new ht6(hs4Var, null, z, -49999);
        }
        ArrayDeque arrayDeque = this.h0;
        arrayDeque.getClass();
        while (this.c0 == null) {
            ft6 ft6Var = (ft6) arrayDeque.peekFirst();
            ft6Var.getClass();
            if (!f0(hs4Var) || !C0(ft6Var)) {
                return;
            }
            try {
                b0(ft6Var, mediaCrypto);
            } catch (Exception e2) {
                jqd.g("MediaCodecRenderer", "Failed to initialize decoder: " + ft6Var, e2);
                arrayDeque.removeFirst();
                ht6 ht6Var = new ht6("Decoder init failed: " + ft6Var.a + ", " + hs4Var, e2, hs4Var.t, z, ft6Var, e2 instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) e2).getDiagnosticInfo() : null);
                g0(ht6Var);
                ht6 ht6Var2 = this.i0;
                if (ht6Var2 == null) {
                    this.i0 = ht6Var;
                } else {
                    this.i0 = new ht6(ht6Var2.getMessage(), ht6Var2.getCause(), ht6Var2.a, ht6Var2.b, ht6Var2.c, ht6Var2.d);
                }
                if (arrayDeque.isEmpty()) {
                    throw this.i0;
                }
            }
        }
        this.h0 = null;
    }

    public boolean f0(hs4 hs4Var) {
        return true;
    }

    public abstract void g0(Exception exc);

    public abstract void h0(long j, long j2, String str);

    public abstract void i0(bn2 bn2Var);

    @Override // ei0
    public final long j(long j, long j2) {
        return X(j, j2, this.r0);
    }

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
    public rc3 k0(qq4 qq4Var) {
        hs4 hs4Var;
        int i;
        String str;
        Pair b;
        boolean z = true;
        this.L0 = true;
        hs4 hs4Var2 = (hs4) qq4Var.c;
        hs4Var2.getClass();
        String str2 = hs4Var2.t;
        if (str2 == null) {
            throw h(new IllegalArgumentException("Sample MIME type is null."), hs4Var2, false, 4005);
        }
        if (!str2.equals("video/av01") && !str2.equals("video/x-vnd.on2.vp9")) {
            if (str2.equals("video/dolby-vision")) {
                byte[] bArr = dn2.a;
                if (str2.equals("video/dolby-vision") && (b = dn2.b(hs4Var2)) != null) {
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
            hs4Var = hs4Var2;
            iu3 iu3Var = (iu3) qq4Var.b;
            zu2.C(this.X, iu3Var);
            this.X = iu3Var;
            this.U = hs4Var;
            if (this.x0) {
                this.z0 = true;
                return null;
            }
            bt6 bt6Var = this.c0;
            if (bt6Var == null) {
                this.h0 = null;
                d0();
                return null;
            }
            ft6 ft6Var = this.j0;
            ft6Var.getClass();
            hs4 hs4Var3 = this.d0;
            hs4Var3.getClass();
            iu3 iu3Var2 = this.W;
            iu3 iu3Var3 = this.X;
            if (iu3Var2 != iu3Var3) {
                if (iu3Var3 != null && iu3Var2 != null && iu3Var3.h() != null && iu3Var2.h() != null && mv4.class.equals(mv4.class) && iu3Var3.a().equals(iu3Var2.a())) {
                    UUID uuid = a71.f;
                    if (!uuid.equals(iu3Var2.a()) && !uuid.equals(iu3Var3.a())) {
                        if (!ft6Var.f) {
                            if (iu3Var3.e() != 2) {
                                if (iu3Var3.e() == 3 || iu3Var3.e() == 4) {
                                    String str3 = hs4Var.t;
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
                return new rc3(ft6Var.a, hs4Var3, hs4Var, 0, 128);
            }
            boolean z2 = this.X != this.W;
            rc3 M = M(ft6Var, hs4Var3, hs4Var, Y().g);
            byte b2 = M.d;
            if (b2 != 0) {
                if (b2 == 1) {
                    G0(hs4Var);
                    this.d0 = hs4Var;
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
                    G0(hs4Var);
                    this.A0 = true;
                    this.B0 = (byte) 1;
                    byte b3 = this.k0;
                    if (b3 != 2 && (b3 != 1 || hs4Var.A != hs4Var3.A || hs4Var.B != hs4Var3.B)) {
                        z = false;
                    }
                    this.n0 = z;
                    this.d0 = hs4Var;
                    if (z2) {
                    }
                } else {
                    if (b2 != 3) {
                        prb.a();
                        return null;
                    }
                    G0(hs4Var);
                    this.d0 = hs4Var;
                    if (z2) {
                    }
                }
                return (b2 != 0 || (this.c0 == bt6Var && this.D0 != 3)) ? M : new rc3(ft6Var.a, hs4Var3, hs4Var, 0, i);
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
        if (!hs4Var2.w.isEmpty()) {
            gs4 a = hs4Var2.a();
            a.v = null;
            hs4Var = new hs4(a);
            iu3 iu3Var4 = (iu3) qq4Var.b;
            zu2.C(this.X, iu3Var4);
            this.X = iu3Var4;
            this.U = hs4Var;
            if (this.x0) {
            }
        }
        hs4Var = hs4Var2;
        iu3 iu3Var42 = (iu3) qq4Var.b;
        zu2.C(this.X, iu3Var42);
        this.X = iu3Var42;
        this.U = hs4Var;
        if (this.x0) {
        }
    }

    public abstract void l0(hs4 hs4Var, MediaFormat mediaFormat);

    public void n0(long j) {
        this.Q0 = Math.max(j, this.Q0);
        while (true) {
            ArrayDeque arrayDeque = this.R;
            if (arrayDeque.isEmpty() || j < ((it6) arrayDeque.peek()).a) {
                return;
            }
            it6 it6Var = (it6) arrayDeque.poll();
            it6Var.getClass();
            z0(it6Var);
            o0();
        }
    }

    public abstract void o0();

    @Override // ei0
    public void q() {
        this.U = null;
        z0(it6.i);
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

    public abstract boolean r0(long j, long j2, bt6 bt6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, hs4 hs4Var);

    @Override // ei0
    public void s(long j, boolean z, boolean z2) {
        ArrayDeque arrayDeque = this.R;
        if (!arrayDeque.isEmpty()) {
            this.P0 = (it6) arrayDeque.getLast();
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
        qq4 qq4Var = this.c;
        qq4Var.h();
        nc3 nc3Var = this.M;
        nc3Var.clear();
        int A = A(qq4Var, nc3Var, i | 4);
        if (A == -5) {
            k0(qq4Var);
            return true;
        }
        if (A != -4 || !nc3Var.isEndOfStream()) {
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
            bt6 bt6Var = this.c0;
            if (bt6Var != null) {
                bt6Var.release();
                this.O0.b++;
                ft6 ft6Var = this.j0;
                ft6Var.getClass();
                j0(ft6Var.a);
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
        ByteBuffer byteBuffer = w30.a;
        qz7 qz7Var = this.S;
        qz7Var.a = byteBuffer;
        qz7Var.c = 0;
        qz7Var.b = 2;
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
    @Override // ei0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void y(hs4[] hs4VarArr, long j, long j2, z57 z57Var) {
        long j3 = this.I;
        x1a x1aVar = this.r;
        x1aVar.getClass();
        int a = x1aVar.a();
        if (this.P0.c == -9223372036854775807L) {
            z0(new it6(-9223372036854775807L, j, j2, j3, a));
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
            z0(new it6(-9223372036854775807L, j, j2, j3, a));
            if (this.P0.c != -9223372036854775807L) {
                o0();
                return;
            }
            return;
        }
        arrayDeque.add(new it6(this.H0, j, j2, j3, a));
    }

    public final void y0(iu3 iu3Var) {
        zu2.C(this.W, iu3Var);
        this.W = iu3Var;
    }

    @Override // ei0
    public final void z() {
        Y().e = this.I;
    }

    public final void z0(it6 it6Var) {
        this.P0 = it6Var;
        long j = it6Var.c;
        if (j != -9223372036854775807L) {
            this.R0 = true;
            m0(j);
        }
    }

    public void m0(long j) {
    }

    public void p0(nc3 nc3Var) {
    }
}
