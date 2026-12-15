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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class ht6 extends ei0 {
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
    public final ys6 L;
    public boolean L0;
    public final nc3 M;
    public boolean M0;
    public final nc3 N;
    public a94 N0;
    public final nc3 O;
    public kc3 O0;
    public final ji0 P;
    public gt6 P0;
    public final MediaCodec.BufferInfo Q;
    public long Q0;
    public final ArrayDeque R;
    public boolean R0;
    public final nz7 S;
    public boolean S0;
    public final AtomicInteger T;
    public boolean T0;
    public fs4 U;
    public long U0;
    public fs4 V;
    public long V0;
    public gu3 W;
    public bn2 W0;
    public gu3 X;
    public bn2 X0;
    public s94 Y;
    public iv5 Y0;
    public MediaCrypto Z;
    public float a0;
    public float b0;
    public zs6 c0;
    public fs4 d0;
    public MediaFormat e0;
    public boolean f0;
    public float g0;
    public ArrayDeque h0;
    public ft6 i0;
    public dt6 j0;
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

    public ht6(Context context, int i, ys6 ys6Var) {
        super(i);
        this.K = context.getApplicationContext();
        this.L = ys6Var;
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
        this.P0 = gt6.i;
        ji0Var.c(0);
        ji0Var.c.order(ByteOrder.nativeOrder());
        nz7 nz7Var = new nz7();
        nz7Var.a = w30.a;
        nz7Var.c = 0;
        nz7Var.b = 2;
        this.S = nz7Var;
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
        int i2 = iv5.c;
        this.Y0 = mi9.s;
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
        a94 a94Var = this.N0;
        if (a94Var != null) {
            this.N0 = null;
            throw a94Var;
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
            throw h(e, this.U, false, gmc.A(e.getErrorCode()));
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
            ct6 N = N(e2, this.j0);
            throw h(N, this.U, z, N.a == 1101 ? 4006 : 4003);
        }
    }

    public boolean B0() {
        return this.E0;
    }

    public boolean C0(dt6 dt6Var) {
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
        } catch (a94 e) {
            zpd.g("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e);
            return true;
        }
    }

    @Override // ei0
    public void E(float f, float f2) {
        this.a0 = f;
        this.b0 = f2;
        G0(this.d0);
    }

    public boolean E0(fs4 fs4Var) {
        return false;
    }

    public abstract int F0(fs4 fs4Var);

    @Override // ei0
    public final int G(fs4 fs4Var) {
        try {
            return F0(fs4Var);
        } catch (jt6 e) {
            throw this.h(e, fs4Var, false, 4002);
        }
    }

    public final void G0(fs4 fs4Var) {
        if (this.c0 == null || this.D0 == 3 || this.n == 0) {
            return;
        }
        float f = this.b0;
        fs4Var.getClass();
        fs4[] fs4VarArr = this.s;
        fs4VarArr.getClass();
        float V = V(f, fs4Var, fs4VarArr);
        float f2 = this.g0;
        if (f2 == V || V == -1.0f) {
            return;
        }
        if (f2 != -1.0f || V > 0.0f) {
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", V);
            zs6 zs6Var = this.c0;
            zs6Var.getClass();
            zs6Var.setParameters(bundle);
            this.g0 = V;
        }
    }

    @Override // ei0
    public final int H() {
        return 8;
    }

    public final void H0() {
        gu3 gu3Var = this.X;
        gu3Var.getClass();
        kv4 h = gu3Var.h();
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
        fs4 fs4Var = (fs4) this.P0.d.m(j);
        if (fs4Var == null && this.R0 && this.e0 != null) {
            fs4Var = (fs4) this.P0.d.l();
        }
        if (fs4Var != null) {
            this.V = fs4Var;
        } else if (!this.f0 || (fs4Var = this.V) == null) {
            return;
        }
        l0(fs4Var, this.e0);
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
        a7f.p(!this.K0);
        ji0 ji0Var2 = this.P;
        if (ji0Var2.i()) {
            ByteBuffer byteBuffer = ji0Var2.c;
            int i4 = this.u0;
            int i5 = ji0Var2.s;
            long j3 = ji0Var2.e;
            boolean c0 = c0(this.x, ji0Var2.r);
            boolean isEndOfStream = ji0Var2.isEndOfStream();
            fs4 fs4Var = this.V;
            fs4Var.getClass();
            ji0Var = ji0Var2;
            if (r0(j, j2, null, byteBuffer, i4, 0, i5, j3, c0, isEndOfStream, fs4Var)) {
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
            a7f.p(ji0Var.f(nc3Var));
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
        a7f.p(!this.J0);
        oq4 oq4Var = this.c;
        oq4Var.c();
        nc3Var.clear();
        while (true) {
            nc3Var.clear();
            int A = A(oq4Var, nc3Var, r1);
            if (A == -5) {
                k0(oq4Var);
                break;
            }
            if (A != -4) {
                if (A != -3) {
                    irb.a();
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
                    fs4 fs4Var2 = this.U;
                    fs4Var2.getClass();
                    this.V = fs4Var2;
                    if (Objects.equals(fs4Var2.t, "audio/opus") && !this.V.w.isEmpty()) {
                        byte[] bArr2 = (byte[]) this.V.w.get(r1);
                        int i6 = ((bArr2[11] & 255) << 8) | (bArr2[10] & 255);
                        es4 a = this.V.a();
                        a.Q = i6;
                        this.V = new fs4(a);
                    }
                    l0(this.V, null);
                    this.L0 = r1;
                }
                nc3Var.e();
                fs4 fs4Var3 = this.V;
                if (fs4Var3 != null && Objects.equals(fs4Var3.t, "audio/opus")) {
                    if (nc3Var.hasSupplementalData()) {
                        nc3Var.a = this.V;
                        a0(nc3Var);
                    }
                    if (this.x - nc3Var.e <= 80000) {
                        List list = this.V.w;
                        nc3Var.c.getClass();
                        if (nc3Var.c.limit() - nc3Var.c.position() != 0) {
                            nz7 nz7Var = this.S;
                            if (nz7Var.b == 2 && (list.size() == 1 || list.size() == 3)) {
                                bArr = (byte[]) list.get(r1);
                            }
                            ByteBuffer byteBuffer2 = nc3Var.c;
                            int position = byteBuffer2.position();
                            int limit = byteBuffer2.limit();
                            int i7 = limit - position;
                            int i8 = (i7 + ov7.d4) / ov7.d4;
                            int i9 = i8 + 27 + i7;
                            if (nz7Var.b == 2) {
                                i = bArr != null ? bArr.length + 28 : 47;
                                i9 = i + 44 + i9;
                            } else {
                                i = r1;
                            }
                            if (nz7Var.a.capacity() < i9) {
                                nz7Var.a = ByteBuffer.allocate(i9).order(ByteOrder.LITTLE_ENDIAN);
                            } else {
                                nz7Var.a.clear();
                            }
                            ByteBuffer byteBuffer3 = nz7Var.a;
                            if (nz7Var.b == 2) {
                                if (bArr != null) {
                                    nz7.d(byteBuffer3, 0L, 0, 1, true);
                                    i3 = limit;
                                    byteBuffer3.put(ddf.a(bArr.length));
                                    byteBuffer3.put(bArr);
                                    i2 = position;
                                    byteBuffer3.putInt(22, gmc.p(byteBuffer3.arrayOffset(), bArr.length + 28, 0, byteBuffer3.array()));
                                    byteBuffer3.position(bArr.length + 28);
                                } else {
                                    i2 = position;
                                    i3 = limit;
                                    byteBuffer3.put(nz7.d);
                                }
                                byteBuffer3.put(nz7.e);
                            } else {
                                i2 = position;
                                i3 = limit;
                            }
                            int b = nz7Var.c + ((int) ((d6f.b(byteBuffer2.get(0), byteBuffer2.limit() > 1 ? byteBuffer2.get(1) : (byte) 0) * 48000) / 1000000));
                            nz7Var.c = b;
                            nz7.d(byteBuffer3, b, nz7Var.b, i8, false);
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
                            if (nz7Var.b == 2) {
                                byteBuffer3.putInt(i + 66, gmc.p(byteBuffer3.arrayOffset() + i + 44, byteBuffer3.limit() - byteBuffer3.position(), 0, byteBuffer3.array()));
                            } else {
                                byteBuffer3.putInt(22, gmc.p(byteBuffer3.arrayOffset(), byteBuffer3.limit() - byteBuffer3.position(), 0, byteBuffer3.array()));
                            }
                            nz7Var.b++;
                            nz7Var.a = byteBuffer3;
                            nc3Var.clear();
                            nc3Var.c(nz7Var.a.remaining());
                            nc3Var.c.put(nz7Var.a);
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

    public abstract rc3 M(dt6 dt6Var, fs4 fs4Var, fs4 fs4Var2, boolean z);

    public ct6 N(IllegalStateException illegalStateException, dt6 dt6Var) {
        return new ct6(illegalStateException, dt6Var);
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
        fs4 fs4Var;
        zs6 zs6Var = this.c0;
        zs6Var.getClass();
        int i3 = this.u0;
        MediaCodec.BufferInfo bufferInfo = this.Q;
        if (i3 < 0) {
            int o = zs6Var.o(bufferInfo);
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
                zs6 zs6Var2 = this.c0;
                zs6Var2.getClass();
                MediaFormat outputFormat = zs6Var2.getOutputFormat();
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
                zs6Var.k(o);
                return true;
            }
            if (bufferInfo.size == 0 && (bufferInfo.flags & 4) != 0) {
                q0();
                return false;
            }
            this.u0 = o;
            ByteBuffer outputBuffer = zs6Var.getOutputBuffer(o);
            this.v0 = outputBuffer;
            if (outputBuffer != null) {
                outputBuffer.position(bufferInfo.offset);
                this.v0.limit(bufferInfo.offset + bufferInfo.size);
            }
            I0(bufferInfo.presentationTimeUs);
        }
        gt6 gt6Var = this.P0;
        gt6 gt6Var2 = gt6.i;
        if ((gt6Var.f & 1) != 0) {
            long j7 = gt6Var.e;
            if (j7 != -9223372036854775807L && bufferInfo.presentationTimeUs - gt6Var.c >= j7) {
                z = true;
                z2 = !this.w0 || this.T0 || bufferInfo.presentationTimeUs < this.x || z;
                long j8 = gt6Var.h;
                z3 = j8 == -9223372036854775807L && j8 <= bufferInfo.presentationTimeUs && !z;
                byteBuffer = this.v0;
                i = this.u0;
                i2 = bufferInfo.flags;
                j3 = bufferInfo.presentationTimeUs;
                fs4Var = this.V;
                fs4Var.getClass();
                if (r0(j, j2, zs6Var, byteBuffer, i, i2, 1, j3, z2, z3, fs4Var)) {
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
        long j82 = gt6Var.h;
        if (j82 == -9223372036854775807L) {
        }
        byteBuffer = this.v0;
        i = this.u0;
        i2 = bufferInfo.flags;
        j3 = bufferInfo.presentationTimeUs;
        fs4Var = this.V;
        fs4Var.getClass();
        if (r0(j, j2, zs6Var, byteBuffer, i, i2, 1, j3, z2, z3, fs4Var)) {
        }
    }

    public final boolean Q() {
        gt6 Y = Y();
        u1a u1aVar = this.r;
        u1aVar.getClass();
        Y.f = u1aVar.a();
        zs6 zs6Var = this.c0;
        byte b = 0;
        if (zs6Var != null && this.C0 != 2 && !this.J0) {
            int i = this.t0;
            nc3 nc3Var = this.N;
            if (i < 0) {
                int n = zs6Var.n();
                this.t0 = n;
                if (n >= 0) {
                    nc3Var.c = zs6Var.getInputBuffer(n);
                    nc3Var.clear();
                }
            }
            if (this.C0 == 1) {
                if (!this.p0) {
                    this.F0 = true;
                    zs6Var.j(this.t0, 0, 4, 0L);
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
                zs6Var.j(this.t0, 38, 0, 0L);
                this.t0 = -1;
                nc3Var.c = null;
                this.E0 = true;
                return true;
            }
            if (this.B0 == 1) {
                int i2 = 0;
                while (true) {
                    fs4 fs4Var = this.d0;
                    fs4Var.getClass();
                    if (i2 >= fs4Var.w.size()) {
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
            oq4 oq4Var = this.c;
            oq4Var.c();
            try {
                zs6Var.q(new et6(this, oq4Var, b));
                int i3 = this.T.get();
                if (i3 == -3) {
                    if (m()) {
                        gt6 Y2 = Y();
                        gt6 Y3 = Y();
                        gt6 gt6Var = gt6.i;
                        Y2.h = (Y3.f & 1) != 0 ? this.I0 : this.H0;
                        return false;
                    }
                } else {
                    if (i3 == -5) {
                        if (this.B0 == 2) {
                            nc3Var.clear();
                            this.B0 = (byte) 1;
                        }
                        k0(oq4Var);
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
                                    gt6 Y4 = Y();
                                    ir irVar = Y4.d;
                                    fs4 fs4Var2 = this.U;
                                    fs4Var2.getClass();
                                    irVar.b(j, fs4Var2);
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
                                    gt6 Y5 = Y();
                                    gt6 Y6 = Y();
                                    gt6 gt6Var2 = gt6.i;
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
                                    zs6Var.e(i4, nc3Var.b, j5, U);
                                } else {
                                    ByteBuffer byteBuffer4 = nc3Var.c;
                                    byteBuffer4.getClass();
                                    zs6Var.j(i4, byteBuffer4.limit(), U, j5);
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
                    gt6 Y7 = Y();
                    gt6 Y8 = Y();
                    gt6 gt6Var3 = gt6.i;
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
                        zs6Var.j(this.t0, 0, 4, 0L);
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
            zs6 zs6Var = this.c0;
            zs6Var.getClass();
            zs6Var.flush();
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
        fs4 fs4Var = this.U;
        fs4Var.getClass();
        ArrayList W = W(fs4Var, z);
        if (!W.isEmpty() || !z) {
            return W;
        }
        ArrayList W2 = W(fs4Var, false);
        if (!W2.isEmpty()) {
            zpd.f("MediaCodecRenderer", "Drm session requires secure decoder for " + fs4Var.t + ", but no secure decoder available. Trying to proceed with " + W2 + ".");
        }
        return W2;
    }

    public int U(nc3 nc3Var) {
        return 0;
    }

    public float V(float f, fs4 fs4Var, fs4[] fs4VarArr) {
        MediaFormat mediaFormat;
        int i = -1;
        for (fs4 fs4Var2 : fs4VarArr) {
            int i2 = fs4Var2.P;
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

    public abstract ArrayList W(fs4 fs4Var, boolean z);

    public long X(long j, long j2, boolean z) {
        return super.j(j, j2);
    }

    public final gt6 Y() {
        ArrayDeque arrayDeque = this.R;
        return !arrayDeque.isEmpty() ? (gt6) arrayDeque.getLast() : this.P0;
    }

    public abstract eq Z(dt6 dt6Var, fs4 fs4Var, MediaCrypto mediaCrypto, float f);

    public abstract void a0(nc3 nc3Var);

    /* JADX WARN: Removed duplicated region for block: B:27:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0195  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b0(dt6 dt6Var, MediaCrypto mediaCrypto) {
        byte b;
        this.j0 = dt6Var;
        fs4 fs4Var = this.U;
        fs4Var.getClass();
        String str = dt6Var.a;
        float f = this.b0;
        fs4[] fs4VarArr = this.s;
        fs4VarArr.getClass();
        float V = V(f, fs4Var, fs4VarArr);
        if (V <= 0.0f) {
            V = -1.0f;
        }
        this.h.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        eq Z = Z(dt6Var, fs4Var, mediaCrypto, V);
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            zo8 zo8Var = this.f;
            zo8Var.getClass();
            fz.A(Z, zo8Var);
        }
        try {
            Trace.beginSection("createCodec:" + str);
            zs6 a = this.L.a(Z);
            this.c0 = a;
            this.r0 = a.p(new t64(this));
            Trace.endSection();
            this.h.getClass();
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            if (!dt6Var.e(this.K, fs4Var)) {
                String c = fs4.c(fs4Var);
                Locale locale = Locale.US;
                zpd.f("MediaCodecRenderer", o40.k("Format exceeds selected codec's capabilities [", c, ", ", str, "]"));
            }
            this.g0 = V;
            this.d0 = fs4Var;
            HashSet hashSet = iz6.a;
            boolean z = false;
            if (i <= 25 && "OMX.Exynos.avc.dec.secure".equals(str)) {
                String str2 = Build.MODEL;
                if (str2.startsWith("SM-T585") || str2.startsWith("SM-A510") || str2.startsWith("SM-A520") || str2.startsWith("SM-J700")) {
                    b = 2;
                    this.k0 = b;
                    this.l0 = i != 29 && "c2.android.aac.decoder".equals(str);
                    this.m0 = i != 23 && "OMX.google.vorbis.decoder".equals(str);
                    String str3 = dt6Var.a;
                    if ((i <= 25 && "OMX.rk.video_decoder.avc".equals(str3)) || ((i <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str3) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str3) || "OMX.bcm.vdec.avc.tunnel".equals(str3) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str3) || "OMX.bcm.vdec.hevc.tunnel".equals(str3) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str3))) || ("Amazon".equals(Build.MANUFACTURER) && "AFTS".equals(Build.MODEL) && dt6Var.f))) {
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
                        zs6 zs6Var = this.c0;
                        zs6Var.getClass();
                        zs6Var.t(new ArrayList(this.Y0));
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
                    String str32 = dt6Var.a;
                    if (i <= 25) {
                        z = true;
                        this.p0 = z;
                        this.c0.getClass();
                        if (this.n == 2) {
                        }
                        this.O0.a++;
                        long j2 = elapsedRealtime2 - elapsedRealtime;
                        if (i >= 31) {
                            zs6 zs6Var2 = this.c0;
                            zs6Var2.getClass();
                            zs6Var2.t(new ArrayList(this.Y0));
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
            String str322 = dt6Var.a;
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
        fs4 fs4Var = this.V;
        return fs4Var == null || !Objects.equals(fs4Var.t, "audio/opus") || j - j2 > 80000;
    }

    @Override // ei0, cp8
    public void d(int i, Object obj) {
        int i2;
        if (i == 11) {
            s94 s94Var = (s94) obj;
            s94Var.getClass();
            this.Y = s94Var;
            return;
        }
        if (i != 21) {
            if (i != 22 || (i2 = Build.VERSION.SDK_INT) < 29) {
                return;
            }
            obj.getClass();
            iv5 iv5Var = (iv5) obj;
            if (this.Y0.equals(iv5Var)) {
                return;
            }
            if (i2 >= 31) {
                HashSet hashSet = new HashSet(iv5Var);
                HashSet hashSet2 = new HashSet();
                ujc it = this.Y0.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (!hashSet.remove(str)) {
                        hashSet2.add(str);
                    }
                }
                zs6 zs6Var = this.c0;
                if (zs6Var != null) {
                    if (!hashSet2.isEmpty()) {
                        zs6Var.v(new ArrayList(hashSet2));
                    }
                    if (!hashSet.isEmpty()) {
                        zs6Var.t(new ArrayList(hashSet));
                    }
                }
            }
            this.Y0 = iv5Var;
            return;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            obj.getClass();
            bn2 bn2Var = (bn2) obj;
            this.W0 = bn2Var;
            zs6 zs6Var2 = this.c0;
            if (zs6Var2 != null) {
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
                zs6Var2.setParameters(bundle);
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
        fs4 fs4Var;
        if (this.c0 != null || this.x0 || (fs4Var = this.U) == null) {
            return;
        }
        String str = fs4Var.t;
        boolean z = true;
        if (this.X == null && E0(fs4Var)) {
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
            a7f.p(this.Z == null);
            gu3 gu3Var = this.W;
            kv4 h = gu3Var.h();
            HashSet hashSet = iz6.a;
            if (kv4.c && h != null) {
                int e = gu3Var.e();
                if (e == 1) {
                    fu3 g = gu3Var.g();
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
            gu3 gu3Var2 = this.W;
            if (gu3Var2 != null && (gu3Var2.e() == 3 || this.W.e() == 4)) {
                gu3 gu3Var3 = this.W;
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
        } catch (ft6 e3) {
            throw h(e3, fs4Var, false, 4001);
        }
    }

    public final void e0(MediaCrypto mediaCrypto, boolean z) {
        fs4 fs4Var = this.U;
        fs4Var.getClass();
        if (this.h0 == null) {
            try {
                List T = T(z);
                this.h0 = new ArrayDeque();
                ArrayList arrayList = (ArrayList) T;
                if (!arrayList.isEmpty()) {
                    this.h0.add((dt6) arrayList.get(0));
                }
                this.i0 = null;
            } catch (jt6 e) {
                throw new ft6(fs4Var, e, z, -49998);
            }
        }
        if (this.h0.isEmpty()) {
            throw new ft6(fs4Var, null, z, -49999);
        }
        ArrayDeque arrayDeque = this.h0;
        arrayDeque.getClass();
        while (this.c0 == null) {
            dt6 dt6Var = (dt6) arrayDeque.peekFirst();
            dt6Var.getClass();
            if (!f0(fs4Var) || !C0(dt6Var)) {
                return;
            }
            try {
                b0(dt6Var, mediaCrypto);
            } catch (Exception e2) {
                zpd.g("MediaCodecRenderer", "Failed to initialize decoder: " + dt6Var, e2);
                arrayDeque.removeFirst();
                ft6 ft6Var = new ft6("Decoder init failed: " + dt6Var.a + ", " + fs4Var, e2, fs4Var.t, z, dt6Var, e2 instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) e2).getDiagnosticInfo() : null);
                g0(ft6Var);
                ft6 ft6Var2 = this.i0;
                if (ft6Var2 == null) {
                    this.i0 = ft6Var;
                } else {
                    this.i0 = new ft6(ft6Var2.getMessage(), ft6Var2.getCause(), ft6Var2.a, ft6Var2.b, ft6Var2.c, ft6Var2.d);
                }
                if (arrayDeque.isEmpty()) {
                    throw this.i0;
                }
            }
        }
        this.h0 = null;
    }

    public boolean f0(fs4 fs4Var) {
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
    public rc3 k0(oq4 oq4Var) {
        fs4 fs4Var;
        int i;
        String str;
        Pair b;
        boolean z = true;
        this.L0 = true;
        fs4 fs4Var2 = (fs4) oq4Var.c;
        fs4Var2.getClass();
        String str2 = fs4Var2.t;
        if (str2 == null) {
            throw h(new IllegalArgumentException("Sample MIME type is null."), fs4Var2, false, 4005);
        }
        if (!str2.equals("video/av01") && !str2.equals("video/x-vnd.on2.vp9")) {
            if (str2.equals("video/dolby-vision")) {
                byte[] bArr = dn2.a;
                if (str2.equals("video/dolby-vision") && (b = dn2.b(fs4Var2)) != null) {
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
            fs4Var = fs4Var2;
            gu3 gu3Var = (gu3) oq4Var.b;
            zu2.C(this.X, gu3Var);
            this.X = gu3Var;
            this.U = fs4Var;
            if (this.x0) {
                this.z0 = true;
                return null;
            }
            zs6 zs6Var = this.c0;
            if (zs6Var == null) {
                this.h0 = null;
                d0();
                return null;
            }
            dt6 dt6Var = this.j0;
            dt6Var.getClass();
            fs4 fs4Var3 = this.d0;
            fs4Var3.getClass();
            gu3 gu3Var2 = this.W;
            gu3 gu3Var3 = this.X;
            if (gu3Var2 != gu3Var3) {
                if (gu3Var3 != null && gu3Var2 != null && gu3Var3.h() != null && gu3Var2.h() != null && kv4.class.equals(kv4.class) && gu3Var3.a().equals(gu3Var2.a())) {
                    UUID uuid = a71.f;
                    if (!uuid.equals(gu3Var2.a()) && !uuid.equals(gu3Var3.a())) {
                        if (!dt6Var.f) {
                            if (gu3Var3.e() != 2) {
                                if (gu3Var3.e() == 3 || gu3Var3.e() == 4) {
                                    String str3 = fs4Var.t;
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
                return new rc3(dt6Var.a, fs4Var3, fs4Var, 0, 128);
            }
            boolean z2 = this.X != this.W;
            rc3 M = M(dt6Var, fs4Var3, fs4Var, Y().g);
            byte b2 = M.d;
            if (b2 != 0) {
                if (b2 == 1) {
                    G0(fs4Var);
                    this.d0 = fs4Var;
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
                    G0(fs4Var);
                    this.A0 = true;
                    this.B0 = (byte) 1;
                    byte b3 = this.k0;
                    if (b3 != 2 && (b3 != 1 || fs4Var.A != fs4Var3.A || fs4Var.B != fs4Var3.B)) {
                        z = false;
                    }
                    this.n0 = z;
                    this.d0 = fs4Var;
                    if (z2) {
                    }
                } else {
                    if (b2 != 3) {
                        irb.a();
                        return null;
                    }
                    G0(fs4Var);
                    this.d0 = fs4Var;
                    if (z2) {
                    }
                }
                return (b2 != 0 || (this.c0 == zs6Var && this.D0 != 3)) ? M : new rc3(dt6Var.a, fs4Var3, fs4Var, 0, i);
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
        if (!fs4Var2.w.isEmpty()) {
            es4 a = fs4Var2.a();
            a.v = null;
            fs4Var = new fs4(a);
            gu3 gu3Var4 = (gu3) oq4Var.b;
            zu2.C(this.X, gu3Var4);
            this.X = gu3Var4;
            this.U = fs4Var;
            if (this.x0) {
            }
        }
        fs4Var = fs4Var2;
        gu3 gu3Var42 = (gu3) oq4Var.b;
        zu2.C(this.X, gu3Var42);
        this.X = gu3Var42;
        this.U = fs4Var;
        if (this.x0) {
        }
    }

    public abstract void l0(fs4 fs4Var, MediaFormat mediaFormat);

    public void n0(long j) {
        this.Q0 = Math.max(j, this.Q0);
        while (true) {
            ArrayDeque arrayDeque = this.R;
            if (arrayDeque.isEmpty() || j < ((gt6) arrayDeque.peek()).a) {
                return;
            }
            gt6 gt6Var = (gt6) arrayDeque.poll();
            gt6Var.getClass();
            z0(gt6Var);
            o0();
        }
    }

    public abstract void o0();

    @Override // ei0
    public void q() {
        this.U = null;
        z0(gt6.i);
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

    public abstract boolean r0(long j, long j2, zs6 zs6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, fs4 fs4Var);

    @Override // ei0
    public void s(long j, boolean z, boolean z2) {
        ArrayDeque arrayDeque = this.R;
        if (!arrayDeque.isEmpty()) {
            this.P0 = (gt6) arrayDeque.getLast();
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
        oq4 oq4Var = this.c;
        oq4Var.c();
        nc3 nc3Var = this.M;
        nc3Var.clear();
        int A = A(oq4Var, nc3Var, i | 4);
        if (A == -5) {
            k0(oq4Var);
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
            zs6 zs6Var = this.c0;
            if (zs6Var != null) {
                zs6Var.release();
                this.O0.b++;
                dt6 dt6Var = this.j0;
                dt6Var.getClass();
                j0(dt6Var.a);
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
        nz7 nz7Var = this.S;
        nz7Var.a = byteBuffer;
        nz7Var.c = 0;
        nz7Var.b = 2;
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
    public void y(fs4[] fs4VarArr, long j, long j2, w57 w57Var) {
        long j3 = this.I;
        u1a u1aVar = this.r;
        u1aVar.getClass();
        int a = u1aVar.a();
        if (this.P0.c == -9223372036854775807L) {
            z0(new gt6(-9223372036854775807L, j, j2, j3, a));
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
            z0(new gt6(-9223372036854775807L, j, j2, j3, a));
            if (this.P0.c != -9223372036854775807L) {
                o0();
                return;
            }
            return;
        }
        arrayDeque.add(new gt6(this.H0, j, j2, j3, a));
    }

    public final void y0(gu3 gu3Var) {
        zu2.C(this.W, gu3Var);
        this.W = gu3Var;
    }

    @Override // ei0
    public final void z() {
        Y().e = this.I;
    }

    public final void z0(gt6 gt6Var) {
        this.P0 = gt6Var;
        long j = gt6Var.c;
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
