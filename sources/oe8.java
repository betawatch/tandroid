// default package

import android.graphics.Bitmap;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class oe8 {
    public final /* synthetic */ byte a = 1;
    public byte b;
    public final Object c;
    public final Object d;
    public final Object e;

    public oe8(Bitmap bitmap) {
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.b = (byte) 16;
        ArrayList arrayList2 = new ArrayList();
        this.e = arrayList2;
        if (bitmap.isRecycled()) {
            wo6.j("Bitmap is not valid");
            throw null;
        }
        arrayList2.add(omd.h);
        this.c = bitmap;
        arrayList.add(d4c.d);
        arrayList.add(d4c.e);
        arrayList.add(d4c.f);
        arrayList.add(d4c.g);
        arrayList.add(d4c.h);
        arrayList.add(d4c.i);
    }

    public final omd a() {
        ArrayList arrayList;
        omd omdVar;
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
        rq2 rq2Var = new rq2(iArr, this.b, arrayList2.isEmpty() ? null : (ne8[]) arrayList2.toArray(new ne8[arrayList2.size()]));
        if (createScaledBitmap != bitmap) {
            createScaledBitmap.recycle();
        }
        ArrayList arrayList3 = (ArrayList) rq2Var.d;
        ArrayList arrayList4 = (ArrayList) this.d;
        omd omdVar2 = new omd(arrayList3, arrayList4);
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) omdVar2.d;
        int size = arrayList4.size();
        int i2 = 0;
        while (i2 < size) {
            d4c d4cVar = (d4c) arrayList4.get(i2);
            float[] fArr = d4cVar.c;
            float[] fArr2 = d4cVar.a;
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
            ru ruVar = (ru) omdVar2.c;
            ArrayList arrayList5 = (ArrayList) omdVar2.b;
            int size2 = arrayList5.size();
            int i5 = i;
            float f5 = 0.0f;
            pe8 pe8Var = null;
            while (i5 < size2) {
                pe8 pe8Var2 = (pe8) arrayList5.get(i5);
                float[] b = pe8Var2.b();
                float f6 = b[1];
                float f7 = f;
                float[] fArr3 = d4cVar.b;
                if (f6 >= fArr2[i5] && f6 <= fArr2[2]) {
                    float f8 = b[2];
                    if (f8 >= fArr3[i5] && f8 <= fArr3[2] && !sparseBooleanArray.get(pe8Var2.d)) {
                        float[] b2 = pe8Var2.b();
                        arrayList = arrayList4;
                        pe8 pe8Var3 = (pe8) omdVar2.e;
                        int i6 = pe8Var3 != null ? pe8Var3.e : 1;
                        omdVar = omdVar2;
                        float[] fArr4 = d4cVar.c;
                        float f9 = fArr4[i5];
                        float abs = f9 > f7 ? (1.0f - Math.abs(b2[1] - fArr2[1])) * f9 : f7;
                        float f10 = fArr4[1];
                        float abs2 = f10 > f7 ? (1.0f - Math.abs(b2[2] - fArr3[1])) * f10 : f7;
                        float f11 = fArr4[2];
                        float f12 = abs + abs2 + (f11 > f7 ? (pe8Var2.e / i6) * f11 : f7);
                        if (pe8Var == null || f12 > f5) {
                            pe8Var = pe8Var2;
                            f5 = f12;
                        }
                        i5++;
                        f = f7;
                        arrayList4 = arrayList;
                        omdVar2 = omdVar;
                    }
                }
                arrayList = arrayList4;
                omdVar = omdVar2;
                i5++;
                f = f7;
                arrayList4 = arrayList;
                omdVar2 = omdVar;
            }
            ArrayList arrayList6 = arrayList4;
            omd omdVar3 = omdVar2;
            if (pe8Var != null) {
                sparseBooleanArray.append(pe8Var.d, true);
            }
            ruVar.put(d4cVar, pe8Var);
            i2++;
            i = i5;
            arrayList4 = arrayList6;
            omdVar2 = omdVar3;
        }
        omd omdVar4 = omdVar2;
        sparseBooleanArray.clear();
        return omdVar4;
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
        cbe cbeVar = (cbe) this.e;
        if (z) {
            cbeVar.E(j38.m1, 28, hce.p);
            o9e.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            cbeVar.E(95, 28, hce.p);
            o9e.i("BillingClientTesting", "An error occurred while retrieving billing override.", th);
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
    public oe8(int i, String str, int[] iArr, String[] strArr) {
        this.b = i;
        this.c = iArr;
        this.d = strArr;
        this.e = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public oe8(cbe cbeVar, int i, oy2 oy2Var, Runnable runnable) {
        this.b = i;
        this.c = oy2Var;
        this.d = runnable;
        this.e = cbeVar;
    }
}
