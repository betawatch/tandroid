// default package

import android.graphics.Bitmap;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class d08 {
    public byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public d08(Bitmap bitmap) {
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.a = (byte) 16;
        ArrayList arrayList2 = new ArrayList();
        this.d = arrayList2;
        if (bitmap.isRecycled()) {
            no5.i("Bitmap is not valid");
            throw null;
        }
        arrayList2.add(t1d.h);
        this.b = bitmap;
        arrayList.add(vmb.d);
        arrayList.add(vmb.e);
        arrayList.add(vmb.f);
        arrayList.add(vmb.g);
        arrayList.add(vmb.h);
        arrayList.add(vmb.i);
    }

    public final t1d a() {
        ArrayList arrayList;
        t1d t1dVar;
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
        hn2 hn2Var = new hn2(iArr, this.a, arrayList2.isEmpty() ? null : (c08[]) arrayList2.toArray(new c08[arrayList2.size()]));
        if (createScaledBitmap != bitmap) {
            createScaledBitmap.recycle();
        }
        ArrayList arrayList3 = (ArrayList) hn2Var.d;
        ArrayList arrayList4 = (ArrayList) this.c;
        t1d t1dVar2 = new t1d(arrayList3, arrayList4);
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) t1dVar2.d;
        int size = arrayList4.size();
        int i2 = 0;
        while (i2 < size) {
            vmb vmbVar = (vmb) arrayList4.get(i2);
            float[] fArr = vmbVar.c;
            float[] fArr2 = vmbVar.a;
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
            qt qtVar = (qt) t1dVar2.c;
            ArrayList arrayList5 = (ArrayList) t1dVar2.b;
            int size2 = arrayList5.size();
            int i5 = i;
            float f5 = 0.0f;
            e08 e08Var = null;
            while (i5 < size2) {
                e08 e08Var2 = (e08) arrayList5.get(i5);
                float[] b = e08Var2.b();
                float f6 = b[1];
                float f7 = f;
                float[] fArr3 = vmbVar.b;
                if (f6 >= fArr2[i5] && f6 <= fArr2[2]) {
                    float f8 = b[2];
                    if (f8 >= fArr3[i5] && f8 <= fArr3[2] && !sparseBooleanArray.get(e08Var2.d)) {
                        float[] b2 = e08Var2.b();
                        arrayList = arrayList4;
                        e08 e08Var3 = (e08) t1dVar2.e;
                        int i6 = e08Var3 != null ? e08Var3.e : 1;
                        t1dVar = t1dVar2;
                        float[] fArr4 = vmbVar.c;
                        float f9 = fArr4[i5];
                        float abs = f9 > f7 ? (1.0f - Math.abs(b2[1] - fArr2[1])) * f9 : f7;
                        float f10 = fArr4[1];
                        float abs2 = f10 > f7 ? (1.0f - Math.abs(b2[2] - fArr3[1])) * f10 : f7;
                        float f11 = fArr4[2];
                        float f12 = abs + abs2 + (f11 > f7 ? (e08Var2.e / i6) * f11 : f7);
                        if (e08Var == null || f12 > f5) {
                            e08Var = e08Var2;
                            f5 = f12;
                        }
                        i5++;
                        f = f7;
                        arrayList4 = arrayList;
                        t1dVar2 = t1dVar;
                    }
                }
                arrayList = arrayList4;
                t1dVar = t1dVar2;
                i5++;
                f = f7;
                arrayList4 = arrayList;
                t1dVar2 = t1dVar;
            }
            ArrayList arrayList6 = arrayList4;
            t1d t1dVar3 = t1dVar2;
            if (e08Var != null) {
                sparseBooleanArray.append(e08Var.d, true);
            }
            qtVar.put(vmbVar, e08Var);
            i2++;
            i = i5;
            arrayList4 = arrayList6;
            t1dVar2 = t1dVar3;
        }
        t1d t1dVar4 = t1dVar2;
        sparseBooleanArray.clear();
        return t1dVar4;
    }

    public final void b(Throwable th) {
        boolean z = th instanceof TimeoutException;
        lqd lqdVar = (lqd) this.d;
        if (z) {
            lqdVar.E(op7.m1, 28, qrd.p);
            xod.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            lqdVar.E(95, 28, qrd.p);
            xod.i("BillingClientTesting", "An error occurred while retrieving billing override.", th);
        }
        ((Runnable) this.c).run();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d08(lqd lqdVar, int i, uu2 uu2Var, Runnable runnable) {
        this.a = i;
        this.b = uu2Var;
        this.c = runnable;
        this.d = lqdVar;
    }
}
