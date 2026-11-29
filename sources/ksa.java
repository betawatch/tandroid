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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ksa {
    public static ksa q;
    public Bitmap e;
    public Canvas f;
    public Paint g;
    public long h;
    public ArrayList i;
    public boolean j;
    public final int k;
    public boolean l;
    public boolean p;
    public final bq3 a = new bq3("SpoilerEffectBitmapFactory", 3);
    public final ee[] b = new ee[isa.C.length];
    public final pk4[] c = new pk4[2];
    public int d = 0;
    public final Rect m = new Rect();
    public final ls4 n = new ls4(this, (byte) 4);
    public final Rect o = new Rect();

    public ksa() {
        boolean z = false;
        int L = hm.L(rha.o() == 2 ? 150.0f : 100.0f);
        Point point = hm.q;
        int min = (int) Math.min(Math.min(point.x, point.y) * 0.5f, L);
        this.k = min < hm.L(80.0f) ? hm.L(80.0f) : min;
        int i = 0;
        while (true) {
            ee[] eeVarArr = this.b;
            if (i >= eeVarArr.length) {
                return;
            }
            ee eeVar = new ee((byte) 18, z);
            eeVar.c = new float[64];
            eeVar.b = 0;
            eeVarArr[i] = eeVar;
            i++;
        }
    }

    public final void a(Canvas canvas, Rect rect) {
        ArrayList arrayList;
        int i;
        float[][] fArr;
        int[] iArr;
        int i2;
        int i3;
        int i4;
        int i5;
        y6d y6dVar;
        float f;
        int i6;
        ksa ksaVar = this;
        Rect rect2 = rect;
        ee[] eeVarArr = ksaVar.b;
        int i7 = 0;
        for (ee eeVar : eeVarArr) {
            eeVar.b = 0;
        }
        int i8 = 0;
        while (true) {
            arrayList = ksaVar.i;
            if (i8 >= 100) {
                break;
            }
            isa isaVar = (isa) arrayList.get(i8);
            if (Rect.intersects(isaVar.getBounds(), rect2)) {
                float[][] fArr2 = isa.D;
                int[] iArr2 = isaVar.f;
                float[] fArr3 = isaVar.e;
                int length = eeVarArr.length;
                float[] fArr4 = isa.C;
                if (length == fArr4.length) {
                    long currentTimeMillis = System.currentTimeMillis();
                    int min = (int) Math.min(currentTimeMillis - isaVar.j, 34L);
                    isaVar.j = currentTimeMillis;
                    ArrayList arrayList2 = isaVar.h;
                    Stack stack = isaVar.c;
                    int i9 = isaVar.d;
                    int length2 = fArr4.length;
                    Rect bounds = isaVar.getBounds();
                    float f2 = bounds.left;
                    float f3 = bounds.top;
                    float width = bounds.width();
                    float height = bounds.height();
                    RectF rectF = isaVar.z;
                    i = i8;
                    float f4 = rectF.left;
                    float f5 = rectF.top;
                    float f6 = rectF.right;
                    float f7 = rectF.bottom;
                    float N = hm.N(1.0f);
                    float f8 = rect2.left - N;
                    float f9 = rect2.top - N;
                    float f10 = rect2.right + N;
                    float f11 = rect2.bottom + N;
                    float f12 = min;
                    float f13 = f12 / 500.0f;
                    int size = arrayList2.size();
                    int i10 = 0;
                    while (i10 < size) {
                        int i11 = size;
                        esa esaVar = (esa) arrayList2.get(i10);
                        float f14 = f6;
                        float f15 = f12;
                        float min2 = Math.min(esaVar.g + f12, esaVar.f);
                        esaVar.g = min2;
                        float f16 = esaVar.a;
                        float f17 = esaVar.b;
                        boolean z = f16 < f4 || f16 > f14 || f17 < f5 || f17 > f7;
                        if (min2 >= esaVar.f || z) {
                            if (stack.size() < i9) {
                                stack.push(esaVar);
                            }
                            int i12 = i11 - 1;
                            if (i10 != i12) {
                                arrayList2.set(i10, (esa) arrayList2.get(i12));
                            }
                            arrayList2.remove(i12);
                            size = i11 - 1;
                            i10--;
                        } else {
                            float f18 = esaVar.e * f13;
                            esaVar.a = (esaVar.c * f18) + f16;
                            esaVar.b = (esaVar.d * f18) + f17;
                            size = i11;
                        }
                        i10++;
                        f6 = f14;
                        f12 = f15;
                    }
                    float f19 = f6;
                    int size2 = arrayList2.size();
                    if (size2 < i9) {
                        int i13 = i9 - size2;
                        int i14 = 14;
                        float f20 = -1.0f;
                        Arrays.fill(fArr3, 0, Math.min(i13, 14), -1.0f);
                        float f21 = f3;
                        int i15 = 0;
                        int i16 = 0;
                        while (i15 < i13) {
                            float f22 = fArr3[i16];
                            if (f22 == f20) {
                                f22 = Utilities.c.nextFloat();
                                fArr3[i16] = f22;
                            }
                            float f23 = f22;
                            int i17 = i16 + 1;
                            i16 = i17 == i14 ? 0 : i17;
                            esa esaVar2 = !stack.isEmpty() ? (esa) stack.pop() : new esa();
                            int i18 = 0;
                            while (true) {
                                y6dVar = Utilities.c;
                                f = f21;
                                esaVar2.a = (y6dVar.nextFloat() * width) + f2;
                                float nextFloat = (y6dVar.nextFloat() * height) + f;
                                esaVar2.b = nextFloat;
                                int i19 = i18 + 1;
                                i6 = i15;
                                float f24 = esaVar2.a;
                                if ((f24 < f4 || f24 > f19 || nextFloat < f5 || nextFloat > f7) && i19 < 4) {
                                    i15 = i6;
                                    i18 = i19;
                                    f21 = f;
                                }
                            }
                            float[][] fArr5 = fArr2;
                            double d = ((f23 * 3.141592653589793d) * 2.0d) - 3.141592653589793d;
                            esaVar2.c = (float) Math.cos(d);
                            esaVar2.d = (float) Math.sin(d);
                            esaVar2.g = 0.0f;
                            esaVar2.f = y6dVar.nextInt(2000) + 1000;
                            esaVar2.e = (f23 * 6.0f) + 4.0f;
                            esaVar2.h = y6dVar.nextInt(length2);
                            arrayList2.add(esaVar2);
                            i15 = i6 + 1;
                            iArr2 = iArr2;
                            f21 = f;
                            fArr2 = fArr5;
                            i14 = 14;
                            f20 = -1.0f;
                        }
                        fArr = fArr2;
                        iArr = iArr2;
                        size2 = arrayList2.size();
                    } else {
                        fArr = fArr2;
                        iArr = iArr2;
                    }
                    for (int i20 = 0; i20 < length2; i20++) {
                        iArr[i20] = 0;
                    }
                    int i21 = isaVar.x;
                    int i22 = 0;
                    while (i22 < size2) {
                        esa esaVar3 = (esa) arrayList2.get(i22);
                        float f25 = esaVar3.a;
                        float f26 = esaVar3.b;
                        if (f25 >= f8 && f25 <= f10 && f26 >= f9 && f26 <= f11) {
                            int i23 = esaVar3.h;
                            float[] fArr6 = fArr[i23];
                            int i24 = iArr[i23];
                            int i25 = i24 + 1;
                            if (i25 < fArr6.length) {
                                fArr6[i24] = f25;
                                fArr6[i25] = f26;
                                int i26 = i24 + 2;
                                float f27 = isaVar.b[i23];
                                if (f25 < f27 && (i5 = i24 + 3) < fArr6.length) {
                                    fArr6[i26] = i21 + f25;
                                    fArr6[i5] = f26;
                                    i26 = i24 + 4;
                                }
                                float f28 = i21;
                                float f29 = f28 - f27;
                                if (f25 > f29) {
                                    int i27 = i26 + 1;
                                    i2 = size2;
                                    if (i27 < fArr6.length) {
                                        fArr6[i26] = f25 - f28;
                                        fArr6[i27] = f26;
                                        i26 += 2;
                                    }
                                } else {
                                    i2 = size2;
                                }
                                if (f26 < f27 && (i4 = i26 + 1) < fArr6.length) {
                                    fArr6[i26] = f25;
                                    fArr6[i4] = f26 + f28;
                                    i26 += 2;
                                }
                                if (f26 > f29 && (i3 = i26 + 1) < fArr6.length) {
                                    fArr6[i26] = f25;
                                    fArr6[i3] = f26 - f28;
                                    i26 += 2;
                                }
                                iArr[i23] = i26;
                                i22++;
                                size2 = i2;
                            }
                        }
                        i2 = size2;
                        i22++;
                        size2 = i2;
                    }
                    for (int i28 = 0; i28 < length2; i28++) {
                        ee eeVar2 = eeVarArr[i28];
                        float[] fArr7 = fArr[i28];
                        int i29 = iArr[i28];
                        int i30 = eeVar2.b + i29;
                        float[] fArr8 = (float[]) eeVar2.c;
                        if (i30 > fArr8.length) {
                            fArr8 = Arrays.copyOf((float[]) eeVar2.c, Math.max(i30, fArr8.length << 1));
                            eeVar2.c = fArr8;
                        }
                        System.arraycopy(fArr7, 0, fArr8, eeVar2.b, i29);
                        eeVar2.b += i29;
                    }
                    i8 = i + 1;
                    ksaVar = this;
                    rect2 = rect;
                    i7 = 0;
                }
            }
            i = i8;
            i8 = i + 1;
            ksaVar = this;
            rect2 = rect;
            i7 = 0;
        }
        isa isaVar2 = (isa) arrayList.get(i7);
        isaVar2.getClass();
        float[] fArr9 = isa.C;
        if (eeVarArr.length == fArr9.length) {
            for (int i31 = 0; i31 < fArr9.length; i31++) {
                ee eeVar3 = eeVarArr[i31];
                Paint paint = isaVar2.a[i31];
                int i32 = eeVar3.b;
                if (i32 > 0) {
                    canvas.drawPoints((float[]) eeVar3.c, 0, i32, paint);
                }
            }
        }
    }
}
