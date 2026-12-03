// default package

import android.graphics.Bitmap;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class s28 {
    public byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public s28(Bitmap bitmap) {
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.a = (byte) 16;
        ArrayList arrayList2 = new ArrayList();
        this.d = arrayList2;
        if (bitmap.isRecycled()) {
            nf6.i("Bitmap is not valid");
            throw null;
        }
        arrayList2.add(c5d.h);
        this.b = bitmap;
        arrayList.add(qpb.d);
        arrayList.add(qpb.e);
        arrayList.add(qpb.f);
        arrayList.add(qpb.g);
        arrayList.add(qpb.h);
        arrayList.add(qpb.i);
    }

    public final c5d a() {
        ArrayList arrayList;
        c5d c5dVar;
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
        rn2 rn2Var = new rn2(iArr, this.a, arrayList2.isEmpty() ? null : (r28[]) arrayList2.toArray(new r28[arrayList2.size()]));
        if (createScaledBitmap != bitmap) {
            createScaledBitmap.recycle();
        }
        ArrayList arrayList3 = (ArrayList) rn2Var.d;
        ArrayList arrayList4 = (ArrayList) this.c;
        c5d c5dVar2 = new c5d(arrayList3, arrayList4);
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) c5dVar2.d;
        int size = arrayList4.size();
        int i2 = 0;
        while (i2 < size) {
            qpb qpbVar = (qpb) arrayList4.get(i2);
            float[] fArr = qpbVar.c;
            float[] fArr2 = qpbVar.a;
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
            bt btVar = (bt) c5dVar2.c;
            ArrayList arrayList5 = (ArrayList) c5dVar2.b;
            int size2 = arrayList5.size();
            int i5 = i;
            float f5 = 0.0f;
            t28 t28Var = null;
            while (i5 < size2) {
                t28 t28Var2 = (t28) arrayList5.get(i5);
                float[] b = t28Var2.b();
                float f6 = b[1];
                float f7 = f;
                float[] fArr3 = qpbVar.b;
                if (f6 >= fArr2[i5] && f6 <= fArr2[2]) {
                    float f8 = b[2];
                    if (f8 >= fArr3[i5] && f8 <= fArr3[2] && !sparseBooleanArray.get(t28Var2.d)) {
                        float[] b2 = t28Var2.b();
                        arrayList = arrayList4;
                        t28 t28Var3 = (t28) c5dVar2.e;
                        int i6 = t28Var3 != null ? t28Var3.e : 1;
                        c5dVar = c5dVar2;
                        float[] fArr4 = qpbVar.c;
                        float f9 = fArr4[i5];
                        float abs = f9 > f7 ? (1.0f - Math.abs(b2[1] - fArr2[1])) * f9 : f7;
                        float f10 = fArr4[1];
                        float abs2 = f10 > f7 ? (1.0f - Math.abs(b2[2] - fArr3[1])) * f10 : f7;
                        float f11 = fArr4[2];
                        float f12 = abs + abs2 + (f11 > f7 ? (t28Var2.e / i6) * f11 : f7);
                        if (t28Var == null || f12 > f5) {
                            t28Var = t28Var2;
                            f5 = f12;
                        }
                        i5++;
                        f = f7;
                        arrayList4 = arrayList;
                        c5dVar2 = c5dVar;
                    }
                }
                arrayList = arrayList4;
                c5dVar = c5dVar2;
                i5++;
                f = f7;
                arrayList4 = arrayList;
                c5dVar2 = c5dVar;
            }
            ArrayList arrayList6 = arrayList4;
            c5d c5dVar3 = c5dVar2;
            if (t28Var != null) {
                sparseBooleanArray.append(t28Var.d, true);
            }
            btVar.put(qpbVar, t28Var);
            i2++;
            i = i5;
            arrayList4 = arrayList6;
            c5dVar2 = c5dVar3;
        }
        c5d c5dVar4 = c5dVar2;
        sparseBooleanArray.clear();
        return c5dVar4;
    }

    public final void b(Throwable th) {
        boolean z = th instanceof TimeoutException;
        utd utdVar = (utd) this.d;
        if (z) {
            utdVar.F(ds7.m1, 28, zud.p);
            gsd.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            utdVar.F(95, 28, zud.p);
            gsd.i("BillingClientTesting", "An error occurred while retrieving billing override.", th);
        }
        ((Runnable) this.c).run();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public s28(utd utdVar, int i, lv2 lv2Var, Runnable runnable) {
        this.a = i;
        this.b = lv2Var;
        this.c = runnable;
        this.d = utdVar;
    }
}
