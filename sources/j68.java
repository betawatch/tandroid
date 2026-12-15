// default package

import android.graphics.Bitmap;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.concurrent.TimeoutException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class j68 {
    public final /* synthetic */ byte a = 1;
    public byte b;
    public final Object c;
    public final Object d;
    public final Object e;

    public j68(Bitmap bitmap) {
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.b = (byte) 16;
        ArrayList arrayList2 = new ArrayList();
        this.e = arrayList2;
        if (bitmap.isRecycled()) {
            hi6.j("Bitmap is not valid");
            throw null;
        }
        arrayList2.add(q9d.f);
        this.c = bitmap;
        arrayList.add(ytb.d);
        arrayList.add(ytb.e);
        arrayList.add(ytb.f);
        arrayList.add(ytb.g);
        arrayList.add(ytb.h);
        arrayList.add(ytb.i);
    }

    public final q9d a() {
        ArrayList arrayList;
        q9d q9dVar;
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
        mo2 mo2Var = new mo2(iArr, this.b, arrayList2.isEmpty() ? null : (i68[]) arrayList2.toArray(new i68[arrayList2.size()]));
        if (createScaledBitmap != bitmap) {
            createScaledBitmap.recycle();
        }
        ArrayList arrayList3 = (ArrayList) mo2Var.d;
        ArrayList arrayList4 = (ArrayList) this.d;
        q9d q9dVar2 = new q9d();
        q9dVar2.a = arrayList3;
        q9dVar2.c = new SparseBooleanArray();
        q9dVar2.b = new pt(0);
        int size = arrayList3.size();
        int i2 = TLObject.FLAG_31;
        k68 k68Var = null;
        for (int i3 = 0; i3 < size; i3++) {
            k68 k68Var2 = (k68) arrayList3.get(i3);
            int i4 = k68Var2.e;
            if (i4 > i2) {
                k68Var = k68Var2;
                i2 = i4;
            }
        }
        q9dVar2.d = k68Var;
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) q9dVar2.c;
        int size2 = arrayList4.size();
        int i5 = 0;
        while (i5 < size2) {
            ytb ytbVar = (ytb) arrayList4.get(i5);
            float[] fArr = ytbVar.c;
            float[] fArr2 = ytbVar.a;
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
            pt ptVar = (pt) q9dVar2.b;
            ArrayList arrayList5 = (ArrayList) q9dVar2.a;
            int size3 = arrayList5.size();
            int i8 = i;
            float f5 = 0.0f;
            k68 k68Var3 = null;
            while (i8 < size3) {
                k68 k68Var4 = (k68) arrayList5.get(i8);
                float[] b = k68Var4.b();
                float f6 = b[1];
                float f7 = f;
                float[] fArr3 = ytbVar.b;
                if (f6 >= fArr2[i8] && f6 <= fArr2[2]) {
                    float f8 = b[2];
                    if (f8 >= fArr3[i8] && f8 <= fArr3[2] && !sparseBooleanArray.get(k68Var4.d)) {
                        float[] b2 = k68Var4.b();
                        arrayList = arrayList4;
                        k68 k68Var5 = (k68) q9dVar2.d;
                        int i9 = k68Var5 != null ? k68Var5.e : 1;
                        q9dVar = q9dVar2;
                        float[] fArr4 = ytbVar.c;
                        float f9 = fArr4[i8];
                        float abs = f9 > f7 ? (1.0f - Math.abs(b2[1] - fArr2[1])) * f9 : f7;
                        float f10 = fArr4[1];
                        float abs2 = f10 > f7 ? (1.0f - Math.abs(b2[2] - fArr3[1])) * f10 : f7;
                        float f11 = fArr4[2];
                        float f12 = abs + abs2 + (f11 > f7 ? (k68Var4.e / i9) * f11 : f7);
                        if (k68Var3 == null || f12 > f5) {
                            k68Var3 = k68Var4;
                            f5 = f12;
                        }
                        i8++;
                        f = f7;
                        arrayList4 = arrayList;
                        q9dVar2 = q9dVar;
                    }
                }
                arrayList = arrayList4;
                q9dVar = q9dVar2;
                i8++;
                f = f7;
                arrayList4 = arrayList;
                q9dVar2 = q9dVar;
            }
            ArrayList arrayList6 = arrayList4;
            q9d q9dVar3 = q9dVar2;
            if (k68Var3 != null) {
                sparseBooleanArray.append(k68Var3.d, true);
            }
            ptVar.put(ytbVar, k68Var3);
            i5++;
            i = i8;
            arrayList4 = arrayList6;
            q9dVar2 = q9dVar3;
        }
        q9d q9dVar4 = q9dVar2;
        sparseBooleanArray.clear();
        return q9dVar4;
    }

    public final void b(Throwable th) {
        boolean z = th instanceof TimeoutException;
        fyd fydVar = (fyd) this.e;
        if (z) {
            fydVar.F(sv7.m1, 28, kzd.p);
            qwd.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            fydVar.F(95, 28, kzd.p);
            qwd.i("BillingClientTesting", "An error occurred while retrieving billing override.", th);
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
    public j68(int i, String str, int[] iArr, String[] strArr) {
        this.b = i;
        this.c = iArr;
        this.d = strArr;
        this.e = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public j68(fyd fydVar, int i, fw2 fw2Var, Runnable runnable) {
        this.b = i;
        this.c = fw2Var;
        this.d = runnable;
        this.e = fydVar;
    }
}
