// default package

import android.graphics.Bitmap;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class jd8 {
    public final /* synthetic */ byte a = 1;
    public byte b;
    public final Object c;
    public final Object d;
    public final Object e;

    public jd8(Bitmap bitmap) {
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.b = (byte) 16;
        ArrayList arrayList2 = new ArrayList();
        this.e = arrayList2;
        if (bitmap.isRecycled()) {
            no6.j("Bitmap is not valid");
            throw null;
        }
        arrayList2.add(e4f.h);
        this.c = bitmap;
        arrayList.add(zld.d);
        arrayList.add(zld.e);
        arrayList.add(zld.f);
        arrayList.add(zld.g);
        arrayList.add(zld.h);
        arrayList.add(zld.i);
    }

    public final e4f a() {
        ArrayList arrayList;
        e4f e4fVar;
        ArrayList arrayList2 = (ArrayList) this.e;
        Bitmap bitmap = (Bitmap) this.c;
        int height = bitmap.getHeight() * bitmap.getWidth();
        double sqrt = height > 12544 ? Math.sqrt(12544.0d / height) : -1.0d;
        int i = 0;
        Bitmap createScaledBitmap = sqrt <= 0.0d ? bitmap : Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(bitmap.getWidth() * sqrt), (int) Math.ceil(bitmap.getHeight() * sqrt), false);
        int width = createScaledBitmap.getWidth();
        int height2 = createScaledBitmap.getHeight();
        int[] iArr = new int[width * height2];
        createScaledBitmap.getPixels(iArr, 0, width, 0, 0, width, height2);
        iq2 iq2Var = new iq2(iArr, this.b, arrayList2.isEmpty() ? null : (id8[]) arrayList2.toArray(new id8[arrayList2.size()]));
        if (createScaledBitmap != bitmap) {
            createScaledBitmap.recycle();
        }
        ArrayList arrayList3 = (ArrayList) iq2Var.d;
        ArrayList arrayList4 = (ArrayList) this.d;
        e4f e4fVar2 = new e4f(arrayList3, arrayList4);
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) e4fVar2.d;
        int size = arrayList4.size();
        int i2 = 0;
        while (i2 < size) {
            zld zldVar = (zld) arrayList4.get(i2);
            float[] fArr = zldVar.c;
            float[] fArr2 = zldVar.a;
            int length = fArr.length;
            float f = 0.0f;
            float f2 = 0.0f;
            for (int i3 = i; i3 < length; i3++) {
                float f3 = fArr[i3];
                if (f3 > 0.0f) {
                    f2 += f3;
                }
            }
            if (f2 != 0.0f) {
                int length2 = fArr.length;
                for (int i4 = i; i4 < length2; i4++) {
                    float f4 = fArr[i4];
                    if (f4 > 0.0f) {
                        fArr[i4] = f4 / f2;
                    }
                }
            }
            pu puVar = (pu) e4fVar2.c;
            ArrayList arrayList5 = (ArrayList) e4fVar2.b;
            int size2 = arrayList5.size();
            int i5 = i;
            float f5 = 0.0f;
            kd8 kd8Var = null;
            while (i5 < size2) {
                kd8 kd8Var2 = (kd8) arrayList5.get(i5);
                float[] b = kd8Var2.b();
                float f6 = b[1];
                float f7 = f;
                float[] fArr3 = zldVar.b;
                if (f6 >= fArr2[i5] && f6 <= fArr2[2]) {
                    float f8 = b[2];
                    if (f8 >= fArr3[i5] && f8 <= fArr3[2] && !sparseBooleanArray.get(kd8Var2.d)) {
                        float[] b2 = kd8Var2.b();
                        arrayList = arrayList4;
                        kd8 kd8Var3 = (kd8) e4fVar2.e;
                        int i6 = kd8Var3 != null ? kd8Var3.e : 1;
                        e4fVar = e4fVar2;
                        float[] fArr4 = zldVar.c;
                        float f9 = fArr4[i5];
                        float abs = f9 > f7 ? (1.0f - Math.abs(b2[1] - fArr2[1])) * f9 : f7;
                        float f10 = fArr4[1];
                        float abs2 = f10 > f7 ? (1.0f - Math.abs(b2[2] - fArr3[1])) * f10 : f7;
                        float f11 = fArr4[2];
                        float f12 = abs + abs2 + (f11 > f7 ? (kd8Var2.e / i6) * f11 : f7);
                        if (kd8Var == null || f12 > f5) {
                            kd8Var = kd8Var2;
                            f5 = f12;
                        }
                        i5++;
                        f = f7;
                        arrayList4 = arrayList;
                        e4fVar2 = e4fVar;
                    }
                }
                arrayList = arrayList4;
                e4fVar = e4fVar2;
                i5++;
                f = f7;
                arrayList4 = arrayList;
                e4fVar2 = e4fVar;
            }
            ArrayList arrayList6 = arrayList4;
            e4f e4fVar3 = e4fVar2;
            if (kd8Var != null) {
                sparseBooleanArray.append(kd8Var.d, true);
            }
            puVar.put(zldVar, kd8Var);
            i2++;
            i = i5;
            arrayList4 = arrayList6;
            e4fVar2 = e4fVar3;
        }
        e4f e4fVar4 = e4fVar2;
        sparseBooleanArray.clear();
        return e4fVar4;
    }

    public final boolean b(int i) {
        for (int i2 : (int[]) this.c) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public final void c(Throwable th) {
        boolean z = th instanceof TimeoutException;
        usf usfVar = (usf) this.e;
        if (z) {
            usfVar.E(q28.m1, 28, auf.p);
            grf.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            usfVar.E(95, 28, auf.p);
            grf.i("BillingClientTesting", "An error occurred while retrieving billing override.", th);
        }
        ((Runnable) this.d).run();
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                int[] iArr = (int[]) this.c;
                StringBuilder sb = new StringBuilder("sim{status=");
                sb.append((int) this.b);
                sb.append(", subs=[");
                for (int i = 0; i < iArr.length; i++) {
                    if (i > 0) {
                        sb.append(',');
                    }
                    sb.append(iArr[i]);
                    sb.append(':');
                    sb.append(((String[]) this.d)[i]);
                }
                sb.append("], carrier=");
                sb.append((String) this.e);
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public jd8(int i, int[] iArr, String[] strArr, String str) {
        this.b = i;
        this.c = iArr;
        this.d = strArr;
        this.e = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public jd8(usf usfVar, int i, fy2 fy2Var, Runnable runnable) {
        this.b = i;
        this.c = fy2Var;
        this.d = runnable;
        this.e = usfVar;
    }
}
