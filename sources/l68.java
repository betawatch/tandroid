// default package

import android.graphics.Bitmap;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.concurrent.TimeoutException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class l68 {
    public final /* synthetic */ byte a = 1;
    public byte b;
    public final Object c;
    public final Object d;
    public final Object e;

    public l68(Bitmap bitmap) {
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.b = (byte) 16;
        ArrayList arrayList2 = new ArrayList();
        this.e = arrayList2;
        if (bitmap.isRecycled()) {
            ji6.j("Bitmap is not valid");
            throw null;
        }
        arrayList2.add(s9d.f);
        this.c = bitmap;
        arrayList.add(bub.d);
        arrayList.add(bub.e);
        arrayList.add(bub.f);
        arrayList.add(bub.g);
        arrayList.add(bub.h);
        arrayList.add(bub.i);
    }

    public final s9d a() {
        ArrayList arrayList;
        s9d s9dVar;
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
        mo2 mo2Var = new mo2(iArr, this.b, arrayList2.isEmpty() ? null : (k68[]) arrayList2.toArray(new k68[arrayList2.size()]));
        if (createScaledBitmap != bitmap) {
            createScaledBitmap.recycle();
        }
        ArrayList arrayList3 = (ArrayList) mo2Var.d;
        ArrayList arrayList4 = (ArrayList) this.d;
        s9d s9dVar2 = new s9d();
        s9dVar2.a = arrayList3;
        s9dVar2.c = new SparseBooleanArray();
        s9dVar2.b = new pt(0);
        int size = arrayList3.size();
        int i2 = TLObject.FLAG_31;
        m68 m68Var = null;
        for (int i3 = 0; i3 < size; i3++) {
            m68 m68Var2 = (m68) arrayList3.get(i3);
            int i4 = m68Var2.e;
            if (i4 > i2) {
                m68Var = m68Var2;
                i2 = i4;
            }
        }
        s9dVar2.d = m68Var;
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) s9dVar2.c;
        int size2 = arrayList4.size();
        int i5 = 0;
        while (i5 < size2) {
            bub bubVar = (bub) arrayList4.get(i5);
            float[] fArr = bubVar.c;
            float[] fArr2 = bubVar.a;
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
            pt ptVar = (pt) s9dVar2.b;
            ArrayList arrayList5 = (ArrayList) s9dVar2.a;
            int size3 = arrayList5.size();
            int i8 = i;
            float f5 = 0.0f;
            m68 m68Var3 = null;
            while (i8 < size3) {
                m68 m68Var4 = (m68) arrayList5.get(i8);
                float[] b = m68Var4.b();
                float f6 = b[1];
                float f7 = f;
                float[] fArr3 = bubVar.b;
                if (f6 >= fArr2[i8] && f6 <= fArr2[2]) {
                    float f8 = b[2];
                    if (f8 >= fArr3[i8] && f8 <= fArr3[2] && !sparseBooleanArray.get(m68Var4.d)) {
                        float[] b2 = m68Var4.b();
                        arrayList = arrayList4;
                        m68 m68Var5 = (m68) s9dVar2.d;
                        int i9 = m68Var5 != null ? m68Var5.e : 1;
                        s9dVar = s9dVar2;
                        float[] fArr4 = bubVar.c;
                        float f9 = fArr4[i8];
                        float abs = f9 > f7 ? (1.0f - Math.abs(b2[1] - fArr2[1])) * f9 : f7;
                        float f10 = fArr4[1];
                        float abs2 = f10 > f7 ? (1.0f - Math.abs(b2[2] - fArr3[1])) * f10 : f7;
                        float f11 = fArr4[2];
                        float f12 = abs + abs2 + (f11 > f7 ? (m68Var4.e / i9) * f11 : f7);
                        if (m68Var3 == null || f12 > f5) {
                            m68Var3 = m68Var4;
                            f5 = f12;
                        }
                        i8++;
                        f = f7;
                        arrayList4 = arrayList;
                        s9dVar2 = s9dVar;
                    }
                }
                arrayList = arrayList4;
                s9dVar = s9dVar2;
                i8++;
                f = f7;
                arrayList4 = arrayList;
                s9dVar2 = s9dVar;
            }
            ArrayList arrayList6 = arrayList4;
            s9d s9dVar3 = s9dVar2;
            if (m68Var3 != null) {
                sparseBooleanArray.append(m68Var3.d, true);
            }
            ptVar.put(bubVar, m68Var3);
            i5++;
            i = i8;
            arrayList4 = arrayList6;
            s9dVar2 = s9dVar3;
        }
        s9d s9dVar4 = s9dVar2;
        sparseBooleanArray.clear();
        return s9dVar4;
    }

    public final void b(Throwable th) {
        boolean z = th instanceof TimeoutException;
        hyd hydVar = (hyd) this.e;
        if (z) {
            hydVar.F(uv7.m1, 28, mzd.p);
            swd.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            hydVar.F(95, 28, mzd.p);
            swd.i("BillingClientTesting", "An error occurred while retrieving billing override.", th);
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
    public l68(int i, String str, int[] iArr, String[] strArr) {
        this.b = i;
        this.c = iArr;
        this.d = strArr;
        this.e = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public l68(hyd hydVar, int i, fw2 fw2Var, Runnable runnable) {
        this.b = i;
        this.c = fw2Var;
        this.d = runnable;
        this.e = hydVar;
    }
}
