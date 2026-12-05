// default package

import android.graphics.Bitmap;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class b48 {
    public final /* synthetic */ byte a = 1;
    public byte b;
    public final Object c;
    public final Object d;
    public final Object e;

    public b48(Bitmap bitmap) {
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.b = (byte) 16;
        ArrayList arrayList2 = new ArrayList();
        this.e = arrayList2;
        if (bitmap.isRecycled()) {
            zf6.i("Bitmap is not valid");
            throw null;
        }
        arrayList2.add(s6d.h);
        this.c = bitmap;
        arrayList.add(erb.d);
        arrayList.add(erb.e);
        arrayList.add(erb.f);
        arrayList.add(erb.g);
        arrayList.add(erb.h);
        arrayList.add(erb.i);
    }

    public final s6d a() {
        ArrayList arrayList;
        s6d s6dVar;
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
        rn2 rn2Var = new rn2(iArr, this.b, arrayList2.isEmpty() ? null : (a48[]) arrayList2.toArray(new a48[arrayList2.size()]));
        if (createScaledBitmap != bitmap) {
            createScaledBitmap.recycle();
        }
        ArrayList arrayList3 = (ArrayList) rn2Var.d;
        ArrayList arrayList4 = (ArrayList) this.d;
        s6d s6dVar2 = new s6d(arrayList3, arrayList4);
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) s6dVar2.d;
        int size = arrayList4.size();
        int i2 = 0;
        while (i2 < size) {
            erb erbVar = (erb) arrayList4.get(i2);
            float[] fArr = erbVar.c;
            float[] fArr2 = erbVar.a;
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
            ct ctVar = (ct) s6dVar2.c;
            ArrayList arrayList5 = (ArrayList) s6dVar2.b;
            int size2 = arrayList5.size();
            int i5 = i;
            float f5 = 0.0f;
            c48 c48Var = null;
            while (i5 < size2) {
                c48 c48Var2 = (c48) arrayList5.get(i5);
                float[] b = c48Var2.b();
                float f6 = b[1];
                float f7 = f;
                float[] fArr3 = erbVar.b;
                if (f6 >= fArr2[i5] && f6 <= fArr2[2]) {
                    float f8 = b[2];
                    if (f8 >= fArr3[i5] && f8 <= fArr3[2] && !sparseBooleanArray.get(c48Var2.d)) {
                        float[] b2 = c48Var2.b();
                        arrayList = arrayList4;
                        c48 c48Var3 = (c48) s6dVar2.e;
                        int i6 = c48Var3 != null ? c48Var3.e : 1;
                        s6dVar = s6dVar2;
                        float[] fArr4 = erbVar.c;
                        float f9 = fArr4[i5];
                        float abs = f9 > f7 ? (1.0f - Math.abs(b2[1] - fArr2[1])) * f9 : f7;
                        float f10 = fArr4[1];
                        float abs2 = f10 > f7 ? (1.0f - Math.abs(b2[2] - fArr3[1])) * f10 : f7;
                        float f11 = fArr4[2];
                        float f12 = abs + abs2 + (f11 > f7 ? (c48Var2.e / i6) * f11 : f7);
                        if (c48Var == null || f12 > f5) {
                            c48Var = c48Var2;
                            f5 = f12;
                        }
                        i5++;
                        f = f7;
                        arrayList4 = arrayList;
                        s6dVar2 = s6dVar;
                    }
                }
                arrayList = arrayList4;
                s6dVar = s6dVar2;
                i5++;
                f = f7;
                arrayList4 = arrayList;
                s6dVar2 = s6dVar;
            }
            ArrayList arrayList6 = arrayList4;
            s6d s6dVar3 = s6dVar2;
            if (c48Var != null) {
                sparseBooleanArray.append(c48Var.d, true);
            }
            ctVar.put(erbVar, c48Var);
            i2++;
            i = i5;
            arrayList4 = arrayList6;
            s6dVar2 = s6dVar3;
        }
        s6d s6dVar4 = s6dVar2;
        sparseBooleanArray.clear();
        return s6dVar4;
    }

    public final void b(Throwable th) {
        boolean z = th instanceof TimeoutException;
        kvd kvdVar = (kvd) this.e;
        if (z) {
            kvdVar.F(rt7.m1, 28, pwd.p);
            wtd.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            kvdVar.F(95, 28, pwd.p);
            wtd.i("BillingClientTesting", "An error occurred while retrieving billing override.", th);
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
    public b48(int i, String str, int[] iArr, String[] strArr) {
        this.b = i;
        this.c = iArr;
        this.d = strArr;
        this.e = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b48(kvd kvdVar, int i, lv2 lv2Var, Runnable runnable) {
        this.b = i;
        this.c = lv2Var;
        this.d = runnable;
        this.e = kvdVar;
    }
}
