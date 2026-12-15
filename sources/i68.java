// default package

import android.graphics.Bitmap;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.concurrent.TimeoutException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class i68 {
    public final /* synthetic */ byte a = 1;
    public byte b;
    public final Object c;
    public final Object d;
    public final Object e;

    public i68(Bitmap bitmap) {
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.b = (byte) 16;
        ArrayList arrayList2 = new ArrayList();
        this.e = arrayList2;
        if (bitmap.isRecycled()) {
            gi6.j("Bitmap is not valid");
            throw null;
        }
        arrayList2.add(o9d.f);
        this.c = bitmap;
        arrayList.add(vtb.d);
        arrayList.add(vtb.e);
        arrayList.add(vtb.f);
        arrayList.add(vtb.g);
        arrayList.add(vtb.h);
        arrayList.add(vtb.i);
    }

    public final o9d a() {
        ArrayList arrayList;
        o9d o9dVar;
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
        mo2 mo2Var = new mo2(iArr, this.b, arrayList2.isEmpty() ? null : (h68[]) arrayList2.toArray(new h68[arrayList2.size()]));
        if (createScaledBitmap != bitmap) {
            createScaledBitmap.recycle();
        }
        ArrayList arrayList3 = (ArrayList) mo2Var.d;
        ArrayList arrayList4 = (ArrayList) this.d;
        o9d o9dVar2 = new o9d();
        o9dVar2.a = arrayList3;
        o9dVar2.c = new SparseBooleanArray();
        o9dVar2.b = new pt(0);
        int size = arrayList3.size();
        int i2 = TLObject.FLAG_31;
        j68 j68Var = null;
        for (int i3 = 0; i3 < size; i3++) {
            j68 j68Var2 = (j68) arrayList3.get(i3);
            int i4 = j68Var2.e;
            if (i4 > i2) {
                j68Var = j68Var2;
                i2 = i4;
            }
        }
        o9dVar2.d = j68Var;
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) o9dVar2.c;
        int size2 = arrayList4.size();
        int i5 = 0;
        while (i5 < size2) {
            vtb vtbVar = (vtb) arrayList4.get(i5);
            float[] fArr = vtbVar.c;
            float[] fArr2 = vtbVar.a;
            int length = fArr.length;
            float f = 0.0f;
            float f2 = 0.0f;
            for (int i6 = i; i6 < length; i6++) {
                float f3 = fArr[i6];
                if (f3 > 0.0f) {
                    f2 += f3;
                }
            }
            if (f2 != 0.0f) {
                int length2 = fArr.length;
                for (int i7 = i; i7 < length2; i7++) {
                    float f4 = fArr[i7];
                    if (f4 > 0.0f) {
                        fArr[i7] = f4 / f2;
                    }
                }
            }
            pt ptVar = (pt) o9dVar2.b;
            ArrayList arrayList5 = (ArrayList) o9dVar2.a;
            int size3 = arrayList5.size();
            int i8 = i;
            float f5 = 0.0f;
            j68 j68Var3 = null;
            while (i8 < size3) {
                j68 j68Var4 = (j68) arrayList5.get(i8);
                float[] b = j68Var4.b();
                float f6 = b[1];
                float f7 = f;
                float[] fArr3 = vtbVar.b;
                if (f6 >= fArr2[i8] && f6 <= fArr2[2]) {
                    float f8 = b[2];
                    if (f8 >= fArr3[i8] && f8 <= fArr3[2] && !sparseBooleanArray.get(j68Var4.d)) {
                        float[] b2 = j68Var4.b();
                        arrayList = arrayList4;
                        j68 j68Var5 = (j68) o9dVar2.d;
                        int i9 = j68Var5 != null ? j68Var5.e : 1;
                        o9dVar = o9dVar2;
                        float[] fArr4 = vtbVar.c;
                        float f9 = fArr4[i8];
                        float abs = f9 > f7 ? (1.0f - Math.abs(b2[1] - fArr2[1])) * f9 : f7;
                        float f10 = fArr4[1];
                        float abs2 = f10 > f7 ? (1.0f - Math.abs(b2[2] - fArr3[1])) * f10 : f7;
                        float f11 = fArr4[2];
                        float f12 = abs + abs2 + (f11 > f7 ? (j68Var4.e / i9) * f11 : f7);
                        if (j68Var3 == null || f12 > f5) {
                            j68Var3 = j68Var4;
                            f5 = f12;
                        }
                        i8++;
                        f = f7;
                        arrayList4 = arrayList;
                        o9dVar2 = o9dVar;
                    }
                }
                arrayList = arrayList4;
                o9dVar = o9dVar2;
                i8++;
                f = f7;
                arrayList4 = arrayList;
                o9dVar2 = o9dVar;
            }
            ArrayList arrayList6 = arrayList4;
            o9d o9dVar3 = o9dVar2;
            if (j68Var3 != null) {
                sparseBooleanArray.append(j68Var3.d, true);
            }
            ptVar.put(vtbVar, j68Var3);
            i5++;
            i = i8;
            arrayList4 = arrayList6;
            o9dVar2 = o9dVar3;
        }
        o9d o9dVar4 = o9dVar2;
        sparseBooleanArray.clear();
        return o9dVar4;
    }

    public final void b(Throwable th) {
        boolean z = th instanceof TimeoutException;
        dyd dydVar = (dyd) this.e;
        if (z) {
            dydVar.F(rv7.m1, 28, izd.p);
            owd.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            dydVar.F(95, 28, izd.p);
            owd.i("BillingClientTesting", "An error occurred while retrieving billing override.", th);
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
    public i68(int i, String str, int[] iArr, String[] strArr) {
        this.b = i;
        this.c = iArr;
        this.d = strArr;
        this.e = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public i68(dyd dydVar, int i, fw2 fw2Var, Runnable runnable) {
        this.b = i;
        this.c = fw2Var;
        this.d = runnable;
        this.e = dydVar;
    }
}
