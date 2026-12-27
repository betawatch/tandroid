// default package

import android.graphics.Bitmap;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class je8 {
    public final /* synthetic */ byte a = 1;
    public byte b;
    public final Object c;
    public final Object d;
    public final Object e;

    public je8(Bitmap bitmap) {
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.b = (byte) 16;
        ArrayList arrayList2 = new ArrayList();
        this.e = arrayList2;
        if (bitmap.isRecycled()) {
            po6.j("Bitmap is not valid");
            throw null;
        }
        arrayList2.add(t5f.h);
        this.c = bitmap;
        arrayList.add(ind.d);
        arrayList.add(ind.e);
        arrayList.add(ind.f);
        arrayList.add(ind.g);
        arrayList.add(ind.h);
        arrayList.add(ind.i);
    }

    public final t5f a() {
        ArrayList arrayList;
        t5f t5fVar;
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
        jq2 jq2Var = new jq2(iArr, this.b, arrayList2.isEmpty() ? null : (ie8[]) arrayList2.toArray(new ie8[arrayList2.size()]));
        if (createScaledBitmap != bitmap) {
            createScaledBitmap.recycle();
        }
        ArrayList arrayList3 = (ArrayList) jq2Var.d;
        ArrayList arrayList4 = (ArrayList) this.d;
        t5f t5fVar2 = new t5f(arrayList3, arrayList4);
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) t5fVar2.d;
        int size = arrayList4.size();
        int i2 = 0;
        while (i2 < size) {
            ind indVar = (ind) arrayList4.get(i2);
            float[] fArr = indVar.c;
            float[] fArr2 = indVar.a;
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
            pu puVar = (pu) t5fVar2.c;
            ArrayList arrayList5 = (ArrayList) t5fVar2.b;
            int size2 = arrayList5.size();
            int i5 = i;
            float f5 = 0.0f;
            ke8 ke8Var = null;
            while (i5 < size2) {
                ke8 ke8Var2 = (ke8) arrayList5.get(i5);
                float[] b = ke8Var2.b();
                float f6 = b[1];
                float f7 = f;
                float[] fArr3 = indVar.b;
                if (f6 >= fArr2[i5] && f6 <= fArr2[2]) {
                    float f8 = b[2];
                    if (f8 >= fArr3[i5] && f8 <= fArr3[2] && !sparseBooleanArray.get(ke8Var2.d)) {
                        float[] b2 = ke8Var2.b();
                        arrayList = arrayList4;
                        ke8 ke8Var3 = (ke8) t5fVar2.e;
                        int i6 = ke8Var3 != null ? ke8Var3.e : 1;
                        t5fVar = t5fVar2;
                        float[] fArr4 = indVar.c;
                        float f9 = fArr4[i5];
                        float abs = f9 > f7 ? (1.0f - Math.abs(b2[1] - fArr2[1])) * f9 : f7;
                        float f10 = fArr4[1];
                        float abs2 = f10 > f7 ? (1.0f - Math.abs(b2[2] - fArr3[1])) * f10 : f7;
                        float f11 = fArr4[2];
                        float f12 = abs + abs2 + (f11 > f7 ? (ke8Var2.e / i6) * f11 : f7);
                        if (ke8Var == null || f12 > f5) {
                            ke8Var = ke8Var2;
                            f5 = f12;
                        }
                        i5++;
                        f = f7;
                        arrayList4 = arrayList;
                        t5fVar2 = t5fVar;
                    }
                }
                arrayList = arrayList4;
                t5fVar = t5fVar2;
                i5++;
                f = f7;
                arrayList4 = arrayList;
                t5fVar2 = t5fVar;
            }
            ArrayList arrayList6 = arrayList4;
            t5f t5fVar3 = t5fVar2;
            if (ke8Var != null) {
                sparseBooleanArray.append(ke8Var.d, true);
            }
            puVar.put(indVar, ke8Var);
            i2++;
            i = i5;
            arrayList4 = arrayList6;
            t5fVar2 = t5fVar3;
        }
        t5f t5fVar4 = t5fVar2;
        sparseBooleanArray.clear();
        return t5fVar4;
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
        juf jufVar = (juf) this.e;
        if (z) {
            jufVar.E(e38.m1, 28, pvf.p);
            vsf.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            jufVar.E(95, 28, pvf.p);
            vsf.i("BillingClientTesting", "An error occurred while retrieving billing override.", th);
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
    public je8(int i, int[] iArr, String[] strArr, String str) {
        this.b = i;
        this.c = iArr;
        this.d = strArr;
        this.e = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public je8(juf jufVar, int i, gy2 gy2Var, Runnable runnable) {
        this.b = i;
        this.c = gy2Var;
        this.d = runnable;
        this.e = jufVar;
    }
}
