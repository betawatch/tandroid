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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class kod extends j07 {
    public final /* synthetic */ byte r = 0;
    public final c4 s;

    public kod(Context context, qbe qbeVar) {
        super(context, "FaceNativeHandle", "face");
        this.s = qbeVar;
        m();
    }

    @Override // j07
    public final Object i(zu3 zu3Var, Context context) {
        pue z4fVar;
        gkf gkfVar;
        byte b = this.r;
        c4 c4Var = this.s;
        Object obj = null;
        switch (b) {
            case 0:
                if (zu3.a(context, "com.google.android.gms.vision.dynamite.face") > zu3.d(context, "com.google.android.gms.vision.dynamite", false)) {
                    IBinder b2 = zu3Var.b("com.google.android.gms.vision.face.NativeFaceDetectorV2Creator");
                    int i = i9f.a;
                    if (b2 != null) {
                        IInterface queryLocalInterface = b2.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        z4fVar = queryLocalInterface instanceof pue ? (pue) queryLocalInterface : new z4f(b2, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                    }
                    z4fVar = null;
                } else {
                    IBinder b3 = zu3Var.b("com.google.android.gms.vision.face.ChimeraNativeFaceDetectorCreator");
                    int i2 = i9f.a;
                    if (b3 != null) {
                        IInterface queryLocalInterface2 = b3.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        z4fVar = queryLocalInterface2 instanceof pue ? (pue) queryLocalInterface2 : new z4f(b3, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                    }
                    z4fVar = null;
                }
                if (z4fVar != null) {
                    ix7 ix7Var = new ix7(context);
                    qbe qbeVar = (qbe) c4Var;
                    n4f.h(qbeVar);
                    z4f z4fVar2 = (z4f) z4fVar;
                    Parcel a = z4fVar2.a();
                    int i3 = d0e.a;
                    a.writeStrongBinder(ix7Var);
                    d0e.a(a, qbeVar);
                    Parcel S = z4fVar2.S(a, 1);
                    IBinder readStrongBinder = S.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface3 = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetector");
                        obj = queryLocalInterface3 instanceof sze ? (sze) queryLocalInterface3 : new sze(readStrongBinder, "com.google.android.gms.vision.face.internal.client.INativeFaceDetector", (byte) 11);
                    }
                    S.recycle();
                    break;
                }
                break;
            default:
                IBinder b4 = zu3Var.b("com.google.android.gms.vision.barcode.ChimeraNativeBarcodeDetectorCreator");
                if (b4 == null) {
                    gkfVar = null;
                } else {
                    IInterface queryLocalInterface4 = b4.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator");
                    gkfVar = queryLocalInterface4 instanceof gkf ? (gkf) queryLocalInterface4 : new gkf(b4, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator", (byte) 11);
                }
                if (gkfVar != null) {
                    ix7 ix7Var2 = new ix7(context);
                    x4f x4fVar = (x4f) c4Var;
                    n4f.h(x4fVar);
                    Parcel a2 = gkfVar.a();
                    int i4 = d0e.a;
                    a2.writeStrongBinder(ix7Var2);
                    d0e.a(a2, x4fVar);
                    Parcel S2 = gkfVar.S(a2, 1);
                    IBinder readStrongBinder2 = S2.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface5 = readStrongBinder2.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
                        obj = queryLocalInterface5 instanceof whf ? (whf) queryLocalInterface5 : new whf(readStrongBinder2, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector", (byte) 11);
                    }
                    S2.recycle();
                    break;
                }
                break;
        }
        return obj;
    }

    @Override // j07
    public final void j() {
        switch (this.r) {
            case 0:
                sze szeVar = (sze) m();
                n4f.h(szeVar);
                szeVar.U(szeVar.a());
                break;
            default:
                if (k()) {
                    whf whfVar = (whf) m();
                    n4f.h(whfVar);
                    whfVar.U(whfVar.a());
                    break;
                }
                break;
        }
    }

    public final ia4[] n(ByteBuffer byteBuffer, rpf rpfVar) {
        i36[] i36VarArr;
        arf[] arfVarArr;
        if (!k()) {
            return new ia4[0];
        }
        try {
            ix7 ix7Var = new ix7(byteBuffer);
            sze szeVar = (sze) m();
            n4f.h(szeVar);
            Parcel a = szeVar.a();
            int i = d0e.a;
            a.writeStrongBinder(ix7Var);
            d0e.a(a, rpfVar);
            Parcel S = szeVar.S(a, 1);
            FaceParcel[] faceParcelArr = (FaceParcel[]) S.createTypedArray(FaceParcel.CREATOR);
            S.recycle();
            ia4[] ia4VarArr = new ia4[faceParcelArr.length];
            for (int i2 = 0; i2 < faceParcelArr.length; i2++) {
                FaceParcel faceParcel = faceParcelArr[i2];
                int i3 = faceParcel.b;
                new PointF(faceParcel.c, faceParcel.d);
                LandmarkParcel[] landmarkParcelArr = faceParcel.s;
                if (landmarkParcelArr == null) {
                    i36VarArr = new i36[0];
                } else {
                    i36[] i36VarArr2 = new i36[landmarkParcelArr.length];
                    for (int i4 = 0; i4 < landmarkParcelArr.length; i4++) {
                        LandmarkParcel landmarkParcel = landmarkParcelArr[i4];
                        i36VarArr2[i4] = new i36(new PointF(landmarkParcel.b, landmarkParcel.c), landmarkParcel.d);
                    }
                    i36VarArr = i36VarArr2;
                }
                thd[] thdVarArr = faceParcel.E;
                if (thdVarArr == null) {
                    arfVarArr = new arf[0];
                } else {
                    arf[] arfVarArr2 = new arf[thdVarArr.length];
                    for (int i5 = 0; i5 < thdVarArr.length; i5++) {
                        PointF[] pointFArr = thdVarArr[i5].a;
                        arfVarArr2[i5] = new arf((byte) 15);
                    }
                    arfVarArr = arfVarArr2;
                }
                ia4VarArr[i2] = new ia4(i3, i36VarArr, arfVarArr);
            }
            return ia4VarArr;
        } catch (RemoteException e) {
            Log.e("FaceNativeHandle", "Could not call native face detector", e);
            return new ia4[0];
        }
    }

    public kod(Context context, x4f x4fVar) {
        super(context, "BarcodeNativeHandle", "barcode");
        this.s = x4fVar;
        m();
    }
}
