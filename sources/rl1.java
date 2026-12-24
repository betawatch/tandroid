// default package

import android.util.SparseArray;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class rl1 extends zh0 {
    public final /* synthetic */ byte i;
    public final Object j;

    public rl1() {
        this.i = (byte) 0;
        this.j = new SparseArray();
    }

    @Override // zh0
    public final d50 a(d50 d50Var) {
        switch (this.i) {
            case 0:
                boolean a = rge.a(d50Var);
                int i = d50Var.b;
                if (!a) {
                    throw new g50(d50Var);
                }
                sl1 sl1Var = (sl1) ((SparseArray) this.j).get(i);
                if (sl1Var != null) {
                    return sl1Var.e ? d50.e : new d50(d50Var.a, sl1Var.b, d50Var.c);
                }
                throw new g50(rl4.p(i, "No mixing matrix set for input channel count=", ". Please call putChannelMixingMatrix() with the appropriate matrix."), d50Var);
            default:
                return d50Var;
        }
    }

    @Override // zh0
    public final void b() {
        switch (this.i) {
            case 1:
                m();
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00b0  */
    @Override // h50
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(ByteBuffer byteBuffer) {
        float f;
        g2d g2dVar;
        float f2;
        float f3;
        switch (this.i) {
            case 0:
                sl1 sl1Var = (sl1) ((SparseArray) this.j).get(this.b.b);
                sl1Var.getClass();
                int remaining = byteBuffer.remaining() / this.b.d;
                ByteBuffer l = l(this.c.d * remaining);
                rge.c(byteBuffer, this.b, l, this.c, sl1Var, remaining, false);
                l.flip();
                return;
            default:
                int remaining2 = byteBuffer.remaining();
                if (remaining2 != 0) {
                    x3a x3aVar = (x3a) this.j;
                    String str = ayc.a;
                    ByteBuffer order = byteBuffer.asReadOnlyBuffer().order(byteBuffer.order());
                    kc9 kc9Var = ((m2d) x3aVar.f).P;
                    float f4 = 0.0f;
                    int i = 0;
                    if (kc9Var != null && order != h50.a) {
                        int i2 = kc9Var.e;
                        int i3 = i2 != 4 ? i2 == 2 ? 2 : 0 : 4;
                        if (kc9Var.f != null && i3 != 0) {
                            ByteBuffer order2 = order.duplicate().order(ByteOrder.LITTLE_ENDIAN);
                            int remaining3 = order2.remaining() / (kc9Var.d * i3);
                            int position = order2.position();
                            kc9Var.a.lock();
                            try {
                                if (kc9Var.b > 0) {
                                    for (int i4 = 0; i4 < remaining3; i4++) {
                                        float f5 = 0.0f;
                                        int i5 = 0;
                                        while (true) {
                                            int i6 = kc9Var.d;
                                            if (i5 < i6) {
                                                f5 += i3 == 2 ? order2.getShort(position) / 32768.0f : order2.getFloat(position);
                                                position += i3;
                                                i5++;
                                            } else {
                                                kc9Var.a(f5 / i6);
                                            }
                                        }
                                    }
                                    f = 32768.0f;
                                    m2d m2dVar = (m2d) x3aVar.f;
                                    g2dVar = m2dVar.O;
                                    if (g2dVar != null) {
                                        if (order == h50.a || !m2dVar.M) {
                                            m2dVar.g0.postDelayed(new bpc(x3aVar, (byte) 18), 80L);
                                        } else if (g2dVar.u()) {
                                            int limit = order.limit();
                                            if (limit > 8192) {
                                                ((m2d) x3aVar.f).g0.removeCallbacksAndMessages(null);
                                                ((m2d) x3aVar.f).O.M(false, null);
                                            } else {
                                                ((ByteBuffer) x3aVar.e).put(order);
                                                int i7 = x3aVar.a + limit;
                                                x3aVar.a = i7;
                                                if (i7 >= 1024) {
                                                    ((ByteBuffer) x3aVar.e).position(0);
                                                    for (int i8 = 0; i8 < 1024; i8++) {
                                                        ((float[]) x3aVar.d)[i8] = ((ByteBuffer) x3aVar.e).getShort() / f;
                                                    }
                                                    ((ByteBuffer) x3aVar.e).rewind();
                                                    x3aVar.a = 0;
                                                    ay4 ay4Var = (ay4) x3aVar.c;
                                                    float[] fArr = (float[]) x3aVar.d;
                                                    if (fArr.length != 1024) {
                                                        f2 = 0.0f;
                                                        f3 = 1.0f;
                                                    } else {
                                                        for (int i9 = 0; i9 < 1024; i9++) {
                                                            ay4Var.a[i9] = fArr[ay4Var.f[i9]];
                                                            ay4Var.b[i9] = 0.0f;
                                                        }
                                                        int i10 = 1;
                                                        while (i10 < ay4Var.a.length) {
                                                            float f6 = ay4Var.h[i10];
                                                            float f7 = ay4Var.g[i10];
                                                            float f8 = f4;
                                                            int i11 = i;
                                                            float f9 = 1.0f;
                                                            while (i11 < i10) {
                                                                float f10 = f4;
                                                                int i12 = i11;
                                                                while (true) {
                                                                    float[] fArr2 = ay4Var.a;
                                                                    if (i12 < fArr2.length) {
                                                                        int i13 = i12 + i10;
                                                                        float f11 = fArr2[i13];
                                                                        float[] fArr3 = ay4Var.b;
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
                                                            float[] fArr4 = ay4Var.c;
                                                            if (i14 < fArr4.length) {
                                                                float f16 = ay4Var.a[i14];
                                                                float f17 = ay4Var.b[i14];
                                                                fArr4[i14] = (float) Math.sqrt((f17 * f17) + (f16 * f16));
                                                                i14++;
                                                            } else if (ay4Var.e == 1) {
                                                                int length = fArr4.length / ay4Var.d.length;
                                                                for (int i15 = 0; i15 < ay4Var.d.length; i15++) {
                                                                    float f18 = f2;
                                                                    int i16 = 0;
                                                                    while (i16 < length) {
                                                                        int i17 = (i15 * length) + i16;
                                                                        float[] fArr5 = ay4Var.c;
                                                                        if (i17 < fArr5.length) {
                                                                            f18 += fArr5[i17];
                                                                            i16++;
                                                                        }
                                                                    }
                                                                    ay4Var.d[i15] = f18 / (i16 + 1);
                                                                }
                                                            }
                                                        }
                                                    }
                                                    float f19 = f2;
                                                    for (int i18 = 0; i18 < 1024; i18++) {
                                                        ay4 ay4Var2 = (ay4) x3aVar.c;
                                                        float f20 = ay4Var2.a[i18];
                                                        float f21 = ay4Var2.b[i18];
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
                                                            int i20 = j38.z2 * i19;
                                                            ay4 ay4Var3 = (ay4) x3aVar.c;
                                                            float f22 = ay4Var3.a[i20];
                                                            float f23 = ay4Var3.b[i20];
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
                                                    if (System.currentTimeMillis() - x3aVar.b >= 64) {
                                                        x3aVar.b = System.currentTimeMillis();
                                                        ((m2d) x3aVar.f).g0.postDelayed(new fxc(x3aVar, fArr6, (byte) 15), 130L);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    l(remaining2).put(byteBuffer).flip();
                                    return;
                                }
                                kc9Var.g += remaining3;
                                kc9Var.k = 0;
                                kc9Var.l = 0;
                                kc9Var.m = 0.0d;
                                kc9Var.a.unlock();
                            } finally {
                                kc9Var.a.unlock();
                            }
                        }
                    }
                    f = 32768.0f;
                    m2d m2dVar2 = (m2d) x3aVar.f;
                    g2dVar = m2dVar2.O;
                    if (g2dVar != null) {
                    }
                    l(remaining2).put(byteBuffer).flip();
                    return;
                }
                return;
        }
    }

    @Override // zh0
    public final void j() {
        switch (this.i) {
            case 1:
                m();
                break;
        }
    }

    @Override // zh0
    public final void k() {
        switch (this.i) {
            case 1:
                m();
                break;
        }
    }

    public final void m() {
        if (isActive()) {
            x3a x3aVar = (x3a) this.j;
            d50 d50Var = this.b;
            int i = d50Var.a;
            int i2 = d50Var.b;
            int i3 = d50Var.c;
            kc9 kc9Var = ((m2d) x3aVar.f).P;
            if (kc9Var != null) {
                ReentrantLock reentrantLock = kc9Var.a;
                reentrantLock.lock();
                try {
                    jc9 jc9Var = kc9Var.f;
                    if (jc9Var == null || kc9Var.c != i) {
                        kc9Var.f = new jc9(i / 512.0d);
                    } else {
                        jc9Var.b = 0;
                        jc9Var.i = 0;
                        jc9Var.j = false;
                        jc9Var.p = 0.0f;
                        jc9Var.o = 0.0f;
                        jc9Var.q = false;
                        jc9Var.w = 0;
                        jc9Var.x = null;
                        jc9Var.z = Double.NEGATIVE_INFINITY;
                    }
                    kc9Var.c = i;
                    kc9Var.d = Math.max(1, i2);
                    kc9Var.e = i3;
                    kc9Var.g = 0L;
                    kc9Var.k = 0;
                    kc9Var.l = 0;
                    kc9Var.m = 0.0d;
                    kc9Var.i = Double.NaN;
                    int i4 = kc9Var.h + 1;
                    kc9Var.h = i4;
                    cn.g3(new ds7((Object) kc9Var, i4, (byte) 13));
                } finally {
                    reentrantLock.unlock();
                }
            }
        }
    }

    public rl1(x3a x3aVar) {
        this.i = (byte) 1;
        this.j = x3aVar;
    }
}
