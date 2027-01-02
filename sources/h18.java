// default package

import android.graphics.Bitmap;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class h18 {
    public final /* synthetic */ byte a = 1;
    public byte b;
    public final Object c;
    public final Object d;
    public final Object e;

    public h18(Bitmap bitmap) {
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.b = (byte) 16;
        ArrayList arrayList2 = new ArrayList();
        this.e = arrayList2;
        if (bitmap.isRecycled()) {
            ld6.l("Bitmap is not valid");
            throw null;
        }
        arrayList2.add(m7g.h);
        this.c = bitmap;
        arrayList.add(zqe.d);
        arrayList.add(zqe.e);
        arrayList.add(zqe.f);
        arrayList.add(zqe.g);
        arrayList.add(zqe.h);
        arrayList.add(zqe.i);
    }

    public final m7g a() {
        ArrayList arrayList;
        m7g m7gVar;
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
        ll2 ll2Var = new ll2(iArr, this.b, arrayList2.isEmpty() ? null : (g18[]) arrayList2.toArray(new g18[arrayList2.size()]));
        if (createScaledBitmap != bitmap) {
            createScaledBitmap.recycle();
        }
        ArrayList arrayList3 = (ArrayList) ll2Var.d;
        ArrayList arrayList4 = (ArrayList) this.d;
        m7g m7gVar2 = new m7g(arrayList3, arrayList4);
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) m7gVar2.d;
        int size = arrayList4.size();
        int i2 = 0;
        while (i2 < size) {
            zqe zqeVar = (zqe) arrayList4.get(i2);
            float[] fArr = zqeVar.c;
            float[] fArr2 = zqeVar.a;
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
            cu cuVar = (cu) m7gVar2.c;
            ArrayList arrayList5 = (ArrayList) m7gVar2.b;
            int size2 = arrayList5.size();
            int i5 = i;
            float f5 = 0.0f;
            i18 i18Var = null;
            while (i5 < size2) {
                i18 i18Var2 = (i18) arrayList5.get(i5);
                float[] b = i18Var2.b();
                float f6 = b[1];
                float f7 = f;
                float[] fArr3 = zqeVar.b;
                if (f6 >= fArr2[i5] && f6 <= fArr2[2]) {
                    float f8 = b[2];
                    if (f8 >= fArr3[i5] && f8 <= fArr3[2] && !sparseBooleanArray.get(i18Var2.d)) {
                        float[] b2 = i18Var2.b();
                        arrayList = arrayList4;
                        i18 i18Var3 = (i18) m7gVar2.e;
                        int i6 = i18Var3 != null ? i18Var3.e : 1;
                        m7gVar = m7gVar2;
                        float[] fArr4 = zqeVar.c;
                        float f9 = fArr4[i5];
                        float abs = f9 > f7 ? (1.0f - Math.abs(b2[1] - fArr2[1])) * f9 : f7;
                        float f10 = fArr4[1];
                        float abs2 = f10 > f7 ? (1.0f - Math.abs(b2[2] - fArr3[1])) * f10 : f7;
                        float f11 = fArr4[2];
                        float f12 = abs + abs2 + (f11 > f7 ? (i18Var2.e / i6) * f11 : f7);
                        if (i18Var == null || f12 > f5) {
                            i18Var = i18Var2;
                            f5 = f12;
                        }
                        i5++;
                        f = f7;
                        arrayList4 = arrayList;
                        m7gVar2 = m7gVar;
                    }
                }
                arrayList = arrayList4;
                m7gVar = m7gVar2;
                i5++;
                f = f7;
                arrayList4 = arrayList;
                m7gVar2 = m7gVar;
            }
            ArrayList arrayList6 = arrayList4;
            m7g m7gVar3 = m7gVar2;
            if (i18Var != null) {
                sparseBooleanArray.append(i18Var.d, true);
            }
            cuVar.put(zqeVar, i18Var);
            i2++;
            i = i5;
            arrayList4 = arrayList6;
            m7gVar2 = m7gVar3;
        }
        m7g m7gVar4 = m7gVar2;
        sparseBooleanArray.clear();
        return m7gVar4;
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
        tvg tvgVar = (tvg) this.e;
        if (z) {
            tvgVar.E(jq7.m1, 28, xwg.p);
            fug.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            tvgVar.E(95, 28, xwg.p);
            fug.i("BillingClientTesting", "An error occurred while retrieving billing override.", th);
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
    public h18(int i, int[] iArr, String[] strArr, String str) {
        this.b = i;
        this.c = iArr;
        this.d = strArr;
        this.e = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public h18(tvg tvgVar, int i, dt2 dt2Var, Runnable runnable) {
        this.b = i;
        this.c = dt2Var;
        this.d = runnable;
        this.e = tvgVar;
    }
}
