// default package

import android.graphics.Bitmap;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class c28 {
    public byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public c28(Bitmap bitmap) {
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.a = (byte) 16;
        ArrayList arrayList2 = new ArrayList();
        this.d = arrayList2;
        if (bitmap.isRecycled()) {
            ue6.j("Bitmap is not valid");
            throw null;
        }
        arrayList2.add(d4d.h);
        this.b = bitmap;
        arrayList.add(xob.d);
        arrayList.add(xob.e);
        arrayList.add(xob.f);
        arrayList.add(xob.g);
        arrayList.add(xob.h);
        arrayList.add(xob.i);
    }

    public final d4d a() {
        ArrayList arrayList;
        d4d d4dVar;
        ArrayList arrayList2 = (ArrayList) this.d;
        Bitmap bitmap = (Bitmap) this.b;
        int height = bitmap.getHeight() * bitmap.getWidth();
        double sqrt = height > 12544 ? Math.sqrt(12544.0d / height) : -1.0d;
        int i = 0;
        Bitmap createScaledBitmap = sqrt <= 0.0d ? bitmap : Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(bitmap.getWidth() * sqrt), (int) Math.ceil(bitmap.getHeight() * sqrt), false);
        int width = createScaledBitmap.getWidth();
        int height2 = createScaledBitmap.getHeight();
        int[] iArr = new int[width * height2];
        createScaledBitmap.getPixels(iArr, 0, width, 0, 0, width, height2);
        dn2 dn2Var = new dn2(iArr, this.a, arrayList2.isEmpty() ? null : (b28[]) arrayList2.toArray(new b28[arrayList2.size()]));
        if (createScaledBitmap != bitmap) {
            createScaledBitmap.recycle();
        }
        ArrayList arrayList3 = (ArrayList) dn2Var.d;
        ArrayList arrayList4 = (ArrayList) this.c;
        d4d d4dVar2 = new d4d(arrayList3, arrayList4);
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) d4dVar2.d;
        int size = arrayList4.size();
        int i2 = 0;
        while (i2 < size) {
            xob xobVar = (xob) arrayList4.get(i2);
            float[] fArr = xobVar.c;
            float[] fArr2 = xobVar.a;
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
            os osVar = (os) d4dVar2.c;
            ArrayList arrayList5 = (ArrayList) d4dVar2.b;
            int size2 = arrayList5.size();
            int i5 = i;
            float f5 = 0.0f;
            d28 d28Var = null;
            while (i5 < size2) {
                d28 d28Var2 = (d28) arrayList5.get(i5);
                float[] b = d28Var2.b();
                float f6 = b[1];
                float f7 = f;
                float[] fArr3 = xobVar.b;
                if (f6 >= fArr2[i5] && f6 <= fArr2[2]) {
                    float f8 = b[2];
                    if (f8 >= fArr3[i5] && f8 <= fArr3[2] && !sparseBooleanArray.get(d28Var2.d)) {
                        float[] b2 = d28Var2.b();
                        arrayList = arrayList4;
                        d28 d28Var3 = (d28) d4dVar2.e;
                        int i6 = d28Var3 != null ? d28Var3.e : 1;
                        d4dVar = d4dVar2;
                        float[] fArr4 = xobVar.c;
                        float f9 = fArr4[i5];
                        float abs = f9 > f7 ? (1.0f - Math.abs(b2[1] - fArr2[1])) * f9 : f7;
                        float f10 = fArr4[1];
                        float abs2 = f10 > f7 ? (1.0f - Math.abs(b2[2] - fArr3[1])) * f10 : f7;
                        float f11 = fArr4[2];
                        float f12 = abs + abs2 + (f11 > f7 ? (d28Var2.e / i6) * f11 : f7);
                        if (d28Var == null || f12 > f5) {
                            d28Var = d28Var2;
                            f5 = f12;
                        }
                        i5++;
                        f = f7;
                        arrayList4 = arrayList;
                        d4dVar2 = d4dVar;
                    }
                }
                arrayList = arrayList4;
                d4dVar = d4dVar2;
                i5++;
                f = f7;
                arrayList4 = arrayList;
                d4dVar2 = d4dVar;
            }
            ArrayList arrayList6 = arrayList4;
            d4d d4dVar3 = d4dVar2;
            if (d28Var != null) {
                sparseBooleanArray.append(d28Var.d, true);
            }
            osVar.put(xobVar, d28Var);
            i2++;
            i = i5;
            arrayList4 = arrayList6;
            d4dVar2 = d4dVar3;
        }
        d4d d4dVar4 = d4dVar2;
        sparseBooleanArray.clear();
        return d4dVar4;
    }

    public final void b(Throwable th) {
        boolean z = th instanceof TimeoutException;
        vsd vsdVar = (vsd) this.d;
        if (z) {
            vsdVar.F(nr7.m1, 28, aud.p);
            grd.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            vsdVar.F(95, 28, aud.p);
            grd.i("BillingClientTesting", "An error occurred while retrieving billing override.", th);
        }
        ((Runnable) this.c).run();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c28(vsd vsdVar, int i, su2 su2Var, Runnable runnable) {
        this.a = i;
        this.b = su2Var;
        this.c = runnable;
        this.d = vsdVar;
    }
}
