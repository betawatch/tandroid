// default package

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class sh0 extends w63 {
    public final vlf b;

    public sh0(vlf vlfVar) {
        super((byte) 2);
        this.b = vlfVar;
    }

    @Override // w63
    public final void d() {
        super.d();
        this.b.l();
    }

    public final SparseArray h(s63 s63Var) {
        rh0[] rh0VarArr;
        if (s63Var == null) {
            no6.j("No frame supplied.");
            return null;
        }
        ymh b = ymh.b(s63Var);
        Bitmap bitmap = (Bitmap) s63Var.d;
        vlf vlfVar = this.b;
        if (bitmap != null) {
            if (vlfVar.k()) {
                try {
                    h68 h68Var = new h68(bitmap);
                    efh efhVar = (efh) vlfVar.m();
                    t2h.h(efhVar);
                    Parcel a = efhVar.a();
                    int i = mxf.a;
                    a.writeStrongBinder(h68Var);
                    mxf.a(a, b);
                    Parcel S = efhVar.S(a, 2);
                    rh0[] rh0VarArr2 = (rh0[]) S.createTypedArray(rh0.CREATOR);
                    S.recycle();
                    rh0VarArr = rh0VarArr2;
                } catch (RemoteException e) {
                    Log.e("BarcodeNativeHandle", "Error calling native barcode detector", e);
                    rh0VarArr = new rh0[0];
                }
            } else {
                rh0VarArr = new rh0[0];
            }
            if (rh0VarArr == null) {
                no6.j("Internal barcode detector error; check logcat output.");
                return null;
            }
        } else {
            ByteBuffer r = s63Var.r();
            t2h.h(r);
            if (vlfVar.k()) {
                try {
                    h68 h68Var2 = new h68(r);
                    efh efhVar2 = (efh) vlfVar.m();
                    t2h.h(efhVar2);
                    Parcel a2 = efhVar2.a();
                    int i2 = mxf.a;
                    a2.writeStrongBinder(h68Var2);
                    mxf.a(a2, b);
                    Parcel S2 = efhVar2.S(a2, 1);
                    rh0[] rh0VarArr3 = (rh0[]) S2.createTypedArray(rh0.CREATOR);
                    S2.recycle();
                    rh0VarArr = rh0VarArr3;
                } catch (RemoteException e2) {
                    Log.e("BarcodeNativeHandle", "Error calling native barcode detector", e2);
                    rh0VarArr = new rh0[0];
                }
            } else {
                rh0VarArr = new rh0[0];
            }
        }
        SparseArray sparseArray = new SparseArray(rh0VarArr.length);
        for (rh0 rh0Var : rh0VarArr) {
            sparseArray.append(rh0Var.b.hashCode(), rh0Var);
        }
        return sparseArray;
    }
}
