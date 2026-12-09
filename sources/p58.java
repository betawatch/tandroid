// default package

import android.graphics.Bitmap;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.concurrent.TimeoutException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class p58 {
    public final /* synthetic */ byte a = 1;
    public byte b;
    public final Object c;
    public final Object d;
    public final Object e;

    public p58(Bitmap bitmap) {
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.b = (byte) 16;
        ArrayList arrayList2 = new ArrayList();
        this.e = arrayList2;
        if (bitmap.isRecycled()) {
            jh6.j("Bitmap is not valid");
            throw null;
        }
        arrayList2.add(t7d.f);
        this.c = bitmap;
        arrayList.add(gsb.d);
        arrayList.add(gsb.e);
        arrayList.add(gsb.f);
        arrayList.add(gsb.g);
        arrayList.add(gsb.h);
        arrayList.add(gsb.i);
    }

    public final t7d a() {
        ArrayList arrayList;
        t7d t7dVar;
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
        ao2 ao2Var = new ao2(iArr, this.b, arrayList2.isEmpty() ? null : (o58[]) arrayList2.toArray(new o58[arrayList2.size()]));
        if (createScaledBitmap != bitmap) {
            createScaledBitmap.recycle();
        }
        ArrayList arrayList3 = (ArrayList) ao2Var.d;
        ArrayList arrayList4 = (ArrayList) this.d;
        t7d t7dVar2 = new t7d();
        t7dVar2.a = arrayList3;
        t7dVar2.c = new SparseBooleanArray();
        t7dVar2.b = new ot(0);
        int size = arrayList3.size();
        int i2 = TLObject.FLAG_31;
        q58 q58Var = null;
        for (int i3 = 0; i3 < size; i3++) {
            q58 q58Var2 = (q58) arrayList3.get(i3);
            int i4 = q58Var2.e;
            if (i4 > i2) {
                q58Var = q58Var2;
                i2 = i4;
            }
        }
        t7dVar2.d = q58Var;
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) t7dVar2.c;
        int size2 = arrayList4.size();
        int i5 = 0;
        while (i5 < size2) {
            gsb gsbVar = (gsb) arrayList4.get(i5);
            float[] fArr = gsbVar.c;
            float[] fArr2 = gsbVar.a;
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
            ot otVar = (ot) t7dVar2.b;
            ArrayList arrayList5 = (ArrayList) t7dVar2.a;
            int size3 = arrayList5.size();
            int i8 = i;
            float f5 = 0.0f;
            q58 q58Var3 = null;
            while (i8 < size3) {
                q58 q58Var4 = (q58) arrayList5.get(i8);
                float[] b = q58Var4.b();
                float f6 = b[1];
                float f7 = f;
                float[] fArr3 = gsbVar.b;
                if (f6 >= fArr2[i8] && f6 <= fArr2[2]) {
                    float f8 = b[2];
                    if (f8 >= fArr3[i8] && f8 <= fArr3[2] && !sparseBooleanArray.get(q58Var4.d)) {
                        float[] b2 = q58Var4.b();
                        arrayList = arrayList4;
                        q58 q58Var5 = (q58) t7dVar2.d;
                        int i9 = q58Var5 != null ? q58Var5.e : 1;
                        t7dVar = t7dVar2;
                        float[] fArr4 = gsbVar.c;
                        float f9 = fArr4[i8];
                        float abs = f9 > f7 ? (1.0f - Math.abs(b2[1] - fArr2[1])) * f9 : f7;
                        float f10 = fArr4[1];
                        float abs2 = f10 > f7 ? (1.0f - Math.abs(b2[2] - fArr3[1])) * f10 : f7;
                        float f11 = fArr4[2];
                        float f12 = abs + abs2 + (f11 > f7 ? (q58Var4.e / i9) * f11 : f7);
                        if (q58Var3 == null || f12 > f5) {
                            q58Var3 = q58Var4;
                            f5 = f12;
                        }
                        i8++;
                        f = f7;
                        arrayList4 = arrayList;
                        t7dVar2 = t7dVar;
                    }
                }
                arrayList = arrayList4;
                t7dVar = t7dVar2;
                i8++;
                f = f7;
                arrayList4 = arrayList;
                t7dVar2 = t7dVar;
            }
            ArrayList arrayList6 = arrayList4;
            t7d t7dVar3 = t7dVar2;
            if (q58Var3 != null) {
                sparseBooleanArray.append(q58Var3.d, true);
            }
            otVar.put(gsbVar, q58Var3);
            i5++;
            i = i8;
            arrayList4 = arrayList6;
            t7dVar2 = t7dVar3;
        }
        t7d t7dVar4 = t7dVar2;
        sparseBooleanArray.clear();
        return t7dVar4;
    }

    public final void b(Throwable th) {
        boolean z = th instanceof TimeoutException;
        iwd iwdVar = (iwd) this.e;
        if (z) {
            iwdVar.F(dv7.m1, 28, nxd.p);
            tud.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            iwdVar.F(95, 28, nxd.p);
            tud.i("BillingClientTesting", "An error occurred while retrieving billing override.", th);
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
    public p58(int i, String str, int[] iArr, String[] strArr) {
        this.b = i;
        this.c = iArr;
        this.d = strArr;
        this.e = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public p58(iwd iwdVar, int i, vv2 vv2Var, Runnable runnable) {
        this.b = i;
        this.c = vv2Var;
        this.d = runnable;
        this.e = iwdVar;
    }
}
