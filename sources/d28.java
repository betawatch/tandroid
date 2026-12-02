// default package

import android.graphics.Bitmap;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class d28 {
    public byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public d28(Bitmap bitmap) {
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.a = (byte) 16;
        ArrayList arrayList2 = new ArrayList();
        this.d = arrayList2;
        if (bitmap.isRecycled()) {
            te6.i("Bitmap is not valid");
            throw null;
        }
        arrayList2.add(e4d.h);
        this.b = bitmap;
        arrayList.add(yob.d);
        arrayList.add(yob.e);
        arrayList.add(yob.f);
        arrayList.add(yob.g);
        arrayList.add(yob.h);
        arrayList.add(yob.i);
    }

    public final e4d a() {
        ArrayList arrayList;
        e4d e4dVar;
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
        dn2 dn2Var = new dn2(iArr, this.a, arrayList2.isEmpty() ? null : (c28[]) arrayList2.toArray(new c28[arrayList2.size()]));
        if (createScaledBitmap != bitmap) {
            createScaledBitmap.recycle();
        }
        ArrayList arrayList3 = (ArrayList) dn2Var.d;
        ArrayList arrayList4 = (ArrayList) this.c;
        e4d e4dVar2 = new e4d(arrayList3, arrayList4);
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) e4dVar2.d;
        int size = arrayList4.size();
        int i2 = 0;
        while (i2 < size) {
            yob yobVar = (yob) arrayList4.get(i2);
            float[] fArr = yobVar.c;
            float[] fArr2 = yobVar.a;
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
            os osVar = (os) e4dVar2.c;
            ArrayList arrayList5 = (ArrayList) e4dVar2.b;
            int size2 = arrayList5.size();
            int i5 = i;
            float f5 = 0.0f;
            e28 e28Var = null;
            while (i5 < size2) {
                e28 e28Var2 = (e28) arrayList5.get(i5);
                float[] b = e28Var2.b();
                float f6 = b[1];
                float f7 = f;
                float[] fArr3 = yobVar.b;
                if (f6 >= fArr2[i5] && f6 <= fArr2[2]) {
                    float f8 = b[2];
                    if (f8 >= fArr3[i5] && f8 <= fArr3[2] && !sparseBooleanArray.get(e28Var2.d)) {
                        float[] b2 = e28Var2.b();
                        arrayList = arrayList4;
                        e28 e28Var3 = (e28) e4dVar2.e;
                        int i6 = e28Var3 != null ? e28Var3.e : 1;
                        e4dVar = e4dVar2;
                        float[] fArr4 = yobVar.c;
                        float f9 = fArr4[i5];
                        float abs = f9 > f7 ? (1.0f - Math.abs(b2[1] - fArr2[1])) * f9 : f7;
                        float f10 = fArr4[1];
                        float abs2 = f10 > f7 ? (1.0f - Math.abs(b2[2] - fArr3[1])) * f10 : f7;
                        float f11 = fArr4[2];
                        float f12 = abs + abs2 + (f11 > f7 ? (e28Var2.e / i6) * f11 : f7);
                        if (e28Var == null || f12 > f5) {
                            e28Var = e28Var2;
                            f5 = f12;
                        }
                        i5++;
                        f = f7;
                        arrayList4 = arrayList;
                        e4dVar2 = e4dVar;
                    }
                }
                arrayList = arrayList4;
                e4dVar = e4dVar2;
                i5++;
                f = f7;
                arrayList4 = arrayList;
                e4dVar2 = e4dVar;
            }
            ArrayList arrayList6 = arrayList4;
            e4d e4dVar3 = e4dVar2;
            if (e28Var != null) {
                sparseBooleanArray.append(e28Var.d, true);
            }
            osVar.put(yobVar, e28Var);
            i2++;
            i = i5;
            arrayList4 = arrayList6;
            e4dVar2 = e4dVar3;
        }
        e4d e4dVar4 = e4dVar2;
        sparseBooleanArray.clear();
        return e4dVar4;
    }

    public final void b(Throwable th) {
        boolean z = th instanceof TimeoutException;
        wsd wsdVar = (wsd) this.d;
        if (z) {
            wsdVar.F(or7.m1, 28, bud.p);
            hrd.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            wsdVar.F(95, 28, bud.p);
            hrd.i("BillingClientTesting", "An error occurred while retrieving billing override.", th);
        }
        ((Runnable) this.c).run();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d28(wsd wsdVar, int i, su2 su2Var, Runnable runnable) {
        this.a = i;
        this.b = su2Var;
        this.c = runnable;
        this.d = wsdVar;
    }
}
