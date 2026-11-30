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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class rkd extends hy6 {
    public final /* synthetic */ byte r = 1;
    public final c4 s;

    public rkd(Context context, y7e y7eVar) {
        super(context, "FaceNativeHandle", "face");
        this.s = y7eVar;
        m();
    }

    @Override // hy6
    public final Object i(jt3 jt3Var, Context context) {
        IInterface i1fVar;
        pgf pgfVar;
        byte b = this.r;
        c4 c4Var = this.s;
        Object obj = null;
        switch (b) {
            case 0:
                if (jt3.a(context, "com.google.android.gms.vision.dynamite.face") > jt3.d(context, "com.google.android.gms.vision.dynamite", false)) {
                    IBinder b2 = jt3Var.b("com.google.android.gms.vision.face.NativeFaceDetectorV2Creator");
                    int i = r5f.a;
                    if (b2 != null) {
                        IInterface queryLocalInterface = b2.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        i1fVar = queryLocalInterface instanceof yqe ? (yqe) queryLocalInterface : new i1f(b2, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                    }
                    i1fVar = null;
                } else {
                    IBinder b3 = jt3Var.b("com.google.android.gms.vision.face.ChimeraNativeFaceDetectorCreator");
                    int i2 = r5f.a;
                    if (b3 != null) {
                        IInterface queryLocalInterface2 = b3.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        i1fVar = queryLocalInterface2 instanceof yqe ? (yqe) queryLocalInterface2 : new i1f(b3, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                    }
                    i1fVar = null;
                }
                if (i1fVar != null) {
                    eu7 eu7Var = new eu7(context);
                    y7e y7eVar = (y7e) c4Var;
                    r0f.h(y7eVar);
                    i1f i1fVar2 = (i1f) i1fVar;
                    Parcel a = i1fVar2.a();
                    int i3 = kwd.a;
                    a.writeStrongBinder(eu7Var);
                    kwd.a(a, y7eVar);
                    Parcel S = i1fVar2.S(a, 1);
                    IBinder readStrongBinder = S.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface3 = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetector");
                        obj = queryLocalInterface3 instanceof bwe ? (bwe) queryLocalInterface3 : new bwe(readStrongBinder, "com.google.android.gms.vision.face.internal.client.INativeFaceDetector", (byte) 11);
                    }
                    S.recycle();
                    break;
                }
                break;
            default:
                IBinder b4 = jt3Var.b("com.google.android.gms.vision.barcode.ChimeraNativeBarcodeDetectorCreator");
                if (b4 == null) {
                    pgfVar = null;
                } else {
                    IInterface queryLocalInterface4 = b4.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator");
                    pgfVar = queryLocalInterface4 instanceof pgf ? (pgf) queryLocalInterface4 : new pgf(b4, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator", (byte) 11);
                }
                if (pgfVar != null) {
                    eu7 eu7Var2 = new eu7(context);
                    g1f g1fVar = (g1f) c4Var;
                    r0f.h(g1fVar);
                    Parcel a2 = pgfVar.a();
                    int i4 = kwd.a;
                    a2.writeStrongBinder(eu7Var2);
                    kwd.a(a2, g1fVar);
                    Parcel S2 = pgfVar.S(a2, 1);
                    IBinder readStrongBinder2 = S2.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface5 = readStrongBinder2.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
                        obj = queryLocalInterface5 instanceof fef ? (fef) queryLocalInterface5 : new fef(readStrongBinder2, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector", (byte) 11);
                    }
                    S2.recycle();
                    break;
                }
                break;
        }
        return obj;
    }

    @Override // hy6
    public final void j() {
        switch (this.r) {
            case 0:
                bwe bweVar = (bwe) m();
                r0f.h(bweVar);
                bweVar.U(bweVar.a());
                break;
            default:
                if (k()) {
                    fef fefVar = (fef) m();
                    r0f.h(fefVar);
                    fefVar.U(fefVar.a());
                    break;
                }
                break;
        }
    }

    public final t84[] n(ByteBuffer byteBuffer, amf amfVar) {
        g16[] g16VarArr;
        jnf[] jnfVarArr;
        if (!k()) {
            return new t84[0];
        }
        try {
            eu7 eu7Var = new eu7(byteBuffer);
            bwe bweVar = (bwe) m();
            r0f.h(bweVar);
            Parcel a = bweVar.a();
            int i = kwd.a;
            a.writeStrongBinder(eu7Var);
            kwd.a(a, amfVar);
            Parcel S = bweVar.S(a, 1);
            FaceParcel[] faceParcelArr = (FaceParcel[]) S.createTypedArray(FaceParcel.CREATOR);
            S.recycle();
            t84[] t84VarArr = new t84[faceParcelArr.length];
            for (int i2 = 0; i2 < faceParcelArr.length; i2++) {
                FaceParcel faceParcel = faceParcelArr[i2];
                int i3 = faceParcel.b;
                new PointF(faceParcel.c, faceParcel.d);
                LandmarkParcel[] landmarkParcelArr = faceParcel.s;
                if (landmarkParcelArr == null) {
                    g16VarArr = new g16[0];
                } else {
                    g16[] g16VarArr2 = new g16[landmarkParcelArr.length];
                    for (int i4 = 0; i4 < landmarkParcelArr.length; i4++) {
                        LandmarkParcel landmarkParcel = landmarkParcelArr[i4];
                        g16VarArr2[i4] = new g16(new PointF(landmarkParcel.b, landmarkParcel.c), landmarkParcel.d);
                    }
                    g16VarArr = g16VarArr2;
                }
                ced[] cedVarArr = faceParcel.E;
                if (cedVarArr == null) {
                    jnfVarArr = new jnf[0];
                } else {
                    jnf[] jnfVarArr2 = new jnf[cedVarArr.length];
                    for (int i5 = 0; i5 < cedVarArr.length; i5++) {
                        PointF[] pointFArr = cedVarArr[i5].a;
                        jnfVarArr2[i5] = new jnf((byte) 15);
                    }
                    jnfVarArr = jnfVarArr2;
                }
                t84VarArr[i2] = new t84(i3, g16VarArr, jnfVarArr);
            }
            return t84VarArr;
        } catch (RemoteException e) {
            Log.e("FaceNativeHandle", "Could not call native face detector", e);
            return new t84[0];
        }
    }

    public rkd(Context context, g1f g1fVar) {
        super(context, "BarcodeNativeHandle", "barcode");
        this.s = g1fVar;
        m();
    }
}
