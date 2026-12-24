// default package

import android.graphics.Bitmap;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.concurrent.TimeoutException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class c88 {
    public final /* synthetic */ byte a = 1;
    public byte b;
    public final Object c;
    public final Object d;
    public final Object e;

    public c88(Bitmap bitmap) {
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.b = (byte) 16;
        ArrayList arrayList2 = new ArrayList();
        this.e = arrayList2;
        if (bitmap.isRecycled()) {
            vi6.i("Bitmap is not valid");
            throw null;
        }
        arrayList2.add(xcd.f);
        this.c = bitmap;
        arrayList.add(iwb.d);
        arrayList.add(iwb.e);
        arrayList.add(iwb.f);
        arrayList.add(iwb.g);
        arrayList.add(iwb.h);
        arrayList.add(iwb.i);
    }

    public final xcd a() {
        ArrayList arrayList;
        xcd xcdVar;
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
        ko2 ko2Var = new ko2(iArr, this.b, arrayList2.isEmpty() ? null : (b88[]) arrayList2.toArray(new b88[arrayList2.size()]));
        if (createScaledBitmap != bitmap) {
            createScaledBitmap.recycle();
        }
        ArrayList arrayList3 = (ArrayList) ko2Var.d;
        ArrayList arrayList4 = (ArrayList) this.d;
        xcd xcdVar2 = new xcd();
        xcdVar2.a = arrayList3;
        xcdVar2.c = new SparseBooleanArray();
        xcdVar2.b = new pt(0);
        int size = arrayList3.size();
        int i2 = TLObject.FLAG_31;
        d88 d88Var = null;
        for (int i3 = 0; i3 < size; i3++) {
            d88 d88Var2 = (d88) arrayList3.get(i3);
            int i4 = d88Var2.e;
            if (i4 > i2) {
                d88Var = d88Var2;
                i2 = i4;
            }
        }
        xcdVar2.d = d88Var;
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) xcdVar2.c;
        int size2 = arrayList4.size();
        int i5 = 0;
        while (i5 < size2) {
            iwb iwbVar = (iwb) arrayList4.get(i5);
            float[] fArr = iwbVar.c;
            float[] fArr2 = iwbVar.a;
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
            pt ptVar = (pt) xcdVar2.b;
            ArrayList arrayList5 = (ArrayList) xcdVar2.a;
            int size3 = arrayList5.size();
            int i8 = i;
            float f5 = 0.0f;
            d88 d88Var3 = null;
            while (i8 < size3) {
                d88 d88Var4 = (d88) arrayList5.get(i8);
                float[] b = d88Var4.b();
                float f6 = b[1];
                float f7 = f;
                float[] fArr3 = iwbVar.b;
                if (f6 >= fArr2[i8] && f6 <= fArr2[2]) {
                    float f8 = b[2];
                    if (f8 >= fArr3[i8] && f8 <= fArr3[2] && !sparseBooleanArray.get(d88Var4.d)) {
                        float[] b2 = d88Var4.b();
                        arrayList = arrayList4;
                        d88 d88Var5 = (d88) xcdVar2.d;
                        int i9 = d88Var5 != null ? d88Var5.e : 1;
                        xcdVar = xcdVar2;
                        float[] fArr4 = iwbVar.c;
                        float f9 = fArr4[i8];
                        float abs = f9 > f7 ? (1.0f - Math.abs(b2[1] - fArr2[1])) * f9 : f7;
                        float f10 = fArr4[1];
                        float abs2 = f10 > f7 ? (1.0f - Math.abs(b2[2] - fArr3[1])) * f10 : f7;
                        float f11 = fArr4[2];
                        float f12 = abs + abs2 + (f11 > f7 ? (d88Var4.e / i9) * f11 : f7);
                        if (d88Var3 == null || f12 > f5) {
                            d88Var3 = d88Var4;
                            f5 = f12;
                        }
                        i8++;
                        f = f7;
                        arrayList4 = arrayList;
                        xcdVar2 = xcdVar;
                    }
                }
                arrayList = arrayList4;
                xcdVar = xcdVar2;
                i8++;
                f = f7;
                arrayList4 = arrayList;
                xcdVar2 = xcdVar;
            }
            ArrayList arrayList6 = arrayList4;
            xcd xcdVar3 = xcdVar2;
            if (d88Var3 != null) {
                sparseBooleanArray.append(d88Var3.d, true);
            }
            ptVar.put(iwbVar, d88Var3);
            i5++;
            i = i8;
            arrayList4 = arrayList6;
            xcdVar2 = xcdVar3;
        }
        xcd xcdVar4 = xcdVar2;
        sparseBooleanArray.clear();
        return xcdVar4;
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
        r1e r1eVar = (r1e) this.e;
        if (z) {
            r1eVar.E(xw7.m1, 28, w2e.p);
            d0e.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            r1eVar.E(95, 28, w2e.p);
            d0e.i("BillingClientTesting", "An error occurred while retrieving billing override.", th);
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
    public c88(int i, String str, int[] iArr, String[] strArr) {
        this.b = i;
        this.c = iArr;
        this.d = strArr;
        this.e = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c88(r1e r1eVar, int i, dw2 dw2Var, Runnable runnable) {
        this.b = i;
        this.c = dw2Var;
        this.d = runnable;
        this.e = r1eVar;
    }
}
