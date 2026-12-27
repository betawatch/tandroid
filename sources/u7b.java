// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Stack;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class u7b {
    public static u7b l;
    public final jv3 a = new jv3("SpoilerEffectBitmapFactory", 3);
    public final re[] b = new re[s7b.C.length];
    public final y4b[] c = new y4b[2];
    public int d = 0;
    public Bitmap e;
    public Canvas f;
    public Paint g;
    public long h;
    public ArrayList i;
    public boolean j;
    public final int k;

    public u7b() {
        boolean z = false;
        int M = an.M(pwa.o() == 2 ? 150.0f : 100.0f);
        Point point = an.q;
        int min = (int) Math.min(Math.min(point.x, point.y) * 0.5f, M);
        this.k = min < an.M(80.0f) ? an.M(80.0f) : min;
        int i = 0;
        while (true) {
            re[] reVarArr = this.b;
            if (i >= reVarArr.length) {
                return;
            }
            re reVar = new re((byte) 16, z);
            reVar.c = new float[64];
            reVar.b = 0;
            reVarArr[i] = reVar;
            i++;
        }
    }

    public final void a(Canvas canvas) {
        ArrayList arrayList;
        int i;
        int[] iArr;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        i9f i9fVar;
        int i7;
        int i8;
        u7b u7bVar = this;
        re[] reVarArr = u7bVar.b;
        int i9 = 0;
        for (re reVar : reVarArr) {
            reVar.b = 0;
        }
        int i10 = 0;
        while (true) {
            arrayList = u7bVar.i;
            if (i10 >= 100) {
                break;
            }
            s7b s7bVar = (s7b) arrayList.get(i10);
            float[][] fArr = s7b.D;
            int[] iArr2 = s7bVar.f;
            float[] fArr2 = s7bVar.e;
            int length = reVarArr.length;
            float[] fArr3 = s7b.C;
            if (length != fArr3.length) {
                i = i10;
                i2 = i9;
            } else {
                long currentTimeMillis = System.currentTimeMillis();
                int min = (int) Math.min(currentTimeMillis - s7bVar.j, 34L);
                s7bVar.j = currentTimeMillis;
                ArrayList arrayList2 = s7bVar.h;
                Stack stack = s7bVar.c;
                int i11 = s7bVar.d;
                int length2 = fArr3.length;
                Rect bounds = s7bVar.getBounds();
                float f = bounds.left;
                float f2 = bounds.top;
                float width = bounds.width();
                float height = bounds.height();
                RectF rectF = s7bVar.z;
                i = i10;
                float f3 = rectF.left;
                float f4 = rectF.top;
                float f5 = rectF.right;
                float f6 = rectF.bottom;
                float f7 = min;
                float f8 = f7 / 500.0f;
                int size = arrayList2.size();
                int i12 = 0;
                while (i12 < size) {
                    int i13 = size;
                    o7b o7bVar = (o7b) arrayList2.get(i12);
                    float f9 = width;
                    float[][] fArr4 = fArr;
                    float min2 = Math.min(o7bVar.g + f7, o7bVar.f);
                    o7bVar.g = min2;
                    float f10 = o7bVar.a;
                    float f11 = o7bVar.b;
                    boolean z = f10 < f3 || f10 > f5 || f11 < f4 || f11 > f6;
                    if (min2 >= o7bVar.f || z) {
                        if (stack.size() < i11) {
                            stack.push(o7bVar);
                        }
                        int i14 = i13 - 1;
                        if (i12 != i14) {
                            arrayList2.set(i12, (o7b) arrayList2.get(i14));
                        }
                        arrayList2.remove(i14);
                        size = i13 - 1;
                        i12--;
                    } else {
                        float f12 = o7bVar.e * f8;
                        o7bVar.a = (o7bVar.c * f12) + f10;
                        o7bVar.b = (o7bVar.d * f12) + f11;
                        size = i13;
                    }
                    i12++;
                    width = f9;
                    fArr = fArr4;
                }
                float f13 = width;
                float[][] fArr5 = fArr;
                int size2 = arrayList2.size();
                if (size2 < i11) {
                    int i15 = i11 - size2;
                    int i16 = 14;
                    float f14 = -1.0f;
                    Arrays.fill(fArr2, 0, Math.min(i15, 14), -1.0f);
                    int i17 = 0;
                    int i18 = 0;
                    while (i17 < i15) {
                        float f15 = fArr2[i18];
                        if (f15 == f14) {
                            f15 = Utilities.c.nextFloat();
                            fArr2[i18] = f15;
                        }
                        int i19 = i18 + 1;
                        if (i19 == i16) {
                            i19 = 0;
                        }
                        o7b o7bVar2 = !stack.isEmpty() ? (o7b) stack.pop() : new o7b();
                        int i20 = 0;
                        while (true) {
                            i9fVar = Utilities.c;
                            i7 = i17;
                            o7bVar2.a = (i9fVar.nextFloat() * f13) + f;
                            float nextFloat = (i9fVar.nextFloat() * height) + f2;
                            o7bVar2.b = nextFloat;
                            int i21 = i20 + 1;
                            i8 = i19;
                            float f16 = o7bVar2.a;
                            if ((f16 < f3 || f16 > f5 || nextFloat < f4 || nextFloat > f6) && i21 < 4) {
                                i19 = i8;
                                i20 = i21;
                                i17 = i7;
                            }
                        }
                        double d = ((f15 * 3.141592653589793d) * 2.0d) - 3.141592653589793d;
                        o7bVar2.c = (float) Math.cos(d);
                        o7bVar2.d = (float) Math.sin(d);
                        o7bVar2.g = 0.0f;
                        o7bVar2.f = i9fVar.nextInt(2000) + 1000;
                        o7bVar2.e = (f15 * 6.0f) + 4.0f;
                        o7bVar2.h = i9fVar.nextInt(length2);
                        arrayList2.add(o7bVar2);
                        i17 = i7 + 1;
                        i18 = i8;
                        iArr2 = iArr2;
                        i16 = 14;
                        f14 = -1.0f;
                    }
                    iArr = iArr2;
                    size2 = arrayList2.size();
                } else {
                    iArr = iArr2;
                }
                for (int i22 = 0; i22 < length2; i22++) {
                    iArr[i22] = 0;
                }
                int i23 = s7bVar.x;
                int i24 = 0;
                while (i24 < size2) {
                    o7b o7bVar3 = (o7b) arrayList2.get(i24);
                    float f17 = o7bVar3.a;
                    float f18 = o7bVar3.b;
                    int i25 = o7bVar3.h;
                    float[] fArr6 = fArr5[i25];
                    int i26 = iArr[i25];
                    int i27 = i26 + 1;
                    if (i27 >= fArr6.length) {
                        i3 = size2;
                    } else {
                        fArr6[i26] = f17;
                        fArr6[i27] = f18;
                        int i28 = i26 + 2;
                        float f19 = s7bVar.b[i25];
                        if (f17 < f19 && (i6 = i26 + 3) < fArr6.length) {
                            fArr6[i28] = i23 + f17;
                            fArr6[i6] = f18;
                            i28 = i26 + 4;
                        }
                        float f20 = i23;
                        float f21 = f20 - f19;
                        if (f17 > f21) {
                            int i29 = i28 + 1;
                            i3 = size2;
                            if (i29 < fArr6.length) {
                                fArr6[i28] = f17 - f20;
                                fArr6[i29] = f18;
                                i28 += 2;
                            }
                        } else {
                            i3 = size2;
                        }
                        if (f18 < f19 && (i5 = i28 + 1) < fArr6.length) {
                            fArr6[i28] = f17;
                            fArr6[i5] = f18 + f20;
                            i28 += 2;
                        }
                        if (f18 > f21 && (i4 = i28 + 1) < fArr6.length) {
                            fArr6[i28] = f17;
                            fArr6[i4] = f18 - f20;
                            i28 += 2;
                        }
                        iArr[i25] = i28;
                    }
                    i24++;
                    size2 = i3;
                }
                for (int i30 = 0; i30 < length2; i30++) {
                    re reVar2 = reVarArr[i30];
                    float[] fArr7 = fArr5[i30];
                    int i31 = iArr[i30];
                    int i32 = reVar2.b + i31;
                    float[] fArr8 = (float[]) reVar2.c;
                    if (i32 > fArr8.length) {
                        fArr8 = Arrays.copyOf((float[]) reVar2.c, Math.max(i32, fArr8.length << 1));
                        reVar2.c = fArr8;
                    }
                    System.arraycopy(fArr7, 0, fArr8, reVar2.b, i31);
                    reVar2.b += i31;
                }
                i2 = 0;
            }
            i10 = i + 1;
            u7bVar = this;
            i9 = i2;
        }
        s7b s7bVar2 = (s7b) arrayList.get(i9);
        s7bVar2.getClass();
        float[] fArr9 = s7b.C;
        if (reVarArr.length == fArr9.length) {
            for (int i33 = 0; i33 < fArr9.length; i33++) {
                re reVar3 = reVarArr[i33];
                Paint paint = s7bVar2.a[i33];
                int i34 = reVar3.b;
                if (i34 > 0) {
                    canvas.drawPoints((float[]) reVar3.c, 0, i34, paint);
                }
            }
        }
    }
}
