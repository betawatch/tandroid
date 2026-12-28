// default package

import android.graphics.Bitmap;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class p68 {
    public final /* synthetic */ byte a = 1;
    public byte b;
    public final Object c;
    public final Object d;
    public final Object e;

    public p68(Bitmap bitmap) {
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.b = (byte) 16;
        ArrayList arrayList2 = new ArrayList();
        this.e = arrayList2;
        if (bitmap.isRecycled()) {
            ji6.l("Bitmap is not valid");
            throw null;
        }
        arrayList2.add(ewf.h);
        this.c = bitmap;
        arrayList.add(vee.d);
        arrayList.add(vee.e);
        arrayList.add(vee.f);
        arrayList.add(vee.g);
        arrayList.add(vee.h);
        arrayList.add(vee.i);
    }

    public final ewf a() {
        ArrayList arrayList;
        ewf ewfVar;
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
        un2 un2Var = new un2(iArr, this.b, arrayList2.isEmpty() ? null : (o68[]) arrayList2.toArray(new o68[arrayList2.size()]));
        if (createScaledBitmap != bitmap) {
            createScaledBitmap.recycle();
        }
        ArrayList arrayList3 = (ArrayList) un2Var.d;
        ArrayList arrayList4 = (ArrayList) this.d;
        ewf ewfVar2 = new ewf(arrayList3, arrayList4);
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) ewfVar2.d;
        int size = arrayList4.size();
        int i2 = 0;
        while (i2 < size) {
            vee veeVar = (vee) arrayList4.get(i2);
            float[] fArr = veeVar.c;
            float[] fArr2 = veeVar.a;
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
            bu buVar = (bu) ewfVar2.c;
            ArrayList arrayList5 = (ArrayList) ewfVar2.b;
            int size2 = arrayList5.size();
            int i5 = i;
            float f5 = 0.0f;
            q68 q68Var = null;
            while (i5 < size2) {
                q68 q68Var2 = (q68) arrayList5.get(i5);
                float[] b = q68Var2.b();
                float f6 = b[1];
                float f7 = f;
                float[] fArr3 = veeVar.b;
                if (f6 >= fArr2[i5] && f6 <= fArr2[2]) {
                    float f8 = b[2];
                    if (f8 >= fArr3[i5] && f8 <= fArr3[2] && !sparseBooleanArray.get(q68Var2.d)) {
                        float[] b2 = q68Var2.b();
                        arrayList = arrayList4;
                        q68 q68Var3 = (q68) ewfVar2.e;
                        int i6 = q68Var3 != null ? q68Var3.e : 1;
                        ewfVar = ewfVar2;
                        float[] fArr4 = veeVar.c;
                        float f9 = fArr4[i5];
                        float abs = f9 > f7 ? (1.0f - Math.abs(b2[1] - fArr2[1])) * f9 : f7;
                        float f10 = fArr4[1];
                        float abs2 = f10 > f7 ? (1.0f - Math.abs(b2[2] - fArr3[1])) * f10 : f7;
                        float f11 = fArr4[2];
                        float f12 = abs + abs2 + (f11 > f7 ? (q68Var2.e / i6) * f11 : f7);
                        if (q68Var == null || f12 > f5) {
                            q68Var = q68Var2;
                            f5 = f12;
                        }
                        i5++;
                        f = f7;
                        arrayList4 = arrayList;
                        ewfVar2 = ewfVar;
                    }
                }
                arrayList = arrayList4;
                ewfVar = ewfVar2;
                i5++;
                f = f7;
                arrayList4 = arrayList;
                ewfVar2 = ewfVar;
            }
            ArrayList arrayList6 = arrayList4;
            ewf ewfVar3 = ewfVar2;
            if (q68Var != null) {
                sparseBooleanArray.append(q68Var.d, true);
            }
            buVar.put(veeVar, q68Var);
            i2++;
            i = i5;
            arrayList4 = arrayList6;
            ewfVar2 = ewfVar3;
        }
        ewf ewfVar4 = ewfVar2;
        sparseBooleanArray.clear();
        return ewfVar4;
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
        rkg rkgVar = (rkg) this.e;
        if (z) {
            rkgVar.E(yv7.m1, 28, wlg.p);
            djg.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            rkgVar.E(95, 28, wlg.p);
            djg.i("BillingClientTesting", "An error occurred while retrieving billing override.", th);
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
    public p68(int i, int[] iArr, String[] strArr, String str) {
        this.b = i;
        this.c = iArr;
        this.d = strArr;
        this.e = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public p68(rkg rkgVar, int i, ov2 ov2Var, Runnable runnable) {
        this.b = i;
        this.c = ov2Var;
        this.d = runnable;
        this.e = rkgVar;
    }
}
