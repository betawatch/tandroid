// default package

import android.graphics.Bitmap;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class od8 {
    public final /* synthetic */ byte a = 1;
    public byte b;
    public final Object c;
    public final Object d;
    public final Object e;

    public od8(Bitmap bitmap) {
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.b = (byte) 16;
        ArrayList arrayList2 = new ArrayList();
        this.e = arrayList2;
        if (bitmap.isRecycled()) {
            to6.k("Bitmap is not valid");
            throw null;
        }
        arrayList2.add(fld.h);
        this.c = bitmap;
        arrayList.add(x2c.d);
        arrayList.add(x2c.e);
        arrayList.add(x2c.f);
        arrayList.add(x2c.g);
        arrayList.add(x2c.h);
        arrayList.add(x2c.i);
    }

    public final fld a() {
        ArrayList arrayList;
        fld fldVar;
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
        pq2 pq2Var = new pq2(iArr, this.b, arrayList2.isEmpty() ? null : (nd8[]) arrayList2.toArray(new nd8[arrayList2.size()]));
        if (createScaledBitmap != bitmap) {
            createScaledBitmap.recycle();
        }
        ArrayList arrayList3 = (ArrayList) pq2Var.d;
        ArrayList arrayList4 = (ArrayList) this.d;
        fld fldVar2 = new fld(arrayList3, arrayList4);
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) fldVar2.d;
        int size = arrayList4.size();
        int i2 = 0;
        while (i2 < size) {
            x2c x2cVar = (x2c) arrayList4.get(i2);
            float[] fArr = x2cVar.c;
            float[] fArr2 = x2cVar.a;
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
            ru ruVar = (ru) fldVar2.c;
            ArrayList arrayList5 = (ArrayList) fldVar2.b;
            int size2 = arrayList5.size();
            int i5 = i;
            float f5 = 0.0f;
            pd8 pd8Var = null;
            while (i5 < size2) {
                pd8 pd8Var2 = (pd8) arrayList5.get(i5);
                float[] b = pd8Var2.b();
                float f6 = b[1];
                float f7 = f;
                float[] fArr3 = x2cVar.b;
                if (f6 >= fArr2[i5] && f6 <= fArr2[2]) {
                    float f8 = b[2];
                    if (f8 >= fArr3[i5] && f8 <= fArr3[2] && !sparseBooleanArray.get(pd8Var2.d)) {
                        float[] b2 = pd8Var2.b();
                        arrayList = arrayList4;
                        pd8 pd8Var3 = (pd8) fldVar2.e;
                        int i6 = pd8Var3 != null ? pd8Var3.e : 1;
                        fldVar = fldVar2;
                        float[] fArr4 = x2cVar.c;
                        float f9 = fArr4[i5];
                        float abs = f9 > f7 ? (1.0f - Math.abs(b2[1] - fArr2[1])) * f9 : f7;
                        float f10 = fArr4[1];
                        float abs2 = f10 > f7 ? (1.0f - Math.abs(b2[2] - fArr3[1])) * f10 : f7;
                        float f11 = fArr4[2];
                        float f12 = abs + abs2 + (f11 > f7 ? (pd8Var2.e / i6) * f11 : f7);
                        if (pd8Var == null || f12 > f5) {
                            pd8Var = pd8Var2;
                            f5 = f12;
                        }
                        i5++;
                        f = f7;
                        arrayList4 = arrayList;
                        fldVar2 = fldVar;
                    }
                }
                arrayList = arrayList4;
                fldVar = fldVar2;
                i5++;
                f = f7;
                arrayList4 = arrayList;
                fldVar2 = fldVar;
            }
            ArrayList arrayList6 = arrayList4;
            fld fldVar3 = fldVar2;
            if (pd8Var != null) {
                sparseBooleanArray.append(pd8Var.d, true);
            }
            ruVar.put(x2cVar, pd8Var);
            i2++;
            i = i5;
            arrayList4 = arrayList6;
            fldVar2 = fldVar3;
        }
        fld fldVar4 = fldVar2;
        sparseBooleanArray.clear();
        return fldVar4;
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
        t9e t9eVar = (t9e) this.e;
        if (z) {
            t9eVar.E(v28.m1, 28, zae.p);
            f8e.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            t9eVar.E(95, 28, zae.p);
            f8e.i("BillingClientTesting", "An error occurred while retrieving billing override.", th);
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
    public od8(int i, String str, int[] iArr, String[] strArr) {
        this.b = i;
        this.c = iArr;
        this.d = strArr;
        this.e = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public od8(t9e t9eVar, int i, my2 my2Var, Runnable runnable) {
        this.b = i;
        this.c = my2Var;
        this.d = runnable;
        this.e = t9eVar;
    }
}
