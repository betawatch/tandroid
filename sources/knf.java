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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class knf extends e97 {
    public final /* synthetic */ byte r = 0;
    public final c4 s;

    public knf(Context context, oag oagVar) {
        super(context, "FaceNativeHandle", "face");
        this.s = oagVar;
        m();
    }

    @Override // e97
    public final Object i(lz3 lz3Var, Context context) {
        mtg v3hVar;
        cjh cjhVar;
        byte b = this.r;
        c4 c4Var = this.s;
        Object obj = null;
        switch (b) {
            case 0:
                if (lz3.a(context, "com.google.android.gms.vision.dynamite.face") > lz3.d(context, "com.google.android.gms.vision.dynamite", false)) {
                    IBinder b2 = lz3Var.b("com.google.android.gms.vision.face.NativeFaceDetectorV2Creator");
                    int i = f8h.a;
                    if (b2 != null) {
                        IInterface queryLocalInterface = b2.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        v3hVar = queryLocalInterface instanceof mtg ? (mtg) queryLocalInterface : new v3h(b2, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                    }
                    v3hVar = null;
                } else {
                    IBinder b3 = lz3Var.b("com.google.android.gms.vision.face.ChimeraNativeFaceDetectorCreator");
                    int i2 = f8h.a;
                    if (b3 != null) {
                        IInterface queryLocalInterface2 = b3.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        v3hVar = queryLocalInterface2 instanceof mtg ? (mtg) queryLocalInterface2 : new v3h(b3, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                    }
                    v3hVar = null;
                }
                if (v3hVar != null) {
                    v68 v68Var = new v68(context);
                    oag oagVar = (oag) c4Var;
                    g4h.h(oagVar);
                    v3h v3hVar2 = (v3h) v3hVar;
                    Parcel a = v3hVar2.a();
                    int i3 = bzf.a;
                    a.writeStrongBinder(v68Var);
                    bzf.a(a, oagVar);
                    Parcel S = v3hVar2.S(a, 1);
                    IBinder readStrongBinder = S.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface3 = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetector");
                        obj = queryLocalInterface3 instanceof oyg ? (oyg) queryLocalInterface3 : new oyg(readStrongBinder, "com.google.android.gms.vision.face.internal.client.INativeFaceDetector", (byte) 11);
                    }
                    S.recycle();
                    break;
                }
                break;
            default:
                IBinder b4 = lz3Var.b("com.google.android.gms.vision.barcode.ChimeraNativeBarcodeDetectorCreator");
                if (b4 == null) {
                    cjhVar = null;
                } else {
                    IInterface queryLocalInterface4 = b4.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator");
                    cjhVar = queryLocalInterface4 instanceof cjh ? (cjh) queryLocalInterface4 : new cjh(b4, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator", (byte) 11);
                }
                if (cjhVar != null) {
                    v68 v68Var2 = new v68(context);
                    t3h t3hVar = (t3h) c4Var;
                    g4h.h(t3hVar);
                    Parcel a2 = cjhVar.a();
                    int i4 = bzf.a;
                    a2.writeStrongBinder(v68Var2);
                    bzf.a(a2, t3hVar);
                    Parcel S2 = cjhVar.S(a2, 1);
                    IBinder readStrongBinder2 = S2.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface5 = readStrongBinder2.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
                        obj = queryLocalInterface5 instanceof tgh ? (tgh) queryLocalInterface5 : new tgh(readStrongBinder2, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector", (byte) 11);
                    }
                    S2.recycle();
                    break;
                }
                break;
        }
        return obj;
    }

    @Override // e97
    public final void j() {
        switch (this.r) {
            case 0:
                oyg oygVar = (oyg) m();
                g4h.h(oygVar);
                oygVar.U(oygVar.a());
                break;
            default:
                if (k()) {
                    tgh tghVar = (tgh) m();
                    g4h.h(tghVar);
                    tghVar.U(tghVar.a());
                    break;
                }
                break;
        }
    }

    public final qf4[] n(ByteBuffer byteBuffer, noh nohVar) {
        wb6[] wb6VarArr;
        ju7[] ju7VarArr;
        if (!k()) {
            return new qf4[0];
        }
        try {
            v68 v68Var = new v68(byteBuffer);
            oyg oygVar = (oyg) m();
            g4h.h(oygVar);
            Parcel a = oygVar.a();
            int i = bzf.a;
            a.writeStrongBinder(v68Var);
            bzf.a(a, nohVar);
            Parcel S = oygVar.S(a, 1);
            FaceParcel[] faceParcelArr = (FaceParcel[]) S.createTypedArray(FaceParcel.CREATOR);
            S.recycle();
            qf4[] qf4VarArr = new qf4[faceParcelArr.length];
            for (int i2 = 0; i2 < faceParcelArr.length; i2++) {
                FaceParcel faceParcel = faceParcelArr[i2];
                int i3 = faceParcel.b;
                new PointF(faceParcel.c, faceParcel.d);
                LandmarkParcel[] landmarkParcelArr = faceParcel.s;
                if (landmarkParcelArr == null) {
                    wb6VarArr = new wb6[0];
                } else {
                    wb6[] wb6VarArr2 = new wb6[landmarkParcelArr.length];
                    for (int i4 = 0; i4 < landmarkParcelArr.length; i4++) {
                        LandmarkParcel landmarkParcel = landmarkParcelArr[i4];
                        wb6VarArr2[i4] = new wb6(new PointF(landmarkParcel.b, landmarkParcel.c), landmarkParcel.d);
                    }
                    wb6VarArr = wb6VarArr2;
                }
                ahf[] ahfVarArr = faceParcel.H;
                if (ahfVarArr == null) {
                    ju7VarArr = new ju7[0];
                } else {
                    ju7[] ju7VarArr2 = new ju7[ahfVarArr.length];
                    for (int i5 = 0; i5 < ahfVarArr.length; i5++) {
                        PointF[] pointFArr = ahfVarArr[i5].a;
                        ju7VarArr2[i5] = new ju7();
                    }
                    ju7VarArr = ju7VarArr2;
                }
                qf4VarArr[i2] = new qf4(i3, wb6VarArr, ju7VarArr);
            }
            return qf4VarArr;
        } catch (RemoteException e) {
            Log.e("FaceNativeHandle", "Could not call native face detector", e);
            return new qf4[0];
        }
    }

    public knf(Context context, t3h t3hVar) {
        super(context, "BarcodeNativeHandle", "barcode");
        this.s = t3hVar;
        m();
    }
}
