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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class bpg extends qz6 {
    public final /* synthetic */ byte r = 0;
    public final e4 s;

    public bpg(Context context, ech echVar) {
        super(context, "FaceNativeHandle", "face");
        this.s = echVar;
        m();
    }

    @Override // qz6
    public final Object i(vu3 vu3Var, Context context) {
        bvh k5iVar;
        qki qkiVar;
        byte b = this.r;
        e4 e4Var = this.s;
        Object obj = null;
        switch (b) {
            case 0:
                if (vu3.a(context, "com.google.android.gms.vision.dynamite.face") > vu3.d(context, "com.google.android.gms.vision.dynamite", false)) {
                    IBinder b2 = vu3Var.b("com.google.android.gms.vision.face.NativeFaceDetectorV2Creator");
                    int i = u9i.a;
                    if (b2 != null) {
                        IInterface queryLocalInterface = b2.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        k5iVar = queryLocalInterface instanceof bvh ? (bvh) queryLocalInterface : new k5i(b2, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                    }
                    k5iVar = null;
                } else {
                    IBinder b3 = vu3Var.b("com.google.android.gms.vision.face.ChimeraNativeFaceDetectorCreator");
                    int i2 = u9i.a;
                    if (b3 != null) {
                        IInterface queryLocalInterface2 = b3.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        k5iVar = queryLocalInterface2 instanceof bvh ? (bvh) queryLocalInterface2 : new k5i(b3, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                    }
                    k5iVar = null;
                }
                if (k5iVar != null) {
                    nw7 nw7Var = new nw7(context);
                    ech echVar = (ech) e4Var;
                    z6i.h(echVar);
                    k5i k5iVar2 = (k5i) k5iVar;
                    Parcel a = k5iVar2.a();
                    int i3 = q0h.a;
                    a.writeStrongBinder(nw7Var);
                    q0h.a(a, echVar);
                    Parcel S = k5iVar2.S(a, 1);
                    IBinder readStrongBinder = S.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface3 = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetector");
                        obj = queryLocalInterface3 instanceof d0i ? (d0i) queryLocalInterface3 : new d0i(readStrongBinder, "com.google.android.gms.vision.face.internal.client.INativeFaceDetector", (byte) 11);
                    }
                    S.recycle();
                    break;
                }
                break;
            default:
                IBinder b4 = vu3Var.b("com.google.android.gms.vision.barcode.ChimeraNativeBarcodeDetectorCreator");
                if (b4 == null) {
                    qkiVar = null;
                } else {
                    IInterface queryLocalInterface4 = b4.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator");
                    qkiVar = queryLocalInterface4 instanceof qki ? (qki) queryLocalInterface4 : new qki(b4, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator", (byte) 11);
                }
                if (qkiVar != null) {
                    nw7 nw7Var2 = new nw7(context);
                    i5i i5iVar = (i5i) e4Var;
                    z6i.h(i5iVar);
                    Parcel a2 = qkiVar.a();
                    int i4 = q0h.a;
                    a2.writeStrongBinder(nw7Var2);
                    q0h.a(a2, i5iVar);
                    Parcel S2 = qkiVar.S(a2, 1);
                    IBinder readStrongBinder2 = S2.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface5 = readStrongBinder2.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
                        obj = queryLocalInterface5 instanceof hii ? (hii) queryLocalInterface5 : new hii(readStrongBinder2, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector", (byte) 11);
                    }
                    S2.recycle();
                    break;
                }
                break;
        }
        return obj;
    }

    @Override // qz6
    public final void j() {
        switch (this.r) {
            case 0:
                d0i d0iVar = (d0i) m();
                z6i.h(d0iVar);
                d0iVar.U(d0iVar.a());
                break;
            default:
                if (k()) {
                    hii hiiVar = (hii) m();
                    z6i.h(hiiVar);
                    hiiVar.U(hiiVar.a());
                    break;
                }
                break;
        }
    }

    public final aa4[] n(ByteBuffer byteBuffer, aqi aqiVar) {
        o26[] o26VarArr;
        qci[] qciVarArr;
        if (!k()) {
            return new aa4[0];
        }
        try {
            nw7 nw7Var = new nw7(byteBuffer);
            d0i d0iVar = (d0i) m();
            z6i.h(d0iVar);
            Parcel a = d0iVar.a();
            int i = q0h.a;
            a.writeStrongBinder(nw7Var);
            q0h.a(a, aqiVar);
            Parcel S = d0iVar.S(a, 1);
            FaceParcel[] faceParcelArr = (FaceParcel[]) S.createTypedArray(FaceParcel.CREATOR);
            S.recycle();
            aa4[] aa4VarArr = new aa4[faceParcelArr.length];
            for (int i2 = 0; i2 < faceParcelArr.length; i2++) {
                FaceParcel faceParcel = faceParcelArr[i2];
                int i3 = faceParcel.b;
                new PointF(faceParcel.c, faceParcel.d);
                LandmarkParcel[] landmarkParcelArr = faceParcel.s;
                if (landmarkParcelArr == null) {
                    o26VarArr = new o26[0];
                } else {
                    o26[] o26VarArr2 = new o26[landmarkParcelArr.length];
                    for (int i4 = 0; i4 < landmarkParcelArr.length; i4++) {
                        LandmarkParcel landmarkParcel = landmarkParcelArr[i4];
                        o26VarArr2[i4] = new o26(new PointF(landmarkParcel.b, landmarkParcel.c), landmarkParcel.d);
                    }
                    o26VarArr = o26VarArr2;
                }
                qig[] qigVarArr = faceParcel.H;
                if (qigVarArr == null) {
                    qciVarArr = new qci[0];
                } else {
                    qci[] qciVarArr2 = new qci[qigVarArr.length];
                    for (int i5 = 0; i5 < qigVarArr.length; i5++) {
                        PointF[] pointFArr = qigVarArr[i5].a;
                        qciVarArr2[i5] = new qci((byte) 16);
                    }
                    qciVarArr = qciVarArr2;
                }
                aa4VarArr[i2] = new aa4(i3, o26VarArr, qciVarArr);
            }
            return aa4VarArr;
        } catch (RemoteException e) {
            Log.e("FaceNativeHandle", "Could not call native face detector", e);
            return new aa4[0];
        }
    }

    public bpg(Context context, i5i i5iVar) {
        super(context, "BarcodeNativeHandle", "barcode");
        this.s = i5iVar;
        m();
    }
}
