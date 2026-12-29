// default package

import android.graphics.Bitmap;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class h88 {
    public final /* synthetic */ byte a = 1;
    public byte b;
    public final Object c;
    public final Object d;
    public final Object e;

    public h88(Bitmap bitmap) {
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.b = (byte) 16;
        ArrayList arrayList2 = new ArrayList();
        this.e = arrayList2;
        if (bitmap.isRecycled()) {
            ej6.j("Bitmap is not valid");
            throw null;
        }
        arrayList2.add(zzf.h);
        this.c = bitmap;
        arrayList.add(rhe.d);
        arrayList.add(rhe.e);
        arrayList.add(rhe.f);
        arrayList.add(rhe.g);
        arrayList.add(rhe.h);
        arrayList.add(rhe.i);
    }

    public final zzf a() {
        ArrayList arrayList;
        zzf zzfVar;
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
        vn2 vn2Var = new vn2(iArr, this.b, arrayList2.isEmpty() ? null : (g88[]) arrayList2.toArray(new g88[arrayList2.size()]));
        if (createScaledBitmap != bitmap) {
            createScaledBitmap.recycle();
        }
        ArrayList arrayList3 = (ArrayList) vn2Var.d;
        ArrayList arrayList4 = (ArrayList) this.d;
        zzf zzfVar2 = new zzf(arrayList3, arrayList4);
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) zzfVar2.d;
        int size = arrayList4.size();
        int i2 = 0;
        while (i2 < size) {
            rhe rheVar = (rhe) arrayList4.get(i2);
            float[] fArr = rheVar.c;
            float[] fArr2 = rheVar.a;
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
            bu buVar = (bu) zzfVar2.c;
            ArrayList arrayList5 = (ArrayList) zzfVar2.b;
            int size2 = arrayList5.size();
            int i5 = i;
            float f5 = 0.0f;
            i88 i88Var = null;
            while (i5 < size2) {
                i88 i88Var2 = (i88) arrayList5.get(i5);
                float[] b = i88Var2.b();
                float f6 = b[1];
                float f7 = f;
                float[] fArr3 = rheVar.b;
                if (f6 >= fArr2[i5] && f6 <= fArr2[2]) {
                    float f8 = b[2];
                    if (f8 >= fArr3[i5] && f8 <= fArr3[2] && !sparseBooleanArray.get(i88Var2.d)) {
                        float[] b2 = i88Var2.b();
                        arrayList = arrayList4;
                        i88 i88Var3 = (i88) zzfVar2.e;
                        int i6 = i88Var3 != null ? i88Var3.e : 1;
                        zzfVar = zzfVar2;
                        float[] fArr4 = rheVar.c;
                        float f9 = fArr4[i5];
                        float abs = f9 > f7 ? (1.0f - Math.abs(b2[1] - fArr2[1])) * f9 : f7;
                        float f10 = fArr4[1];
                        float abs2 = f10 > f7 ? (1.0f - Math.abs(b2[2] - fArr3[1])) * f10 : f7;
                        float f11 = fArr4[2];
                        float f12 = abs + abs2 + (f11 > f7 ? (i88Var2.e / i6) * f11 : f7);
                        if (i88Var == null || f12 > f5) {
                            i88Var = i88Var2;
                            f5 = f12;
                        }
                        i5++;
                        f = f7;
                        arrayList4 = arrayList;
                        zzfVar2 = zzfVar;
                    }
                }
                arrayList = arrayList4;
                zzfVar = zzfVar2;
                i5++;
                f = f7;
                arrayList4 = arrayList;
                zzfVar2 = zzfVar;
            }
            ArrayList arrayList6 = arrayList4;
            zzf zzfVar3 = zzfVar2;
            if (i88Var != null) {
                sparseBooleanArray.append(i88Var.d, true);
            }
            buVar.put(rheVar, i88Var);
            i2++;
            i = i5;
            arrayList4 = arrayList6;
            zzfVar2 = zzfVar3;
        }
        zzf zzfVar4 = zzfVar2;
        sparseBooleanArray.clear();
        return zzfVar4;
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
        log logVar = (log) this.e;
        if (z) {
            logVar.E(ex7.m1, 28, qpg.p);
            xmg.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            logVar.E(95, 28, qpg.p);
            xmg.i("BillingClientTesting", "An error occurred while retrieving billing override.", th);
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
    public h88(int i, int[] iArr, String[] strArr, String str) {
        this.b = i;
        this.c = iArr;
        this.d = strArr;
        this.e = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public h88(log logVar, int i, pv2 pv2Var, Runnable runnable) {
        this.b = i;
        this.c = pv2Var;
        this.d = runnable;
        this.e = logVar;
    }
}
