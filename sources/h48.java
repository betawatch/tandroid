// default package

import android.graphics.Bitmap;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class h48 {
    public final /* synthetic */ byte a = 1;
    public byte b;
    public final Object c;
    public final Object d;
    public final Object e;

    public h48(Bitmap bitmap) {
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.b = (byte) 16;
        ArrayList arrayList2 = new ArrayList();
        this.e = arrayList2;
        if (bitmap.isRecycled()) {
            eg6.i("Bitmap is not valid");
            throw null;
        }
        arrayList2.add(z6d.h);
        this.c = bitmap;
        arrayList.add(lrb.d);
        arrayList.add(lrb.e);
        arrayList.add(lrb.f);
        arrayList.add(lrb.g);
        arrayList.add(lrb.h);
        arrayList.add(lrb.i);
    }

    public final z6d a() {
        ArrayList arrayList;
        z6d z6dVar;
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
        vn2 vn2Var = new vn2(iArr, this.b, arrayList2.isEmpty() ? null : (g48[]) arrayList2.toArray(new g48[arrayList2.size()]));
        if (createScaledBitmap != bitmap) {
            createScaledBitmap.recycle();
        }
        ArrayList arrayList3 = (ArrayList) vn2Var.d;
        ArrayList arrayList4 = (ArrayList) this.d;
        z6d z6dVar2 = new z6d(arrayList3, arrayList4);
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) z6dVar2.d;
        int size = arrayList4.size();
        int i2 = 0;
        while (i2 < size) {
            lrb lrbVar = (lrb) arrayList4.get(i2);
            float[] fArr = lrbVar.c;
            float[] fArr2 = lrbVar.a;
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
            ht htVar = (ht) z6dVar2.c;
            ArrayList arrayList5 = (ArrayList) z6dVar2.b;
            int size2 = arrayList5.size();
            int i5 = i;
            float f5 = 0.0f;
            i48 i48Var = null;
            while (i5 < size2) {
                i48 i48Var2 = (i48) arrayList5.get(i5);
                float[] b = i48Var2.b();
                float f6 = b[1];
                float f7 = f;
                float[] fArr3 = lrbVar.b;
                if (f6 >= fArr2[i5] && f6 <= fArr2[2]) {
                    float f8 = b[2];
                    if (f8 >= fArr3[i5] && f8 <= fArr3[2] && !sparseBooleanArray.get(i48Var2.d)) {
                        float[] b2 = i48Var2.b();
                        arrayList = arrayList4;
                        i48 i48Var3 = (i48) z6dVar2.e;
                        int i6 = i48Var3 != null ? i48Var3.e : 1;
                        z6dVar = z6dVar2;
                        float[] fArr4 = lrbVar.c;
                        float f9 = fArr4[i5];
                        float abs = f9 > f7 ? (1.0f - Math.abs(b2[1] - fArr2[1])) * f9 : f7;
                        float f10 = fArr4[1];
                        float abs2 = f10 > f7 ? (1.0f - Math.abs(b2[2] - fArr3[1])) * f10 : f7;
                        float f11 = fArr4[2];
                        float f12 = abs + abs2 + (f11 > f7 ? (i48Var2.e / i6) * f11 : f7);
                        if (i48Var == null || f12 > f5) {
                            i48Var = i48Var2;
                            f5 = f12;
                        }
                        i5++;
                        f = f7;
                        arrayList4 = arrayList;
                        z6dVar2 = z6dVar;
                    }
                }
                arrayList = arrayList4;
                z6dVar = z6dVar2;
                i5++;
                f = f7;
                arrayList4 = arrayList;
                z6dVar2 = z6dVar;
            }
            ArrayList arrayList6 = arrayList4;
            z6d z6dVar3 = z6dVar2;
            if (i48Var != null) {
                sparseBooleanArray.append(i48Var.d, true);
            }
            htVar.put(lrbVar, i48Var);
            i2++;
            i = i5;
            arrayList4 = arrayList6;
            z6dVar2 = z6dVar3;
        }
        z6d z6dVar4 = z6dVar2;
        sparseBooleanArray.clear();
        return z6dVar4;
    }

    public final void b(Throwable th) {
        boolean z = th instanceof TimeoutException;
        pvd pvdVar = (pvd) this.e;
        if (z) {
            pvdVar.F(yt7.m1, 28, uwd.p);
            bud.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            pvdVar.F(95, 28, uwd.p);
            bud.i("BillingClientTesting", "An error occurred while retrieving billing override.", th);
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
    public h48(int i, String str, int[] iArr, String[] strArr) {
        this.b = i;
        this.c = iArr;
        this.d = strArr;
        this.e = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public h48(pvd pvdVar, int i, pv2 pv2Var, Runnable runnable) {
        this.b = i;
        this.c = pv2Var;
        this.d = runnable;
        this.e = pvdVar;
    }
}
