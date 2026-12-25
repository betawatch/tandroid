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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class c07 extends qj0 {
    public static final byte[] c1 = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};
    public boolean A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public byte E0;
    public byte F0;
    public byte G0;
    public boolean H0;
    public boolean I0;
    public boolean J0;
    public long K0;
    public long L0;
    public boolean M0;
    public final Context N;
    public boolean N0;
    public final uz6 O;
    public boolean O0;
    public final ze3 P;
    public boolean P0;
    public final ze3 Q;
    public hd4 Q0;
    public final ze3 R;
    public we3 R0;
    public final vj0 S;
    public b07 S0;
    public final MediaCodec.BufferInfo T;
    public long T0;
    public final ArrayDeque U;
    public boolean U0;
    public final v68 V;
    public boolean V0;
    public final AtomicInteger W;
    public boolean W0;
    public gx4 X;
    public long X0;
    public gx4 Y;
    public long Y0;
    public dy3 Z;
    public ep2 Z0;
    public dy3 a0;
    public ep2 a1;
    public ce4 b0;
    public j16 b1;
    public MediaCrypto c0;
    public float d0;
    public float e0;
    public vz6 f0;
    public gx4 g0;
    public MediaFormat h0;
    public boolean i0;
    public float j0;
    public ArrayDeque k0;
    public a07 l0;
    public zz6 m0;
    public byte n0;
    public boolean o0;
    public boolean p0;
    public boolean q0;
    public boolean r0;
    public boolean s0;
    public long t0;
    public boolean u0;
    public long v0;
    public int w0;
    public int x0;
    public ByteBuffer y0;
    public boolean z0;

    public c07(Context context, int i, uz6 uz6Var) {
        super(i);
        this.N = context.getApplicationContext();
        this.O = uz6Var;
        this.W = new AtomicInteger();
        this.P = new ze3(0, 0);
        this.Q = new ze3(0, 0);
        this.R = new ze3(2, 0);
        vj0 vj0Var = new vj0(2, 0);
        vj0Var.w = (byte) 32;
        this.S = vj0Var;
        this.T = new MediaCodec.BufferInfo();
        this.d0 = 1.0f;
        this.e0 = 1.0f;
        this.U = new ArrayDeque();
        this.S0 = b07.i;
        vj0Var.b(0);
        vj0Var.c.order(ByteOrder.nativeOrder());
        v68 v68Var = new v68();
        v68Var.a = h50.a;
        v68Var.c = 0;
        v68Var.b = 2;
        this.V = v68Var;
        this.j0 = -1.0f;
        this.n0 = (byte) 0;
        this.E0 = (byte) 0;
        this.w0 = -1;
        this.x0 = -1;
        this.v0 = -9223372036854775807L;
        this.K0 = -9223372036854775807L;
        this.L0 = -9223372036854775807L;
        this.T0 = -9223372036854775807L;
        this.t0 = -9223372036854775807L;
        this.F0 = (byte) 0;
        this.G0 = (byte) 0;
        this.R0 = new we3();
        this.W0 = false;
        this.X0 = 0L;
        this.Y0 = -9223372036854775807L;
        int i2 = j16.c;
        this.b1 = gq9.s;
        ep2 ep2Var = ep2.b;
        this.Z0 = ep2Var;
        this.a1 = ep2Var;
    }

    public boolean A0(ze3 ze3Var) {
        return false;
    }

    @Override // qj0
    public void B(long j, long j2) {
        boolean z = false;
        if (this.P0) {
            this.P0 = false;
            q0();
        }
        hd4 hd4Var = this.Q0;
        if (hd4Var != null) {
            this.Q0 = null;
            throw hd4Var;
        }
        try {
            if (this.N0) {
                u0();
                return;
            }
            if (this.X != null || s0(2)) {
                d0();
                if (this.A0) {
                    Trace.beginSection("bypassRender");
                    while (L(j, j2)) {
                    }
                    Trace.endSection();
                } else if (this.f0 != null) {
                    this.h.getClass();
                    SystemClock.elapsedRealtime();
                    Trace.beginSection("drainAndFeed");
                    while (P(j, j2)) {
                    }
                    while (Q()) {
                    }
                    Trace.endSection();
                } else {
                    this.R0.d += F(j);
                    s0(1);
                }
                synchronized (this.R0) {
                }
            }
        } catch (MediaCodec.CryptoException e) {
            throw e(e, this.X, false, swc.C(e.getErrorCode()));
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
            yz6 N = N(e2, this.m0);
            throw e(N, this.X, z, N.a == 1101 ? 4006 : 4003);
        }
    }

    public boolean B0() {
        return this.H0;
    }

    public boolean C0(zz6 zz6Var) {
        return true;
    }

    public boolean D0() {
        byte b = this.G0;
        if (b == 3 || ((this.o0 && !this.J0) || (this.p0 && (this.I0 || this.F0 == 1)))) {
            return true;
        }
        if (b != 2) {
            return false;
        }
        try {
            H0();
            return false;
        } catch (hd4 e) {
            b2e.h("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e);
            return true;
        }
    }

    @Override // qj0
    public void E(float f, float f2) {
        this.d0 = f;
        this.e0 = f2;
        G0(this.g0);
    }

    public boolean E0(gx4 gx4Var) {
        return false;
    }

    public abstract int F0(gx4 gx4Var);

    @Override // qj0
    public final int G(gx4 gx4Var) {
        try {
            return F0(gx4Var);
        } catch (f07 e) {
            throw this.e(e, gx4Var, false, 4002);
        }
    }

    public final void G0(gx4 gx4Var) {
        if (this.f0 == null || this.G0 == 3 || this.n == 0) {
            return;
        }
        float f = this.e0;
        gx4Var.getClass();
        gx4[] gx4VarArr = this.s;
        gx4VarArr.getClass();
        float V = V(f, gx4Var, gx4VarArr);
        float f2 = this.j0;
        if (f2 == V || V == -1.0f) {
            return;
        }
        if (f2 != -1.0f || V > 0.0f) {
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", V);
            vz6 vz6Var = this.f0;
            vz6Var.getClass();
            vz6Var.setParameters(bundle);
            this.j0 = V;
        }
    }

    @Override // qj0
    public final int H() {
        return 8;
    }

    public final void H0() {
        dy3 dy3Var = this.a0;
        dy3Var.getClass();
        t05 h = dy3Var.h();
        if (h != null) {
            try {
                MediaCrypto mediaCrypto = this.c0;
                mediaCrypto.getClass();
                mediaCrypto.setMediaDrmSession(h.b);
            } catch (MediaCryptoException e) {
                throw e(e, this.X, false, 6006);
            }
        }
        y0(this.a0);
        this.F0 = (byte) 0;
        this.G0 = (byte) 0;
    }

    public final void I0(long j) {
        gx4 gx4Var = (gx4) this.S0.d.n(j);
        if (gx4Var == null && this.U0 && this.h0 != null) {
            gx4Var = (gx4) this.S0.d.m();
        }
        if (gx4Var != null) {
            this.Y = gx4Var;
        } else if (!this.i0 || (gx4Var = this.Y) == null) {
            return;
        }
        l0(gx4Var, this.h0);
        this.i0 = false;
        this.U0 = false;
    }

    public final void K(MediaFormat mediaFormat) {
        if (Build.VERSION.SDK_INT >= 29) {
            for (Map.Entry entry : this.Z0.a.entrySet()) {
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
        vj0 vj0Var;
        int i;
        int i2;
        int i3;
        tjf.q(!this.N0);
        vj0 vj0Var2 = this.S;
        if (vj0Var2.f()) {
            ByteBuffer byteBuffer = vj0Var2.c;
            int i4 = this.x0;
            int i5 = vj0Var2.s;
            long j3 = vj0Var2.e;
            boolean c0 = c0(this.x, vj0Var2.r);
            boolean isEndOfStream = vj0Var2.isEndOfStream();
            gx4 gx4Var = this.Y;
            gx4Var.getClass();
            vj0Var = vj0Var2;
            if (r0(j, j2, null, byteBuffer, i4, 0, i5, j3, c0, isEndOfStream, gx4Var)) {
                n0(vj0Var.r);
                vj0Var.clear();
            }
        }
        vj0Var = vj0Var2;
        if (this.M0) {
            this.N0 = true;
            return false;
        }
        ?? r1 = 0;
        boolean z = this.B0;
        ze3 ze3Var = this.R;
        if (z) {
            tjf.q(vj0Var.e(ze3Var));
            this.B0 = false;
        }
        if (this.C0) {
            if (vj0Var.f()) {
                return true;
            }
            this.A0 = false;
            v0();
            this.C0 = false;
            d0();
            if (!this.A0) {
                return false;
            }
        }
        tjf.q(!this.M0);
        yi4 yi4Var = this.c;
        yi4Var.k();
        ze3Var.clear();
        while (true) {
            ze3Var.clear();
            int A = A(yi4Var, ze3Var, r1);
            if (A == -5) {
                k0(yi4Var);
                break;
            }
            if (A != -4) {
                if (A != -3) {
                    qac.e();
                    return r1;
                }
                if (k()) {
                    Y().h = this.K0;
                }
            } else {
                if (ze3Var.isEndOfStream()) {
                    this.M0 = true;
                    Y().h = this.K0;
                    break;
                }
                this.K0 = Math.max(this.K0, ze3Var.e);
                if (k() || this.Q.isLastSample()) {
                    Y().h = this.K0;
                }
                byte[] bArr = null;
                if (this.O0) {
                    gx4 gx4Var2 = this.X;
                    gx4Var2.getClass();
                    this.Y = gx4Var2;
                    if (Objects.equals(gx4Var2.t, "audio/opus") && !this.Y.w.isEmpty()) {
                        byte[] bArr2 = (byte[]) this.Y.w.get(r1);
                        int i6 = ((bArr2[11] & 255) << 8) | (bArr2[10] & 255);
                        fx4 a = this.Y.a();
                        a.Q = i6;
                        this.Y = new gx4(a);
                    }
                    l0(this.Y, null);
                    this.O0 = r1;
                }
                ze3Var.c();
                gx4 gx4Var3 = this.Y;
                if (gx4Var3 != null && Objects.equals(gx4Var3.t, "audio/opus")) {
                    if (ze3Var.hasSupplementalData()) {
                        ze3Var.a = this.Y;
                        a0(ze3Var);
                    }
                    if (this.x - ze3Var.e <= 80000) {
                        List list = this.Y.w;
                        ze3Var.c.getClass();
                        if (ze3Var.c.limit() - ze3Var.c.position() != 0) {
                            v68 v68Var = this.V;
                            if (v68Var.b == 2 && (list.size() == 1 || list.size() == 3)) {
                                bArr = (byte[]) list.get(r1);
                            }
                            ByteBuffer byteBuffer2 = ze3Var.c;
                            int position = byteBuffer2.position();
                            int limit = byteBuffer2.limit();
                            int i7 = limit - position;
                            int i8 = (i7 + v28.d4) / v28.d4;
                            int i9 = i8 + 27 + i7;
                            if (v68Var.b == 2) {
                                i = bArr != null ? bArr.length + 28 : 47;
                                i9 = i + 44 + i9;
                            } else {
                                i = r1;
                            }
                            if (v68Var.a.capacity() < i9) {
                                v68Var.a = ByteBuffer.allocate(i9).order(ByteOrder.LITTLE_ENDIAN);
                            } else {
                                v68Var.a.clear();
                            }
                            ByteBuffer byteBuffer3 = v68Var.a;
                            if (v68Var.b == 2) {
                                if (bArr != null) {
                                    v68.d(byteBuffer3, 0L, 0, 1, true);
                                    i3 = limit;
                                    byteBuffer3.put(spf.a(bArr.length));
                                    byteBuffer3.put(bArr);
                                    i2 = position;
                                    byteBuffer3.putInt(22, swc.q(byteBuffer3.arrayOffset(), bArr.length + 28, 0, byteBuffer3.array()));
                                    byteBuffer3.position(bArr.length + 28);
                                } else {
                                    i2 = position;
                                    i3 = limit;
                                    byteBuffer3.put(v68.d);
                                }
                                byteBuffer3.put(v68.e);
                            } else {
                                i2 = position;
                                i3 = limit;
                            }
                            int b = v68Var.c + ((int) ((sif.b(byteBuffer2.get(0), byteBuffer2.limit() > 1 ? byteBuffer2.get(1) : (byte) 0) * 48000) / 1000000));
                            v68Var.c = b;
                            v68.d(byteBuffer3, b, v68Var.b, i8, false);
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
                            if (v68Var.b == 2) {
                                byteBuffer3.putInt(i + 66, swc.q(byteBuffer3.arrayOffset() + i + 44, byteBuffer3.limit() - byteBuffer3.position(), 0, byteBuffer3.array()));
                            } else {
                                byteBuffer3.putInt(22, swc.q(byteBuffer3.arrayOffset(), byteBuffer3.limit() - byteBuffer3.position(), 0, byteBuffer3.array()));
                            }
                            v68Var.b++;
                            v68Var.a = byteBuffer3;
                            ze3Var.clear();
                            ze3Var.b(v68Var.a.remaining());
                            ze3Var.c.put(v68Var.a);
                            ze3Var.c();
                        }
                    }
                }
                if (vj0Var.f()) {
                    long j4 = this.x;
                    if (c0(j4, vj0Var.r) != c0(j4, ze3Var.e)) {
                        break;
                    }
                }
                if (!vj0Var.e(ze3Var)) {
                    break;
                }
                r1 = 0;
            }
        }
        this.B0 = true;
        if (vj0Var.f()) {
            vj0Var.c();
        }
        return vj0Var.f() || this.M0 || this.C0;
    }

    public abstract df3 M(zz6 zz6Var, gx4 gx4Var, gx4 gx4Var2, boolean z);

    public yz6 N(IllegalStateException illegalStateException, zz6 zz6Var) {
        return new yz6(illegalStateException, zz6Var);
    }

    public final boolean O() {
        if (!this.H0) {
            H0();
            return true;
        }
        this.F0 = (byte) 1;
        if (D0()) {
            this.G0 = (byte) 3;
            return false;
        }
        this.G0 = (byte) 2;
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
        gx4 gx4Var;
        vz6 vz6Var = this.f0;
        vz6Var.getClass();
        int i3 = this.x0;
        MediaCodec.BufferInfo bufferInfo = this.T;
        if (i3 < 0) {
            int k = vz6Var.k(bufferInfo);
            if (k < 0) {
                if (k != -2) {
                    if (this.s0 && (this.M0 || this.F0 == 2)) {
                        q0();
                    }
                    long j4 = this.t0;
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
                this.J0 = true;
                vz6 vz6Var2 = this.f0;
                vz6Var2.getClass();
                MediaFormat outputFormat = vz6Var2.getOutputFormat();
                if (this.n0 != 0 && outputFormat.getInteger("width") == 32 && outputFormat.getInteger("height") == 32) {
                    this.r0 = true;
                    return true;
                }
                if (Build.VERSION.SDK_INT >= 29 && !this.b1.isEmpty()) {
                    ep2 ep2Var = new ep2(ep2.a(outputFormat, this.b1).a);
                    if (!ep2Var.equals(this.a1)) {
                        this.a1 = ep2Var;
                        i0(ep2Var);
                    }
                }
                this.h0 = outputFormat;
                this.i0 = true;
                return true;
            }
            long j6 = this.Y0;
            this.z0 = j6 != -9223372036854775807L && bufferInfo.presentationTimeUs <= j6;
            bufferInfo.presentationTimeUs -= this.X0;
            if (this.r0) {
                this.r0 = false;
                vz6Var.f(k);
                return true;
            }
            if (bufferInfo.size == 0 && (bufferInfo.flags & 4) != 0) {
                q0();
                return false;
            }
            this.x0 = k;
            ByteBuffer outputBuffer = vz6Var.getOutputBuffer(k);
            this.y0 = outputBuffer;
            if (outputBuffer != null) {
                outputBuffer.position(bufferInfo.offset);
                this.y0.limit(bufferInfo.offset + bufferInfo.size);
            }
            I0(bufferInfo.presentationTimeUs);
        }
        b07 b07Var = this.S0;
        b07 b07Var2 = b07.i;
        if ((b07Var.f & 1) != 0) {
            long j7 = b07Var.e;
            if (j7 != -9223372036854775807L && bufferInfo.presentationTimeUs - b07Var.c >= j7) {
                z = true;
                z2 = !this.z0 || this.W0 || bufferInfo.presentationTimeUs < this.x || z;
                long j8 = b07Var.h;
                z3 = j8 == -9223372036854775807L && j8 <= bufferInfo.presentationTimeUs && !z;
                byteBuffer = this.y0;
                i = this.x0;
                i2 = bufferInfo.flags;
                j3 = bufferInfo.presentationTimeUs;
                gx4Var = this.Y;
                gx4Var.getClass();
                if (r0(j, j2, vz6Var, byteBuffer, i, i2, 1, j3, z2, z3, gx4Var)) {
                    return false;
                }
                n0(bufferInfo.presentationTimeUs);
                boolean z4 = (bufferInfo.flags & 4) != 0;
                if (!z4 && this.I0 && z3) {
                    this.h.getClass();
                    this.t0 = System.currentTimeMillis();
                }
                this.x0 = -1;
                this.y0 = null;
                if (!z4) {
                    return true;
                }
                q0();
                return false;
            }
        }
        z = false;
        if (this.z0) {
        }
        long j82 = b07Var.h;
        if (j82 == -9223372036854775807L) {
        }
        byteBuffer = this.y0;
        i = this.x0;
        i2 = bufferInfo.flags;
        j3 = bufferInfo.presentationTimeUs;
        gx4Var = this.Y;
        gx4Var.getClass();
        if (r0(j, j2, vz6Var, byteBuffer, i, i2, 1, j3, z2, z3, gx4Var)) {
        }
    }

    public final boolean Q() {
        b07 Y = Y();
        caa caaVar = this.r;
        caaVar.getClass();
        Y.f = caaVar.a();
        vz6 vz6Var = this.f0;
        if (vz6Var != null && this.F0 != 2 && !this.M0) {
            int i = this.w0;
            ze3 ze3Var = this.Q;
            if (i < 0) {
                int j = vz6Var.j();
                this.w0 = j;
                if (j >= 0) {
                    ze3Var.c = vz6Var.getInputBuffer(j);
                    ze3Var.clear();
                }
            }
            if (this.F0 == 1) {
                if (!this.s0) {
                    this.I0 = true;
                    vz6Var.e(this.w0, 0, 4, 0L);
                    this.w0 = -1;
                    ze3Var.c = null;
                }
                this.F0 = (byte) 2;
                return false;
            }
            if (this.q0) {
                this.q0 = false;
                ByteBuffer byteBuffer = ze3Var.c;
                byteBuffer.getClass();
                byteBuffer.put(c1);
                vz6Var.e(this.w0, 38, 0, 0L);
                this.w0 = -1;
                ze3Var.c = null;
                this.H0 = true;
                return true;
            }
            if (this.E0 == 1) {
                int i2 = 0;
                while (true) {
                    gx4 gx4Var = this.g0;
                    gx4Var.getClass();
                    if (i2 >= gx4Var.w.size()) {
                        break;
                    }
                    byte[] bArr = (byte[]) this.g0.w.get(i2);
                    ByteBuffer byteBuffer2 = ze3Var.c;
                    byteBuffer2.getClass();
                    byteBuffer2.put(bArr);
                    i2++;
                }
                this.E0 = (byte) 2;
            }
            ByteBuffer byteBuffer3 = ze3Var.c;
            byteBuffer3.getClass();
            int position = byteBuffer3.position();
            yi4 yi4Var = this.c;
            yi4Var.k();
            try {
                vz6Var.l(new tu6(this, yi4Var, (byte) 3));
                int i3 = this.W.get();
                if (i3 == -3) {
                    if (k()) {
                        b07 Y2 = Y();
                        b07 Y3 = Y();
                        b07 b07Var = b07.i;
                        Y2.h = (Y3.f & 1) != 0 ? this.L0 : this.K0;
                        return false;
                    }
                } else {
                    if (i3 == -5) {
                        if (this.E0 == 2) {
                            ze3Var.clear();
                            this.E0 = (byte) 1;
                        }
                        k0(yi4Var);
                        return true;
                    }
                    if (!ze3Var.isEndOfStream()) {
                        if (this.H0 || ze3Var.isKeyFrame()) {
                            long j2 = ze3Var.e;
                            if (!A0(ze3Var)) {
                                boolean flag = ze3Var.getFlag(TLObject.FLAG_30);
                                if (flag) {
                                    g93 g93Var = ze3Var.b;
                                    if (position == 0) {
                                        g93Var.getClass();
                                    } else {
                                        int[] iArr = g93Var.d;
                                        if (iArr == null) {
                                            iArr = new int[1];
                                            g93Var.d = iArr;
                                            g93Var.i.numBytesOfClearData = iArr;
                                        }
                                        iArr[0] = iArr[0] + position;
                                    }
                                }
                                if (this.O0) {
                                    b07 Y4 = Y();
                                    js jsVar = Y4.d;
                                    gx4 gx4Var2 = this.X;
                                    gx4Var2.getClass();
                                    jsVar.b(j2, gx4Var2);
                                    Y4.g = true;
                                    this.O0 = false;
                                }
                                if (this.W0) {
                                    long j3 = this.K0;
                                    long j4 = this.X0;
                                    this.Y0 = j3 + j4;
                                    if (j2 <= j3) {
                                        this.X0 = (j3 - j2) + 1 + j4;
                                    }
                                    this.K0 = j2;
                                    this.L0 = j2;
                                    this.W0 = false;
                                }
                                this.K0 = Math.max(this.K0, j2);
                                long j5 = this.L;
                                if (j5 == -9223372036854775807L || j2 - Y().c < j5) {
                                    this.L0 = Math.max(this.L0, j2);
                                }
                                if (k() || ze3Var.isLastSample()) {
                                    b07 Y5 = Y();
                                    b07 Y6 = Y();
                                    b07 b07Var2 = b07.i;
                                    Y5.h = (Y6.f & 1) != 0 ? this.L0 : this.K0;
                                }
                                ze3Var.c();
                                if (ze3Var.hasSupplementalData()) {
                                    a0(ze3Var);
                                }
                                p0(ze3Var);
                                int U = U(ze3Var);
                                long j6 = j2 + this.X0;
                                int i4 = this.w0;
                                if (flag) {
                                    vz6Var.c(i4, ze3Var.b, j6, U);
                                } else {
                                    ByteBuffer byteBuffer4 = ze3Var.c;
                                    byteBuffer4.getClass();
                                    vz6Var.e(i4, byteBuffer4.limit(), U, j6);
                                }
                                this.w0 = -1;
                                ze3Var.c = null;
                                this.H0 = true;
                                this.E0 = (byte) 0;
                                this.R0.c++;
                                return true;
                            }
                        } else {
                            ze3Var.clear();
                            this.R0.d++;
                            if (this.E0 == 2) {
                                this.E0 = (byte) 1;
                                return true;
                            }
                        }
                        return true;
                    }
                    b07 Y7 = Y();
                    b07 Y8 = Y();
                    b07 b07Var3 = b07.i;
                    Y7.h = (Y8.f & 1) != 0 ? this.L0 : this.K0;
                    if (this.E0 == 2) {
                        ze3Var.clear();
                        this.E0 = (byte) 1;
                    }
                    this.M0 = true;
                    if (!this.H0) {
                        q0();
                        return false;
                    }
                    if (!this.s0) {
                        this.I0 = true;
                        vz6Var.e(this.w0, 0, 4, 0L);
                        this.w0 = -1;
                        ze3Var.c = null;
                        return false;
                    }
                }
            } catch (ye3 e) {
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
            vz6 vz6Var = this.f0;
            vz6Var.getClass();
            vz6Var.flush();
        } finally {
            w0();
        }
    }

    public final boolean S() {
        if (this.f0 != null) {
            if (D0()) {
                t0();
                return true;
            }
            if (B0()) {
                R();
                return false;
            }
            if (this.H0) {
                this.W0 = true;
            }
        }
        return false;
    }

    public final List T(boolean z) {
        gx4 gx4Var = this.X;
        gx4Var.getClass();
        ArrayList W = W(gx4Var, z);
        if (!W.isEmpty() || !z) {
            return W;
        }
        ArrayList W2 = W(gx4Var, false);
        if (!W2.isEmpty()) {
            b2e.g("MediaCodecRenderer", "Drm session requires secure decoder for " + gx4Var.t + ", but no secure decoder available. Trying to proceed with " + W2 + ".");
        }
        return W2;
    }

    public int U(ze3 ze3Var) {
        return 0;
    }

    public float V(float f, gx4 gx4Var, gx4[] gx4VarArr) {
        MediaFormat mediaFormat;
        int i = -1;
        for (gx4 gx4Var2 : gx4VarArr) {
            int i2 = gx4Var2.P;
            if (i2 != -1) {
                i = Math.max(i, i2);
            }
        }
        if (i == -1 && (mediaFormat = this.h0) != null && mediaFormat.containsKey("sample-rate")) {
            i = mediaFormat.getInteger("sample-rate");
        }
        if (i == -1) {
            return -1.0f;
        }
        return i * f;
    }

    public abstract ArrayList W(gx4 gx4Var, boolean z);

    public long X(long j, long j2, boolean z) {
        return super.g(j, j2);
    }

    public final b07 Y() {
        ArrayDeque arrayDeque = this.U;
        return !arrayDeque.isEmpty() ? (b07) arrayDeque.getLast() : this.S0;
    }

    public abstract fr Z(zz6 zz6Var, gx4 gx4Var, MediaCrypto mediaCrypto, float f);

    public abstract void a0(ze3 ze3Var);

    /* JADX WARN: Removed duplicated region for block: B:27:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0197  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b0(zz6 zz6Var, MediaCrypto mediaCrypto) {
        byte b;
        this.m0 = zz6Var;
        gx4 gx4Var = this.X;
        gx4Var.getClass();
        String str = zz6Var.a;
        float f = this.e0;
        gx4[] gx4VarArr = this.s;
        gx4VarArr.getClass();
        float V = V(f, gx4Var, gx4VarArr);
        if (V <= 0.0f) {
            V = -1.0f;
        }
        this.h.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        fr Z = Z(zz6Var, gx4Var, mediaCrypto, V);
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            jw8 jw8Var = this.f;
            jw8Var.getClass();
            m00.A(Z, jw8Var);
        }
        try {
            Trace.beginSection("createCodec:" + str);
            vz6 b2 = this.O.b(Z);
            this.f0 = b2;
            this.u0 = b2.h(new mo4((Object) this, (byte) 17));
            Trace.endSection();
            this.h.getClass();
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            if (!zz6Var.e(this.N, gx4Var)) {
                String d = gx4.d(gx4Var);
                Locale locale = Locale.US;
                b2e.g("MediaCodecRenderer", y50.j("Format exceeds selected codec's capabilities [", d, ", ", str, "]"));
            }
            this.j0 = V;
            this.g0 = gx4Var;
            HashSet hashSet = e67.a;
            boolean z = false;
            if (i <= 25 && "OMX.Exynos.avc.dec.secure".equals(str)) {
                String str2 = Build.MODEL;
                if (str2.startsWith("SM-T585") || str2.startsWith("SM-A510") || str2.startsWith("SM-A520") || str2.startsWith("SM-J700")) {
                    b = 2;
                    this.n0 = b;
                    this.o0 = i != 29 && "c2.android.aac.decoder".equals(str);
                    this.p0 = i != 23 && "OMX.google.vorbis.decoder".equals(str);
                    String str3 = zz6Var.a;
                    if ((i <= 25 && "OMX.rk.video_decoder.avc".equals(str3)) || ((i <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str3) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str3) || "OMX.bcm.vdec.avc.tunnel".equals(str3) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str3) || "OMX.bcm.vdec.hevc.tunnel".equals(str3) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str3))) || ("Amazon".equals(Build.MANUFACTURER) && "AFTS".equals(Build.MODEL) && zz6Var.f))) {
                        z = true;
                    }
                    this.s0 = z;
                    this.f0.getClass();
                    if (this.n == 2) {
                        this.h.getClass();
                        this.v0 = SystemClock.elapsedRealtime() + 1000;
                    }
                    this.R0.a++;
                    long j = elapsedRealtime2 - elapsedRealtime;
                    if (i >= 31 && !this.b1.isEmpty()) {
                        vz6 vz6Var = this.f0;
                        vz6Var.getClass();
                        vz6Var.o(new ArrayList(this.b1));
                    }
                    h0(elapsedRealtime2, j, str);
                }
            }
            if (i < 24 && ("OMX.Nvidia.h264.decode".equals(str) || "OMX.Nvidia.h264.decode.secure".equals(str))) {
                String str4 = Build.DEVICE;
                if ("flounder".equals(str4) || "flounder_lte".equals(str4) || "grouper".equals(str4) || "tilapia".equals(str4)) {
                    b = 1;
                    this.n0 = b;
                    this.o0 = i != 29 && "c2.android.aac.decoder".equals(str);
                    this.p0 = i != 23 && "OMX.google.vorbis.decoder".equals(str);
                    String str32 = zz6Var.a;
                    if (i <= 25) {
                        z = true;
                        this.s0 = z;
                        this.f0.getClass();
                        if (this.n == 2) {
                        }
                        this.R0.a++;
                        long j2 = elapsedRealtime2 - elapsedRealtime;
                        if (i >= 31) {
                            vz6 vz6Var2 = this.f0;
                            vz6Var2.getClass();
                            vz6Var2.o(new ArrayList(this.b1));
                        }
                        h0(elapsedRealtime2, j2, str);
                    }
                    z = true;
                    this.s0 = z;
                    this.f0.getClass();
                    if (this.n == 2) {
                    }
                    this.R0.a++;
                    long j22 = elapsedRealtime2 - elapsedRealtime;
                    if (i >= 31) {
                    }
                    h0(elapsedRealtime2, j22, str);
                }
            }
            b = 0;
            this.n0 = b;
            this.o0 = i != 29 && "c2.android.aac.decoder".equals(str);
            this.p0 = i != 23 && "OMX.google.vorbis.decoder".equals(str);
            String str322 = zz6Var.a;
            if (i <= 25) {
            }
            z = true;
            this.s0 = z;
            this.f0.getClass();
            if (this.n == 2) {
            }
            this.R0.a++;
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
        gx4 gx4Var = this.Y;
        return gx4Var == null || !Objects.equals(gx4Var.t, "audio/opus") || j - j2 > 80000;
    }

    @Override // qj0, mw8
    public void d(int i, Object obj) {
        int i2;
        if (i == 11) {
            ce4 ce4Var = (ce4) obj;
            ce4Var.getClass();
            this.b0 = ce4Var;
            return;
        }
        if (i != 21) {
            if (i != 22 || (i2 = Build.VERSION.SDK_INT) < 29) {
                return;
            }
            obj.getClass();
            j16 j16Var = (j16) obj;
            if (this.b1.equals(j16Var)) {
                return;
            }
            if (i2 >= 31) {
                HashSet hashSet = new HashSet(j16Var);
                HashSet hashSet2 = new HashSet();
                wtc it = this.b1.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (!hashSet.remove(str)) {
                        hashSet2.add(str);
                    }
                }
                vz6 vz6Var = this.f0;
                if (vz6Var != null) {
                    if (!hashSet2.isEmpty()) {
                        vz6Var.q(new ArrayList(hashSet2));
                    }
                    if (!hashSet.isEmpty()) {
                        vz6Var.o(new ArrayList(hashSet));
                    }
                }
            }
            this.b1 = j16Var;
            return;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            obj.getClass();
            ep2 ep2Var = (ep2) obj;
            this.Z0 = ep2Var;
            vz6 vz6Var2 = this.f0;
            if (vz6Var2 != null) {
                Bundle bundle = new Bundle();
                for (Map.Entry entry : ep2Var.a.entrySet()) {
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
                vz6Var2.setParameters(bundle);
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
        gx4 gx4Var;
        if (this.f0 != null || this.A0 || (gx4Var = this.X) == null) {
            return;
        }
        String str = gx4Var.t;
        boolean z = true;
        if (this.a0 == null && E0(gx4Var)) {
            this.A0 = false;
            v0();
            boolean equals = "audio/mp4a-latm".equals(str);
            vj0 vj0Var = this.S;
            if (equals || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
                vj0Var.w = (byte) 32;
            } else {
                vj0Var.w = (byte) 1;
            }
            this.A0 = true;
            return;
        }
        y0(this.a0);
        if (this.Z != null) {
            tjf.q(this.c0 == null);
            dy3 dy3Var = this.Z;
            t05 h = dy3Var.h();
            HashSet hashSet = e67.a;
            if (t05.c && h != null) {
                int e = dy3Var.e();
                if (e == 1) {
                    cy3 g = dy3Var.g();
                    g.getClass();
                    throw e(g, this.X, false, g.a);
                }
            }
            if (h != null) {
                try {
                    this.c0 = new MediaCrypto(h.a, h.b);
                } catch (MediaCryptoException e2) {
                    throw e(e2, this.X, false, 6006);
                }
            }
        }
        try {
            dy3 dy3Var2 = this.Z;
            if (dy3Var2 != null && (dy3Var2.e() == 3 || this.Z.e() == 4)) {
                dy3 dy3Var3 = this.Z;
                str.getClass();
            }
            z = false;
            e0(this.c0, z);
            MediaCrypto mediaCrypto = this.c0;
            if (mediaCrypto == null || this.f0 != null) {
                return;
            }
            mediaCrypto.release();
            this.c0 = null;
        } catch (a07 e3) {
            throw e(e3, gx4Var, false, 4001);
        }
    }

    public final void e0(MediaCrypto mediaCrypto, boolean z) {
        gx4 gx4Var = this.X;
        gx4Var.getClass();
        if (this.k0 == null) {
            try {
                List T = T(z);
                this.k0 = new ArrayDeque();
                ArrayList arrayList = (ArrayList) T;
                if (!arrayList.isEmpty()) {
                    this.k0.add((zz6) arrayList.get(0));
                }
                this.l0 = null;
            } catch (f07 e) {
                throw new a07(gx4Var, e, z, -49998);
            }
        }
        if (this.k0.isEmpty()) {
            throw new a07(gx4Var, null, z, -49999);
        }
        ArrayDeque arrayDeque = this.k0;
        arrayDeque.getClass();
        while (this.f0 == null) {
            zz6 zz6Var = (zz6) arrayDeque.peekFirst();
            zz6Var.getClass();
            if (!f0(gx4Var) || !C0(zz6Var)) {
                return;
            }
            try {
                b0(zz6Var, mediaCrypto);
            } catch (Exception e2) {
                b2e.h("MediaCodecRenderer", "Failed to initialize decoder: " + zz6Var, e2);
                arrayDeque.removeFirst();
                a07 a07Var = new a07("Decoder init failed: " + zz6Var.a + ", " + gx4Var, e2, gx4Var.t, z, zz6Var, e2 instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) e2).getDiagnosticInfo() : null);
                g0(a07Var);
                a07 a07Var2 = this.l0;
                if (a07Var2 == null) {
                    this.l0 = a07Var;
                } else {
                    this.l0 = new a07(a07Var2.getMessage(), a07Var2.getCause(), a07Var2.a, a07Var2.b, a07Var2.c, a07Var2.d);
                }
                if (arrayDeque.isEmpty()) {
                    throw this.l0;
                }
            }
        }
        this.k0 = null;
    }

    public boolean f0(gx4 gx4Var) {
        return true;
    }

    @Override // qj0
    public final long g(long j, long j2) {
        return X(j, j2, this.u0);
    }

    public abstract void g0(Exception exc);

    public abstract void h0(long j, long j2, String str);

    public abstract void i0(ep2 ep2Var);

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
    public df3 k0(yi4 yi4Var) {
        gx4 gx4Var;
        int i;
        String str;
        Pair c;
        boolean z = true;
        this.O0 = true;
        gx4 gx4Var2 = (gx4) yi4Var.c;
        gx4Var2.getClass();
        String str2 = gx4Var2.t;
        if (str2 == null) {
            throw e(new IllegalArgumentException("Sample MIME type is null."), gx4Var2, false, 4005);
        }
        if (!str2.equals("video/av01") && !str2.equals("video/x-vnd.on2.vp9")) {
            if (str2.equals("video/dolby-vision")) {
                byte[] bArr = gp2.a;
                if (str2.equals("video/dolby-vision") && (c = gp2.c(gx4Var2)) != null) {
                    int intValue = ((Integer) c.first).intValue();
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
            gx4Var = gx4Var2;
            dy3 dy3Var = (dy3) yi4Var.b;
            yw2.D(this.a0, dy3Var);
            this.a0 = dy3Var;
            this.X = gx4Var;
            if (this.A0) {
                this.C0 = true;
                return null;
            }
            vz6 vz6Var = this.f0;
            if (vz6Var == null) {
                this.k0 = null;
                d0();
                return null;
            }
            zz6 zz6Var = this.m0;
            zz6Var.getClass();
            gx4 gx4Var3 = this.g0;
            gx4Var3.getClass();
            dy3 dy3Var2 = this.Z;
            dy3 dy3Var3 = this.a0;
            if (dy3Var2 != dy3Var3) {
                if (dy3Var3 != null && dy3Var2 != null && dy3Var3.h() != null && dy3Var2.h() != null && t05.class.equals(t05.class) && dy3Var3.a().equals(dy3Var2.a())) {
                    UUID uuid = p81.f;
                    if (!uuid.equals(dy3Var2.a()) && !uuid.equals(dy3Var3.a())) {
                        if (!zz6Var.f) {
                            if (dy3Var3.e() != 2) {
                                if (dy3Var3.e() == 3 || dy3Var3.e() == 4) {
                                    String str3 = gx4Var.t;
                                    str3.getClass();
                                }
                            }
                        }
                    }
                }
                if (this.H0) {
                    this.F0 = (byte) 1;
                    this.G0 = (byte) 3;
                } else {
                    t0();
                    d0();
                }
                return new df3(zz6Var.a, gx4Var3, gx4Var, 0, 128);
            }
            boolean z2 = this.a0 != this.Z;
            df3 M = M(zz6Var, gx4Var3, gx4Var, Y().g);
            byte b = M.d;
            if (b != 0) {
                if (b == 1) {
                    G0(gx4Var);
                    this.g0 = gx4Var;
                    if (!z2) {
                        if (this.H0) {
                            this.F0 = (byte) 1;
                            if (D0()) {
                                this.G0 = (byte) 3;
                                i = 2;
                            } else {
                                this.G0 = (byte) 1;
                            }
                        }
                    }
                } else if (b == 2) {
                    G0(gx4Var);
                    this.D0 = true;
                    this.E0 = (byte) 1;
                    byte b2 = this.n0;
                    if (b2 != 2 && (b2 != 1 || gx4Var.A != gx4Var3.A || gx4Var.B != gx4Var3.B)) {
                        z = false;
                    }
                    this.q0 = z;
                    this.g0 = gx4Var;
                    if (z2) {
                    }
                } else {
                    if (b != 3) {
                        qac.e();
                        return null;
                    }
                    G0(gx4Var);
                    this.g0 = gx4Var;
                    if (z2) {
                    }
                }
                return (b != 0 || (this.f0 == vz6Var && this.G0 != 3)) ? M : new df3(zz6Var.a, gx4Var3, gx4Var, 0, i);
            }
            if (this.H0) {
                this.F0 = (byte) 1;
                this.G0 = (byte) 3;
            } else {
                t0();
                d0();
            }
            i = 0;
            if (b != 0) {
            }
        }
        if (!gx4Var2.w.isEmpty()) {
            fx4 a = gx4Var2.a();
            a.v = null;
            gx4Var = new gx4(a);
            dy3 dy3Var4 = (dy3) yi4Var.b;
            yw2.D(this.a0, dy3Var4);
            this.a0 = dy3Var4;
            this.X = gx4Var;
            if (this.A0) {
            }
        }
        gx4Var = gx4Var2;
        dy3 dy3Var42 = (dy3) yi4Var.b;
        yw2.D(this.a0, dy3Var42);
        this.a0 = dy3Var42;
        this.X = gx4Var;
        if (this.A0) {
        }
    }

    public abstract void l0(gx4 gx4Var, MediaFormat mediaFormat);

    public void n0(long j) {
        this.T0 = Math.max(j, this.T0);
        while (true) {
            ArrayDeque arrayDeque = this.U;
            if (arrayDeque.isEmpty() || j < ((b07) arrayDeque.peek()).a) {
                return;
            }
            b07 b07Var = (b07) arrayDeque.poll();
            b07Var.getClass();
            z0(b07Var);
            o0();
        }
    }

    @Override // qj0
    public void o() {
        this.X = null;
        z0(b07.i);
        this.U.clear();
        if (!this.A0) {
            S();
        } else {
            this.A0 = false;
            v0();
        }
    }

    public abstract void o0();

    public final void q0() {
        byte b = this.G0;
        if (b == 1) {
            R();
            return;
        }
        if (b == 2) {
            R();
            H0();
        } else if (b != 3) {
            this.N0 = true;
            u0();
        } else {
            t0();
            d0();
        }
    }

    @Override // qj0
    public void r(long j, boolean z, boolean z2) {
        ArrayDeque arrayDeque = this.U;
        if (!arrayDeque.isEmpty()) {
            this.S0 = (b07) arrayDeque.getLast();
        }
        arrayDeque.clear();
        if (z2) {
            this.M0 = false;
            this.N0 = false;
            this.P0 = false;
            if (this.A0) {
                v0();
            } else if (S()) {
                d0();
            }
            if (this.S0.d.u() > 0) {
                this.O0 = true;
            }
            this.S0.d.g();
            this.S0.g = false;
        }
    }

    public abstract boolean r0(long j, long j2, vz6 vz6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, gx4 gx4Var);

    public final boolean s0(int i) {
        yi4 yi4Var = this.c;
        yi4Var.k();
        ze3 ze3Var = this.P;
        ze3Var.clear();
        int A = A(yi4Var, ze3Var, i | 4);
        if (A == -5) {
            k0(yi4Var);
            return true;
        }
        if (A != -4 || !ze3Var.isEndOfStream()) {
            return false;
        }
        this.M0 = true;
        q0();
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x003f, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0040, code lost:
    
        r3.c0 = null;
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
            vz6 vz6Var = this.f0;
            if (vz6Var != null) {
                vz6Var.release();
                this.R0.b++;
                zz6 zz6Var = this.m0;
                zz6Var.getClass();
                j0(zz6Var.a);
            }
        } finally {
            this.f0 = null;
            MediaCrypto mediaCrypto = this.c0;
            if (mediaCrypto != null) {
                mediaCrypto.release();
            }
        }
    }

    public abstract void u0();

    public final void v0() {
        this.K0 = -9223372036854775807L;
        this.L0 = -9223372036854775807L;
        Y().h = -9223372036854775807L;
        this.T0 = -9223372036854775807L;
        this.C0 = false;
        this.S.clear();
        this.R.clear();
        this.B0 = false;
        ByteBuffer byteBuffer = h50.a;
        v68 v68Var = this.V;
        v68Var.a = byteBuffer;
        v68Var.c = 0;
        v68Var.b = 2;
    }

    public void w0() {
        this.w0 = -1;
        this.Q.c = null;
        this.x0 = -1;
        this.y0 = null;
        this.K0 = -9223372036854775807L;
        this.L0 = -9223372036854775807L;
        Y().h = -9223372036854775807L;
        this.T0 = -9223372036854775807L;
        this.v0 = -9223372036854775807L;
        this.I0 = false;
        this.t0 = -9223372036854775807L;
        this.H0 = false;
        this.q0 = false;
        this.r0 = false;
        this.z0 = false;
        this.F0 = (byte) 0;
        this.G0 = (byte) 0;
        this.E0 = this.D0 ? (byte) 1 : (byte) 0;
        this.W0 = false;
        this.X0 = 0L;
        this.Y0 = -9223372036854775807L;
    }

    public final void x0() {
        w0();
        this.Q0 = null;
        this.k0 = null;
        this.m0 = null;
        this.g0 = null;
        this.h0 = null;
        this.i0 = false;
        this.J0 = false;
        this.j0 = -1.0f;
        this.n0 = (byte) 0;
        this.o0 = false;
        this.p0 = false;
        this.s0 = false;
        this.u0 = false;
        this.D0 = false;
        this.E0 = (byte) 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0046, code lost:
    
        if (r2 >= r0) goto L16;
     */
    @Override // qj0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void y(gx4[] gx4VarArr, long j, long j2, qc7 qc7Var) {
        long j3 = this.L;
        caa caaVar = this.r;
        caaVar.getClass();
        int a = caaVar.a();
        if (this.S0.c == -9223372036854775807L) {
            z0(new b07(-9223372036854775807L, j, j2, j3, a));
            if (this.V0) {
                o0();
                return;
            }
            return;
        }
        ArrayDeque arrayDeque = this.U;
        if (arrayDeque.isEmpty()) {
            long j4 = this.K0;
            if (j4 != -9223372036854775807L) {
                long j5 = this.T0;
                if (j5 != -9223372036854775807L) {
                }
            }
            z0(new b07(-9223372036854775807L, j, j2, j3, a));
            if (this.S0.c != -9223372036854775807L) {
                o0();
                return;
            }
            return;
        }
        arrayDeque.add(new b07(this.K0, j, j2, j3, a));
    }

    public final void y0(dy3 dy3Var) {
        yw2.D(this.Z, dy3Var);
        this.Z = dy3Var;
    }

    @Override // qj0
    public final void z() {
        Y().e = this.L;
    }

    public final void z0(b07 b07Var) {
        this.S0 = b07Var;
        long j = b07Var.c;
        if (j != -9223372036854775807L) {
            this.U0 = true;
            m0(j);
        }
    }

    public void m0(long j) {
    }

    public void p0(ze3 ze3Var) {
    }
}
