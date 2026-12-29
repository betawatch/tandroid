// default package

import android.util.SparseArray;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class bk1 extends dh0 {
    public final /* synthetic */ byte i;
    public final Object j;

    public bk1() {
        this.i = (byte) 0;
        this.j = new SparseArray();
    }

    @Override // dh0
    public final m40 a(m40 m40Var) {
        switch (this.i) {
            case 0:
                boolean a = dug.a(m40Var);
                int i = m40Var.b;
                if (!a) {
                    throw new p40(m40Var);
                }
                ck1 ck1Var = (ck1) ((SparseArray) this.j).get(i);
                if (ck1Var != null) {
                    return ck1Var.e ? m40.e : new m40(m40Var.a, ck1Var.b, m40Var.c);
                }
                throw new p40(sh4.p(i, "No mixing matrix set for input channel count=", ". Please call putChannelMixingMatrix() with the appropriate matrix."), m40Var);
            default:
                return m40Var;
        }
    }

    @Override // dh0
    public final void b() {
        switch (this.i) {
            case 1:
                m();
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00b0  */
    @Override // q40
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(ByteBuffer byteBuffer) {
        float f;
        sff sffVar;
        float f2;
        float f3;
        switch (this.i) {
            case 0:
                ck1 ck1Var = (ck1) ((SparseArray) this.j).get(this.b.b);
                ck1Var.getClass();
                int remaining = byteBuffer.remaining() / this.b.d;
                ByteBuffer l = l(this.c.d * remaining);
                dug.c(byteBuffer, this.b, l, this.c, ck1Var, remaining, false);
                l.flip();
                return;
            default:
                int remaining2 = byteBuffer.remaining();
                if (remaining2 != 0) {
                    cw9 cw9Var = (cw9) this.j;
                    String str = lbf.a;
                    ByteBuffer order = byteBuffer.asReadOnlyBuffer().order(byteBuffer.order());
                    d59 d59Var = ((yff) cw9Var.f).P;
                    float f4 = 0.0f;
                    int i = 0;
                    if (d59Var != null && order != q40.a) {
                        int i2 = d59Var.e;
                        int i3 = i2 != 4 ? i2 == 2 ? 2 : 0 : 4;
                        if (d59Var.f != null && i3 != 0) {
                            ByteBuffer order2 = order.duplicate().order(ByteOrder.LITTLE_ENDIAN);
                            int remaining3 = order2.remaining() / (d59Var.d * i3);
                            int position = order2.position();
                            d59Var.a.lock();
                            try {
                                if (d59Var.b > 0) {
                                    for (int i4 = 0; i4 < remaining3; i4++) {
                                        float f5 = 0.0f;
                                        int i5 = 0;
                                        while (true) {
                                            int i6 = d59Var.d;
                                            if (i5 < i6) {
                                                f5 += i3 == 2 ? order2.getShort(position) / 32768.0f : order2.getFloat(position);
                                                position += i3;
                                                i5++;
                                            } else {
                                                d59Var.a(f5 / i6);
                                            }
                                        }
                                    }
                                    f = 32768.0f;
                                    yff yffVar = (yff) cw9Var.f;
                                    sffVar = yffVar.O;
                                    if (sffVar != null) {
                                        if (order == q40.a || !yffVar.M) {
                                            yffVar.g0.postDelayed(new axe(cw9Var, (byte) 29), 80L);
                                        } else if (sffVar.T()) {
                                            int limit = order.limit();
                                            if (limit > 8192) {
                                                ((yff) cw9Var.f).g0.removeCallbacksAndMessages(null);
                                                ((yff) cw9Var.f).O.M0(false, null);
                                            } else {
                                                ((ByteBuffer) cw9Var.e).put(order);
                                                int i7 = cw9Var.a + limit;
                                                cw9Var.a = i7;
                                                if (i7 >= 1024) {
                                                    ((ByteBuffer) cw9Var.e).position(0);
                                                    for (int i8 = 0; i8 < 1024; i8++) {
                                                        ((float[]) cw9Var.d)[i8] = ((ByteBuffer) cw9Var.e).getShort() / f;
                                                    }
                                                    ((ByteBuffer) cw9Var.e).rewind();
                                                    cw9Var.a = 0;
                                                    wt4 wt4Var = (wt4) cw9Var.c;
                                                    float[] fArr = (float[]) cw9Var.d;
                                                    if (fArr.length != 1024) {
                                                        f2 = 0.0f;
                                                        f3 = 1.0f;
                                                    } else {
                                                        for (int i9 = 0; i9 < 1024; i9++) {
                                                            wt4Var.a[i9] = fArr[wt4Var.f[i9]];
                                                            wt4Var.b[i9] = 0.0f;
                                                        }
                                                        int i10 = 1;
                                                        while (i10 < wt4Var.a.length) {
                                                            float f6 = wt4Var.h[i10];
                                                            float f7 = wt4Var.g[i10];
                                                            float f8 = f4;
                                                            int i11 = i;
                                                            float f9 = 1.0f;
                                                            while (i11 < i10) {
                                                                float f10 = f4;
                                                                int i12 = i11;
                                                                while (true) {
                                                                    float[] fArr2 = wt4Var.a;
                                                                    if (i12 < fArr2.length) {
                                                                        int i13 = i12 + i10;
                                                                        float f11 = fArr2[i13];
                                                                        float[] fArr3 = wt4Var.b;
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
                                                            float[] fArr4 = wt4Var.c;
                                                            if (i14 < fArr4.length) {
                                                                float f16 = wt4Var.a[i14];
                                                                float f17 = wt4Var.b[i14];
                                                                fArr4[i14] = (float) Math.sqrt((f17 * f17) + (f16 * f16));
                                                                i14++;
                                                            } else if (wt4Var.e == 1) {
                                                                int length = fArr4.length / wt4Var.d.length;
                                                                for (int i15 = 0; i15 < wt4Var.d.length; i15++) {
                                                                    float f18 = f2;
                                                                    int i16 = 0;
                                                                    while (i16 < length) {
                                                                        int i17 = (i15 * length) + i16;
                                                                        float[] fArr5 = wt4Var.c;
                                                                        if (i17 < fArr5.length) {
                                                                            f18 += fArr5[i17];
                                                                            i16++;
                                                                        }
                                                                    }
                                                                    wt4Var.d[i15] = f18 / (i16 + 1);
                                                                }
                                                            }
                                                        }
                                                    }
                                                    float f19 = f2;
                                                    for (int i18 = 0; i18 < 1024; i18++) {
                                                        wt4 wt4Var2 = (wt4) cw9Var.c;
                                                        float f20 = wt4Var2.a[i18];
                                                        float f21 = wt4Var2.b[i18];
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
                                                            int i20 = ex7.z2 * i19;
                                                            wt4 wt4Var3 = (wt4) cw9Var.c;
                                                            float f22 = wt4Var3.a[i20];
                                                            float f23 = wt4Var3.b[i20];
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
                                                    if (System.currentTimeMillis() - cw9Var.b >= 64) {
                                                        cw9Var.b = System.currentTimeMillis();
                                                        ((yff) cw9Var.f).g0.postDelayed(new jaf(cw9Var, fArr6, (byte) 17), 130L);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    l(remaining2).put(byteBuffer).flip();
                                    return;
                                }
                                d59Var.g += remaining3;
                                d59Var.k = 0;
                                d59Var.l = 0;
                                d59Var.m = 0.0d;
                                d59Var.a.unlock();
                            } finally {
                                d59Var.a.unlock();
                            }
                        }
                    }
                    f = 32768.0f;
                    yff yffVar2 = (yff) cw9Var.f;
                    sffVar = yffVar2.O;
                    if (sffVar != null) {
                    }
                    l(remaining2).put(byteBuffer).flip();
                    return;
                }
                return;
        }
    }

    @Override // dh0
    public final void j() {
        switch (this.i) {
            case 1:
                m();
                break;
        }
    }

    @Override // dh0
    public final void k() {
        switch (this.i) {
            case 1:
                m();
                break;
        }
    }

    public final void m() {
        if (isActive()) {
            cw9 cw9Var = (cw9) this.j;
            m40 m40Var = this.b;
            int i = m40Var.a;
            int i2 = m40Var.b;
            int i3 = m40Var.c;
            d59 d59Var = ((yff) cw9Var.f).P;
            if (d59Var != null) {
                ReentrantLock reentrantLock = d59Var.a;
                reentrantLock.lock();
                try {
                    c59 c59Var = d59Var.f;
                    if (c59Var == null || d59Var.c != i) {
                        d59Var.f = new c59(i / 512.0d);
                    } else {
                        c59Var.b = 0;
                        c59Var.i = 0;
                        c59Var.j = false;
                        c59Var.p = 0.0f;
                        c59Var.o = 0.0f;
                        c59Var.q = false;
                        c59Var.w = 0;
                        c59Var.x = null;
                        c59Var.z = Double.NEGATIVE_INFINITY;
                    }
                    d59Var.c = i;
                    d59Var.d = Math.max(1, i2);
                    d59Var.e = i3;
                    d59Var.g = 0L;
                    d59Var.k = 0;
                    d59Var.l = 0;
                    d59Var.m = 0.0d;
                    d59Var.i = Double.NaN;
                    int i4 = d59Var.h + 1;
                    d59Var.h = i4;
                    nm.h3(new yl7((Object) d59Var, i4, (byte) 13));
                } finally {
                    reentrantLock.unlock();
                }
            }
        }
    }

    public bk1(cw9 cw9Var) {
        this.i = (byte) 1;
        this.j = cw9Var;
    }
}
