// default package

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class owb extends ng0 {
    public final ex9 i;

    public owb(ex9 ex9Var) {
        this.i = ex9Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00af  */
    @Override // w30
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(ByteBuffer byteBuffer) {
        float f;
        wsc wscVar;
        float f2;
        float f3;
        float[] fArr;
        int i;
        int remaining = byteBuffer.remaining();
        if (remaining == 0) {
            return;
        }
        ex9 ex9Var = this.i;
        String str = spc.a;
        ByteBuffer order = byteBuffer.asReadOnlyBuffer().order(byteBuffer.order());
        u59 u59Var = ((ctc) ex9Var.f).M;
        float f4 = 0.0f;
        int i2 = 0;
        if (u59Var != null && order != w30.a) {
            int i3 = u59Var.e;
            int i4 = i3 == 4 ? 4 : i3 == 2 ? 2 : 0;
            if (u59Var.f != null && i4 != 0) {
                ByteBuffer order2 = order.duplicate().order(ByteOrder.LITTLE_ENDIAN);
                int remaining2 = order2.remaining() / (u59Var.d * i4);
                int position = order2.position();
                u59Var.a.lock();
                try {
                    if (u59Var.b > 0) {
                        for (int i5 = 0; i5 < remaining2; i5++) {
                            float f5 = 0.0f;
                            int i6 = 0;
                            while (true) {
                                i = u59Var.d;
                                if (i6 >= i) {
                                    break;
                                }
                                f5 += i4 == 2 ? order2.getShort(position) / 32768.0f : order2.getFloat(position);
                                position += i4;
                                i6++;
                            }
                            u59Var.a(f5 / i);
                        }
                        f = 32768.0f;
                        ctc ctcVar = (ctc) ex9Var.f;
                        wscVar = ctcVar.L;
                        if (wscVar != null) {
                            if (order == w30.a || !ctcVar.J) {
                                ctcVar.d0.postDelayed(new hsc(ex9Var, (byte) 4), 80L);
                            } else if (wscVar.u()) {
                                int limit = order.limit();
                                if (limit > 8192) {
                                    ((ctc) ex9Var.f).d0.removeCallbacksAndMessages(null);
                                    ((ctc) ex9Var.f).L.D(false, null);
                                } else {
                                    ((ByteBuffer) ex9Var.e).put(order);
                                    int i7 = ex9Var.a + limit;
                                    ex9Var.a = i7;
                                    if (i7 >= 1024) {
                                        ((ByteBuffer) ex9Var.e).position(0);
                                        for (int i8 = 0; i8 < 1024; i8++) {
                                            ((float[]) ex9Var.d)[i8] = ((ByteBuffer) ex9Var.e).getShort() / f;
                                        }
                                        ((ByteBuffer) ex9Var.e).rewind();
                                        ex9Var.a = 0;
                                        at4 at4Var = (at4) ex9Var.c;
                                        float[] fArr2 = (float[]) ex9Var.d;
                                        if (fArr2.length != 1024) {
                                            f2 = 0.0f;
                                            f3 = 1.0f;
                                        } else {
                                            for (int i9 = 0; i9 < 1024; i9++) {
                                                at4Var.a[i9] = fArr2[at4Var.f[i9]];
                                                at4Var.b[i9] = 0.0f;
                                            }
                                            int i10 = 1;
                                            while (i10 < at4Var.a.length) {
                                                float f6 = at4Var.h[i10];
                                                float f7 = at4Var.g[i10];
                                                float f8 = f4;
                                                int i11 = i2;
                                                float f9 = 1.0f;
                                                while (i11 < i10) {
                                                    float f10 = f4;
                                                    int i12 = i11;
                                                    while (true) {
                                                        float[] fArr3 = at4Var.a;
                                                        if (i12 < fArr3.length) {
                                                            int i13 = i12 + i10;
                                                            float f11 = fArr3[i13];
                                                            float[] fArr4 = at4Var.b;
                                                            float f12 = fArr4[i13];
                                                            float f13 = (f9 * f11) - (f8 * f12);
                                                            float f14 = (f11 * f8) + (f12 * f9);
                                                            fArr3[i13] = fArr3[i12] - f13;
                                                            fArr4[i13] = fArr4[i12] - f14;
                                                            fArr3[i12] = fArr3[i12] + f13;
                                                            fArr4[i12] = fArr4[i12] + f14;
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
                                                i2 = 0;
                                            }
                                            f2 = f4;
                                            f3 = 1.0f;
                                            int i14 = 0;
                                            while (true) {
                                                fArr = at4Var.c;
                                                if (i14 >= fArr.length) {
                                                    break;
                                                }
                                                float f16 = at4Var.a[i14];
                                                float f17 = at4Var.b[i14];
                                                fArr[i14] = (float) Math.sqrt((f17 * f17) + (f16 * f16));
                                                i14++;
                                            }
                                            if (at4Var.e == 1) {
                                                int length = fArr.length / at4Var.d.length;
                                                for (int i15 = 0; i15 < at4Var.d.length; i15++) {
                                                    float f18 = f2;
                                                    int i16 = 0;
                                                    while (i16 < length) {
                                                        int i17 = (i15 * length) + i16;
                                                        float[] fArr5 = at4Var.c;
                                                        if (i17 < fArr5.length) {
                                                            f18 += fArr5[i17];
                                                            i16++;
                                                        }
                                                    }
                                                    at4Var.d[i15] = f18 / (i16 + 1);
                                                }
                                            }
                                        }
                                        float f19 = f2;
                                        for (int i18 = 0; i18 < 1024; i18++) {
                                            at4 at4Var2 = (at4) ex9Var.c;
                                            float f20 = at4Var2.a[i18];
                                            float f21 = at4Var2.b[i18];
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
                                                int i20 = xw7.z2 * i19;
                                                at4 at4Var3 = (at4) ex9Var.c;
                                                float f22 = at4Var3.a[i20];
                                                float f23 = at4Var3.b[i20];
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
                                        if (System.currentTimeMillis() - ex9Var.b >= 64) {
                                            ex9Var.b = System.currentTimeMillis();
                                            ((ctc) ex9Var.f).d0.postDelayed(new pfc(ex9Var, fArr6, (byte) 29), 130L);
                                        }
                                    }
                                }
                            }
                        }
                        l(remaining).put(byteBuffer).flip();
                    }
                    u59Var.g += remaining2;
                    u59Var.k = 0;
                    u59Var.l = 0;
                    u59Var.m = 0.0d;
                    u59Var.a.unlock();
                } finally {
                    u59Var.a.unlock();
                }
            }
        }
        f = 32768.0f;
        ctc ctcVar2 = (ctc) ex9Var.f;
        wscVar = ctcVar2.L;
        if (wscVar != null) {
        }
        l(remaining).put(byteBuffer).flip();
    }

    @Override // ng0
    public final void i() {
        m();
    }

    @Override // ng0
    public final void j() {
        m();
    }

    @Override // ng0
    public final void k() {
        m();
    }

    public final void m() {
        if (isActive()) {
            s30 s30Var = this.b;
            int i = s30Var.a;
            int i2 = s30Var.b;
            int i3 = s30Var.c;
            u59 u59Var = ((ctc) this.i.f).M;
            if (u59Var != null) {
                ReentrantLock reentrantLock = u59Var.a;
                reentrantLock.lock();
                try {
                    t59 t59Var = u59Var.f;
                    if (t59Var == null || u59Var.c != i) {
                        u59Var.f = new t59(i / 512.0d);
                    } else {
                        t59Var.b = 0;
                        t59Var.i = 0;
                        t59Var.j = false;
                        t59Var.p = 0.0f;
                        t59Var.o = 0.0f;
                        t59Var.q = false;
                        t59Var.w = 0;
                        t59Var.x = null;
                        t59Var.z = Double.NEGATIVE_INFINITY;
                    }
                    u59Var.c = i;
                    u59Var.d = Math.max(1, i2);
                    u59Var.e = i3;
                    u59Var.g = 0L;
                    u59Var.k = 0;
                    u59Var.l = 0;
                    u59Var.m = 0.0d;
                    u59Var.i = Double.NaN;
                    int i4 = u59Var.h + 1;
                    u59Var.h = i4;
                    bm.g3(new cm7(u59Var, i4, (byte) 13));
                } finally {
                    reentrantLock.unlock();
                }
            }
        }
    }

    @Override // ng0
    public final s30 h(s30 s30Var) {
        return s30Var;
    }
}
