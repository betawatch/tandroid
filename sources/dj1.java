// default package

import android.util.SparseArray;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class dj1 extends wg0 {
    public final /* synthetic */ byte i;
    public final Object j;

    public dj1() {
        this.i = (byte) 0;
        this.j = new SparseArray();
    }

    @Override // wg0
    public final g40 a(g40 g40Var) {
        switch (this.i) {
            case 0:
                boolean a = l1h.a(g40Var);
                int i = g40Var.b;
                if (!a) {
                    throw new j40(g40Var);
                }
                ej1 ej1Var = (ej1) ((SparseArray) this.j).get(i);
                if (ej1Var != null) {
                    return ej1Var.e ? g40.e : new g40(g40Var.a, ej1Var.b, g40Var.c);
                }
                throw new j40(vd4.q(i, "No mixing matrix set for input channel count=", ". Please call putChannelMixingMatrix() with the appropriate matrix."), g40Var);
            default:
                return g40Var;
        }
    }

    @Override // wg0
    public final void b() {
        switch (this.i) {
            case 1:
                m();
                break;
        }
    }

    @Override // wg0
    public final void c() {
        switch (this.i) {
            case 1:
                m();
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00b0  */
    @Override // k40
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(ByteBuffer byteBuffer) {
        float f;
        unf unfVar;
        float f2;
        float f3;
        switch (this.i) {
            case 0:
                ej1 ej1Var = (ej1) ((SparseArray) this.j).get(this.b.b);
                ej1Var.getClass();
                int remaining = byteBuffer.remaining() / this.b.d;
                ByteBuffer l = l(this.c.d * remaining);
                l1h.c(byteBuffer, this.b, l, this.c, ej1Var, remaining, false);
                l.flip();
                return;
            default:
                int remaining2 = byteBuffer.remaining();
                if (remaining2 != 0) {
                    xl9 xl9Var = (xl9) this.j;
                    String str = ojf.a;
                    ByteBuffer order = byteBuffer.asReadOnlyBuffer().order(byteBuffer.order());
                    pw8 pw8Var = ((aof) xl9Var.f).P;
                    float f4 = 0.0f;
                    int i = 0;
                    if (pw8Var != null && order != k40.a) {
                        int i2 = pw8Var.e;
                        int i3 = i2 != 4 ? i2 == 2 ? 2 : 0 : 4;
                        if (pw8Var.f != null && i3 != 0) {
                            ByteBuffer order2 = order.duplicate().order(ByteOrder.LITTLE_ENDIAN);
                            int remaining3 = order2.remaining() / (pw8Var.d * i3);
                            int position = order2.position();
                            pw8Var.a.lock();
                            try {
                                if (pw8Var.b > 0) {
                                    for (int i4 = 0; i4 < remaining3; i4++) {
                                        float f5 = 0.0f;
                                        int i5 = 0;
                                        while (true) {
                                            int i6 = pw8Var.d;
                                            if (i5 < i6) {
                                                f5 += i3 == 2 ? order2.getShort(position) / 32768.0f : order2.getFloat(position);
                                                position += i3;
                                                i5++;
                                            } else {
                                                pw8Var.a(f5 / i6);
                                            }
                                        }
                                    }
                                    f = 32768.0f;
                                    aof aofVar = (aof) xl9Var.f;
                                    unfVar = aofVar.O;
                                    if (unfVar != null) {
                                        if (order == k40.a || !aofVar.M) {
                                            aofVar.g0.postDelayed(new t9f(xl9Var, (byte) 25), 80L);
                                        } else if (unfVar.H()) {
                                            int limit = order.limit();
                                            if (limit > 8192) {
                                                ((aof) xl9Var.f).g0.removeCallbacksAndMessages(null);
                                                ((aof) xl9Var.f).O.t0(false, null);
                                            } else {
                                                ((ByteBuffer) xl9Var.e).put(order);
                                                int i7 = xl9Var.a + limit;
                                                xl9Var.a = i7;
                                                if (i7 >= 1024) {
                                                    ((ByteBuffer) xl9Var.e).position(0);
                                                    for (int i8 = 0; i8 < 1024; i8++) {
                                                        ((float[]) xl9Var.d)[i8] = ((ByteBuffer) xl9Var.e).getShort() / f;
                                                    }
                                                    ((ByteBuffer) xl9Var.e).rewind();
                                                    xl9Var.a = 0;
                                                    op4 op4Var = (op4) xl9Var.c;
                                                    float[] fArr = (float[]) xl9Var.d;
                                                    if (fArr.length != 1024) {
                                                        f2 = 0.0f;
                                                        f3 = 1.0f;
                                                    } else {
                                                        for (int i9 = 0; i9 < 1024; i9++) {
                                                            op4Var.a[i9] = fArr[op4Var.f[i9]];
                                                            op4Var.b[i9] = 0.0f;
                                                        }
                                                        int i10 = 1;
                                                        while (i10 < op4Var.a.length) {
                                                            float f6 = op4Var.h[i10];
                                                            float f7 = op4Var.g[i10];
                                                            float f8 = f4;
                                                            int i11 = i;
                                                            float f9 = 1.0f;
                                                            while (i11 < i10) {
                                                                float f10 = f4;
                                                                int i12 = i11;
                                                                while (true) {
                                                                    float[] fArr2 = op4Var.a;
                                                                    if (i12 < fArr2.length) {
                                                                        int i13 = i12 + i10;
                                                                        float f11 = fArr2[i13];
                                                                        float[] fArr3 = op4Var.b;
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
                                                            float[] fArr4 = op4Var.c;
                                                            if (i14 < fArr4.length) {
                                                                float f16 = op4Var.a[i14];
                                                                float f17 = op4Var.b[i14];
                                                                fArr4[i14] = (float) Math.sqrt((f17 * f17) + (f16 * f16));
                                                                i14++;
                                                            } else if (op4Var.e == 1) {
                                                                int length = fArr4.length / op4Var.d.length;
                                                                for (int i15 = 0; i15 < op4Var.d.length; i15++) {
                                                                    float f18 = f2;
                                                                    int i16 = 0;
                                                                    while (i16 < length) {
                                                                        int i17 = (i15 * length) + i16;
                                                                        float[] fArr5 = op4Var.c;
                                                                        if (i17 < fArr5.length) {
                                                                            f18 += fArr5[i17];
                                                                            i16++;
                                                                        }
                                                                    }
                                                                    op4Var.d[i15] = f18 / (i16 + 1);
                                                                }
                                                            }
                                                        }
                                                    }
                                                    float f19 = f2;
                                                    for (int i18 = 0; i18 < 1024; i18++) {
                                                        op4 op4Var2 = (op4) xl9Var.c;
                                                        float f20 = op4Var2.a[i18];
                                                        float f21 = op4Var2.b[i18];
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
                                                            int i20 = jq7.z2 * i19;
                                                            op4 op4Var3 = (op4) xl9Var.c;
                                                            float f22 = op4Var3.a[i20];
                                                            float f23 = op4Var3.b[i20];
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
                                                    if (System.currentTimeMillis() - xl9Var.b >= 64) {
                                                        xl9Var.b = System.currentTimeMillis();
                                                        ((aof) xl9Var.f).g0.postDelayed(new mif(xl9Var, fArr6, (byte) 17), 130L);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    l(remaining2).put(byteBuffer).flip();
                                    return;
                                }
                                pw8Var.g += remaining3;
                                pw8Var.k = 0;
                                pw8Var.l = 0;
                                pw8Var.m = 0.0d;
                                pw8Var.a.unlock();
                            } finally {
                                pw8Var.a.unlock();
                            }
                        }
                    }
                    f = 32768.0f;
                    aof aofVar2 = (aof) xl9Var.f;
                    unfVar = aofVar2.O;
                    if (unfVar != null) {
                    }
                    l(remaining2).put(byteBuffer).flip();
                    return;
                }
                return;
        }
    }

    @Override // wg0
    public final void k() {
        switch (this.i) {
            case 1:
                m();
                break;
        }
    }

    public final void m() {
        if (isActive()) {
            xl9 xl9Var = (xl9) this.j;
            g40 g40Var = this.b;
            int i = g40Var.a;
            int i2 = g40Var.b;
            int i3 = g40Var.c;
            pw8 pw8Var = ((aof) xl9Var.f).P;
            if (pw8Var != null) {
                ReentrantLock reentrantLock = pw8Var.a;
                reentrantLock.lock();
                try {
                    ow8 ow8Var = pw8Var.f;
                    if (ow8Var == null || pw8Var.c != i) {
                        pw8Var.f = new ow8(i / 512.0d);
                    } else {
                        ow8Var.b = 0;
                        ow8Var.i = 0;
                        ow8Var.j = false;
                        ow8Var.p = 0.0f;
                        ow8Var.o = 0.0f;
                        ow8Var.q = false;
                        ow8Var.w = 0;
                        ow8Var.x = null;
                        ow8Var.z = Double.NEGATIVE_INFINITY;
                    }
                    pw8Var.c = i;
                    pw8Var.d = Math.max(1, i2);
                    pw8Var.e = i3;
                    pw8Var.g = 0L;
                    pw8Var.k = 0;
                    pw8Var.l = 0;
                    pw8Var.m = 0.0d;
                    pw8Var.i = Double.NaN;
                    int i4 = pw8Var.h + 1;
                    pw8Var.h = i4;
                    pm.h3(new ff7((Object) pw8Var, i4, (byte) 13));
                } finally {
                    reentrantLock.unlock();
                }
            }
        }
    }

    public dj1(xl9 xl9Var) {
        this.i = (byte) 1;
        this.j = xl9Var;
    }
}
