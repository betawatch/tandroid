// default package

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class af0 extends o23 {
    public final rkd b;

    public af0(rkd rkdVar) {
        super((byte) 2);
        this.b = rkdVar;
    }

    @Override // o23
    public final void d() {
        super.d();
        this.b.l();
    }

    public final SparseArray h(cn3 cn3Var) {
        ze0[] ze0VarArr;
        if (cn3Var == null) {
            wd6.i("No frame supplied.");
            return null;
        }
        amf b = amf.b(cn3Var);
        Bitmap bitmap = (Bitmap) cn3Var.d;
        rkd rkdVar = this.b;
        if (bitmap != null) {
            if (rkdVar.k()) {
                try {
                    eu7 eu7Var = new eu7(bitmap);
                    fef fefVar = (fef) rkdVar.m();
                    r0f.h(fefVar);
                    Parcel a = fefVar.a();
                    int i = kwd.a;
                    a.writeStrongBinder(eu7Var);
                    kwd.a(a, b);
                    Parcel S = fefVar.S(a, 2);
                    ze0[] ze0VarArr2 = (ze0[]) S.createTypedArray(ze0.CREATOR);
                    S.recycle();
                    ze0VarArr = ze0VarArr2;
                } catch (RemoteException e) {
                    Log.e("BarcodeNativeHandle", "Error calling native barcode detector", e);
                    ze0VarArr = new ze0[0];
                }
            } else {
                ze0VarArr = new ze0[0];
            }
            if (ze0VarArr == null) {
                wd6.i("Internal barcode detector error; check logcat output.");
                return null;
            }
        } else {
            ByteBuffer v = cn3Var.v();
            r0f.h(v);
            if (rkdVar.k()) {
                try {
                    eu7 eu7Var2 = new eu7(v);
                    fef fefVar2 = (fef) rkdVar.m();
                    r0f.h(fefVar2);
                    Parcel a2 = fefVar2.a();
                    int i2 = kwd.a;
                    a2.writeStrongBinder(eu7Var2);
                    kwd.a(a2, b);
                    Parcel S2 = fefVar2.S(a2, 1);
                    ze0[] ze0VarArr3 = (ze0[]) S2.createTypedArray(ze0.CREATOR);
                    S2.recycle();
                    ze0VarArr = ze0VarArr3;
                } catch (RemoteException e2) {
                    Log.e("BarcodeNativeHandle", "Error calling native barcode detector", e2);
                    ze0VarArr = new ze0[0];
                }
            } else {
                ze0VarArr = new ze0[0];
            }
        }
        SparseArray sparseArray = new SparseArray(ze0VarArr.length);
        for (ze0 ze0Var : ze0VarArr) {
            sparseArray.append(ze0Var.b.hashCode(), ze0Var);
        }
        return sparseArray;
    }
}
