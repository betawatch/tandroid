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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class hva {
    public static hva q;
    public Bitmap e;
    public Canvas f;
    public Paint g;
    public long h;
    public ArrayList i;
    public boolean j;
    public final int k;
    public boolean l;
    public boolean p;
    public final vq3 a = new vq3("SpoilerEffectBitmapFactory", 3);
    public final ld[] b = new ld[fva.C.length];
    public final em4[] c = new em4[2];
    public int d = 0;
    public final Rect m = new Rect();
    public final bu4 n = new bu4(this, (byte) 4);
    public final Rect o = new Rect();

    public hva() {
        boolean z = false;
        int M = ol.M(mka.o() == 2 ? 150.0f : 100.0f);
        Point point = ol.q;
        int min = (int) Math.min(Math.min(point.x, point.y) * 0.5f, M);
        this.k = min < ol.M(80.0f) ? ol.M(80.0f) : min;
        int i = 0;
        while (true) {
            ld[] ldVarArr = this.b;
            if (i >= ldVarArr.length) {
                return;
            }
            ld ldVar = new ld((byte) 17, z);
            ldVar.c = new float[64];
            ldVar.b = 0;
            ldVarArr[i] = ldVar;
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
        had hadVar;
        float f;
        int i6;
        hva hvaVar = this;
        Rect rect2 = rect;
        ld[] ldVarArr = hvaVar.b;
        int i7 = 0;
        for (ld ldVar : ldVarArr) {
            ldVar.b = 0;
        }
        int i8 = 0;
        while (true) {
            arrayList = hvaVar.i;
            if (i8 >= 100) {
                break;
            }
            fva fvaVar = (fva) arrayList.get(i8);
            if (Rect.intersects(fvaVar.getBounds(), rect2)) {
                float[][] fArr2 = fva.D;
                int[] iArr2 = fvaVar.f;
                float[] fArr3 = fvaVar.e;
                int length = ldVarArr.length;
                float[] fArr4 = fva.C;
                if (length == fArr4.length) {
                    long currentTimeMillis = System.currentTimeMillis();
                    int min = (int) Math.min(currentTimeMillis - fvaVar.j, 34L);
                    fvaVar.j = currentTimeMillis;
                    ArrayList arrayList2 = fvaVar.h;
                    Stack stack = fvaVar.c;
                    int i9 = fvaVar.d;
                    int length2 = fArr4.length;
                    Rect bounds = fvaVar.getBounds();
                    float f2 = bounds.left;
                    float f3 = bounds.top;
                    float width = bounds.width();
                    float height = bounds.height();
                    RectF rectF = fvaVar.z;
                    i = i8;
                    float f4 = rectF.left;
                    float f5 = rectF.top;
                    float f6 = rectF.right;
                    float f7 = rectF.bottom;
                    float O = ol.O(1.0f);
                    float f8 = rect2.left - O;
                    float f9 = rect2.top - O;
                    float f10 = rect2.right + O;
                    float f11 = rect2.bottom + O;
                    float f12 = min;
                    float f13 = f12 / 500.0f;
                    int size = arrayList2.size();
                    int i10 = 0;
                    while (i10 < size) {
                        int i11 = size;
                        bva bvaVar = (bva) arrayList2.get(i10);
                        float f14 = f6;
                        float f15 = f12;
                        float min2 = Math.min(bvaVar.g + f12, bvaVar.f);
                        bvaVar.g = min2;
                        float f16 = bvaVar.a;
                        float f17 = bvaVar.b;
                        boolean z = f16 < f4 || f16 > f14 || f17 < f5 || f17 > f7;
                        if (min2 >= bvaVar.f || z) {
                            if (stack.size() < i9) {
                                stack.push(bvaVar);
                            }
                            int i12 = i11 - 1;
                            if (i10 != i12) {
                                arrayList2.set(i10, (bva) arrayList2.get(i12));
                            }
                            arrayList2.remove(i12);
                            size = i11 - 1;
                            i10--;
                        } else {
                            float f18 = bvaVar.e * f13;
                            bvaVar.a = (bvaVar.c * f18) + f16;
                            bvaVar.b = (bvaVar.d * f18) + f17;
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
                            bva bvaVar2 = !stack.isEmpty() ? (bva) stack.pop() : new bva();
                            int i18 = 0;
                            while (true) {
                                hadVar = Utilities.c;
                                f = f21;
                                bvaVar2.a = (hadVar.nextFloat() * width) + f2;
                                float nextFloat = (hadVar.nextFloat() * height) + f;
                                bvaVar2.b = nextFloat;
                                int i19 = i18 + 1;
                                i6 = i15;
                                float f24 = bvaVar2.a;
                                if ((f24 < f4 || f24 > f19 || nextFloat < f5 || nextFloat > f7) && i19 < 4) {
                                    i15 = i6;
                                    i18 = i19;
                                    f21 = f;
                                }
                            }
                            float[][] fArr5 = fArr2;
                            double d = ((f23 * 3.141592653589793d) * 2.0d) - 3.141592653589793d;
                            bvaVar2.c = (float) Math.cos(d);
                            bvaVar2.d = (float) Math.sin(d);
                            bvaVar2.g = 0.0f;
                            bvaVar2.f = hadVar.nextInt(2000) + 1000;
                            bvaVar2.e = (f23 * 6.0f) + 4.0f;
                            bvaVar2.h = hadVar.nextInt(length2);
                            arrayList2.add(bvaVar2);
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
                    int i21 = fvaVar.x;
                    int i22 = 0;
                    while (i22 < size2) {
                        bva bvaVar3 = (bva) arrayList2.get(i22);
                        float f25 = bvaVar3.a;
                        float f26 = bvaVar3.b;
                        if (f25 >= f8 && f25 <= f10 && f26 >= f9 && f26 <= f11) {
                            int i23 = bvaVar3.h;
                            float[] fArr6 = fArr[i23];
                            int i24 = iArr[i23];
                            int i25 = i24 + 1;
                            if (i25 < fArr6.length) {
                                fArr6[i24] = f25;
                                fArr6[i25] = f26;
                                int i26 = i24 + 2;
                                float f27 = fvaVar.b[i23];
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
                        ld ldVar2 = ldVarArr[i28];
                        float[] fArr7 = fArr[i28];
                        int i29 = iArr[i28];
                        int i30 = ldVar2.b + i29;
                        float[] fArr8 = (float[]) ldVar2.c;
                        if (i30 > fArr8.length) {
                            fArr8 = Arrays.copyOf((float[]) ldVar2.c, Math.max(i30, fArr8.length << 1));
                            ldVar2.c = fArr8;
                        }
                        System.arraycopy(fArr7, 0, fArr8, ldVar2.b, i29);
                        ldVar2.b += i29;
                    }
                    i8 = i + 1;
                    hvaVar = this;
                    rect2 = rect;
                    i7 = 0;
                }
            }
            i = i8;
            i8 = i + 1;
            hvaVar = this;
            rect2 = rect;
            i7 = 0;
        }
        fva fvaVar2 = (fva) arrayList.get(i7);
        fvaVar2.getClass();
        float[] fArr9 = fva.C;
        if (ldVarArr.length == fArr9.length) {
            for (int i31 = 0; i31 < fArr9.length; i31++) {
                ld ldVar3 = ldVarArr[i31];
                Paint paint = fvaVar2.a[i31];
                int i32 = ldVar3.b;
                if (i32 > 0) {
                    canvas.drawPoints((float[]) ldVar3.c, 0, i32, paint);
                }
            }
        }
    }
}
