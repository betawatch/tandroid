// default package

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class sg0 extends i13 {
    public final wog b;

    public sg0(wog wogVar) {
        super((byte) 2);
        this.b = wogVar;
    }

    @Override // i13
    public final void l() {
        super.l();
        this.b.l();
    }

    public final SparseArray q(qg2 qg2Var) {
        rg0[] rg0VarArr;
        if (qg2Var == null) {
            ld6.l("No frame supplied.");
            return null;
        }
        tpi b = tpi.b(qg2Var);
        Bitmap bitmap = (Bitmap) qg2Var.d;
        wog wogVar = this.b;
        if (bitmap != null) {
            if (wogVar.k()) {
                try {
                    xt7 xt7Var = new xt7(bitmap);
                    bii biiVar = (bii) wogVar.m();
                    c7i.h(biiVar);
                    Parcel a = biiVar.a();
                    int i = j0h.a;
                    a.writeStrongBinder(xt7Var);
                    j0h.a(a, b);
                    Parcel S = biiVar.S(a, 2);
                    rg0[] rg0VarArr2 = (rg0[]) S.createTypedArray(rg0.CREATOR);
                    S.recycle();
                    rg0VarArr = rg0VarArr2;
                } catch (RemoteException e) {
                    Log.e("BarcodeNativeHandle", "Error calling native barcode detector", e);
                    rg0VarArr = new rg0[0];
                }
            } else {
                rg0VarArr = new rg0[0];
            }
            if (rg0VarArr == null) {
                ld6.l("Internal barcode detector error; check logcat output.");
                return null;
            }
        } else {
            ByteBuffer u = qg2Var.u();
            c7i.h(u);
            if (wogVar.k()) {
                try {
                    xt7 xt7Var2 = new xt7(u);
                    bii biiVar2 = (bii) wogVar.m();
                    c7i.h(biiVar2);
                    Parcel a2 = biiVar2.a();
                    int i2 = j0h.a;
                    a2.writeStrongBinder(xt7Var2);
                    j0h.a(a2, b);
                    Parcel S2 = biiVar2.S(a2, 1);
                    rg0[] rg0VarArr3 = (rg0[]) S2.createTypedArray(rg0.CREATOR);
                    S2.recycle();
                    rg0VarArr = rg0VarArr3;
                } catch (RemoteException e2) {
                    Log.e("BarcodeNativeHandle", "Error calling native barcode detector", e2);
                    rg0VarArr = new rg0[0];
                }
            } else {
                rg0VarArr = new rg0[0];
            }
        }
        SparseArray sparseArray = new SparseArray(rg0VarArr.length);
        for (rg0 rg0Var : rg0VarArr) {
            sparseArray.append(rg0Var.b.hashCode(), rg0Var);
        }
        return sparseArray;
    }
}
