// default package

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class jg0 extends x43 {
    public final frd b;

    public jg0(frd frdVar) {
        super((byte) 2);
        this.b = frdVar;
    }

    @Override // x43
    public final void d() {
        super.d();
        this.b.l();
    }

    public final SparseArray h(lp3 lp3Var) {
        ig0[] ig0VarArr;
        if (lp3Var == null) {
            hi6.j("No frame supplied.");
            return null;
        }
        nsf b = nsf.b(lp3Var);
        Bitmap bitmap = (Bitmap) lp3Var.d;
        frd frdVar = this.b;
        if (bitmap != null) {
            if (frdVar.k()) {
                try {
                    iz7 iz7Var = new iz7(bitmap);
                    rkf rkfVar = (rkf) frdVar.m();
                    l7f.h(rkfVar);
                    Parcel a = rkfVar.a();
                    int i = x2e.a;
                    a.writeStrongBinder(iz7Var);
                    x2e.a(a, b);
                    Parcel S = rkfVar.S(a, 2);
                    ig0[] ig0VarArr2 = (ig0[]) S.createTypedArray(ig0.CREATOR);
                    S.recycle();
                    ig0VarArr = ig0VarArr2;
                } catch (RemoteException e) {
                    Log.e("BarcodeNativeHandle", "Error calling native barcode detector", e);
                    ig0VarArr = new ig0[0];
                }
            } else {
                ig0VarArr = new ig0[0];
            }
            if (ig0VarArr == null) {
                hi6.j("Internal barcode detector error; check logcat output.");
                return null;
            }
        } else {
            ByteBuffer u = lp3Var.u();
            l7f.h(u);
            if (frdVar.k()) {
                try {
                    iz7 iz7Var2 = new iz7(u);
                    rkf rkfVar2 = (rkf) frdVar.m();
                    l7f.h(rkfVar2);
                    Parcel a2 = rkfVar2.a();
                    int i2 = x2e.a;
                    a2.writeStrongBinder(iz7Var2);
                    x2e.a(a2, b);
                    Parcel S2 = rkfVar2.S(a2, 1);
                    ig0[] ig0VarArr3 = (ig0[]) S2.createTypedArray(ig0.CREATOR);
                    S2.recycle();
                    ig0VarArr = ig0VarArr3;
                } catch (RemoteException e2) {
                    Log.e("BarcodeNativeHandle", "Error calling native barcode detector", e2);
                    ig0VarArr = new ig0[0];
                }
            } else {
                ig0VarArr = new ig0[0];
            }
        }
        SparseArray sparseArray = new SparseArray(ig0VarArr.length);
        for (ig0 ig0Var : ig0VarArr) {
            sparseArray.append(ig0Var.b.hashCode(), ig0Var);
        }
        return sparseArray;
    }
}
