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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class hrd extends i27 {
    public final /* synthetic */ byte r = 0;
    public final c4 s;

    public hrd(Context context, nee neeVar) {
        super(context, "FaceNativeHandle", "face");
        this.s = neeVar;
        m();
    }

    @Override // i27
    public final Object i(wv3 wv3Var, Context context) {
        IInterface v7fVar;
        dnf dnfVar;
        byte b = this.r;
        c4 c4Var = this.s;
        Object obj = null;
        switch (b) {
            case 0:
                if (wv3.a(context, "com.google.android.gms.vision.dynamite.face") > wv3.d(context, "com.google.android.gms.vision.dynamite", false)) {
                    IBinder b2 = wv3Var.b("com.google.android.gms.vision.face.NativeFaceDetectorV2Creator");
                    int i = fcf.a;
                    if (b2 != null) {
                        IInterface queryLocalInterface = b2.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        v7fVar = queryLocalInterface instanceof mxe ? (mxe) queryLocalInterface : new v7f(b2, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                    }
                    v7fVar = null;
                } else {
                    IBinder b3 = wv3Var.b("com.google.android.gms.vision.face.ChimeraNativeFaceDetectorCreator");
                    int i2 = fcf.a;
                    if (b3 != null) {
                        IInterface queryLocalInterface2 = b3.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        v7fVar = queryLocalInterface2 instanceof mxe ? (mxe) queryLocalInterface2 : new v7f(b3, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                    }
                    v7fVar = null;
                }
                if (v7fVar != null) {
                    kz7 kz7Var = new kz7(context);
                    nee neeVar = (nee) c4Var;
                    n7f.h(neeVar);
                    v7f v7fVar2 = (v7f) v7fVar;
                    Parcel a = v7fVar2.a();
                    int i3 = z2e.a;
                    a.writeStrongBinder(kz7Var);
                    z2e.a(a, neeVar);
                    Parcel S = v7fVar2.S(a, 1);
                    IBinder readStrongBinder = S.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface3 = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetector");
                        obj = queryLocalInterface3 instanceof o2f ? (o2f) queryLocalInterface3 : new o2f(readStrongBinder, "com.google.android.gms.vision.face.internal.client.INativeFaceDetector", (byte) 11);
                    }
                    S.recycle();
                    break;
                }
                break;
            default:
                IBinder b4 = wv3Var.b("com.google.android.gms.vision.barcode.ChimeraNativeBarcodeDetectorCreator");
                if (b4 == null) {
                    dnfVar = null;
                } else {
                    IInterface queryLocalInterface4 = b4.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator");
                    dnfVar = queryLocalInterface4 instanceof dnf ? (dnf) queryLocalInterface4 : new dnf(b4, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator", (byte) 11);
                }
                if (dnfVar != null) {
                    kz7 kz7Var2 = new kz7(context);
                    t7f t7fVar = (t7f) c4Var;
                    n7f.h(t7fVar);
                    Parcel a2 = dnfVar.a();
                    int i4 = z2e.a;
                    a2.writeStrongBinder(kz7Var2);
                    z2e.a(a2, t7fVar);
                    Parcel S2 = dnfVar.S(a2, 1);
                    IBinder readStrongBinder2 = S2.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface5 = readStrongBinder2.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
                        obj = queryLocalInterface5 instanceof tkf ? (tkf) queryLocalInterface5 : new tkf(readStrongBinder2, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector", (byte) 11);
                    }
                    S2.recycle();
                    break;
                }
                break;
        }
        return obj;
    }

    @Override // i27
    public final void j() {
        switch (this.r) {
            case 0:
                o2f o2fVar = (o2f) m();
                n7f.h(o2fVar);
                o2fVar.U(o2fVar.a());
                break;
            default:
                if (k()) {
                    tkf tkfVar = (tkf) m();
                    n7f.h(tkfVar);
                    tkfVar.U(tkfVar.a());
                    break;
                }
                break;
        }
    }

    public final gb4[] n(ByteBuffer byteBuffer, psf psfVar) {
        r56[] r56VarArr;
        ytf[] ytfVarArr;
        if (!k()) {
            return new gb4[0];
        }
        try {
            kz7 kz7Var = new kz7(byteBuffer);
            o2f o2fVar = (o2f) m();
            n7f.h(o2fVar);
            Parcel a = o2fVar.a();
            int i = z2e.a;
            a.writeStrongBinder(kz7Var);
            z2e.a(a, psfVar);
            Parcel S = o2fVar.S(a, 1);
            FaceParcel[] faceParcelArr = (FaceParcel[]) S.createTypedArray(FaceParcel.CREATOR);
            S.recycle();
            gb4[] gb4VarArr = new gb4[faceParcelArr.length];
            for (int i2 = 0; i2 < faceParcelArr.length; i2++) {
                FaceParcel faceParcel = faceParcelArr[i2];
                int i3 = faceParcel.b;
                new PointF(faceParcel.c, faceParcel.d);
                LandmarkParcel[] landmarkParcelArr = faceParcel.s;
                if (landmarkParcelArr == null) {
                    r56VarArr = new r56[0];
                } else {
                    r56[] r56VarArr2 = new r56[landmarkParcelArr.length];
                    for (int i4 = 0; i4 < landmarkParcelArr.length; i4++) {
                        LandmarkParcel landmarkParcel = landmarkParcelArr[i4];
                        r56VarArr2[i4] = new r56(new PointF(landmarkParcel.b, landmarkParcel.c), landmarkParcel.d);
                    }
                    r56VarArr = r56VarArr2;
                }
                rkd[] rkdVarArr = faceParcel.E;
                if (rkdVarArr == null) {
                    ytfVarArr = new ytf[0];
                } else {
                    ytf[] ytfVarArr2 = new ytf[rkdVarArr.length];
                    for (int i5 = 0; i5 < rkdVarArr.length; i5++) {
                        PointF[] pointFArr = rkdVarArr[i5].a;
                        ytfVarArr2[i5] = new ytf((byte) 15);
                    }
                    ytfVarArr = ytfVarArr2;
                }
                gb4VarArr[i2] = new gb4(i3, r56VarArr, ytfVarArr);
            }
            return gb4VarArr;
        } catch (RemoteException e) {
            Log.e("FaceNativeHandle", "Could not call native face detector", e);
            return new gb4[0];
        }
    }

    public hrd(Context context, t7f t7fVar) {
        super(context, "BarcodeNativeHandle", "barcode");
        this.s = t7fVar;
        m();
    }
}
