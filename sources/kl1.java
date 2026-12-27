// default package

import android.util.SparseArray;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class kl1 extends wh0 {
    public final /* synthetic */ byte i;
    public final Object j;

    public kl1() {
        this.i = (byte) 0;
        this.j = new SparseArray();
    }

    @Override // wh0
    public final b50 a(b50 b50Var) {
        switch (this.i) {
            case 0:
                boolean a = myf.a(b50Var);
                int i = b50Var.b;
                if (!a) {
                    throw new e50(b50Var);
                }
                ll1 ll1Var = (ll1) ((SparseArray) this.j).get(i);
                if (ll1Var != null) {
                    return ll1Var.e ? b50.e : new b50(b50Var.a, ll1Var.b, b50Var.c);
                }
                throw new e50(jl4.p(i, "No mixing matrix set for input channel count=", ". Please call putChannelMixingMatrix() with the appropriate matrix."), b50Var);
            default:
                return b50Var;
        }
    }

    @Override // wh0
    public final void b() {
        switch (this.i) {
            case 1:
                m();
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00b0  */
    @Override // f50
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(ByteBuffer byteBuffer) {
        float f;
        wje wjeVar;
        float f2;
        float f3;
        switch (this.i) {
            case 0:
                ll1 ll1Var = (ll1) ((SparseArray) this.j).get(this.b.b);
                ll1Var.getClass();
                int remaining = byteBuffer.remaining() / this.b.d;
                ByteBuffer l = l(this.c.d * remaining);
                myf.c(byteBuffer, this.b, l, this.c, ll1Var, remaining, false);
                l.flip();
                return;
            default:
                int remaining2 = byteBuffer.remaining();
                if (remaining2 != 0) {
                    r2a r2aVar = (r2a) this.j;
                    String str = ufe.a;
                    ByteBuffer order = byteBuffer.asReadOnlyBuffer().order(byteBuffer.order());
                    hb9 hb9Var = ((cke) r2aVar.f).P;
                    float f4 = 0.0f;
                    int i = 0;
                    if (hb9Var != null && order != f50.a) {
                        int i2 = hb9Var.e;
                        int i3 = i2 != 4 ? i2 == 2 ? 2 : 0 : 4;
                        if (hb9Var.f != null && i3 != 0) {
                            ByteBuffer order2 = order.duplicate().order(ByteOrder.LITTLE_ENDIAN);
                            int remaining3 = order2.remaining() / (hb9Var.d * i3);
                            int position = order2.position();
                            hb9Var.a.lock();
                            try {
                                if (hb9Var.b > 0) {
                                    for (int i4 = 0; i4 < remaining3; i4++) {
                                        float f5 = 0.0f;
                                        int i5 = 0;
                                        while (true) {
                                            int i6 = hb9Var.d;
                                            if (i5 < i6) {
                                                f5 += i3 == 2 ? order2.getShort(position) / 32768.0f : order2.getFloat(position);
                                                position += i3;
                                                i5++;
                                            } else {
                                                hb9Var.a(f5 / i6);
                                            }
                                        }
                                    }
                                    f = 32768.0f;
                                    cke ckeVar = (cke) r2aVar.f;
                                    wjeVar = ckeVar.O;
                                    if (wjeVar != null) {
                                        if (order == f50.a || !ckeVar.M) {
                                            ckeVar.g0.postDelayed(new u6e(r2aVar, (byte) 19), 80L);
                                        } else if (wjeVar.d()) {
                                            int limit = order.limit();
                                            if (limit > 8192) {
                                                ((cke) r2aVar.f).g0.removeCallbacksAndMessages(null);
                                                ((cke) r2aVar.f).O.m(false, null);
                                            } else {
                                                ((ByteBuffer) r2aVar.e).put(order);
                                                int i7 = r2aVar.a + limit;
                                                r2aVar.a = i7;
                                                if (i7 >= 1024) {
                                                    ((ByteBuffer) r2aVar.e).position(0);
                                                    for (int i8 = 0; i8 < 1024; i8++) {
                                                        ((float[]) r2aVar.d)[i8] = ((ByteBuffer) r2aVar.e).getShort() / f;
                                                    }
                                                    ((ByteBuffer) r2aVar.e).rewind();
                                                    r2aVar.a = 0;
                                                    tx4 tx4Var = (tx4) r2aVar.c;
                                                    float[] fArr = (float[]) r2aVar.d;
                                                    if (fArr.length != 1024) {
                                                        f2 = 0.0f;
                                                        f3 = 1.0f;
                                                    } else {
                                                        for (int i9 = 0; i9 < 1024; i9++) {
                                                            tx4Var.a[i9] = fArr[tx4Var.f[i9]];
                                                            tx4Var.b[i9] = 0.0f;
                                                        }
                                                        int i10 = 1;
                                                        while (i10 < tx4Var.a.length) {
                                                            float f6 = tx4Var.h[i10];
                                                            float f7 = tx4Var.g[i10];
                                                            float f8 = f4;
                                                            int i11 = i;
                                                            float f9 = 1.0f;
                                                            while (i11 < i10) {
                                                                float f10 = f4;
                                                                int i12 = i11;
                                                                while (true) {
                                                                    float[] fArr2 = tx4Var.a;
                                                                    if (i12 < fArr2.length) {
                                                                        int i13 = i12 + i10;
                                                                        float f11 = fArr2[i13];
                                                                        float[] fArr3 = tx4Var.b;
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
                                                            float[] fArr4 = tx4Var.c;
                                                            if (i14 < fArr4.length) {
                                                                float f16 = tx4Var.a[i14];
                                                                float f17 = tx4Var.b[i14];
                                                                fArr4[i14] = (float) Math.sqrt((f17 * f17) + (f16 * f16));
                                                                i14++;
                                                            } else if (tx4Var.e == 1) {
                                                                int length = fArr4.length / tx4Var.d.length;
                                                                for (int i15 = 0; i15 < tx4Var.d.length; i15++) {
                                                                    float f18 = f2;
                                                                    int i16 = 0;
                                                                    while (i16 < length) {
                                                                        int i17 = (i15 * length) + i16;
                                                                        float[] fArr5 = tx4Var.c;
                                                                        if (i17 < fArr5.length) {
                                                                            f18 += fArr5[i17];
                                                                            i16++;
                                                                        }
                                                                    }
                                                                    tx4Var.d[i15] = f18 / (i16 + 1);
                                                                }
                                                            }
                                                        }
                                                    }
                                                    float f19 = f2;
                                                    for (int i18 = 0; i18 < 1024; i18++) {
                                                        tx4 tx4Var2 = (tx4) r2aVar.c;
                                                        float f20 = tx4Var2.a[i18];
                                                        float f21 = tx4Var2.b[i18];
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
                                                            int i20 = q28.z2 * i19;
                                                            tx4 tx4Var3 = (tx4) r2aVar.c;
                                                            float f22 = tx4Var3.a[i20];
                                                            float f23 = tx4Var3.b[i20];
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
                                                    if (System.currentTimeMillis() - r2aVar.b >= 64) {
                                                        r2aVar.b = System.currentTimeMillis();
                                                        ((cke) r2aVar.f).g0.postDelayed(new hfe((Object) r2aVar, (Object) fArr6, (byte) 11), 130L);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    l(remaining2).put(byteBuffer).flip();
                                    return;
                                }
                                hb9Var.g += remaining3;
                                hb9Var.k = 0;
                                hb9Var.l = 0;
                                hb9Var.m = 0.0d;
                                hb9Var.a.unlock();
                            } finally {
                                hb9Var.a.unlock();
                            }
                        }
                    }
                    f = 32768.0f;
                    cke ckeVar2 = (cke) r2aVar.f;
                    wjeVar = ckeVar2.O;
                    if (wjeVar != null) {
                    }
                    l(remaining2).put(byteBuffer).flip();
                    return;
                }
                return;
        }
    }

    @Override // wh0
    public final void j() {
        switch (this.i) {
            case 1:
                m();
                break;
        }
    }

    @Override // wh0
    public final void k() {
        switch (this.i) {
            case 1:
                m();
                break;
        }
    }

    public final void m() {
        if (isActive()) {
            r2a r2aVar = (r2a) this.j;
            b50 b50Var = this.b;
            int i = b50Var.a;
            int i2 = b50Var.b;
            int i3 = b50Var.c;
            hb9 hb9Var = ((cke) r2aVar.f).P;
            if (hb9Var != null) {
                ReentrantLock reentrantLock = hb9Var.a;
                reentrantLock.lock();
                try {
                    gb9 gb9Var = hb9Var.f;
                    if (gb9Var == null || hb9Var.c != i) {
                        hb9Var.f = new gb9(i / 512.0d);
                    } else {
                        gb9Var.b = 0;
                        gb9Var.i = 0;
                        gb9Var.j = false;
                        gb9Var.p = 0.0f;
                        gb9Var.o = 0.0f;
                        gb9Var.q = false;
                        gb9Var.w = 0;
                        gb9Var.x = null;
                        gb9Var.z = Double.NEGATIVE_INFINITY;
                    }
                    hb9Var.c = i;
                    hb9Var.d = Math.max(1, i2);
                    hb9Var.e = i3;
                    hb9Var.g = 0L;
                    hb9Var.k = 0;
                    hb9Var.l = 0;
                    hb9Var.m = 0.0d;
                    hb9Var.i = Double.NaN;
                    int i4 = hb9Var.h + 1;
                    hb9Var.h = i4;
                    an.h3(new jr7((Object) hb9Var, i4, (byte) 13));
                } finally {
                    reentrantLock.unlock();
                }
            }
        }
    }

    public kl1(r2a r2aVar) {
        this.i = (byte) 1;
        this.j = r2aVar;
    }
}
