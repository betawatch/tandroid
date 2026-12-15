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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class frd extends g27 {
    public final /* synthetic */ byte r = 0;
    public final c4 s;

    public frd(Context context, lee leeVar) {
        super(context, "FaceNativeHandle", "face");
        this.s = leeVar;
        m();
    }

    @Override // g27
    public final Object i(wv3 wv3Var, Context context) {
        IInterface t7fVar;
        bnf bnfVar;
        byte b = this.r;
        c4 c4Var = this.s;
        Object obj = null;
        switch (b) {
            case 0:
                if (wv3.a(context, "com.google.android.gms.vision.dynamite.face") > wv3.d(context, "com.google.android.gms.vision.dynamite", false)) {
                    IBinder b2 = wv3Var.b("com.google.android.gms.vision.face.NativeFaceDetectorV2Creator");
                    int i = dcf.a;
                    if (b2 != null) {
                        IInterface queryLocalInterface = b2.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        t7fVar = queryLocalInterface instanceof kxe ? (kxe) queryLocalInterface : new t7f(b2, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                    }
                    t7fVar = null;
                } else {
                    IBinder b3 = wv3Var.b("com.google.android.gms.vision.face.ChimeraNativeFaceDetectorCreator");
                    int i2 = dcf.a;
                    if (b3 != null) {
                        IInterface queryLocalInterface2 = b3.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        t7fVar = queryLocalInterface2 instanceof kxe ? (kxe) queryLocalInterface2 : new t7f(b3, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                    }
                    t7fVar = null;
                }
                if (t7fVar != null) {
                    iz7 iz7Var = new iz7(context);
                    lee leeVar = (lee) c4Var;
                    l7f.h(leeVar);
                    t7f t7fVar2 = (t7f) t7fVar;
                    Parcel a = t7fVar2.a();
                    int i3 = x2e.a;
                    a.writeStrongBinder(iz7Var);
                    x2e.a(a, leeVar);
                    Parcel S = t7fVar2.S(a, 1);
                    IBinder readStrongBinder = S.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface3 = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetector");
                        obj = queryLocalInterface3 instanceof m2f ? (m2f) queryLocalInterface3 : new m2f(readStrongBinder, "com.google.android.gms.vision.face.internal.client.INativeFaceDetector", (byte) 11);
                    }
                    S.recycle();
                    break;
                }
                break;
            default:
                IBinder b4 = wv3Var.b("com.google.android.gms.vision.barcode.ChimeraNativeBarcodeDetectorCreator");
                if (b4 == null) {
                    bnfVar = null;
                } else {
                    IInterface queryLocalInterface4 = b4.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator");
                    bnfVar = queryLocalInterface4 instanceof bnf ? (bnf) queryLocalInterface4 : new bnf(b4, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator", (byte) 11);
                }
                if (bnfVar != null) {
                    iz7 iz7Var2 = new iz7(context);
                    r7f r7fVar = (r7f) c4Var;
                    l7f.h(r7fVar);
                    Parcel a2 = bnfVar.a();
                    int i4 = x2e.a;
                    a2.writeStrongBinder(iz7Var2);
                    x2e.a(a2, r7fVar);
                    Parcel S2 = bnfVar.S(a2, 1);
                    IBinder readStrongBinder2 = S2.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface5 = readStrongBinder2.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
                        obj = queryLocalInterface5 instanceof rkf ? (rkf) queryLocalInterface5 : new rkf(readStrongBinder2, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector", (byte) 11);
                    }
                    S2.recycle();
                    break;
                }
                break;
        }
        return obj;
    }

    @Override // g27
    public final void j() {
        switch (this.r) {
            case 0:
                m2f m2fVar = (m2f) m();
                l7f.h(m2fVar);
                m2fVar.U(m2fVar.a());
                break;
            default:
                if (k()) {
                    rkf rkfVar = (rkf) m();
                    l7f.h(rkfVar);
                    rkfVar.U(rkfVar.a());
                    break;
                }
                break;
        }
    }

    public final gb4[] n(ByteBuffer byteBuffer, nsf nsfVar) {
        p56[] p56VarArr;
        wtf[] wtfVarArr;
        if (!k()) {
            return new gb4[0];
        }
        try {
            iz7 iz7Var = new iz7(byteBuffer);
            m2f m2fVar = (m2f) m();
            l7f.h(m2fVar);
            Parcel a = m2fVar.a();
            int i = x2e.a;
            a.writeStrongBinder(iz7Var);
            x2e.a(a, nsfVar);
            Parcel S = m2fVar.S(a, 1);
            FaceParcel[] faceParcelArr = (FaceParcel[]) S.createTypedArray(FaceParcel.CREATOR);
            S.recycle();
            gb4[] gb4VarArr = new gb4[faceParcelArr.length];
            for (int i2 = 0; i2 < faceParcelArr.length; i2++) {
                FaceParcel faceParcel = faceParcelArr[i2];
                int i3 = faceParcel.b;
                new PointF(faceParcel.c, faceParcel.d);
                LandmarkParcel[] landmarkParcelArr = faceParcel.s;
                if (landmarkParcelArr == null) {
                    p56VarArr = new p56[0];
                } else {
                    p56[] p56VarArr2 = new p56[landmarkParcelArr.length];
                    for (int i4 = 0; i4 < landmarkParcelArr.length; i4++) {
                        LandmarkParcel landmarkParcel = landmarkParcelArr[i4];
                        p56VarArr2[i4] = new p56(new PointF(landmarkParcel.b, landmarkParcel.c), landmarkParcel.d);
                    }
                    p56VarArr = p56VarArr2;
                }
                pkd[] pkdVarArr = faceParcel.E;
                if (pkdVarArr == null) {
                    wtfVarArr = new wtf[0];
                } else {
                    wtf[] wtfVarArr2 = new wtf[pkdVarArr.length];
                    for (int i5 = 0; i5 < pkdVarArr.length; i5++) {
                        PointF[] pointFArr = pkdVarArr[i5].a;
                        wtfVarArr2[i5] = new wtf((byte) 15);
                    }
                    wtfVarArr = wtfVarArr2;
                }
                gb4VarArr[i2] = new gb4(i3, p56VarArr, wtfVarArr);
            }
            return gb4VarArr;
        } catch (RemoteException e) {
            Log.e("FaceNativeHandle", "Could not call native face detector", e);
            return new gb4[0];
        }
    }

    public frd(Context context, r7f r7fVar) {
        super(context, "BarcodeNativeHandle", "barcode");
        this.s = r7fVar;
        m();
    }
}
