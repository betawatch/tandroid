// default package

import android.graphics.Bitmap;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class t28 {
    public byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public t28(Bitmap bitmap) {
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.a = (byte) 16;
        ArrayList arrayList2 = new ArrayList();
        this.d = arrayList2;
        if (bitmap.isRecycled()) {
            of6.i("Bitmap is not valid");
            throw null;
        }
        arrayList2.add(d5d.h);
        this.b = bitmap;
        arrayList.add(rpb.d);
        arrayList.add(rpb.e);
        arrayList.add(rpb.f);
        arrayList.add(rpb.g);
        arrayList.add(rpb.h);
        arrayList.add(rpb.i);
    }

    public final d5d a() {
        ArrayList arrayList;
        d5d d5dVar;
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
        rn2 rn2Var = new rn2(iArr, this.a, arrayList2.isEmpty() ? null : (s28[]) arrayList2.toArray(new s28[arrayList2.size()]));
        if (createScaledBitmap != bitmap) {
            createScaledBitmap.recycle();
        }
        ArrayList arrayList3 = (ArrayList) rn2Var.d;
        ArrayList arrayList4 = (ArrayList) this.c;
        d5d d5dVar2 = new d5d(arrayList3, arrayList4);
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) d5dVar2.d;
        int size = arrayList4.size();
        int i2 = 0;
        while (i2 < size) {
            rpb rpbVar = (rpb) arrayList4.get(i2);
            float[] fArr = rpbVar.c;
            float[] fArr2 = rpbVar.a;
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
            bt btVar = (bt) d5dVar2.c;
            ArrayList arrayList5 = (ArrayList) d5dVar2.b;
            int size2 = arrayList5.size();
            int i5 = i;
            float f5 = 0.0f;
            u28 u28Var = null;
            while (i5 < size2) {
                u28 u28Var2 = (u28) arrayList5.get(i5);
                float[] b = u28Var2.b();
                float f6 = b[1];
                float f7 = f;
                float[] fArr3 = rpbVar.b;
                if (f6 >= fArr2[i5] && f6 <= fArr2[2]) {
                    float f8 = b[2];
                    if (f8 >= fArr3[i5] && f8 <= fArr3[2] && !sparseBooleanArray.get(u28Var2.d)) {
                        float[] b2 = u28Var2.b();
                        arrayList = arrayList4;
                        u28 u28Var3 = (u28) d5dVar2.e;
                        int i6 = u28Var3 != null ? u28Var3.e : 1;
                        d5dVar = d5dVar2;
                        float[] fArr4 = rpbVar.c;
                        float f9 = fArr4[i5];
                        float abs = f9 > f7 ? (1.0f - Math.abs(b2[1] - fArr2[1])) * f9 : f7;
                        float f10 = fArr4[1];
                        float abs2 = f10 > f7 ? (1.0f - Math.abs(b2[2] - fArr3[1])) * f10 : f7;
                        float f11 = fArr4[2];
                        float f12 = abs + abs2 + (f11 > f7 ? (u28Var2.e / i6) * f11 : f7);
                        if (u28Var == null || f12 > f5) {
                            u28Var = u28Var2;
                            f5 = f12;
                        }
                        i5++;
                        f = f7;
                        arrayList4 = arrayList;
                        d5dVar2 = d5dVar;
                    }
                }
                arrayList = arrayList4;
                d5dVar = d5dVar2;
                i5++;
                f = f7;
                arrayList4 = arrayList;
                d5dVar2 = d5dVar;
            }
            ArrayList arrayList6 = arrayList4;
            d5d d5dVar3 = d5dVar2;
            if (u28Var != null) {
                sparseBooleanArray.append(u28Var.d, true);
            }
            btVar.put(rpbVar, u28Var);
            i2++;
            i = i5;
            arrayList4 = arrayList6;
            d5dVar2 = d5dVar3;
        }
        d5d d5dVar4 = d5dVar2;
        sparseBooleanArray.clear();
        return d5dVar4;
    }

    public final void b(Throwable th) {
        boolean z = th instanceof TimeoutException;
        vtd vtdVar = (vtd) this.d;
        if (z) {
            vtdVar.F(es7.m1, 28, avd.p);
            hsd.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            vtdVar.F(95, 28, avd.p);
            hsd.i("BillingClientTesting", "An error occurred while retrieving billing override.", th);
        }
        ((Runnable) this.c).run();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public t28(vtd vtdVar, int i, lv2 lv2Var, Runnable runnable) {
        this.a = i;
        this.b = lv2Var;
        this.c = runnable;
        this.d = vtdVar;
    }
}
