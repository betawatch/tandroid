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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class pud extends l37 {
    public final /* synthetic */ byte r = 1;
    public final c4 s;

    public pud(Context context, whe wheVar) {
        super(context, "FaceNativeHandle", "face");
        this.s = wheVar;
        m();
    }

    @Override // l37
    public final Object i(xv3 xv3Var, Context context) {
        IInterface ebfVar;
        mqf mqfVar;
        byte b = this.r;
        c4 c4Var = this.s;
        Object obj = null;
        switch (b) {
            case 0:
                if (xv3.a(context, "com.google.android.gms.vision.dynamite.face") > xv3.d(context, "com.google.android.gms.vision.dynamite", false)) {
                    IBinder b2 = xv3Var.b("com.google.android.gms.vision.face.NativeFaceDetectorV2Creator");
                    int i = off.a;
                    if (b2 != null) {
                        IInterface queryLocalInterface = b2.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        ebfVar = queryLocalInterface instanceof u0f ? (u0f) queryLocalInterface : new ebf(b2, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                    }
                    ebfVar = null;
                } else {
                    IBinder b3 = xv3Var.b("com.google.android.gms.vision.face.ChimeraNativeFaceDetectorCreator");
                    int i2 = off.a;
                    if (b3 != null) {
                        IInterface queryLocalInterface2 = b3.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        ebfVar = queryLocalInterface2 instanceof u0f ? (u0f) queryLocalInterface2 : new ebf(b3, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                    }
                    ebfVar = null;
                }
                if (ebfVar != null) {
                    o08 o08Var = new o08(context);
                    whe wheVar = (whe) c4Var;
                    saf.h(wheVar);
                    ebf ebfVar2 = (ebf) ebfVar;
                    Parcel a = ebfVar2.a();
                    int i3 = i6e.a;
                    a.writeStrongBinder(o08Var);
                    i6e.a(a, wheVar);
                    Parcel S = ebfVar2.S(a, 1);
                    IBinder readStrongBinder = S.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface3 = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetector");
                        obj = queryLocalInterface3 instanceof x5f ? (x5f) queryLocalInterface3 : new x5f(readStrongBinder, "com.google.android.gms.vision.face.internal.client.INativeFaceDetector", (byte) 11);
                    }
                    S.recycle();
                    break;
                }
                break;
            default:
                IBinder b4 = xv3Var.b("com.google.android.gms.vision.barcode.ChimeraNativeBarcodeDetectorCreator");
                if (b4 == null) {
                    mqfVar = null;
                } else {
                    IInterface queryLocalInterface4 = b4.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator");
                    mqfVar = queryLocalInterface4 instanceof mqf ? (mqf) queryLocalInterface4 : new mqf(b4, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator", (byte) 11);
                }
                if (mqfVar != null) {
                    o08 o08Var2 = new o08(context);
                    cbf cbfVar = (cbf) c4Var;
                    saf.h(cbfVar);
                    Parcel a2 = mqfVar.a();
                    int i4 = i6e.a;
                    a2.writeStrongBinder(o08Var2);
                    i6e.a(a2, cbfVar);
                    Parcel S2 = mqfVar.S(a2, 1);
                    IBinder readStrongBinder2 = S2.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface5 = readStrongBinder2.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
                        obj = queryLocalInterface5 instanceof cof ? (cof) queryLocalInterface5 : new cof(readStrongBinder2, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector", (byte) 11);
                    }
                    S2.recycle();
                    break;
                }
                break;
        }
        return obj;
    }

    @Override // l37
    public final void j() {
        switch (this.r) {
            case 0:
                x5f x5fVar = (x5f) m();
                saf.h(x5fVar);
                x5fVar.U(x5fVar.a());
                break;
            default:
                if (k()) {
                    cof cofVar = (cof) m();
                    saf.h(cofVar);
                    cofVar.U(cofVar.a());
                    break;
                }
                break;
        }
    }

    public final db4[] n(ByteBuffer byteBuffer, xvf xvfVar) {
        d66[] d66VarArr;
        gxf[] gxfVarArr;
        if (!k()) {
            return new db4[0];
        }
        try {
            o08 o08Var = new o08(byteBuffer);
            x5f x5fVar = (x5f) m();
            saf.h(x5fVar);
            Parcel a = x5fVar.a();
            int i = i6e.a;
            a.writeStrongBinder(o08Var);
            i6e.a(a, xvfVar);
            Parcel S = x5fVar.S(a, 1);
            FaceParcel[] faceParcelArr = (FaceParcel[]) S.createTypedArray(FaceParcel.CREATOR);
            S.recycle();
            db4[] db4VarArr = new db4[faceParcelArr.length];
            for (int i2 = 0; i2 < faceParcelArr.length; i2++) {
                FaceParcel faceParcel = faceParcelArr[i2];
                int i3 = faceParcel.b;
                new PointF(faceParcel.c, faceParcel.d);
                LandmarkParcel[] landmarkParcelArr = faceParcel.s;
                if (landmarkParcelArr == null) {
                    d66VarArr = new d66[0];
                } else {
                    d66[] d66VarArr2 = new d66[landmarkParcelArr.length];
                    for (int i4 = 0; i4 < landmarkParcelArr.length; i4++) {
                        LandmarkParcel landmarkParcel = landmarkParcelArr[i4];
                        d66VarArr2[i4] = new d66(new PointF(landmarkParcel.b, landmarkParcel.c), landmarkParcel.d);
                    }
                    d66VarArr = d66VarArr2;
                }
                znd[] zndVarArr = faceParcel.E;
                if (zndVarArr == null) {
                    gxfVarArr = new gxf[0];
                } else {
                    gxf[] gxfVarArr2 = new gxf[zndVarArr.length];
                    for (int i5 = 0; i5 < zndVarArr.length; i5++) {
                        PointF[] pointFArr = zndVarArr[i5].a;
                        gxfVarArr2[i5] = new gxf((byte) 15);
                    }
                    gxfVarArr = gxfVarArr2;
                }
                db4VarArr[i2] = new db4(i3, d66VarArr, gxfVarArr);
            }
            return db4VarArr;
        } catch (RemoteException e) {
            Log.e("FaceNativeHandle", "Could not call native face detector", e);
            return new db4[0];
        }
    }

    public pud(Context context, cbf cbfVar) {
        super(context, "BarcodeNativeHandle", "barcode");
        this.s = cbfVar;
        m();
    }
}
