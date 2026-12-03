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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class umd extends xz6 {
    public final /* synthetic */ byte r = 0;
    public final c4 s;

    public umd(Context context, aae aaeVar) {
        super(context, "FaceNativeHandle", "face");
        this.s = aaeVar;
        m();
    }

    @Override // xz6
    public final Object i(xu3 xu3Var, Context context) {
        IInterface i3fVar;
        rif rifVar;
        byte b = this.r;
        c4 c4Var = this.s;
        Object obj = null;
        switch (b) {
            case 0:
                if (xu3.a(context, "com.google.android.gms.vision.dynamite.face") > xu3.d(context, "com.google.android.gms.vision.dynamite", false)) {
                    IBinder b2 = xu3Var.b("com.google.android.gms.vision.face.NativeFaceDetectorV2Creator");
                    int i = s7f.a;
                    if (b2 != null) {
                        IInterface queryLocalInterface = b2.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        i3fVar = queryLocalInterface instanceof zse ? (zse) queryLocalInterface : new i3f(b2, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                    }
                    i3fVar = null;
                } else {
                    IBinder b3 = xu3Var.b("com.google.android.gms.vision.face.ChimeraNativeFaceDetectorCreator");
                    int i2 = s7f.a;
                    if (b3 != null) {
                        IInterface queryLocalInterface2 = b3.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        i3fVar = queryLocalInterface2 instanceof zse ? (zse) queryLocalInterface2 : new i3f(b3, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                    }
                    i3fVar = null;
                }
                if (i3fVar != null) {
                    yv7 yv7Var = new yv7(context);
                    aae aaeVar = (aae) c4Var;
                    u2f.h(aaeVar);
                    i3f i3fVar2 = (i3f) i3fVar;
                    Parcel a = i3fVar2.a();
                    int i3 = nyd.a;
                    a.writeStrongBinder(yv7Var);
                    nyd.a(a, aaeVar);
                    Parcel S = i3fVar2.S(a, 1);
                    IBinder readStrongBinder = S.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface3 = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetector");
                        obj = queryLocalInterface3 instanceof bye ? (bye) queryLocalInterface3 : new bye(readStrongBinder, "com.google.android.gms.vision.face.internal.client.INativeFaceDetector", (byte) 11);
                    }
                    S.recycle();
                    break;
                }
                break;
            default:
                IBinder b4 = xu3Var.b("com.google.android.gms.vision.barcode.ChimeraNativeBarcodeDetectorCreator");
                if (b4 == null) {
                    rifVar = null;
                } else {
                    IInterface queryLocalInterface4 = b4.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator");
                    rifVar = queryLocalInterface4 instanceof rif ? (rif) queryLocalInterface4 : new rif(b4, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator", (byte) 11);
                }
                if (rifVar != null) {
                    yv7 yv7Var2 = new yv7(context);
                    g3f g3fVar = (g3f) c4Var;
                    u2f.h(g3fVar);
                    Parcel a2 = rifVar.a();
                    int i4 = nyd.a;
                    a2.writeStrongBinder(yv7Var2);
                    nyd.a(a2, g3fVar);
                    Parcel S2 = rifVar.S(a2, 1);
                    IBinder readStrongBinder2 = S2.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface5 = readStrongBinder2.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
                        obj = queryLocalInterface5 instanceof hgf ? (hgf) queryLocalInterface5 : new hgf(readStrongBinder2, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector", (byte) 11);
                    }
                    S2.recycle();
                    break;
                }
                break;
        }
        return obj;
    }

    @Override // xz6
    public final void j() {
        switch (this.r) {
            case 0:
                bye byeVar = (bye) m();
                u2f.h(byeVar);
                byeVar.U(byeVar.a());
                break;
            default:
                if (k()) {
                    hgf hgfVar = (hgf) m();
                    u2f.h(hgfVar);
                    hgfVar.U(hgfVar.a());
                    break;
                }
                break;
        }
    }

    public final ia4[] n(ByteBuffer byteBuffer, cof cofVar) {
        x26[] x26VarArr;
        lpf[] lpfVarArr;
        if (!k()) {
            return new ia4[0];
        }
        try {
            yv7 yv7Var = new yv7(byteBuffer);
            bye byeVar = (bye) m();
            u2f.h(byeVar);
            Parcel a = byeVar.a();
            int i = nyd.a;
            a.writeStrongBinder(yv7Var);
            nyd.a(a, cofVar);
            Parcel S = byeVar.S(a, 1);
            FaceParcel[] faceParcelArr = (FaceParcel[]) S.createTypedArray(FaceParcel.CREATOR);
            S.recycle();
            ia4[] ia4VarArr = new ia4[faceParcelArr.length];
            for (int i2 = 0; i2 < faceParcelArr.length; i2++) {
                FaceParcel faceParcel = faceParcelArr[i2];
                int i3 = faceParcel.b;
                new PointF(faceParcel.c, faceParcel.d);
                LandmarkParcel[] landmarkParcelArr = faceParcel.s;
                if (landmarkParcelArr == null) {
                    x26VarArr = new x26[0];
                } else {
                    x26[] x26VarArr2 = new x26[landmarkParcelArr.length];
                    for (int i4 = 0; i4 < landmarkParcelArr.length; i4++) {
                        LandmarkParcel landmarkParcel = landmarkParcelArr[i4];
                        x26VarArr2[i4] = new x26(new PointF(landmarkParcel.b, landmarkParcel.c), landmarkParcel.d);
                    }
                    x26VarArr = x26VarArr2;
                }
                egd[] egdVarArr = faceParcel.E;
                if (egdVarArr == null) {
                    lpfVarArr = new lpf[0];
                } else {
                    lpf[] lpfVarArr2 = new lpf[egdVarArr.length];
                    for (int i5 = 0; i5 < egdVarArr.length; i5++) {
                        PointF[] pointFArr = egdVarArr[i5].a;
                        lpfVarArr2[i5] = new lpf((byte) 15);
                    }
                    lpfVarArr = lpfVarArr2;
                }
                ia4VarArr[i2] = new ia4(i3, x26VarArr, lpfVarArr);
            }
            return ia4VarArr;
        } catch (RemoteException e) {
            Log.e("FaceNativeHandle", "Could not call native face detector", e);
            return new ia4[0];
        }
    }

    public umd(Context context, g3f g3fVar) {
        super(context, "BarcodeNativeHandle", "barcode");
        this.s = g3fVar;
        m();
    }
}
