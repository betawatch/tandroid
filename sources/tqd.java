// default package

import android.content.Context;
import android.graphics.PointF;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.vision.face.internal.client.FaceParcel;
import com.google.android.gms.vision.face.internal.client.LandmarkParcel;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class tqd extends c27 {
    public final /* synthetic */ byte r = 1;
    public final c4 s;

    public tqd(Context context, zde zdeVar) {
        super(context, "FaceNativeHandle", "face");
        this.s = zdeVar;
        m();
    }

    @Override // c27
    public final Object i(tv3 tv3Var, Context context) {
        IInterface h7fVar;
        pmf pmfVar;
        byte b = this.r;
        c4 c4Var = this.s;
        Object obj = null;
        switch (b) {
            case 0:
                if (tv3.a(context, "com.google.android.gms.vision.dynamite.face") > tv3.d(context, "com.google.android.gms.vision.dynamite", false)) {
                    IBinder b2 = tv3Var.b("com.google.android.gms.vision.face.NativeFaceDetectorV2Creator");
                    int i = rbf.a;
                    if (b2 != null) {
                        IInterface queryLocalInterface = b2.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        h7fVar = queryLocalInterface instanceof ywe ? (ywe) queryLocalInterface : new h7f(b2, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                    }
                    h7fVar = null;
                } else {
                    IBinder b3 = tv3Var.b("com.google.android.gms.vision.face.ChimeraNativeFaceDetectorCreator");
                    int i2 = rbf.a;
                    if (b3 != null) {
                        IInterface queryLocalInterface2 = b3.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        h7fVar = queryLocalInterface2 instanceof ywe ? (ywe) queryLocalInterface2 : new h7f(b3, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                    }
                    h7fVar = null;
                }
                if (h7fVar != null) {
                    ez7 ez7Var = new ez7(context);
                    zde zdeVar = (zde) c4Var;
                    z6f.h(zdeVar);
                    h7f h7fVar2 = (h7f) h7fVar;
                    Parcel a = h7fVar2.a();
                    int i3 = l2e.a;
                    a.writeStrongBinder(ez7Var);
                    l2e.a(a, zdeVar);
                    Parcel S = h7fVar2.S(a, 1);
                    IBinder readStrongBinder = S.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface3 = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetector");
                        obj = queryLocalInterface3 instanceof a2f ? (a2f) queryLocalInterface3 : new a2f(readStrongBinder, "com.google.android.gms.vision.face.internal.client.INativeFaceDetector", (byte) 11);
                    }
                    S.recycle();
                    break;
                }
                break;
            default:
                IBinder b4 = tv3Var.b("com.google.android.gms.vision.barcode.ChimeraNativeBarcodeDetectorCreator");
                if (b4 == null) {
                    pmfVar = null;
                } else {
                    IInterface queryLocalInterface4 = b4.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator");
                    pmfVar = queryLocalInterface4 instanceof pmf ? (pmf) queryLocalInterface4 : new pmf(b4, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator", (byte) 11);
                }
                if (pmfVar != null) {
                    ez7 ez7Var2 = new ez7(context);
                    f7f f7fVar = (f7f) c4Var;
                    z6f.h(f7fVar);
                    Parcel a2 = pmfVar.a();
                    int i4 = l2e.a;
                    a2.writeStrongBinder(ez7Var2);
                    l2e.a(a2, f7fVar);
                    Parcel S2 = pmfVar.S(a2, 1);
                    IBinder readStrongBinder2 = S2.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface5 = readStrongBinder2.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
                        obj = queryLocalInterface5 instanceof fkf ? (fkf) queryLocalInterface5 : new fkf(readStrongBinder2, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector", (byte) 11);
                    }
                    S2.recycle();
                    break;
                }
                break;
        }
        return obj;
    }

    @Override // c27
    public final void j() {
        switch (this.r) {
            case 0:
                a2f a2fVar = (a2f) m();
                z6f.h(a2fVar);
                a2fVar.U(a2fVar.a());
                break;
            default:
                if (k()) {
                    fkf fkfVar = (fkf) m();
                    z6f.h(fkfVar);
                    fkfVar.U(fkfVar.a());
                    break;
                }
                break;
        }
    }

    public final db4[] n(ByteBuffer byteBuffer, bsf bsfVar) {
        m56[] m56VarArr;
        ktf[] ktfVarArr;
        if (!k()) {
            return new db4[0];
        }
        try {
            ez7 ez7Var = new ez7(byteBuffer);
            a2f a2fVar = (a2f) m();
            z6f.h(a2fVar);
            Parcel a = a2fVar.a();
            int i = l2e.a;
            a.writeStrongBinder(ez7Var);
            l2e.a(a, bsfVar);
            Parcel S = a2fVar.S(a, 1);
            FaceParcel[] faceParcelArr = (FaceParcel[]) S.createTypedArray(FaceParcel.CREATOR);
            S.recycle();
            db4[] db4VarArr = new db4[faceParcelArr.length];
            for (int i2 = 0; i2 < faceParcelArr.length; i2++) {
                FaceParcel faceParcel = faceParcelArr[i2];
                int i3 = faceParcel.b;
                new PointF(faceParcel.c, faceParcel.d);
                LandmarkParcel[] landmarkParcelArr = faceParcel.s;
                if (landmarkParcelArr == null) {
                    m56VarArr = new m56[0];
                } else {
                    m56[] m56VarArr2 = new m56[landmarkParcelArr.length];
                    for (int i4 = 0; i4 < landmarkParcelArr.length; i4++) {
                        LandmarkParcel landmarkParcel = landmarkParcelArr[i4];
                        m56VarArr2[i4] = new m56(new PointF(landmarkParcel.b, landmarkParcel.c), landmarkParcel.d);
                    }
                    m56VarArr = m56VarArr2;
                }
                ekd[] ekdVarArr = faceParcel.E;
                if (ekdVarArr == null) {
                    ktfVarArr = new ktf[0];
                } else {
                    ktf[] ktfVarArr2 = new ktf[ekdVarArr.length];
                    for (int i5 = 0; i5 < ekdVarArr.length; i5++) {
                        PointF[] pointFArr = ekdVarArr[i5].a;
                        ktfVarArr2[i5] = new ktf((byte) 15);
                    }
                    ktfVarArr = ktfVarArr2;
                }
                db4VarArr[i2] = new db4(i3, m56VarArr, ktfVarArr);
            }
            return db4VarArr;
        } catch (RemoteException e) {
            Log.e("FaceNativeHandle", "Could not call native face detector", e);
            return new db4[0];
        }
    }

    public tqd(Context context, f7f f7fVar) {
        super(context, "BarcodeNativeHandle", "barcode");
        this.s = f7fVar;
        m();
    }
}
