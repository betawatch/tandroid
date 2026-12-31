// default package

import android.util.SparseArray;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class kj1 extends xg0 {
    public final /* synthetic */ byte i;
    public final Object j;

    public kj1() {
        this.i = (byte) 0;
        this.j = new SparseArray();
    }

    @Override // xg0
    public final h40 a(h40 h40Var) {
        switch (this.i) {
            case 0:
                boolean a = s1h.a(h40Var);
                int i = h40Var.b;
                if (!a) {
                    throw new k40(h40Var);
                }
                lj1 lj1Var = (lj1) ((SparseArray) this.j).get(i);
                if (lj1Var != null) {
                    return lj1Var.e ? h40.e : new h40(h40Var.a, lj1Var.b, h40Var.c);
                }
                throw new k40(of4.q(i, "No mixing matrix set for input channel count=", ". Please call putChannelMixingMatrix() with the appropriate matrix."), h40Var);
            default:
                return h40Var;
        }
    }

    @Override // xg0
    public final void b() {
        switch (this.i) {
            case 1:
                m();
                break;
        }
    }

    @Override // xg0
    public final void c() {
        switch (this.i) {
            case 1:
                m();
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00b0  */
    @Override // l40
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(ByteBuffer byteBuffer) {
        float f;
        vnf vnfVar;
        float f2;
        float f3;
        switch (this.i) {
            case 0:
                lj1 lj1Var = (lj1) ((SparseArray) this.j).get(this.b.b);
                lj1Var.getClass();
                int remaining = byteBuffer.remaining() / this.b.d;
                ByteBuffer l = l(this.c.d * remaining);
                s1h.c(byteBuffer, this.b, l, this.c, lj1Var, remaining, false);
                l.flip();
                return;
            default:
                int remaining2 = byteBuffer.remaining();
                if (remaining2 != 0) {
                    dq9 dq9Var = (dq9) this.j;
                    String str = pjf.a;
                    ByteBuffer order = byteBuffer.asReadOnlyBuffer().order(byteBuffer.order());
                    xz8 xz8Var = ((bof) dq9Var.f).P;
                    float f4 = 0.0f;
                    int i = 0;
                    if (xz8Var != null && order != l40.a) {
                        int i2 = xz8Var.e;
                        int i3 = i2 != 4 ? i2 == 2 ? 2 : 0 : 4;
                        if (xz8Var.f != null && i3 != 0) {
                            ByteBuffer order2 = order.duplicate().order(ByteOrder.LITTLE_ENDIAN);
                            int remaining3 = order2.remaining() / (xz8Var.d * i3);
                            int position = order2.position();
                            xz8Var.a.lock();
                            try {
                                if (xz8Var.b > 0) {
                                    for (int i4 = 0; i4 < remaining3; i4++) {
                                        float f5 = 0.0f;
                                        int i5 = 0;
                                        while (true) {
                                            int i6 = xz8Var.d;
                                            if (i5 < i6) {
                                                f5 += i3 == 2 ? order2.getShort(position) / 32768.0f : order2.getFloat(position);
                                                position += i3;
                                                i5++;
                                            } else {
                                                xz8Var.a(f5 / i6);
                                            }
                                        }
                                    }
                                    f = 32768.0f;
                                    bof bofVar = (bof) dq9Var.f;
                                    vnfVar = bofVar.O;
                                    if (vnfVar != null) {
                                        if (order == l40.a || !bofVar.M) {
                                            bofVar.g0.postDelayed(new u8f(dq9Var, (byte) 26), 80L);
                                        } else if (vnfVar.T()) {
                                            int limit = order.limit();
                                            if (limit > 8192) {
                                                ((bof) dq9Var.f).g0.removeCallbacksAndMessages(null);
                                                ((bof) dq9Var.f).O.t0(false, null);
                                            } else {
                                                ((ByteBuffer) dq9Var.e).put(order);
                                                int i7 = dq9Var.a + limit;
                                                dq9Var.a = i7;
                                                if (i7 >= 1024) {
                                                    ((ByteBuffer) dq9Var.e).position(0);
                                                    for (int i8 = 0; i8 < 1024; i8++) {
                                                        ((float[]) dq9Var.d)[i8] = ((ByteBuffer) dq9Var.e).getShort() / f;
                                                    }
                                                    ((ByteBuffer) dq9Var.e).rewind();
                                                    dq9Var.a = 0;
                                                    ir4 ir4Var = (ir4) dq9Var.c;
                                                    float[] fArr = (float[]) dq9Var.d;
                                                    if (fArr.length != 1024) {
                                                        f2 = 0.0f;
                                                        f3 = 1.0f;
                                                    } else {
                                                        for (int i9 = 0; i9 < 1024; i9++) {
                                                            ir4Var.a[i9] = fArr[ir4Var.f[i9]];
                                                            ir4Var.b[i9] = 0.0f;
                                                        }
                                                        int i10 = 1;
                                                        while (i10 < ir4Var.a.length) {
                                                            float f6 = ir4Var.h[i10];
                                                            float f7 = ir4Var.g[i10];
                                                            float f8 = f4;
                                                            int i11 = i;
                                                            float f9 = 1.0f;
                                                            while (i11 < i10) {
                                                                float f10 = f4;
                                                                int i12 = i11;
                                                                while (true) {
                                                                    float[] fArr2 = ir4Var.a;
                                                                    if (i12 < fArr2.length) {
                                                                        int i13 = i12 + i10;
                                                                        float f11 = fArr2[i13];
                                                                        float[] fArr3 = ir4Var.b;
                                                                        float f12 = fArr3[i13];
                                                                        float f13 = (f9 * f11) - (f8 * f12);
                                                                        float f14 = (f11 * f8) + (f12 * f9);
                                                                        fArr2[i13] = fArr2[i12] - f13;
                                                                        fArr3[i13] = fArr3[i12] - f14;
                                                                        fArr2[i12] = fArr2[i12] + f13;
                                                                        fArr3[i12] = fArr3[i12] + f14;
                                                                        i12 += i10 << 1;
                                                                    }
                                                                }
                                                                float f15 = (f9 * f6) - (f8 * f7);
                                                                f8 = (f8 * f6) + (f9 * f7);
                                                                i11++;
                                                                f9 = f15;
                                                                f4 = f10;
                                                            }
                                                            i10 <<= 1;
                                                            i = 0;
                                                        }
                                                        f2 = f4;
                                                        f3 = 1.0f;
                                                        int i14 = 0;
                                                        while (true) {
                                                            float[] fArr4 = ir4Var.c;
                                                            if (i14 < fArr4.length) {
                                                                float f16 = ir4Var.a[i14];
                                                                float f17 = ir4Var.b[i14];
                                                                fArr4[i14] = (float) Math.sqrt((f17 * f17) + (f16 * f16));
                                                                i14++;
                                                            } else if (ir4Var.e == 1) {
                                                                int length = fArr4.length / ir4Var.d.length;
                                                                for (int i15 = 0; i15 < ir4Var.d.length; i15++) {
                                                                    float f18 = f2;
                                                                    int i16 = 0;
                                                                    while (i16 < length) {
                                                                        int i17 = (i15 * length) + i16;
                                                                        float[] fArr5 = ir4Var.c;
                                                                        if (i17 < fArr5.length) {
                                                                            f18 += fArr5[i17];
                                                                            i16++;
                                                                        }
                                                                    }
                                                                    ir4Var.d[i15] = f18 / (i16 + 1);
                                                                }
                                                            }
                                                        }
                                                    }
                                                    float f19 = f2;
                                                    for (int i18 = 0; i18 < 1024; i18++) {
                                                        ir4 ir4Var2 = (ir4) dq9Var.c;
                                                        float f20 = ir4Var2.a[i18];
                                                        float f21 = ir4Var2.b[i18];
                                                        float sqrt = ((float) Math.sqrt((f21 * f21) + (f20 * f20))) / 30.0f;
                                                        if (sqrt > f3) {
                                                            sqrt = f3;
                                                        } else if (sqrt < f2) {
                                                            sqrt = f2;
                                                        }
                                                        f19 += sqrt * sqrt;
                                                    }
                                                    float sqrt2 = (float) Math.sqrt(f19 / 1024.0f);
                                                    float[] fArr6 = new float[7];
                                                    fArr6[6] = sqrt2;
                                                    int i19 = 0;
                                                    if (sqrt2 < 0.4f) {
                                                        while (i19 < 7) {
                                                            fArr6[i19] = f2;
                                                            i19++;
                                                        }
                                                    } else {
                                                        while (i19 < 6) {
                                                            int i20 = ws7.z2 * i19;
                                                            ir4 ir4Var3 = (ir4) dq9Var.c;
                                                            float f22 = ir4Var3.a[i20];
                                                            float f23 = ir4Var3.b[i20];
                                                            float sqrt3 = (float) (Math.sqrt((f23 * f23) + (f22 * f22)) / 30.0d);
                                                            fArr6[i19] = sqrt3;
                                                            if (sqrt3 > f3) {
                                                                fArr6[i19] = f3;
                                                            } else if (sqrt3 < f2) {
                                                                fArr6[i19] = f2;
                                                            }
                                                            i19++;
                                                        }
                                                    }
                                                    if (System.currentTimeMillis() - dq9Var.b >= 64) {
                                                        dq9Var.b = System.currentTimeMillis();
                                                        ((bof) dq9Var.f).g0.postDelayed(new nif(dq9Var, fArr6, (byte) 17), 130L);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    l(remaining2).put(byteBuffer).flip();
                                    return;
                                }
                                xz8Var.g += remaining3;
                                xz8Var.k = 0;
                                xz8Var.l = 0;
                                xz8Var.m = 0.0d;
                                xz8Var.a.unlock();
                            } finally {
                                xz8Var.a.unlock();
                            }
                        }
                    }
                    f = 32768.0f;
                    bof bofVar2 = (bof) dq9Var.f;
                    vnfVar = bofVar2.O;
                    if (vnfVar != null) {
                    }
                    l(remaining2).put(byteBuffer).flip();
                    return;
                }
                return;
        }
    }

    @Override // xg0
    public final void k() {
        switch (this.i) {
            case 1:
                m();
                break;
        }
    }

    public final void m() {
        if (isActive()) {
            dq9 dq9Var = (dq9) this.j;
            h40 h40Var = this.b;
            int i = h40Var.a;
            int i2 = h40Var.b;
            int i3 = h40Var.c;
            xz8 xz8Var = ((bof) dq9Var.f).P;
            if (xz8Var != null) {
                ReentrantLock reentrantLock = xz8Var.a;
                reentrantLock.lock();
                try {
                    wz8 wz8Var = xz8Var.f;
                    if (wz8Var == null || xz8Var.c != i) {
                        xz8Var.f = new wz8(i / 512.0d);
                    } else {
                        wz8Var.b = 0;
                        wz8Var.i = 0;
                        wz8Var.j = false;
                        wz8Var.p = 0.0f;
                        wz8Var.o = 0.0f;
                        wz8Var.q = false;
                        wz8Var.w = 0;
                        wz8Var.x = null;
                        wz8Var.z = Double.NEGATIVE_INFINITY;
                    }
                    xz8Var.c = i;
                    xz8Var.d = Math.max(1, i2);
                    xz8Var.e = i3;
                    xz8Var.g = 0L;
                    xz8Var.k = 0;
                    xz8Var.l = 0;
                    xz8Var.m = 0.0d;
                    xz8Var.i = Double.NaN;
                    int i4 = xz8Var.h + 1;
                    xz8Var.h = i4;
                    pm.h3(new uh7((Object) xz8Var, i4, (byte) 13));
                } finally {
                    reentrantLock.unlock();
                }
            }
        }
    }

    public kj1(dq9 dq9Var) {
        this.i = (byte) 1;
        this.j = dq9Var;
    }
}
