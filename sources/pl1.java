// default package

import android.util.SparseArray;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class pl1 extends zh0 {
    public final /* synthetic */ byte i;
    public final Object j;

    public pl1() {
        this.i = (byte) 0;
        this.j = new SparseArray();
    }

    @Override // zh0
    public final d50 a(d50 d50Var) {
        switch (this.i) {
            case 0:
                boolean a = jfe.a(d50Var);
                int i = d50Var.b;
                if (!a) {
                    throw new g50(d50Var);
                }
                ql1 ql1Var = (ql1) ((SparseArray) this.j).get(i);
                if (ql1Var != null) {
                    return ql1Var.e ? d50.e : new d50(d50Var.a, ql1Var.b, d50Var.c);
                }
                throw new g50(pl4.p(i, "No mixing matrix set for input channel count=", ". Please call putChannelMixingMatrix() with the appropriate matrix."), d50Var);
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
        u0d u0dVar;
        float f2;
        float f3;
        switch (this.i) {
            case 0:
                ql1 ql1Var = (ql1) ((SparseArray) this.j).get(this.b.b);
                ql1Var.getClass();
                int remaining = byteBuffer.remaining() / this.b.d;
                ByteBuffer l = l(this.c.d * remaining);
                jfe.c(byteBuffer, this.b, l, this.c, ql1Var, remaining, false);
                l.flip();
                return;
            default:
                int remaining2 = byteBuffer.remaining();
                if (remaining2 != 0) {
                    w2a w2aVar = (w2a) this.j;
                    String str = swc.a;
                    ByteBuffer order = byteBuffer.asReadOnlyBuffer().order(byteBuffer.order());
                    lb9 lb9Var = ((a1d) w2aVar.f).P;
                    float f4 = 0.0f;
                    int i = 0;
                    if (lb9Var != null && order != h50.a) {
                        int i2 = lb9Var.e;
                        int i3 = i2 != 4 ? i2 == 2 ? 2 : 0 : 4;
                        if (lb9Var.f != null && i3 != 0) {
                            ByteBuffer order2 = order.duplicate().order(ByteOrder.LITTLE_ENDIAN);
                            int remaining3 = order2.remaining() / (lb9Var.d * i3);
                            int position = order2.position();
                            lb9Var.a.lock();
                            try {
                                if (lb9Var.b > 0) {
                                    for (int i4 = 0; i4 < remaining3; i4++) {
                                        float f5 = 0.0f;
                                        int i5 = 0;
                                        while (true) {
                                            int i6 = lb9Var.d;
                                            if (i5 < i6) {
                                                f5 += i3 == 2 ? order2.getShort(position) / 32768.0f : order2.getFloat(position);
                                                position += i3;
                                                i5++;
                                            } else {
                                                lb9Var.a(f5 / i6);
                                            }
                                        }
                                    }
                                    f = 32768.0f;
                                    a1d a1dVar = (a1d) w2aVar.f;
                                    u0dVar = a1dVar.O;
                                    if (u0dVar != null) {
                                        if (order == h50.a || !a1dVar.M) {
                                            a1dVar.g0.postDelayed(new ulc(w2aVar, (byte) 21), 80L);
                                        } else if (u0dVar.u()) {
                                            int limit = order.limit();
                                            if (limit > 8192) {
                                                ((a1d) w2aVar.f).g0.removeCallbacksAndMessages(null);
                                                ((a1d) w2aVar.f).O.M(false, null);
                                            } else {
                                                ((ByteBuffer) w2aVar.e).put(order);
                                                int i7 = w2aVar.a + limit;
                                                w2aVar.a = i7;
                                                if (i7 >= 1024) {
                                                    ((ByteBuffer) w2aVar.e).position(0);
                                                    for (int i8 = 0; i8 < 1024; i8++) {
                                                        ((float[]) w2aVar.d)[i8] = ((ByteBuffer) w2aVar.e).getShort() / f;
                                                    }
                                                    ((ByteBuffer) w2aVar.e).rewind();
                                                    w2aVar.a = 0;
                                                    yx4 yx4Var = (yx4) w2aVar.c;
                                                    float[] fArr = (float[]) w2aVar.d;
                                                    if (fArr.length != 1024) {
                                                        f2 = 0.0f;
                                                        f3 = 1.0f;
                                                    } else {
                                                        for (int i9 = 0; i9 < 1024; i9++) {
                                                            yx4Var.a[i9] = fArr[yx4Var.f[i9]];
                                                            yx4Var.b[i9] = 0.0f;
                                                        }
                                                        int i10 = 1;
                                                        while (i10 < yx4Var.a.length) {
                                                            float f6 = yx4Var.h[i10];
                                                            float f7 = yx4Var.g[i10];
                                                            float f8 = f4;
                                                            int i11 = i;
                                                            float f9 = 1.0f;
                                                            while (i11 < i10) {
                                                                float f10 = f4;
                                                                int i12 = i11;
                                                                while (true) {
                                                                    float[] fArr2 = yx4Var.a;
                                                                    if (i12 < fArr2.length) {
                                                                        int i13 = i12 + i10;
                                                                        float f11 = fArr2[i13];
                                                                        float[] fArr3 = yx4Var.b;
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
                                                            float[] fArr4 = yx4Var.c;
                                                            if (i14 < fArr4.length) {
                                                                float f16 = yx4Var.a[i14];
                                                                float f17 = yx4Var.b[i14];
                                                                fArr4[i14] = (float) Math.sqrt((f17 * f17) + (f16 * f16));
                                                                i14++;
                                                            } else if (yx4Var.e == 1) {
                                                                int length = fArr4.length / yx4Var.d.length;
                                                                for (int i15 = 0; i15 < yx4Var.d.length; i15++) {
                                                                    float f18 = f2;
                                                                    int i16 = 0;
                                                                    while (i16 < length) {
                                                                        int i17 = (i15 * length) + i16;
                                                                        float[] fArr5 = yx4Var.c;
                                                                        if (i17 < fArr5.length) {
                                                                            f18 += fArr5[i17];
                                                                            i16++;
                                                                        }
                                                                    }
                                                                    yx4Var.d[i15] = f18 / (i16 + 1);
                                                                }
                                                            }
                                                        }
                                                    }
                                                    float f19 = f2;
                                                    for (int i18 = 0; i18 < 1024; i18++) {
                                                        yx4 yx4Var2 = (yx4) w2aVar.c;
                                                        float f20 = yx4Var2.a[i18];
                                                        float f21 = yx4Var2.b[i18];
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
                                                            int i20 = v28.z2 * i19;
                                                            yx4 yx4Var3 = (yx4) w2aVar.c;
                                                            float f22 = yx4Var3.a[i20];
                                                            float f23 = yx4Var3.b[i20];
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
                                                    if (System.currentTimeMillis() - w2aVar.b >= 64) {
                                                        w2aVar.b = System.currentTimeMillis();
                                                        ((a1d) w2aVar.f).g0.postDelayed(new yvc(w2aVar, fArr6, (byte) 12), 130L);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    l(remaining2).put(byteBuffer).flip();
                                    return;
                                }
                                lb9Var.g += remaining3;
                                lb9Var.k = 0;
                                lb9Var.l = 0;
                                lb9Var.m = 0.0d;
                                lb9Var.a.unlock();
                            } finally {
                                lb9Var.a.unlock();
                            }
                        }
                    }
                    f = 32768.0f;
                    a1d a1dVar2 = (a1d) w2aVar.f;
                    u0dVar = a1dVar2.O;
                    if (u0dVar != null) {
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
            w2a w2aVar = (w2a) this.j;
            d50 d50Var = this.b;
            int i = d50Var.a;
            int i2 = d50Var.b;
            int i3 = d50Var.c;
            lb9 lb9Var = ((a1d) w2aVar.f).P;
            if (lb9Var != null) {
                ReentrantLock reentrantLock = lb9Var.a;
                reentrantLock.lock();
                try {
                    kb9 kb9Var = lb9Var.f;
                    if (kb9Var == null || lb9Var.c != i) {
                        lb9Var.f = new kb9(i / 512.0d);
                    } else {
                        kb9Var.b = 0;
                        kb9Var.i = 0;
                        kb9Var.j = false;
                        kb9Var.p = 0.0f;
                        kb9Var.o = 0.0f;
                        kb9Var.q = false;
                        kb9Var.w = 0;
                        kb9Var.x = null;
                        kb9Var.z = Double.NEGATIVE_INFINITY;
                    }
                    lb9Var.c = i;
                    lb9Var.d = Math.max(1, i2);
                    lb9Var.e = i3;
                    lb9Var.g = 0L;
                    lb9Var.k = 0;
                    lb9Var.l = 0;
                    lb9Var.m = 0.0d;
                    lb9Var.i = Double.NaN;
                    int i4 = lb9Var.h + 1;
                    lb9Var.h = i4;
                    cn.g3(new pr7((Object) lb9Var, i4, (byte) 13));
                } finally {
                    reentrantLock.unlock();
                }
            }
        }
    }

    public pl1(w2a w2aVar) {
        this.i = (byte) 1;
        this.j = w2aVar;
    }
}
