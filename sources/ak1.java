// default package

import android.util.SparseArray;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ak1 extends dh0 {
    public final /* synthetic */ byte i;
    public final Object j;

    public ak1() {
        this.i = (byte) 0;
        this.j = new SparseArray();
    }

    @Override // dh0
    public final m40 a(m40 m40Var) {
        switch (this.i) {
            case 0:
                boolean a = jqg.a(m40Var);
                int i = m40Var.b;
                if (!a) {
                    throw new p40(m40Var);
                }
                bk1 bk1Var = (bk1) ((SparseArray) this.j).get(i);
                if (bk1Var != null) {
                    return bk1Var.e ? m40.e : new m40(m40Var.a, bk1Var.b, m40Var.c);
                }
                throw new p40(rh4.p(i, "No mixing matrix set for input channel count=", ". Please call putChannelMixingMatrix() with the appropriate matrix."), m40Var);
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
        wbf wbfVar;
        float f2;
        float f3;
        switch (this.i) {
            case 0:
                bk1 bk1Var = (bk1) ((SparseArray) this.j).get(this.b.b);
                bk1Var.getClass();
                int remaining = byteBuffer.remaining() / this.b.d;
                ByteBuffer l = l(this.c.d * remaining);
                jqg.c(byteBuffer, this.b, l, this.c, bk1Var, remaining, false);
                l.flip();
                return;
            default:
                int remaining2 = byteBuffer.remaining();
                if (remaining2 != 0) {
                    iu9 iu9Var = (iu9) this.j;
                    String str = t7f.a;
                    ByteBuffer order = byteBuffer.asReadOnlyBuffer().order(byteBuffer.order());
                    l39 l39Var = ((ccf) iu9Var.f).P;
                    float f4 = 0.0f;
                    int i = 0;
                    if (l39Var != null && order != q40.a) {
                        int i2 = l39Var.e;
                        int i3 = i2 != 4 ? i2 == 2 ? 2 : 0 : 4;
                        if (l39Var.f != null && i3 != 0) {
                            ByteBuffer order2 = order.duplicate().order(ByteOrder.LITTLE_ENDIAN);
                            int remaining3 = order2.remaining() / (l39Var.d * i3);
                            int position = order2.position();
                            l39Var.a.lock();
                            try {
                                if (l39Var.b > 0) {
                                    for (int i4 = 0; i4 < remaining3; i4++) {
                                        float f5 = 0.0f;
                                        int i5 = 0;
                                        while (true) {
                                            int i6 = l39Var.d;
                                            if (i5 < i6) {
                                                f5 += i3 == 2 ? order2.getShort(position) / 32768.0f : order2.getFloat(position);
                                                position += i3;
                                                i5++;
                                            } else {
                                                l39Var.a(f5 / i6);
                                            }
                                        }
                                    }
                                    f = 32768.0f;
                                    ccf ccfVar = (ccf) iu9Var.f;
                                    wbfVar = ccfVar.O;
                                    if (wbfVar != null) {
                                        if (order == q40.a || !ccfVar.M) {
                                            ccfVar.g0.postDelayed(new dwe(iu9Var, (byte) 22), 80L);
                                        } else if (wbfVar.U()) {
                                            int limit = order.limit();
                                            if (limit > 8192) {
                                                ((ccf) iu9Var.f).g0.removeCallbacksAndMessages(null);
                                                ((ccf) iu9Var.f).O.M0(false, null);
                                            } else {
                                                ((ByteBuffer) iu9Var.e).put(order);
                                                int i7 = iu9Var.a + limit;
                                                iu9Var.a = i7;
                                                if (i7 >= 1024) {
                                                    ((ByteBuffer) iu9Var.e).position(0);
                                                    for (int i8 = 0; i8 < 1024; i8++) {
                                                        ((float[]) iu9Var.d)[i8] = ((ByteBuffer) iu9Var.e).getShort() / f;
                                                    }
                                                    ((ByteBuffer) iu9Var.e).rewind();
                                                    iu9Var.a = 0;
                                                    vt4 vt4Var = (vt4) iu9Var.c;
                                                    float[] fArr = (float[]) iu9Var.d;
                                                    if (fArr.length != 1024) {
                                                        f2 = 0.0f;
                                                        f3 = 1.0f;
                                                    } else {
                                                        for (int i9 = 0; i9 < 1024; i9++) {
                                                            vt4Var.a[i9] = fArr[vt4Var.f[i9]];
                                                            vt4Var.b[i9] = 0.0f;
                                                        }
                                                        int i10 = 1;
                                                        while (i10 < vt4Var.a.length) {
                                                            float f6 = vt4Var.h[i10];
                                                            float f7 = vt4Var.g[i10];
                                                            float f8 = f4;
                                                            int i11 = i;
                                                            float f9 = 1.0f;
                                                            while (i11 < i10) {
                                                                float f10 = f4;
                                                                int i12 = i11;
                                                                while (true) {
                                                                    float[] fArr2 = vt4Var.a;
                                                                    if (i12 < fArr2.length) {
                                                                        int i13 = i12 + i10;
                                                                        float f11 = fArr2[i13];
                                                                        float[] fArr3 = vt4Var.b;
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
                                                            float[] fArr4 = vt4Var.c;
                                                            if (i14 < fArr4.length) {
                                                                float f16 = vt4Var.a[i14];
                                                                float f17 = vt4Var.b[i14];
                                                                fArr4[i14] = (float) Math.sqrt((f17 * f17) + (f16 * f16));
                                                                i14++;
                                                            } else if (vt4Var.e == 1) {
                                                                int length = fArr4.length / vt4Var.d.length;
                                                                for (int i15 = 0; i15 < vt4Var.d.length; i15++) {
                                                                    float f18 = f2;
                                                                    int i16 = 0;
                                                                    while (i16 < length) {
                                                                        int i17 = (i15 * length) + i16;
                                                                        float[] fArr5 = vt4Var.c;
                                                                        if (i17 < fArr5.length) {
                                                                            f18 += fArr5[i17];
                                                                            i16++;
                                                                        }
                                                                    }
                                                                    vt4Var.d[i15] = f18 / (i16 + 1);
                                                                }
                                                            }
                                                        }
                                                    }
                                                    float f19 = f2;
                                                    for (int i18 = 0; i18 < 1024; i18++) {
                                                        vt4 vt4Var2 = (vt4) iu9Var.c;
                                                        float f20 = vt4Var2.a[i18];
                                                        float f21 = vt4Var2.b[i18];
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
                                                            int i20 = yv7.z2 * i19;
                                                            vt4 vt4Var3 = (vt4) iu9Var.c;
                                                            float f22 = vt4Var3.a[i20];
                                                            float f23 = vt4Var3.b[i20];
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
                                                    if (System.currentTimeMillis() - iu9Var.b >= 64) {
                                                        iu9Var.b = System.currentTimeMillis();
                                                        ((ccf) iu9Var.f).g0.postDelayed(new g7f((Object) iu9Var, (Object) fArr6, (byte) 11), 130L);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    l(remaining2).put(byteBuffer).flip();
                                    return;
                                }
                                l39Var.g += remaining3;
                                l39Var.k = 0;
                                l39Var.l = 0;
                                l39Var.m = 0.0d;
                                l39Var.a.unlock();
                            } finally {
                                l39Var.a.unlock();
                            }
                        }
                    }
                    f = 32768.0f;
                    ccf ccfVar2 = (ccf) iu9Var.f;
                    wbfVar = ccfVar2.O;
                    if (wbfVar != null) {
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
            iu9 iu9Var = (iu9) this.j;
            m40 m40Var = this.b;
            int i = m40Var.a;
            int i2 = m40Var.b;
            int i3 = m40Var.c;
            l39 l39Var = ((ccf) iu9Var.f).P;
            if (l39Var != null) {
                ReentrantLock reentrantLock = l39Var.a;
                reentrantLock.lock();
                try {
                    k39 k39Var = l39Var.f;
                    if (k39Var == null || l39Var.c != i) {
                        l39Var.f = new k39(i / 512.0d);
                    } else {
                        k39Var.b = 0;
                        k39Var.i = 0;
                        k39Var.j = false;
                        k39Var.p = 0.0f;
                        k39Var.o = 0.0f;
                        k39Var.q = false;
                        k39Var.w = 0;
                        k39Var.x = null;
                        k39Var.z = Double.NEGATIVE_INFINITY;
                    }
                    l39Var.c = i;
                    l39Var.d = Math.max(1, i2);
                    l39Var.e = i3;
                    l39Var.g = 0L;
                    l39Var.k = 0;
                    l39Var.l = 0;
                    l39Var.m = 0.0d;
                    l39Var.i = Double.NaN;
                    int i4 = l39Var.h + 1;
                    l39Var.h = i4;
                    nm.h3(new sk7((Object) l39Var, i4, (byte) 13));
                } finally {
                    reentrantLock.unlock();
                }
            }
        }
    }

    public ak1(iu9 iu9Var) {
        this.i = (byte) 1;
        this.j = iu9Var;
    }
}
