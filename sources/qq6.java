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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class qq6 extends th0 {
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
    public final iq6 L;
    public boolean L0;
    public final sb3 M;
    public boolean M0;
    public final sb3 N;
    public g84 N0;
    public final sb3 O;
    public pb3 O0;
    public final yh0 P;
    public pq6 P0;
    public final MediaCodec.BufferInfo Q;
    public long Q0;
    public final ArrayDeque R;
    public boolean R0;
    public final gw7 S;
    public boolean S0;
    public final AtomicInteger T;
    public boolean T0;
    public er4 U;
    public long U0;
    public er4 V;
    public long V0;
    public lt3 W;
    public hm2 W0;
    public lt3 X;
    public hm2 X0;
    public y84 Y;
    public ws5 Y0;
    public MediaCrypto Z;
    public float a0;
    public float b0;
    public jq6 c0;
    public er4 d0;
    public MediaFormat e0;
    public boolean f0;
    public float g0;
    public ArrayDeque h0;
    public oq6 i0;
    public nq6 j0;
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

    public qq6(Context context, int i, iq6 iq6Var) {
        super(i);
        this.K = context.getApplicationContext();
        this.L = iq6Var;
        this.T = new AtomicInteger();
        this.M = new sb3(0, 0);
        this.N = new sb3(0, 0);
        this.O = new sb3(2, 0);
        yh0 yh0Var = new yh0(2, 0);
        yh0Var.w = (byte) 32;
        this.P = yh0Var;
        this.Q = new MediaCodec.BufferInfo();
        this.a0 = 1.0f;
        this.b0 = 1.0f;
        this.R = new ArrayDeque();
        this.P0 = pq6.i;
        yh0Var.c(0);
        yh0Var.c.order(ByteOrder.nativeOrder());
        gw7 gw7Var = new gw7();
        gw7Var.a = n30.a;
        gw7Var.c = 0;
        gw7Var.b = 2;
        this.S = gw7Var;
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
        this.O0 = new pb3();
        this.T0 = false;
        this.U0 = 0L;
        this.V0 = -9223372036854775807L;
        int i2 = ws5.c;
        this.Y0 = af9.s;
        hm2 hm2Var = hm2.b;
        this.W0 = hm2Var;
        this.X0 = hm2Var;
    }

    public boolean A0(sb3 sb3Var) {
        return false;
    }

    @Override // th0
    public void B(long j, long j2) {
        boolean z = false;
        if (this.M0) {
            this.M0 = false;
            q0();
        }
        g84 g84Var = this.N0;
        if (g84Var != null) {
            this.N0 = null;
            throw g84Var;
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
            throw e(e, this.U, false, hic.A(e.getErrorCode()));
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
            mq6 N = N(e2, this.j0);
            throw e(N, this.U, z, N.a == 1101 ? 4006 : 4003);
        }
    }

    public boolean B0() {
        return this.E0;
    }

    public boolean C0(nq6 nq6Var) {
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
        } catch (g84 e) {
            amd.g("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e);
            return true;
        }
    }

    @Override // th0
    public void E(float f, float f2) {
        this.a0 = f;
        this.b0 = f2;
        G0(this.d0);
    }

    public boolean E0(er4 er4Var) {
        return false;
    }

    public abstract int F0(er4 er4Var);

    @Override // th0
    public final int G(er4 er4Var) {
        try {
            return F0(er4Var);
        } catch (tq6 e) {
            throw this.e(e, er4Var, false, 4002);
        }
    }

    public final void G0(er4 er4Var) {
        if (this.c0 == null || this.D0 == 3 || this.n == 0) {
            return;
        }
        float f = this.b0;
        er4Var.getClass();
        er4[] er4VarArr = this.s;
        er4VarArr.getClass();
        float V = V(f, er4Var, er4VarArr);
        float f2 = this.g0;
        if (f2 == V || V == -1.0f) {
            return;
        }
        if (f2 != -1.0f || V > 0.0f) {
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", V);
            jq6 jq6Var = this.c0;
            jq6Var.getClass();
            jq6Var.setParameters(bundle);
            this.g0 = V;
        }
    }

    @Override // th0
    public final int H() {
        return 8;
    }

    public final void H0() {
        lt3 lt3Var = this.X;
        lt3Var.getClass();
        hu4 h = lt3Var.h();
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
        er4 er4Var = (er4) this.P0.d.m(j);
        if (er4Var == null && this.R0 && this.e0 != null) {
            er4Var = (er4) this.P0.d.l();
        }
        if (er4Var != null) {
            this.V = er4Var;
        } else if (!this.f0 || (er4Var = this.V) == null) {
            return;
        }
        l0(er4Var, this.e0);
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
        yh0 yh0Var;
        int i;
        int i2;
        int i3;
        v2f.p(!this.K0);
        yh0 yh0Var2 = this.P;
        if (yh0Var2.i()) {
            ByteBuffer byteBuffer = yh0Var2.c;
            int i4 = this.u0;
            int i5 = yh0Var2.s;
            long j3 = yh0Var2.e;
            boolean c0 = c0(this.x, yh0Var2.r);
            boolean isEndOfStream = yh0Var2.isEndOfStream();
            er4 er4Var = this.V;
            er4Var.getClass();
            yh0Var = yh0Var2;
            if (r0(j, j2, null, byteBuffer, i4, 0, i5, j3, c0, isEndOfStream, er4Var)) {
                n0(yh0Var.r);
                yh0Var.clear();
            }
        }
        yh0Var = yh0Var2;
        if (this.J0) {
            this.K0 = true;
            return false;
        }
        ?? r1 = 0;
        boolean z = this.y0;
        sb3 sb3Var = this.O;
        if (z) {
            v2f.p(yh0Var.h(sb3Var));
            this.y0 = false;
        }
        if (this.z0) {
            if (yh0Var.i()) {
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
        v2f.p(!this.J0);
        em4 em4Var = this.c;
        em4Var.i();
        sb3Var.clear();
        while (true) {
            sb3Var.clear();
            int A = A(em4Var, sb3Var, r1);
            if (A == -5) {
                k0(em4Var);
                break;
            }
            if (A != -4) {
                if (A != -3) {
                    knb.c();
                    return r1;
                }
                if (m()) {
                    Y().h = this.H0;
                }
            } else {
                if (sb3Var.isEndOfStream()) {
                    this.J0 = true;
                    Y().h = this.H0;
                    break;
                }
                this.H0 = Math.max(this.H0, sb3Var.e);
                if (m() || this.N.isLastSample()) {
                    Y().h = this.H0;
                }
                byte[] bArr = null;
                if (this.L0) {
                    er4 er4Var2 = this.U;
                    er4Var2.getClass();
                    this.V = er4Var2;
                    if (Objects.equals(er4Var2.t, "audio/opus") && !this.V.w.isEmpty()) {
                        byte[] bArr2 = (byte[]) this.V.w.get(r1);
                        int i6 = ((bArr2[11] & 255) << 8) | (bArr2[10] & 255);
                        dr4 a = this.V.a();
                        a.Q = i6;
                        this.V = new er4(a);
                    }
                    l0(this.V, null);
                    this.L0 = r1;
                }
                sb3Var.e();
                er4 er4Var3 = this.V;
                if (er4Var3 != null && Objects.equals(er4Var3.t, "audio/opus")) {
                    if (sb3Var.hasSupplementalData()) {
                        sb3Var.a = this.V;
                        a0(sb3Var);
                    }
                    if (this.x - sb3Var.e <= 80000) {
                        List list = this.V.w;
                        sb3Var.c.getClass();
                        if (sb3Var.c.limit() - sb3Var.c.position() != 0) {
                            gw7 gw7Var = this.S;
                            if (gw7Var.b == 2 && (list.size() == 1 || list.size() == 3)) {
                                bArr = (byte[]) list.get(r1);
                            }
                            ByteBuffer byteBuffer2 = sb3Var.c;
                            int position = byteBuffer2.position();
                            int limit = byteBuffer2.limit();
                            int i7 = limit - position;
                            int i8 = (i7 + es7.d4) / es7.d4;
                            int i9 = i8 + 27 + i7;
                            if (gw7Var.b == 2) {
                                i = bArr != null ? bArr.length + 28 : 47;
                                i9 = i + 44 + i9;
                            } else {
                                i = r1;
                            }
                            if (gw7Var.a.capacity() < i9) {
                                gw7Var.a = ByteBuffer.allocate(i9).order(ByteOrder.LITTLE_ENDIAN);
                            } else {
                                gw7Var.a.clear();
                            }
                            ByteBuffer byteBuffer3 = gw7Var.a;
                            if (gw7Var.b == 2) {
                                if (bArr != null) {
                                    gw7.d(byteBuffer3, 0L, 0, 1, true);
                                    i3 = limit;
                                    byteBuffer3.put(y8f.a(bArr.length));
                                    byteBuffer3.put(bArr);
                                    i2 = position;
                                    byteBuffer3.putInt(22, hic.p(byteBuffer3.arrayOffset(), bArr.length + 28, 0, byteBuffer3.array()));
                                    byteBuffer3.position(bArr.length + 28);
                                } else {
                                    i2 = position;
                                    i3 = limit;
                                    byteBuffer3.put(gw7.d);
                                }
                                byteBuffer3.put(gw7.e);
                            } else {
                                i2 = position;
                                i3 = limit;
                            }
                            int b = gw7Var.c + ((int) ((x1f.b(byteBuffer2.get(0), byteBuffer2.limit() > 1 ? byteBuffer2.get(1) : (byte) 0) * 48000) / 1000000));
                            gw7Var.c = b;
                            gw7.d(byteBuffer3, b, gw7Var.b, i8, false);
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
                            if (gw7Var.b == 2) {
                                byteBuffer3.putInt(i + 66, hic.p(byteBuffer3.arrayOffset() + i + 44, byteBuffer3.limit() - byteBuffer3.position(), 0, byteBuffer3.array()));
                            } else {
                                byteBuffer3.putInt(22, hic.p(byteBuffer3.arrayOffset(), byteBuffer3.limit() - byteBuffer3.position(), 0, byteBuffer3.array()));
                            }
                            gw7Var.b++;
                            gw7Var.a = byteBuffer3;
                            sb3Var.clear();
                            sb3Var.c(gw7Var.a.remaining());
                            sb3Var.c.put(gw7Var.a);
                            sb3Var.e();
                        }
                    }
                }
                if (yh0Var.i()) {
                    long j4 = this.x;
                    if (c0(j4, yh0Var.r) != c0(j4, sb3Var.e)) {
                        break;
                    }
                }
                if (!yh0Var.h(sb3Var)) {
                    break;
                }
                r1 = 0;
            }
        }
        this.y0 = true;
        if (yh0Var.i()) {
            yh0Var.e();
        }
        return yh0Var.i() || this.J0 || this.z0;
    }

    public abstract wb3 M(nq6 nq6Var, er4 er4Var, er4 er4Var2, boolean z);

    public mq6 N(IllegalStateException illegalStateException, nq6 nq6Var) {
        return new mq6(illegalStateException, nq6Var);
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
        er4 er4Var;
        jq6 jq6Var = this.c0;
        jq6Var.getClass();
        int i3 = this.u0;
        MediaCodec.BufferInfo bufferInfo = this.Q;
        if (i3 < 0) {
            int g = jq6Var.g(bufferInfo);
            if (g < 0) {
                if (g != -2) {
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
                jq6 jq6Var2 = this.c0;
                jq6Var2.getClass();
                MediaFormat outputFormat = jq6Var2.getOutputFormat();
                if (this.k0 != 0 && outputFormat.getInteger("width") == 32 && outputFormat.getInteger("height") == 32) {
                    this.o0 = true;
                    return true;
                }
                if (Build.VERSION.SDK_INT >= 29 && !this.Y0.isEmpty()) {
                    hm2 hm2Var = new hm2(hm2.a(outputFormat, this.Y0).a);
                    if (!hm2Var.equals(this.X0)) {
                        this.X0 = hm2Var;
                        i0(hm2Var);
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
                jq6Var.c(g);
                return true;
            }
            if (bufferInfo.size == 0 && (bufferInfo.flags & 4) != 0) {
                q0();
                return false;
            }
            this.u0 = g;
            ByteBuffer outputBuffer = jq6Var.getOutputBuffer(g);
            this.v0 = outputBuffer;
            if (outputBuffer != null) {
                outputBuffer.position(bufferInfo.offset);
                this.v0.limit(bufferInfo.offset + bufferInfo.size);
            }
            I0(bufferInfo.presentationTimeUs);
        }
        pq6 pq6Var = this.P0;
        pq6 pq6Var2 = pq6.i;
        if ((pq6Var.f & 1) != 0) {
            long j7 = pq6Var.e;
            if (j7 != -9223372036854775807L && bufferInfo.presentationTimeUs - pq6Var.c >= j7) {
                z = true;
                z2 = !this.w0 || this.T0 || bufferInfo.presentationTimeUs < this.x || z;
                long j8 = pq6Var.h;
                z3 = j8 == -9223372036854775807L && j8 <= bufferInfo.presentationTimeUs && !z;
                byteBuffer = this.v0;
                i = this.u0;
                i2 = bufferInfo.flags;
                j3 = bufferInfo.presentationTimeUs;
                er4Var = this.V;
                er4Var.getClass();
                if (r0(j, j2, jq6Var, byteBuffer, i, i2, 1, j3, z2, z3, er4Var)) {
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
        long j82 = pq6Var.h;
        if (j82 == -9223372036854775807L) {
        }
        byteBuffer = this.v0;
        i = this.u0;
        i2 = bufferInfo.flags;
        j3 = bufferInfo.presentationTimeUs;
        er4Var = this.V;
        er4Var.getClass();
        if (r0(j, j2, jq6Var, byteBuffer, i, i2, 1, j3, z2, z3, er4Var)) {
        }
    }

    public final boolean Q() {
        pq6 Y = Y();
        ky9 ky9Var = this.r;
        ky9Var.getClass();
        Y.f = ky9Var.a();
        jq6 jq6Var = this.c0;
        if (jq6Var != null && this.C0 != 2 && !this.J0) {
            int i = this.t0;
            sb3 sb3Var = this.N;
            if (i < 0) {
                int f = jq6Var.f();
                this.t0 = f;
                if (f >= 0) {
                    sb3Var.c = jq6Var.getInputBuffer(f);
                    sb3Var.clear();
                }
            }
            if (this.C0 == 1) {
                if (!this.p0) {
                    this.F0 = true;
                    jq6Var.b(this.t0, 0, 4, 0L);
                    this.t0 = -1;
                    sb3Var.c = null;
                }
                this.C0 = (byte) 2;
                return false;
            }
            if (this.n0) {
                this.n0 = false;
                ByteBuffer byteBuffer = sb3Var.c;
                byteBuffer.getClass();
                byteBuffer.put(Z0);
                jq6Var.b(this.t0, 38, 0, 0L);
                this.t0 = -1;
                sb3Var.c = null;
                this.E0 = true;
                return true;
            }
            if (this.B0 == 1) {
                int i2 = 0;
                while (true) {
                    er4 er4Var = this.d0;
                    er4Var.getClass();
                    if (i2 >= er4Var.w.size()) {
                        break;
                    }
                    byte[] bArr = (byte[]) this.d0.w.get(i2);
                    ByteBuffer byteBuffer2 = sb3Var.c;
                    byteBuffer2.getClass();
                    byteBuffer2.put(bArr);
                    i2++;
                }
                this.B0 = (byte) 2;
            }
            ByteBuffer byteBuffer3 = sb3Var.c;
            byteBuffer3.getClass();
            int position = byteBuffer3.position();
            em4 em4Var = this.c;
            em4Var.i();
            try {
                jq6Var.h(new y54(this, em4Var, (byte) 29));
                int i3 = this.T.get();
                if (i3 == -3) {
                    if (m()) {
                        pq6 Y2 = Y();
                        pq6 Y3 = Y();
                        pq6 pq6Var = pq6.i;
                        Y2.h = (Y3.f & 1) != 0 ? this.I0 : this.H0;
                        return false;
                    }
                } else {
                    if (i3 == -5) {
                        if (this.B0 == 2) {
                            sb3Var.clear();
                            this.B0 = (byte) 1;
                        }
                        k0(em4Var);
                        return true;
                    }
                    if (!sb3Var.isEndOfStream()) {
                        if (this.E0 || sb3Var.isKeyFrame()) {
                            long j = sb3Var.e;
                            if (!A0(sb3Var)) {
                                boolean flag = sb3Var.getFlag(TLObject.FLAG_30);
                                if (flag) {
                                    g63 g63Var = sb3Var.b;
                                    if (position == 0) {
                                        g63Var.getClass();
                                    } else {
                                        int[] iArr = g63Var.d;
                                        if (iArr == null) {
                                            iArr = new int[1];
                                            g63Var.d = iArr;
                                            g63Var.i.numBytesOfClearData = iArr;
                                        }
                                        iArr[0] = iArr[0] + position;
                                    }
                                }
                                if (this.L0) {
                                    pq6 Y4 = Y();
                                    vq vqVar = Y4.d;
                                    er4 er4Var2 = this.U;
                                    er4Var2.getClass();
                                    vqVar.b(j, er4Var2);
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
                                if (m() || sb3Var.isLastSample()) {
                                    pq6 Y5 = Y();
                                    pq6 Y6 = Y();
                                    pq6 pq6Var2 = pq6.i;
                                    Y5.h = (Y6.f & 1) != 0 ? this.I0 : this.H0;
                                }
                                sb3Var.e();
                                if (sb3Var.hasSupplementalData()) {
                                    a0(sb3Var);
                                }
                                p0(sb3Var);
                                int U = U(sb3Var);
                                long j5 = j + this.U0;
                                int i4 = this.t0;
                                if (flag) {
                                    jq6Var.a(i4, sb3Var.b, j5, U);
                                } else {
                                    ByteBuffer byteBuffer4 = sb3Var.c;
                                    byteBuffer4.getClass();
                                    jq6Var.b(i4, byteBuffer4.limit(), U, j5);
                                }
                                this.t0 = -1;
                                sb3Var.c = null;
                                this.E0 = true;
                                this.B0 = (byte) 0;
                                this.O0.c++;
                                return true;
                            }
                        } else {
                            sb3Var.clear();
                            this.O0.d++;
                            if (this.B0 == 2) {
                                this.B0 = (byte) 1;
                                return true;
                            }
                        }
                        return true;
                    }
                    pq6 Y7 = Y();
                    pq6 Y8 = Y();
                    pq6 pq6Var3 = pq6.i;
                    Y7.h = (Y8.f & 1) != 0 ? this.I0 : this.H0;
                    if (this.B0 == 2) {
                        sb3Var.clear();
                        this.B0 = (byte) 1;
                    }
                    this.J0 = true;
                    if (!this.E0) {
                        q0();
                        return false;
                    }
                    if (!this.p0) {
                        this.F0 = true;
                        jq6Var.b(this.t0, 0, 4, 0L);
                        this.t0 = -1;
                        sb3Var.c = null;
                        return false;
                    }
                }
            } catch (rb3 e) {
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
            jq6 jq6Var = this.c0;
            jq6Var.getClass();
            jq6Var.flush();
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
        er4 er4Var = this.U;
        er4Var.getClass();
        ArrayList W = W(er4Var, z);
        if (!W.isEmpty() || !z) {
            return W;
        }
        ArrayList W2 = W(er4Var, false);
        if (!W2.isEmpty()) {
            amd.f("MediaCodecRenderer", "Drm session requires secure decoder for " + er4Var.t + ", but no secure decoder available. Trying to proceed with " + W2 + ".");
        }
        return W2;
    }

    public int U(sb3 sb3Var) {
        return 0;
    }

    public float V(float f, er4 er4Var, er4[] er4VarArr) {
        MediaFormat mediaFormat;
        int i = -1;
        for (er4 er4Var2 : er4VarArr) {
            int i2 = er4Var2.P;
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

    public abstract ArrayList W(er4 er4Var, boolean z);

    public long X(long j, long j2, boolean z) {
        return super.g(j, j2);
    }

    public final pq6 Y() {
        ArrayDeque arrayDeque = this.R;
        return !arrayDeque.isEmpty() ? (pq6) arrayDeque.getLast() : this.P0;
    }

    public abstract rp Z(nq6 nq6Var, er4 er4Var, MediaCrypto mediaCrypto, float f);

    public abstract void a0(sb3 sb3Var);

    /* JADX WARN: Removed duplicated region for block: B:27:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0197  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b0(nq6 nq6Var, MediaCrypto mediaCrypto) {
        byte b;
        this.j0 = nq6Var;
        er4 er4Var = this.U;
        er4Var.getClass();
        String str = nq6Var.a;
        float f = this.b0;
        er4[] er4VarArr = this.s;
        er4VarArr.getClass();
        float V = V(f, er4Var, er4VarArr);
        if (V <= 0.0f) {
            V = -1.0f;
        }
        this.h.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        rp Z = Z(nq6Var, er4Var, mediaCrypto, V);
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            ol8 ol8Var = this.f;
            ol8Var.getClass();
            vy.A(Z, ol8Var);
        }
        try {
            Trace.beginSection("createCodec:" + str);
            jq6 a = this.L.a(Z);
            this.c0 = a;
            this.r0 = a.j(new ap3((Object) this, (byte) 17));
            Trace.endSection();
            this.h.getClass();
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            if (!nq6Var.e(this.K, er4Var)) {
                String c = er4.c(er4Var);
                Locale locale = Locale.US;
                amd.f("MediaCodecRenderer", a10.j("Format exceeds selected codec's capabilities [", c, ", ", str, "]"));
            }
            this.g0 = V;
            this.d0 = er4Var;
            HashSet hashSet = ex6.a;
            boolean z = false;
            if (i <= 25 && "OMX.Exynos.avc.dec.secure".equals(str)) {
                String str2 = Build.MODEL;
                if (str2.startsWith("SM-T585") || str2.startsWith("SM-A510") || str2.startsWith("SM-A520") || str2.startsWith("SM-J700")) {
                    b = 2;
                    this.k0 = b;
                    this.l0 = i != 29 && "c2.android.aac.decoder".equals(str);
                    this.m0 = i != 23 && "OMX.google.vorbis.decoder".equals(str);
                    String str3 = nq6Var.a;
                    if ((i <= 25 && "OMX.rk.video_decoder.avc".equals(str3)) || ((i <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str3) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str3) || "OMX.bcm.vdec.avc.tunnel".equals(str3) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str3) || "OMX.bcm.vdec.hevc.tunnel".equals(str3) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str3))) || ("Amazon".equals(Build.MANUFACTURER) && "AFTS".equals(Build.MODEL) && nq6Var.f))) {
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
                        jq6 jq6Var = this.c0;
                        jq6Var.getClass();
                        jq6Var.l(new ArrayList(this.Y0));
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
                    String str32 = nq6Var.a;
                    if (i <= 25) {
                        z = true;
                        this.p0 = z;
                        this.c0.getClass();
                        if (this.n == 2) {
                        }
                        this.O0.a++;
                        long j2 = elapsedRealtime2 - elapsedRealtime;
                        if (i >= 31) {
                            jq6 jq6Var2 = this.c0;
                            jq6Var2.getClass();
                            jq6Var2.l(new ArrayList(this.Y0));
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
            String str322 = nq6Var.a;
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
        er4 er4Var = this.V;
        return er4Var == null || !Objects.equals(er4Var.t, "audio/opus") || j - j2 > 80000;
    }

    @Override // th0, rl8
    public void d(int i, Object obj) {
        int i2;
        if (i == 11) {
            y84 y84Var = (y84) obj;
            y84Var.getClass();
            this.Y = y84Var;
            return;
        }
        if (i != 21) {
            if (i != 22 || (i2 = Build.VERSION.SDK_INT) < 29) {
                return;
            }
            obj.getClass();
            ws5 ws5Var = (ws5) obj;
            if (this.Y0.equals(ws5Var)) {
                return;
            }
            if (i2 >= 31) {
                HashSet hashSet = new HashSet(ws5Var);
                HashSet hashSet2 = new HashSet();
                vfc it = this.Y0.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (!hashSet.remove(str)) {
                        hashSet2.add(str);
                    }
                }
                jq6 jq6Var = this.c0;
                if (jq6Var != null) {
                    if (!hashSet2.isEmpty()) {
                        jq6Var.n(new ArrayList(hashSet2));
                    }
                    if (!hashSet.isEmpty()) {
                        jq6Var.l(new ArrayList(hashSet));
                    }
                }
            }
            this.Y0 = ws5Var;
            return;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            obj.getClass();
            hm2 hm2Var = (hm2) obj;
            this.W0 = hm2Var;
            jq6 jq6Var2 = this.c0;
            if (jq6Var2 != null) {
                Bundle bundle = new Bundle();
                for (Map.Entry entry : hm2Var.a.entrySet()) {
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
                jq6Var2.setParameters(bundle);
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
        er4 er4Var;
        if (this.c0 != null || this.x0 || (er4Var = this.U) == null) {
            return;
        }
        String str = er4Var.t;
        boolean z = true;
        if (this.X == null && E0(er4Var)) {
            this.x0 = false;
            v0();
            boolean equals = "audio/mp4a-latm".equals(str);
            yh0 yh0Var = this.P;
            if (equals || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
                yh0Var.w = (byte) 32;
            } else {
                yh0Var.w = (byte) 1;
            }
            this.x0 = true;
            return;
        }
        y0(this.X);
        if (this.W != null) {
            v2f.p(this.Z == null);
            lt3 lt3Var = this.W;
            hu4 h = lt3Var.h();
            HashSet hashSet = ex6.a;
            if (hu4.c && h != null) {
                int e = lt3Var.e();
                if (e == 1) {
                    kt3 g = lt3Var.g();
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
            lt3 lt3Var2 = this.W;
            if (lt3Var2 != null && (lt3Var2.e() == 3 || this.W.e() == 4)) {
                lt3 lt3Var3 = this.W;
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
        } catch (oq6 e3) {
            throw e(e3, er4Var, false, 4001);
        }
    }

    public final void e0(MediaCrypto mediaCrypto, boolean z) {
        er4 er4Var = this.U;
        er4Var.getClass();
        if (this.h0 == null) {
            try {
                List T = T(z);
                this.h0 = new ArrayDeque();
                ArrayList arrayList = (ArrayList) T;
                if (!arrayList.isEmpty()) {
                    this.h0.add((nq6) arrayList.get(0));
                }
                this.i0 = null;
            } catch (tq6 e) {
                throw new oq6(er4Var, e, z, -49998);
            }
        }
        if (this.h0.isEmpty()) {
            throw new oq6(er4Var, null, z, -49999);
        }
        ArrayDeque arrayDeque = this.h0;
        arrayDeque.getClass();
        while (this.c0 == null) {
            nq6 nq6Var = (nq6) arrayDeque.peekFirst();
            nq6Var.getClass();
            if (!f0(er4Var) || !C0(nq6Var)) {
                return;
            }
            try {
                b0(nq6Var, mediaCrypto);
            } catch (Exception e2) {
                amd.g("MediaCodecRenderer", "Failed to initialize decoder: " + nq6Var, e2);
                arrayDeque.removeFirst();
                oq6 oq6Var = new oq6("Decoder init failed: " + nq6Var.a + ", " + er4Var, e2, er4Var.t, z, nq6Var, e2 instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) e2).getDiagnosticInfo() : null);
                g0(oq6Var);
                oq6 oq6Var2 = this.i0;
                if (oq6Var2 == null) {
                    this.i0 = oq6Var;
                } else {
                    this.i0 = new oq6(oq6Var2.getMessage(), oq6Var2.getCause(), oq6Var2.a, oq6Var2.b, oq6Var2.c, oq6Var2.d);
                }
                if (arrayDeque.isEmpty()) {
                    throw this.i0;
                }
            }
        }
        this.h0 = null;
    }

    public boolean f0(er4 er4Var) {
        return true;
    }

    @Override // th0
    public final long g(long j, long j2) {
        return X(j, j2, this.r0);
    }

    public abstract void g0(Exception exc);

    public abstract void h0(long j, long j2, String str);

    public abstract void i0(hm2 hm2Var);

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
    public wb3 k0(em4 em4Var) {
        er4 er4Var;
        int i;
        String str;
        Pair b;
        boolean z = true;
        this.L0 = true;
        er4 er4Var2 = (er4) em4Var.c;
        er4Var2.getClass();
        String str2 = er4Var2.t;
        if (str2 == null) {
            throw e(new IllegalArgumentException("Sample MIME type is null."), er4Var2, false, 4005);
        }
        if (!str2.equals("video/av01") && !str2.equals("video/x-vnd.on2.vp9")) {
            if (str2.equals("video/dolby-vision")) {
                byte[] bArr = jm2.a;
                if (str2.equals("video/dolby-vision") && (b = jm2.b(er4Var2)) != null) {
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
            er4Var = er4Var2;
            lt3 lt3Var = (lt3) em4Var.b;
            zt2.C(this.X, lt3Var);
            this.X = lt3Var;
            this.U = er4Var;
            if (this.x0) {
                this.z0 = true;
                return null;
            }
            jq6 jq6Var = this.c0;
            if (jq6Var == null) {
                this.h0 = null;
                d0();
                return null;
            }
            nq6 nq6Var = this.j0;
            nq6Var.getClass();
            er4 er4Var3 = this.d0;
            er4Var3.getClass();
            lt3 lt3Var2 = this.W;
            lt3 lt3Var3 = this.X;
            if (lt3Var2 != lt3Var3) {
                if (lt3Var3 != null && lt3Var2 != null && lt3Var3.h() != null && lt3Var2.h() != null && hu4.class.equals(hu4.class) && lt3Var3.a().equals(lt3Var2.a())) {
                    UUID uuid = n61.f;
                    if (!uuid.equals(lt3Var2.a()) && !uuid.equals(lt3Var3.a())) {
                        if (!nq6Var.f) {
                            if (lt3Var3.e() != 2) {
                                if (lt3Var3.e() == 3 || lt3Var3.e() == 4) {
                                    String str3 = er4Var.t;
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
                return new wb3(nq6Var.a, er4Var3, er4Var, 0, 128);
            }
            boolean z2 = this.X != this.W;
            wb3 M = M(nq6Var, er4Var3, er4Var, Y().g);
            byte b2 = M.d;
            if (b2 != 0) {
                if (b2 == 1) {
                    G0(er4Var);
                    this.d0 = er4Var;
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
                    G0(er4Var);
                    this.A0 = true;
                    this.B0 = (byte) 1;
                    byte b3 = this.k0;
                    if (b3 != 2 && (b3 != 1 || er4Var.A != er4Var3.A || er4Var.B != er4Var3.B)) {
                        z = false;
                    }
                    this.n0 = z;
                    this.d0 = er4Var;
                    if (z2) {
                    }
                } else {
                    if (b2 != 3) {
                        knb.c();
                        return null;
                    }
                    G0(er4Var);
                    this.d0 = er4Var;
                    if (z2) {
                    }
                }
                return (b2 != 0 || (this.c0 == jq6Var && this.D0 != 3)) ? M : new wb3(nq6Var.a, er4Var3, er4Var, 0, i);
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
        if (!er4Var2.w.isEmpty()) {
            dr4 a = er4Var2.a();
            a.v = null;
            er4Var = new er4(a);
            lt3 lt3Var4 = (lt3) em4Var.b;
            zt2.C(this.X, lt3Var4);
            this.X = lt3Var4;
            this.U = er4Var;
            if (this.x0) {
            }
        }
        er4Var = er4Var2;
        lt3 lt3Var42 = (lt3) em4Var.b;
        zt2.C(this.X, lt3Var42);
        this.X = lt3Var42;
        this.U = er4Var;
        if (this.x0) {
        }
    }

    public abstract void l0(er4 er4Var, MediaFormat mediaFormat);

    public void n0(long j) {
        this.Q0 = Math.max(j, this.Q0);
        while (true) {
            ArrayDeque arrayDeque = this.R;
            if (arrayDeque.isEmpty() || j < ((pq6) arrayDeque.peek()).a) {
                return;
            }
            pq6 pq6Var = (pq6) arrayDeque.poll();
            pq6Var.getClass();
            z0(pq6Var);
            o0();
        }
    }

    public abstract void o0();

    @Override // th0
    public void q() {
        this.U = null;
        z0(pq6.i);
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

    public abstract boolean r0(long j, long j2, jq6 jq6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, er4 er4Var);

    @Override // th0
    public void s(long j, boolean z, boolean z2) {
        ArrayDeque arrayDeque = this.R;
        if (!arrayDeque.isEmpty()) {
            this.P0 = (pq6) arrayDeque.getLast();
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
        em4 em4Var = this.c;
        em4Var.i();
        sb3 sb3Var = this.M;
        sb3Var.clear();
        int A = A(em4Var, sb3Var, i | 4);
        if (A == -5) {
            k0(em4Var);
            return true;
        }
        if (A != -4 || !sb3Var.isEndOfStream()) {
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
            jq6 jq6Var = this.c0;
            if (jq6Var != null) {
                jq6Var.release();
                this.O0.b++;
                nq6 nq6Var = this.j0;
                nq6Var.getClass();
                j0(nq6Var.a);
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
        ByteBuffer byteBuffer = n30.a;
        gw7 gw7Var = this.S;
        gw7Var.a = byteBuffer;
        gw7Var.c = 0;
        gw7Var.b = 2;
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
    @Override // th0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void y(er4[] er4VarArr, long j, long j2, t37 t37Var) {
        long j3 = this.I;
        ky9 ky9Var = this.r;
        ky9Var.getClass();
        int a = ky9Var.a();
        if (this.P0.c == -9223372036854775807L) {
            z0(new pq6(-9223372036854775807L, j, j2, j3, a));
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
            z0(new pq6(-9223372036854775807L, j, j2, j3, a));
            if (this.P0.c != -9223372036854775807L) {
                o0();
                return;
            }
            return;
        }
        arrayDeque.add(new pq6(this.H0, j, j2, j3, a));
    }

    public final void y0(lt3 lt3Var) {
        zt2.C(this.W, lt3Var);
        this.W = lt3Var;
    }

    @Override // th0
    public final void z() {
        Y().e = this.I;
    }

    public final void z0(pq6 pq6Var) {
        this.P0 = pq6Var;
        long j = pq6Var.c;
        if (j != -9223372036854775807L) {
            this.R0 = true;
            m0(j);
        }
    }

    public void m0(long j) {
    }

    public void p0(sb3 sb3Var) {
    }
}
