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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class po6 extends ni0 {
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
    public final ho6 O;
    public boolean O0;
    public final d93 P;
    public boolean P0;
    public final d93 Q;
    public v54 Q0;
    public final d93 R;
    public a93 R0;
    public final si0 S;
    public oo6 S0;
    public final MediaCodec.BufferInfo T;
    public long T0;
    public final ArrayDeque U;
    public boolean U0;
    public final qu7 V;
    public boolean V0;
    public final AtomicInteger W;
    public boolean W0;
    public wo4 X;
    public long X0;
    public wo4 Y;
    public long Y0;
    public zr3 Z;
    public bk2 Z0;
    public zr3 a0;
    public bk2 a1;
    public q64 b0;
    public jq5 b1;
    public MediaCrypto c0;
    public float d0;
    public float e0;
    public io6 f0;
    public wo4 g0;
    public MediaFormat h0;
    public boolean i0;
    public float j0;
    public ArrayDeque k0;
    public no6 l0;
    public mo6 m0;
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

    public po6(Context context, int i, ho6 ho6Var) {
        super(i);
        this.N = context.getApplicationContext();
        this.O = ho6Var;
        this.W = new AtomicInteger();
        this.P = new d93(0, 0);
        this.Q = new d93(0, 0);
        this.R = new d93(2, 0);
        si0 si0Var = new si0(2, 0);
        si0Var.w = (byte) 32;
        this.S = si0Var;
        this.T = new MediaCodec.BufferInfo();
        this.d0 = 1.0f;
        this.e0 = 1.0f;
        this.U = new ArrayDeque();
        this.S0 = oo6.i;
        si0Var.c(0);
        si0Var.c.order(ByteOrder.nativeOrder());
        qu7 qu7Var = new qu7();
        qu7Var.a = k40.a;
        qu7Var.c = 0;
        qu7Var.b = 2;
        this.V = qu7Var;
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
        this.R0 = new a93();
        this.W0 = false;
        this.X0 = 0L;
        this.Y0 = -9223372036854775807L;
        int i2 = jq5.c;
        this.b1 = ka9.s;
        bk2 bk2Var = bk2.b;
        this.Z0 = bk2Var;
        this.a1 = bk2Var;
    }

    public boolean A0(d93 d93Var) {
        return false;
    }

    @Override // ni0
    public void B(long j, long j2) {
        boolean z = false;
        if (this.P0) {
            this.P0 = false;
            q0();
        }
        v54 v54Var = this.Q0;
        if (v54Var != null) {
            this.Q0 = null;
            throw v54Var;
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
            throw d(e, this.X, false, ojf.C(e.getErrorCode()));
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
            lo6 N = N(e2, this.m0);
            throw d(N, this.X, z, N.a == 1101 ? 4006 : 4003);
        }
    }

    public boolean B0() {
        return this.H0;
    }

    public boolean C0(mo6 mo6Var) {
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
        } catch (v54 e) {
            dog.h("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e);
            return true;
        }
    }

    @Override // ni0
    public void E(float f, float f2) {
        this.d0 = f;
        this.e0 = f2;
        G0(this.g0);
    }

    public boolean E0(wo4 wo4Var) {
        return false;
    }

    public abstract int F0(wo4 wo4Var);

    @Override // ni0
    public final int G(wo4 wo4Var) {
        try {
            return F0(wo4Var);
        } catch (so6 e) {
            throw this.d(e, wo4Var, false, 4002);
        }
    }

    public final void G0(wo4 wo4Var) {
        if (this.f0 == null || this.G0 == 3 || this.n == 0) {
            return;
        }
        float f = this.e0;
        wo4Var.getClass();
        wo4[] wo4VarArr = this.s;
        wo4VarArr.getClass();
        float V = V(f, wo4Var, wo4VarArr);
        float f2 = this.j0;
        if (f2 == V || V == -1.0f) {
            return;
        }
        if (f2 != -1.0f || V > 0.0f) {
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", V);
            io6 io6Var = this.f0;
            io6Var.getClass();
            io6Var.setParameters(bundle);
            this.j0 = V;
        }
    }

    @Override // ni0
    public final int H() {
        return 8;
    }

    public final void H0() {
        zr3 zr3Var = this.a0;
        zr3Var.getClass();
        gs4 h = zr3Var.h();
        if (h != null) {
            try {
                MediaCrypto mediaCrypto = this.c0;
                mediaCrypto.getClass();
                mediaCrypto.setMediaDrmSession(h.b);
            } catch (MediaCryptoException e) {
                throw d(e, this.X, false, 6006);
            }
        }
        y0(this.a0);
        this.F0 = (byte) 0;
        this.G0 = (byte) 0;
    }

    public final void I0(long j) {
        wo4 wo4Var = (wo4) this.S0.d.o(j);
        if (wo4Var == null && this.U0 && this.h0 != null) {
            wo4Var = (wo4) this.S0.d.n();
        }
        if (wo4Var != null) {
            this.Y = wo4Var;
        } else if (!this.i0 || (wo4Var = this.Y) == null) {
            return;
        }
        l0(wo4Var, this.h0);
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
        si0 si0Var;
        int i;
        int i2;
        int i3;
        d7i.q(!this.N0);
        si0 si0Var2 = this.S;
        if (si0Var2.f()) {
            ByteBuffer byteBuffer = si0Var2.c;
            int i4 = this.x0;
            int i5 = si0Var2.s;
            long j3 = si0Var2.e;
            boolean c0 = c0(this.x, si0Var2.r);
            boolean isEndOfStream = si0Var2.isEndOfStream();
            wo4 wo4Var = this.Y;
            wo4Var.getClass();
            si0Var = si0Var2;
            if (r0(j, j2, null, byteBuffer, i4, 0, i5, j3, c0, isEndOfStream, wo4Var)) {
                n0(si0Var.r);
                si0Var.clear();
            }
        }
        si0Var = si0Var2;
        if (this.M0) {
            this.N0 = true;
            return false;
        }
        ?? r1 = 0;
        boolean z = this.B0;
        d93 d93Var = this.R;
        if (z) {
            d7i.q(si0Var.e(d93Var));
            this.B0 = false;
        }
        if (this.C0) {
            if (si0Var.f()) {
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
        d7i.q(!this.M0);
        nf3 nf3Var = this.c;
        nf3Var.t();
        d93Var.clear();
        while (true) {
            d93Var.clear();
            int A = A(nf3Var, d93Var, r1);
            if (A == -5) {
                k0(nf3Var);
                break;
            }
            if (A != -4) {
                if (A != -3) {
                    fce.a();
                    return r1;
                }
                if (k()) {
                    Y().h = this.K0;
                }
            } else {
                if (d93Var.isEndOfStream()) {
                    this.M0 = true;
                    Y().h = this.K0;
                    break;
                }
                this.K0 = Math.max(this.K0, d93Var.e);
                if (k() || this.Q.isLastSample()) {
                    Y().h = this.K0;
                }
                byte[] bArr = null;
                if (this.O0) {
                    wo4 wo4Var2 = this.X;
                    wo4Var2.getClass();
                    this.Y = wo4Var2;
                    if (Objects.equals(wo4Var2.t, "audio/opus") && !this.Y.w.isEmpty()) {
                        byte[] bArr2 = (byte[]) this.Y.w.get(r1);
                        int i6 = ((bArr2[11] & 255) << 8) | (bArr2[10] & 255);
                        vo4 a = this.Y.a();
                        a.Q = i6;
                        this.Y = new wo4(a);
                    }
                    l0(this.Y, null);
                    this.O0 = r1;
                }
                d93Var.d();
                wo4 wo4Var3 = this.Y;
                if (wo4Var3 != null && Objects.equals(wo4Var3.t, "audio/opus")) {
                    if (d93Var.hasSupplementalData()) {
                        d93Var.a = this.Y;
                        a0(d93Var);
                    }
                    if (this.x - d93Var.e <= 80000) {
                        List list = this.Y.w;
                        d93Var.c.getClass();
                        if (d93Var.c.limit() - d93Var.c.position() != 0) {
                            qu7 qu7Var = this.V;
                            if (qu7Var.b == 2 && (list.size() == 1 || list.size() == 3)) {
                                bArr = (byte[]) list.get(r1);
                            }
                            ByteBuffer byteBuffer2 = d93Var.c;
                            int position = byteBuffer2.position();
                            int limit = byteBuffer2.limit();
                            int i7 = limit - position;
                            int i8 = (i7 + jq7.d4) / jq7.d4;
                            int i9 = i8 + 27 + i7;
                            if (qu7Var.b == 2) {
                                i = bArr != null ? bArr.length + 28 : 47;
                                i9 = i + 44 + i9;
                            } else {
                                i = r1;
                            }
                            if (qu7Var.a.capacity() < i9) {
                                qu7Var.a = ByteBuffer.allocate(i9).order(ByteOrder.LITTLE_ENDIAN);
                            } else {
                                qu7Var.a.clear();
                            }
                            ByteBuffer byteBuffer3 = qu7Var.a;
                            if (qu7Var.b == 2) {
                                if (bArr != null) {
                                    qu7.d(byteBuffer3, 0L, 0, 1, true);
                                    i3 = limit;
                                    byteBuffer3.put(xei.a(bArr.length));
                                    byteBuffer3.put(bArr);
                                    i2 = position;
                                    byteBuffer3.putInt(22, ojf.q(byteBuffer3.arrayOffset(), bArr.length + 28, 0, byteBuffer3.array()));
                                    byteBuffer3.position(bArr.length + 28);
                                } else {
                                    i2 = position;
                                    i3 = limit;
                                    byteBuffer3.put(qu7.d);
                                }
                                byteBuffer3.put(qu7.e);
                            } else {
                                i2 = position;
                                i3 = limit;
                            }
                            int b = qu7Var.c + ((int) ((h6i.b(byteBuffer2.get(0), byteBuffer2.limit() > 1 ? byteBuffer2.get(1) : (byte) 0) * 48000) / 1000000));
                            qu7Var.c = b;
                            qu7.d(byteBuffer3, b, qu7Var.b, i8, false);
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
                            if (qu7Var.b == 2) {
                                byteBuffer3.putInt(i + 66, ojf.q(byteBuffer3.arrayOffset() + i + 44, byteBuffer3.limit() - byteBuffer3.position(), 0, byteBuffer3.array()));
                            } else {
                                byteBuffer3.putInt(22, ojf.q(byteBuffer3.arrayOffset(), byteBuffer3.limit() - byteBuffer3.position(), 0, byteBuffer3.array()));
                            }
                            qu7Var.b++;
                            qu7Var.a = byteBuffer3;
                            d93Var.clear();
                            d93Var.c(qu7Var.a.remaining());
                            d93Var.c.put(qu7Var.a);
                            d93Var.d();
                        }
                    }
                }
                if (si0Var.f()) {
                    long j4 = this.x;
                    if (c0(j4, si0Var.r) != c0(j4, d93Var.e)) {
                        break;
                    }
                }
                if (!si0Var.e(d93Var)) {
                    break;
                }
                r1 = 0;
            }
        }
        this.B0 = true;
        if (si0Var.f()) {
            si0Var.d();
        }
        return si0Var.f() || this.M0 || this.C0;
    }

    public abstract h93 M(mo6 mo6Var, wo4 wo4Var, wo4 wo4Var2, boolean z);

    public lo6 N(IllegalStateException illegalStateException, mo6 mo6Var) {
        return new lo6(illegalStateException, mo6Var);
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
        wo4 wo4Var;
        io6 io6Var = this.f0;
        io6Var.getClass();
        int i3 = this.x0;
        MediaCodec.BufferInfo bufferInfo = this.T;
        if (i3 < 0) {
            int i4 = io6Var.i(bufferInfo);
            if (i4 < 0) {
                if (i4 != -2) {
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
                io6 io6Var2 = this.f0;
                io6Var2.getClass();
                MediaFormat outputFormat = io6Var2.getOutputFormat();
                if (this.n0 != 0 && outputFormat.getInteger("width") == 32 && outputFormat.getInteger("height") == 32) {
                    this.r0 = true;
                    return true;
                }
                if (Build.VERSION.SDK_INT >= 29 && !this.b1.isEmpty()) {
                    bk2 bk2Var = new bk2(bk2.a(outputFormat, this.b1).a);
                    if (!bk2Var.equals(this.a1)) {
                        this.a1 = bk2Var;
                        i0(bk2Var);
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
                io6Var.e(i4);
                return true;
            }
            if (bufferInfo.size == 0 && (bufferInfo.flags & 4) != 0) {
                q0();
                return false;
            }
            this.x0 = i4;
            ByteBuffer outputBuffer = io6Var.getOutputBuffer(i4);
            this.y0 = outputBuffer;
            if (outputBuffer != null) {
                outputBuffer.position(bufferInfo.offset);
                this.y0.limit(bufferInfo.offset + bufferInfo.size);
            }
            I0(bufferInfo.presentationTimeUs);
        }
        oo6 oo6Var = this.S0;
        oo6 oo6Var2 = oo6.i;
        if ((oo6Var.f & 1) != 0) {
            long j7 = oo6Var.e;
            if (j7 != -9223372036854775807L && bufferInfo.presentationTimeUs - oo6Var.c >= j7) {
                z = true;
                z2 = !this.z0 || this.W0 || bufferInfo.presentationTimeUs < this.x || z;
                long j8 = oo6Var.h;
                z3 = j8 == -9223372036854775807L && j8 <= bufferInfo.presentationTimeUs && !z;
                byteBuffer = this.y0;
                i = this.x0;
                i2 = bufferInfo.flags;
                j3 = bufferInfo.presentationTimeUs;
                wo4Var = this.Y;
                wo4Var.getClass();
                if (r0(j, j2, io6Var, byteBuffer, i, i2, 1, j3, z2, z3, wo4Var)) {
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
        long j82 = oo6Var.h;
        if (j82 == -9223372036854775807L) {
        }
        byteBuffer = this.y0;
        i = this.x0;
        i2 = bufferInfo.flags;
        j3 = bufferInfo.presentationTimeUs;
        wo4Var = this.Y;
        wo4Var.getClass();
        if (r0(j, j2, io6Var, byteBuffer, i, i2, 1, j3, z2, z3, wo4Var)) {
        }
    }

    public final boolean Q() {
        oo6 Y = Y();
        ss9 ss9Var = this.r;
        ss9Var.getClass();
        Y.f = ss9Var.a();
        io6 io6Var = this.f0;
        if (io6Var != null && this.F0 != 2 && !this.M0) {
            int i = this.w0;
            d93 d93Var = this.Q;
            if (i < 0) {
                int h = io6Var.h();
                this.w0 = h;
                if (h >= 0) {
                    d93Var.c = io6Var.getInputBuffer(h);
                    d93Var.clear();
                }
            }
            if (this.F0 == 1) {
                if (!this.s0) {
                    this.I0 = true;
                    io6Var.d(this.w0, 0, 4, 0L);
                    this.w0 = -1;
                    d93Var.c = null;
                }
                this.F0 = (byte) 2;
                return false;
            }
            if (this.q0) {
                this.q0 = false;
                ByteBuffer byteBuffer = d93Var.c;
                byteBuffer.getClass();
                byteBuffer.put(c1);
                io6Var.d(this.w0, 38, 0, 0L);
                this.w0 = -1;
                d93Var.c = null;
                this.H0 = true;
                return true;
            }
            if (this.E0 == 1) {
                int i2 = 0;
                while (true) {
                    wo4 wo4Var = this.g0;
                    wo4Var.getClass();
                    if (i2 >= wo4Var.w.size()) {
                        break;
                    }
                    byte[] bArr = (byte[]) this.g0.w.get(i2);
                    ByteBuffer byteBuffer2 = d93Var.c;
                    byteBuffer2.getClass();
                    byteBuffer2.put(bArr);
                    i2++;
                }
                this.E0 = (byte) 2;
            }
            ByteBuffer byteBuffer3 = d93Var.c;
            byteBuffer3.getClass();
            int position = byteBuffer3.position();
            nf3 nf3Var = this.c;
            nf3Var.t();
            try {
                io6Var.k(new fi6(this, nf3Var, (byte) 4));
                int i3 = this.W.get();
                if (i3 == -3) {
                    if (k()) {
                        oo6 Y2 = Y();
                        oo6 Y3 = Y();
                        oo6 oo6Var = oo6.i;
                        Y2.h = (Y3.f & 1) != 0 ? this.L0 : this.K0;
                        return false;
                    }
                } else {
                    if (i3 == -5) {
                        if (this.E0 == 2) {
                            d93Var.clear();
                            this.E0 = (byte) 1;
                        }
                        k0(nf3Var);
                        return true;
                    }
                    if (!d93Var.isEndOfStream()) {
                        if (this.H0 || d93Var.isKeyFrame()) {
                            long j = d93Var.e;
                            if (!A0(d93Var)) {
                                boolean flag = d93Var.getFlag(TLObject.FLAG_30);
                                if (flag) {
                                    m33 m33Var = d93Var.b;
                                    if (position == 0) {
                                        m33Var.getClass();
                                    } else {
                                        int[] iArr = m33Var.d;
                                        if (iArr == null) {
                                            iArr = new int[1];
                                            m33Var.d = iArr;
                                            m33Var.i.numBytesOfClearData = iArr;
                                        }
                                        iArr[0] = iArr[0] + position;
                                    }
                                }
                                if (this.O0) {
                                    oo6 Y4 = Y();
                                    wr wrVar = Y4.d;
                                    wo4 wo4Var2 = this.X;
                                    wo4Var2.getClass();
                                    wrVar.b(j, wo4Var2);
                                    Y4.g = true;
                                    this.O0 = false;
                                }
                                if (this.W0) {
                                    long j2 = this.K0;
                                    long j3 = this.X0;
                                    this.Y0 = j2 + j3;
                                    if (j <= j2) {
                                        this.X0 = (j2 - j) + 1 + j3;
                                    }
                                    this.K0 = j;
                                    this.L0 = j;
                                    this.W0 = false;
                                }
                                this.K0 = Math.max(this.K0, j);
                                long j4 = this.L;
                                if (j4 == -9223372036854775807L || j - Y().c < j4) {
                                    this.L0 = Math.max(this.L0, j);
                                }
                                if (k() || d93Var.isLastSample()) {
                                    oo6 Y5 = Y();
                                    oo6 Y6 = Y();
                                    oo6 oo6Var2 = oo6.i;
                                    Y5.h = (Y6.f & 1) != 0 ? this.L0 : this.K0;
                                }
                                d93Var.d();
                                if (d93Var.hasSupplementalData()) {
                                    a0(d93Var);
                                }
                                p0(d93Var);
                                int U = U(d93Var);
                                long j5 = j + this.X0;
                                int i4 = this.w0;
                                if (flag) {
                                    io6Var.c(i4, d93Var.b, j5, U);
                                } else {
                                    ByteBuffer byteBuffer4 = d93Var.c;
                                    byteBuffer4.getClass();
                                    io6Var.d(i4, byteBuffer4.limit(), U, j5);
                                }
                                this.w0 = -1;
                                d93Var.c = null;
                                this.H0 = true;
                                this.E0 = (byte) 0;
                                this.R0.c++;
                                return true;
                            }
                        } else {
                            d93Var.clear();
                            this.R0.d++;
                            if (this.E0 == 2) {
                                this.E0 = (byte) 1;
                                return true;
                            }
                        }
                        return true;
                    }
                    oo6 Y7 = Y();
                    oo6 Y8 = Y();
                    oo6 oo6Var3 = oo6.i;
                    Y7.h = (Y8.f & 1) != 0 ? this.L0 : this.K0;
                    if (this.E0 == 2) {
                        d93Var.clear();
                        this.E0 = (byte) 1;
                    }
                    this.M0 = true;
                    if (!this.H0) {
                        q0();
                        return false;
                    }
                    if (!this.s0) {
                        this.I0 = true;
                        io6Var.d(this.w0, 0, 4, 0L);
                        this.w0 = -1;
                        d93Var.c = null;
                        return false;
                    }
                }
            } catch (c93 e) {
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
            io6 io6Var = this.f0;
            io6Var.getClass();
            io6Var.flush();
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
        wo4 wo4Var = this.X;
        wo4Var.getClass();
        ArrayList W = W(wo4Var, z);
        if (!W.isEmpty() || !z) {
            return W;
        }
        ArrayList W2 = W(wo4Var, false);
        if (!W2.isEmpty()) {
            dog.g("MediaCodecRenderer", "Drm session requires secure decoder for " + wo4Var.t + ", but no secure decoder available. Trying to proceed with " + W2 + ".");
        }
        return W2;
    }

    public int U(d93 d93Var) {
        return 0;
    }

    public float V(float f, wo4 wo4Var, wo4[] wo4VarArr) {
        MediaFormat mediaFormat;
        int i = -1;
        for (wo4 wo4Var2 : wo4VarArr) {
            int i2 = wo4Var2.P;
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

    public abstract ArrayList W(wo4 wo4Var, boolean z);

    public long X(long j, long j2, boolean z) {
        return super.h(j, j2);
    }

    public final oo6 Y() {
        ArrayDeque arrayDeque = this.U;
        return !arrayDeque.isEmpty() ? (oo6) arrayDeque.getLast() : this.S0;
    }

    public abstract sq Z(mo6 mo6Var, wo4 wo4Var, MediaCrypto mediaCrypto, float f);

    public abstract void a0(d93 d93Var);

    /* JADX WARN: Removed duplicated region for block: B:27:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0195  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b0(mo6 mo6Var, MediaCrypto mediaCrypto) {
        byte b;
        this.m0 = mo6Var;
        wo4 wo4Var = this.X;
        wo4Var.getClass();
        String str = mo6Var.a;
        float f = this.e0;
        wo4[] wo4VarArr = this.s;
        wo4VarArr.getClass();
        float V = V(f, wo4Var, wo4VarArr);
        if (V <= 0.0f) {
            V = -1.0f;
        }
        this.h.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        sq Z = Z(mo6Var, wo4Var, mediaCrypto, V);
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            yi8 yi8Var = this.f;
            yi8Var.getClass();
            qz.A(Z, yi8Var);
        }
        try {
            Trace.beginSection("createCodec:" + str);
            io6 a = this.O.a(Z);
            this.f0 = a;
            this.u0 = a.j(new se3((Object) this, (byte) 23));
            Trace.endSection();
            this.h.getClass();
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            if (!mo6Var.e(this.N, wo4Var)) {
                String d = wo4.d(wo4Var);
                Locale locale = Locale.US;
                dog.g("MediaCodecRenderer", b50.j("Format exceeds selected codec's capabilities [", d, ", ", str, "]"));
            }
            this.j0 = V;
            this.g0 = wo4Var;
            HashSet hashSet = qu6.a;
            boolean z = false;
            if (i <= 25 && "OMX.Exynos.avc.dec.secure".equals(str)) {
                String str2 = Build.MODEL;
                if (str2.startsWith("SM-T585") || str2.startsWith("SM-A510") || str2.startsWith("SM-A520") || str2.startsWith("SM-J700")) {
                    b = 2;
                    this.n0 = b;
                    this.o0 = i != 29 && "c2.android.aac.decoder".equals(str);
                    this.p0 = i != 23 && "OMX.google.vorbis.decoder".equals(str);
                    String str3 = mo6Var.a;
                    if ((i <= 25 && "OMX.rk.video_decoder.avc".equals(str3)) || ((i <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str3) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str3) || "OMX.bcm.vdec.avc.tunnel".equals(str3) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str3) || "OMX.bcm.vdec.hevc.tunnel".equals(str3) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str3))) || ("Amazon".equals(Build.MANUFACTURER) && "AFTS".equals(Build.MODEL) && mo6Var.f))) {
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
                        io6 io6Var = this.f0;
                        io6Var.getClass();
                        io6Var.n(new ArrayList(this.b1));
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
                    String str32 = mo6Var.a;
                    if (i <= 25) {
                        z = true;
                        this.s0 = z;
                        this.f0.getClass();
                        if (this.n == 2) {
                        }
                        this.R0.a++;
                        long j2 = elapsedRealtime2 - elapsedRealtime;
                        if (i >= 31) {
                            io6 io6Var2 = this.f0;
                            io6Var2.getClass();
                            io6Var2.n(new ArrayList(this.b1));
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
            String str322 = mo6Var.a;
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

    @Override // ni0, bj8
    public void c(int i, Object obj) {
        int i2;
        if (i == 11) {
            q64 q64Var = (q64) obj;
            q64Var.getClass();
            this.b0 = q64Var;
            return;
        }
        if (i != 21) {
            if (i != 22 || (i2 = Build.VERSION.SDK_INT) < 29) {
                return;
            }
            obj.getClass();
            jq5 jq5Var = (jq5) obj;
            if (this.b1.equals(jq5Var)) {
                return;
            }
            if (i2 >= 31) {
                HashSet hashSet = new HashSet(jq5Var);
                HashSet hashSet2 = new HashSet();
                ugf it = this.b1.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (!hashSet.remove(str)) {
                        hashSet2.add(str);
                    }
                }
                io6 io6Var = this.f0;
                if (io6Var != null) {
                    if (!hashSet2.isEmpty()) {
                        io6Var.p(new ArrayList(hashSet2));
                    }
                    if (!hashSet.isEmpty()) {
                        io6Var.n(new ArrayList(hashSet));
                    }
                }
            }
            this.b1 = jq5Var;
            return;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            obj.getClass();
            bk2 bk2Var = (bk2) obj;
            this.Z0 = bk2Var;
            io6 io6Var2 = this.f0;
            if (io6Var2 != null) {
                Bundle bundle = new Bundle();
                for (Map.Entry entry : bk2Var.a.entrySet()) {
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
                io6Var2.setParameters(bundle);
            }
        }
    }

    public final boolean c0(long j, long j2) {
        if (j2 >= j) {
            return false;
        }
        wo4 wo4Var = this.Y;
        return wo4Var == null || !Objects.equals(wo4Var.t, "audio/opus") || j - j2 > 80000;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x006b, code lost:
    
        if (r7 != 4) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0084, code lost:
    
        if (r2.g() != null) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00b9, code lost:
    
        if (r2.f(r1) == false) goto L54;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d0() {
        wo4 wo4Var;
        if (this.f0 != null || this.A0 || (wo4Var = this.X) == null) {
            return;
        }
        String str = wo4Var.t;
        boolean z = true;
        if (this.a0 == null && E0(wo4Var)) {
            this.A0 = false;
            v0();
            boolean equals = "audio/mp4a-latm".equals(str);
            si0 si0Var = this.S;
            if (equals || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
                si0Var.w = (byte) 32;
            } else {
                si0Var.w = (byte) 1;
            }
            this.A0 = true;
            return;
        }
        y0(this.a0);
        if (this.Z != null) {
            d7i.q(this.c0 == null);
            zr3 zr3Var = this.Z;
            gs4 h = zr3Var.h();
            HashSet hashSet = qu6.a;
            if (gs4.c && h != null) {
                int e = zr3Var.e();
                if (e == 1) {
                    yr3 g = zr3Var.g();
                    g.getClass();
                    throw d(g, this.X, false, g.a);
                }
            }
            if (h != null) {
                try {
                    this.c0 = new MediaCrypto(h.a, h.b);
                } catch (MediaCryptoException e2) {
                    throw d(e2, this.X, false, 6006);
                }
            }
        }
        try {
            zr3 zr3Var2 = this.Z;
            if (zr3Var2 != null && (zr3Var2.e() == 3 || this.Z.e() == 4)) {
                zr3 zr3Var3 = this.Z;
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
        } catch (no6 e3) {
            throw d(e3, wo4Var, false, 4001);
        }
    }

    public final void e0(MediaCrypto mediaCrypto, boolean z) {
        wo4 wo4Var = this.X;
        wo4Var.getClass();
        if (this.k0 == null) {
            try {
                List T = T(z);
                this.k0 = new ArrayDeque();
                ArrayList arrayList = (ArrayList) T;
                if (!arrayList.isEmpty()) {
                    this.k0.add((mo6) arrayList.get(0));
                }
                this.l0 = null;
            } catch (so6 e) {
                throw new no6(wo4Var, e, z, -49998);
            }
        }
        if (this.k0.isEmpty()) {
            throw new no6(wo4Var, null, z, -49999);
        }
        ArrayDeque arrayDeque = this.k0;
        arrayDeque.getClass();
        while (this.f0 == null) {
            mo6 mo6Var = (mo6) arrayDeque.peekFirst();
            mo6Var.getClass();
            if (!f0(wo4Var) || !C0(mo6Var)) {
                return;
            }
            try {
                b0(mo6Var, mediaCrypto);
            } catch (Exception e2) {
                dog.h("MediaCodecRenderer", "Failed to initialize decoder: " + mo6Var, e2);
                arrayDeque.removeFirst();
                no6 no6Var = new no6("Decoder init failed: " + mo6Var.a + ", " + wo4Var, e2, wo4Var.t, z, mo6Var, e2 instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) e2).getDiagnosticInfo() : null);
                g0(no6Var);
                no6 no6Var2 = this.l0;
                if (no6Var2 == null) {
                    this.l0 = no6Var;
                } else {
                    this.l0 = new no6(no6Var2.getMessage(), no6Var2.getCause(), no6Var2.a, no6Var2.b, no6Var2.c, no6Var2.d);
                }
                if (arrayDeque.isEmpty()) {
                    throw this.l0;
                }
            }
        }
        this.k0 = null;
    }

    public boolean f0(wo4 wo4Var) {
        return true;
    }

    public abstract void g0(Exception exc);

    @Override // ni0
    public final long h(long j, long j2) {
        return X(j, j2, this.u0);
    }

    public abstract void h0(long j, long j2, String str);

    public abstract void i0(bk2 bk2Var);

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
    public h93 k0(nf3 nf3Var) {
        wo4 wo4Var;
        int i;
        String str;
        Pair c;
        boolean z = true;
        this.O0 = true;
        wo4 wo4Var2 = (wo4) nf3Var.c;
        wo4Var2.getClass();
        String str2 = wo4Var2.t;
        if (str2 == null) {
            throw d(new IllegalArgumentException("Sample MIME type is null."), wo4Var2, false, 4005);
        }
        if (!str2.equals("video/av01") && !str2.equals("video/x-vnd.on2.vp9")) {
            if (str2.equals("video/dolby-vision")) {
                byte[] bArr = dk2.a;
                if (str2.equals("video/dolby-vision") && (c = dk2.c(wo4Var2)) != null) {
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
            wo4Var = wo4Var2;
            zr3 zr3Var = (zr3) nf3Var.b;
            sr2.D(this.a0, zr3Var);
            this.a0 = zr3Var;
            this.X = wo4Var;
            if (this.A0) {
                this.C0 = true;
                return null;
            }
            io6 io6Var = this.f0;
            if (io6Var == null) {
                this.k0 = null;
                d0();
                return null;
            }
            mo6 mo6Var = this.m0;
            mo6Var.getClass();
            wo4 wo4Var3 = this.g0;
            wo4Var3.getClass();
            zr3 zr3Var2 = this.Z;
            zr3 zr3Var3 = this.a0;
            if (zr3Var2 != zr3Var3) {
                if (zr3Var3 != null && zr3Var2 != null && zr3Var3.h() != null && zr3Var2.h() != null && gs4.class.equals(gs4.class) && zr3Var3.a().equals(zr3Var2.a())) {
                    UUID uuid = q61.f;
                    if (!uuid.equals(zr3Var2.a()) && !uuid.equals(zr3Var3.a())) {
                        if (!mo6Var.f) {
                            if (zr3Var3.e() != 2) {
                                if (zr3Var3.e() == 3 || zr3Var3.e() == 4) {
                                    String str3 = wo4Var.t;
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
                return new h93(mo6Var.a, wo4Var3, wo4Var, 0, 128);
            }
            boolean z2 = this.a0 != this.Z;
            h93 M = M(mo6Var, wo4Var3, wo4Var, Y().g);
            byte b = M.d;
            if (b != 0) {
                if (b == 1) {
                    G0(wo4Var);
                    this.g0 = wo4Var;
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
                    G0(wo4Var);
                    this.D0 = true;
                    this.E0 = (byte) 1;
                    byte b2 = this.n0;
                    if (b2 != 2 && (b2 != 1 || wo4Var.A != wo4Var3.A || wo4Var.B != wo4Var3.B)) {
                        z = false;
                    }
                    this.q0 = z;
                    this.g0 = wo4Var;
                    if (z2) {
                    }
                } else {
                    if (b != 3) {
                        fce.a();
                        return null;
                    }
                    G0(wo4Var);
                    this.g0 = wo4Var;
                    if (z2) {
                    }
                }
                return (b != 0 || (this.f0 == io6Var && this.G0 != 3)) ? M : new h93(mo6Var.a, wo4Var3, wo4Var, 0, i);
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
        if (!wo4Var2.w.isEmpty()) {
            vo4 a = wo4Var2.a();
            a.v = null;
            wo4Var = new wo4(a);
            zr3 zr3Var4 = (zr3) nf3Var.b;
            sr2.D(this.a0, zr3Var4);
            this.a0 = zr3Var4;
            this.X = wo4Var;
            if (this.A0) {
            }
        }
        wo4Var = wo4Var2;
        zr3 zr3Var42 = (zr3) nf3Var.b;
        sr2.D(this.a0, zr3Var42);
        this.a0 = zr3Var42;
        this.X = wo4Var;
        if (this.A0) {
        }
    }

    public abstract void l0(wo4 wo4Var, MediaFormat mediaFormat);

    public void n0(long j) {
        this.T0 = Math.max(j, this.T0);
        while (true) {
            ArrayDeque arrayDeque = this.U;
            if (arrayDeque.isEmpty() || j < ((oo6) arrayDeque.peek()).a) {
                return;
            }
            oo6 oo6Var = (oo6) arrayDeque.poll();
            oo6Var.getClass();
            z0(oo6Var);
            o0();
        }
    }

    @Override // ni0
    public void o() {
        this.X = null;
        z0(oo6.i);
        this.U.clear();
        if (!this.A0) {
            S();
        } else {
            this.A0 = false;
            v0();
        }
    }

    public abstract void o0();

    @Override // ni0
    public void q(long j, boolean z, boolean z2) {
        ArrayDeque arrayDeque = this.U;
        if (!arrayDeque.isEmpty()) {
            this.S0 = (oo6) arrayDeque.getLast();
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
            if (this.S0.d.v() > 0) {
                this.O0 = true;
            }
            this.S0.d.g();
            this.S0.g = false;
        }
    }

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

    public abstract boolean r0(long j, long j2, io6 io6Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, wo4 wo4Var);

    public final boolean s0(int i) {
        nf3 nf3Var = this.c;
        nf3Var.t();
        d93 d93Var = this.P;
        d93Var.clear();
        int A = A(nf3Var, d93Var, i | 4);
        if (A == -5) {
            k0(nf3Var);
            return true;
        }
        if (A != -4 || !d93Var.isEndOfStream()) {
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
            io6 io6Var = this.f0;
            if (io6Var != null) {
                io6Var.release();
                this.R0.b++;
                mo6 mo6Var = this.m0;
                mo6Var.getClass();
                j0(mo6Var.a);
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
        ByteBuffer byteBuffer = k40.a;
        qu7 qu7Var = this.V;
        qu7Var.a = byteBuffer;
        qu7Var.c = 0;
        qu7Var.b = 2;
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
    @Override // ni0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void y(wo4[] wo4VarArr, long j, long j2, c17 c17Var) {
        long j3 = this.L;
        ss9 ss9Var = this.r;
        ss9Var.getClass();
        int a = ss9Var.a();
        if (this.S0.c == -9223372036854775807L) {
            z0(new oo6(-9223372036854775807L, j, j2, j3, a));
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
            z0(new oo6(-9223372036854775807L, j, j2, j3, a));
            if (this.S0.c != -9223372036854775807L) {
                o0();
                return;
            }
            return;
        }
        arrayDeque.add(new oo6(this.K0, j, j2, j3, a));
    }

    public final void y0(zr3 zr3Var) {
        sr2.D(this.Z, zr3Var);
        this.Z = zr3Var;
    }

    @Override // ni0
    public final void z() {
        Y().e = this.L;
    }

    public final void z0(oo6 oo6Var) {
        this.S0 = oo6Var;
        long j = oo6Var.c;
        if (j != -9223372036854775807L) {
            this.U0 = true;
            m0(j);
        }
    }

    public void m0(long j) {
    }

    public void p0(d93 d93Var) {
    }
}
