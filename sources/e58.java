// default package

import android.graphics.Bitmap;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.concurrent.TimeoutException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class e58 {
    public final /* synthetic */ byte a = 1;
    public byte b;
    public final Object c;
    public final Object d;
    public final Object e;

    public e58(Bitmap bitmap) {
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.b = (byte) 16;
        ArrayList arrayList2 = new ArrayList();
        this.e = arrayList2;
        if (bitmap.isRecycled()) {
            ih6.i("Bitmap is not valid");
            throw null;
        }
        arrayList2.add(k7d.f);
        this.c = bitmap;
        arrayList.add(csb.d);
        arrayList.add(csb.e);
        arrayList.add(csb.f);
        arrayList.add(csb.g);
        arrayList.add(csb.h);
        arrayList.add(csb.i);
    }

    public final k7d a() {
        ArrayList arrayList;
        k7d k7dVar;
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
        ao2 ao2Var = new ao2(iArr, this.b, arrayList2.isEmpty() ? null : (d58[]) arrayList2.toArray(new d58[arrayList2.size()]));
        if (createScaledBitmap != bitmap) {
            createScaledBitmap.recycle();
        }
        ArrayList arrayList3 = (ArrayList) ao2Var.d;
        ArrayList arrayList4 = (ArrayList) this.d;
        k7d k7dVar2 = new k7d();
        k7dVar2.a = arrayList3;
        k7dVar2.c = new SparseBooleanArray();
        k7dVar2.b = new ot(0);
        int size = arrayList3.size();
        int i2 = TLObject.FLAG_31;
        f58 f58Var = null;
        for (int i3 = 0; i3 < size; i3++) {
            f58 f58Var2 = (f58) arrayList3.get(i3);
            int i4 = f58Var2.e;
            if (i4 > i2) {
                f58Var = f58Var2;
                i2 = i4;
            }
        }
        k7dVar2.d = f58Var;
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) k7dVar2.c;
        int size2 = arrayList4.size();
        int i5 = 0;
        while (i5 < size2) {
            csb csbVar = (csb) arrayList4.get(i5);
            float[] fArr = csbVar.c;
            float[] fArr2 = csbVar.a;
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
            ot otVar = (ot) k7dVar2.b;
            ArrayList arrayList5 = (ArrayList) k7dVar2.a;
            int size3 = arrayList5.size();
            int i8 = i;
            float f5 = 0.0f;
            f58 f58Var3 = null;
            while (i8 < size3) {
                f58 f58Var4 = (f58) arrayList5.get(i8);
                float[] b = f58Var4.b();
                float f6 = b[1];
                float f7 = f;
                float[] fArr3 = csbVar.b;
                if (f6 >= fArr2[i8] && f6 <= fArr2[2]) {
                    float f8 = b[2];
                    if (f8 >= fArr3[i8] && f8 <= fArr3[2] && !sparseBooleanArray.get(f58Var4.d)) {
                        float[] b2 = f58Var4.b();
                        arrayList = arrayList4;
                        f58 f58Var5 = (f58) k7dVar2.d;
                        int i9 = f58Var5 != null ? f58Var5.e : 1;
                        k7dVar = k7dVar2;
                        float[] fArr4 = csbVar.c;
                        float f9 = fArr4[i8];
                        float abs = f9 > f7 ? (1.0f - Math.abs(b2[1] - fArr2[1])) * f9 : f7;
                        float f10 = fArr4[1];
                        float abs2 = f10 > f7 ? (1.0f - Math.abs(b2[2] - fArr3[1])) * f10 : f7;
                        float f11 = fArr4[2];
                        float f12 = abs + abs2 + (f11 > f7 ? (f58Var4.e / i9) * f11 : f7);
                        if (f58Var3 == null || f12 > f5) {
                            f58Var3 = f58Var4;
                            f5 = f12;
                        }
                        i8++;
                        f = f7;
                        arrayList4 = arrayList;
                        k7dVar2 = k7dVar;
                    }
                }
                arrayList = arrayList4;
                k7dVar = k7dVar2;
                i8++;
                f = f7;
                arrayList4 = arrayList;
                k7dVar2 = k7dVar;
            }
            ArrayList arrayList6 = arrayList4;
            k7d k7dVar3 = k7dVar2;
            if (f58Var3 != null) {
                sparseBooleanArray.append(f58Var3.d, true);
            }
            otVar.put(csbVar, f58Var3);
            i5++;
            i = i8;
            arrayList4 = arrayList6;
            k7dVar2 = k7dVar3;
        }
        k7d k7dVar4 = k7dVar2;
        sparseBooleanArray.clear();
        return k7dVar4;
    }

    public final void b(Throwable th) {
        boolean z = th instanceof TimeoutException;
        bwd bwdVar = (bwd) this.e;
        if (z) {
            bwdVar.F(ru7.m1, 28, gxd.p);
            nud.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            bwdVar.F(95, 28, gxd.p);
            nud.i("BillingClientTesting", "An error occurred while retrieving billing override.", th);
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
    public e58(int i, String str, int[] iArr, String[] strArr) {
        this.b = i;
        this.c = iArr;
        this.d = strArr;
        this.e = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public e58(bwd bwdVar, int i, tv2 tv2Var, Runnable runnable) {
        this.b = i;
        this.c = tv2Var;
        this.d = runnable;
        this.e = bwdVar;
    }
}
