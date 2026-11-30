// default package

import android.graphics.Bitmap;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class rz7 {
    public byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public rz7(Bitmap bitmap) {
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.a = (byte) 16;
        ArrayList arrayList2 = new ArrayList();
        this.d = arrayList2;
        if (bitmap.isRecycled()) {
            kr5.i("Bitmap is not valid");
            throw null;
        }
        arrayList2.add(i1d.h);
        this.b = bitmap;
        arrayList.add(jmb.d);
        arrayList.add(jmb.e);
        arrayList.add(jmb.f);
        arrayList.add(jmb.g);
        arrayList.add(jmb.h);
        arrayList.add(jmb.i);
    }

    public final i1d a() {
        ArrayList arrayList;
        i1d i1dVar;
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
        jm2 jm2Var = new jm2(iArr, this.a, arrayList2.isEmpty() ? null : (qz7[]) arrayList2.toArray(new qz7[arrayList2.size()]));
        if (createScaledBitmap != bitmap) {
            createScaledBitmap.recycle();
        }
        ArrayList arrayList3 = (ArrayList) jm2Var.d;
        ArrayList arrayList4 = (ArrayList) this.c;
        i1d i1dVar2 = new i1d(arrayList3, arrayList4);
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) i1dVar2.d;
        int size = arrayList4.size();
        int i2 = 0;
        while (i2 < size) {
            jmb jmbVar = (jmb) arrayList4.get(i2);
            float[] fArr = jmbVar.c;
            float[] fArr2 = jmbVar.a;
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
            ps psVar = (ps) i1dVar2.c;
            ArrayList arrayList5 = (ArrayList) i1dVar2.b;
            int size2 = arrayList5.size();
            int i5 = i;
            float f5 = 0.0f;
            sz7 sz7Var = null;
            while (i5 < size2) {
                sz7 sz7Var2 = (sz7) arrayList5.get(i5);
                float[] b = sz7Var2.b();
                float f6 = b[1];
                float f7 = f;
                float[] fArr3 = jmbVar.b;
                if (f6 >= fArr2[i5] && f6 <= fArr2[2]) {
                    float f8 = b[2];
                    if (f8 >= fArr3[i5] && f8 <= fArr3[2] && !sparseBooleanArray.get(sz7Var2.d)) {
                        float[] b2 = sz7Var2.b();
                        arrayList = arrayList4;
                        sz7 sz7Var3 = (sz7) i1dVar2.e;
                        int i6 = sz7Var3 != null ? sz7Var3.e : 1;
                        i1dVar = i1dVar2;
                        float[] fArr4 = jmbVar.c;
                        float f9 = fArr4[i5];
                        float abs = f9 > f7 ? (1.0f - Math.abs(b2[1] - fArr2[1])) * f9 : f7;
                        float f10 = fArr4[1];
                        float abs2 = f10 > f7 ? (1.0f - Math.abs(b2[2] - fArr3[1])) * f10 : f7;
                        float f11 = fArr4[2];
                        float f12 = abs + abs2 + (f11 > f7 ? (sz7Var2.e / i6) * f11 : f7);
                        if (sz7Var == null || f12 > f5) {
                            sz7Var = sz7Var2;
                            f5 = f12;
                        }
                        i5++;
                        f = f7;
                        arrayList4 = arrayList;
                        i1dVar2 = i1dVar;
                    }
                }
                arrayList = arrayList4;
                i1dVar = i1dVar2;
                i5++;
                f = f7;
                arrayList4 = arrayList;
                i1dVar2 = i1dVar;
            }
            ArrayList arrayList6 = arrayList4;
            i1d i1dVar3 = i1dVar2;
            if (sz7Var != null) {
                sparseBooleanArray.append(sz7Var.d, true);
            }
            psVar.put(jmbVar, sz7Var);
            i2++;
            i = i5;
            arrayList4 = arrayList6;
            i1dVar2 = i1dVar3;
        }
        i1d i1dVar4 = i1dVar2;
        sparseBooleanArray.clear();
        return i1dVar4;
    }

    public final void b(Throwable th) {
        boolean z = th instanceof TimeoutException;
        zpd zpdVar = (zpd) this.d;
        if (z) {
            zpdVar.E(ep7.m1, 28, erd.p);
            lod.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            zpdVar.E(95, 28, erd.p);
            lod.i("BillingClientTesting", "An error occurred while retrieving billing override.", th);
        }
        ((Runnable) this.c).run();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public rz7(zpd zpdVar, int i, yt2 yt2Var, Runnable runnable) {
        this.a = i;
        this.b = yt2Var;
        this.c = runnable;
        this.d = zpdVar;
    }
}
