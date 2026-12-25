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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class u2e extends w87 {
    public final /* synthetic */ byte r = 1;
    public final c4 s;

    public u2e(Context context, zpe zpeVar) {
        super(context, "FaceNativeHandle", "face");
        this.s = zpeVar;
        m();
    }

    @Override // w87
    public final Object i(pz3 pz3Var, Context context) {
        IInterface gjfVar;
        nyf nyfVar;
        byte b = this.r;
        c4 c4Var = this.s;
        Object obj = null;
        switch (b) {
            case 0:
                if (pz3.a(context, "com.google.android.gms.vision.dynamite.face") > pz3.d(context, "com.google.android.gms.vision.dynamite", false)) {
                    IBinder b2 = pz3Var.b("com.google.android.gms.vision.face.NativeFaceDetectorV2Creator");
                    int i = pnf.a;
                    if (b2 != null) {
                        IInterface queryLocalInterface = b2.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        gjfVar = queryLocalInterface instanceof x8f ? (x8f) queryLocalInterface : new gjf(b2, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                    }
                    gjfVar = null;
                } else {
                    IBinder b3 = pz3Var.b("com.google.android.gms.vision.face.ChimeraNativeFaceDetectorCreator");
                    int i2 = pnf.a;
                    if (b3 != null) {
                        IInterface queryLocalInterface2 = b3.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        gjfVar = queryLocalInterface2 instanceof x8f ? (x8f) queryLocalInterface2 : new gjf(b3, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                    }
                    gjfVar = null;
                }
                if (gjfVar != null) {
                    m68 m68Var = new m68(context);
                    zpe zpeVar = (zpe) c4Var;
                    rjf.h(zpeVar);
                    gjf gjfVar2 = (gjf) gjfVar;
                    Parcel a = gjfVar2.a();
                    int i3 = mee.a;
                    a.writeStrongBinder(m68Var);
                    mee.a(a, zpeVar);
                    Parcel S = gjfVar2.S(a, 1);
                    IBinder readStrongBinder = S.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface3 = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetector");
                        obj = queryLocalInterface3 instanceof zdf ? (zdf) queryLocalInterface3 : new zdf(readStrongBinder, "com.google.android.gms.vision.face.internal.client.INativeFaceDetector", (byte) 11);
                    }
                    S.recycle();
                    break;
                }
                break;
            default:
                IBinder b4 = pz3Var.b("com.google.android.gms.vision.barcode.ChimeraNativeBarcodeDetectorCreator");
                if (b4 == null) {
                    nyfVar = null;
                } else {
                    IInterface queryLocalInterface4 = b4.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator");
                    nyfVar = queryLocalInterface4 instanceof nyf ? (nyf) queryLocalInterface4 : new nyf(b4, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator", (byte) 11);
                }
                if (nyfVar != null) {
                    m68 m68Var2 = new m68(context);
                    ejf ejfVar = (ejf) c4Var;
                    rjf.h(ejfVar);
                    Parcel a2 = nyfVar.a();
                    int i4 = mee.a;
                    a2.writeStrongBinder(m68Var2);
                    mee.a(a2, ejfVar);
                    Parcel S2 = nyfVar.S(a2, 1);
                    IBinder readStrongBinder2 = S2.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface5 = readStrongBinder2.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
                        obj = queryLocalInterface5 instanceof ewf ? (ewf) queryLocalInterface5 : new ewf(readStrongBinder2, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector", (byte) 11);
                    }
                    S2.recycle();
                    break;
                }
                break;
        }
        return obj;
    }

    @Override // w87
    public final void j() {
        switch (this.r) {
            case 0:
                zdf zdfVar = (zdf) m();
                rjf.h(zdfVar);
                zdfVar.U(zdfVar.a());
                break;
            default:
                if (k()) {
                    ewf ewfVar = (ewf) m();
                    rjf.h(ewfVar);
                    ewfVar.U(ewfVar.a());
                    break;
                }
                break;
        }
    }

    public final vf4[] n(ByteBuffer byteBuffer, y3g y3gVar) {
        bc6[] bc6VarArr;
        zt7[] zt7VarArr;
        if (!k()) {
            return new vf4[0];
        }
        try {
            m68 m68Var = new m68(byteBuffer);
            zdf zdfVar = (zdf) m();
            rjf.h(zdfVar);
            Parcel a = zdfVar.a();
            int i = mee.a;
            a.writeStrongBinder(m68Var);
            mee.a(a, y3gVar);
            Parcel S = zdfVar.S(a, 1);
            FaceParcel[] faceParcelArr = (FaceParcel[]) S.createTypedArray(FaceParcel.CREATOR);
            S.recycle();
            vf4[] vf4VarArr = new vf4[faceParcelArr.length];
            for (int i2 = 0; i2 < faceParcelArr.length; i2++) {
                FaceParcel faceParcel = faceParcelArr[i2];
                int i3 = faceParcel.b;
                new PointF(faceParcel.c, faceParcel.d);
                LandmarkParcel[] landmarkParcelArr = faceParcel.s;
                if (landmarkParcelArr == null) {
                    bc6VarArr = new bc6[0];
                } else {
                    bc6[] bc6VarArr2 = new bc6[landmarkParcelArr.length];
                    for (int i4 = 0; i4 < landmarkParcelArr.length; i4++) {
                        LandmarkParcel landmarkParcel = landmarkParcelArr[i4];
                        bc6VarArr2[i4] = new bc6(new PointF(landmarkParcel.b, landmarkParcel.c), landmarkParcel.d);
                    }
                    bc6VarArr = bc6VarArr2;
                }
                kwd[] kwdVarArr = faceParcel.H;
                if (kwdVarArr == null) {
                    zt7VarArr = new zt7[0];
                } else {
                    zt7[] zt7VarArr2 = new zt7[kwdVarArr.length];
                    for (int i5 = 0; i5 < kwdVarArr.length; i5++) {
                        PointF[] pointFArr = kwdVarArr[i5].a;
                        zt7VarArr2[i5] = new zt7();
                    }
                    zt7VarArr = zt7VarArr2;
                }
                vf4VarArr[i2] = new vf4(i3, bc6VarArr, zt7VarArr);
            }
            return vf4VarArr;
        } catch (RemoteException e) {
            Log.e("FaceNativeHandle", "Could not call native face detector", e);
            return new vf4[0];
        }
    }

    public u2e(Context context, ejf ejfVar) {
        super(context, "BarcodeNativeHandle", "barcode");
        this.s = ejfVar;
        m();
    }
}
