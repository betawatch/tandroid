// default package

import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class okd extends xed {
    public final /* synthetic */ byte b = 0;
    public final Object c;

    public okd(xl4 xl4Var) {
        super("com.google.android.gms.maps.internal.ICancelableCallback", (byte) 9);
        this.c = xl4Var;
    }

    @Override // xed
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        byte b = this.b;
        fld fldVar = null;
        wle wleVar = null;
        int i2 = 2;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (i == 1) {
                    IBinder readStrongBinder = parcel.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                        fldVar = queryLocalInterface instanceof fld ? (fld) queryLocalInterface : new lxf(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                    }
                    nwd.a(parcel);
                    yr6 yr6Var = new yr6(fldVar);
                    HashMap hashMap = ((v65) ((c65) obj).b).b;
                    if (((u65) hashMap.get(yr6Var)) == null) {
                        hashMap.put(yr6Var, new u65(yr6Var));
                    }
                    parcel2.writeNoException();
                    parcel2.writeInt(1);
                    break;
                }
                break;
            case 1:
                xl4 xl4Var = (xl4) obj;
                if (i == 1) {
                    ((vj2) xl4Var.b).p();
                } else if (i == 2) {
                    ((vj2) xl4Var.b).p();
                }
                parcel2.writeNoException();
                break;
            case 2:
                if (i == 1) {
                    IBinder readStrongBinder2 = parcel.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.maps.internal.IGoogleMapDelegate");
                        wleVar = queryLocalInterface2 instanceof wle ? (wle) queryLocalInterface2 : new wle(readStrongBinder2, "com.google.android.gms.maps.internal.IGoogleMapDelegate", (byte) 6);
                    }
                    nwd.a(parcel);
                    x65 x65Var = (x65) obj;
                    yt4 yt4Var = new yt4(wleVar);
                    mo2 mo2Var = x65Var.a;
                    fw2 fw2Var = x65Var.b;
                    v65 v65Var = new v65();
                    v65Var.b = new HashMap();
                    v65Var.c = new HashMap();
                    v65Var.a = yt4Var;
                    fw2Var.accept(v65Var);
                    mo2Var.n((p7a) mo2Var.b);
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 3:
                if (i == 1) {
                    mr5 T = kz7.T(parcel.readStrongBinder());
                    nwd.a(parcel);
                    ((c62) ((c65) obj).b).accept((Location) kz7.U(T));
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 4:
                if (i == 1) {
                    ((w52) ((c65) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 5:
                if (i == 1) {
                    int readInt = parcel.readInt();
                    nwd.a(parcel);
                    nq5 nq5Var = (nq5) ((c65) obj).b;
                    if (readInt != 2) {
                        i2 = 3;
                        if (readInt != 3) {
                            i2 = 1;
                        }
                    }
                    nq5Var.c(i2);
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 6:
                if (i == 1) {
                    ((zi6) ((c65) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
            default:
                if (i == 1) {
                    ((w52) ((c65) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public okd(c65 c65Var) {
        super("com.google.android.gms.maps.internal.IOnMarkerClickListener", (byte) 9);
        this.c = c65Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public okd(c65 c65Var, byte b) {
        super("com.google.android.gms.maps.internal.IOnMyLocationChangeListener", (byte) 9);
        this.c = c65Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public okd(c65 c65Var, byte b, boolean z) {
        super("com.google.android.gms.maps.internal.IOnCameraIdleListener", (byte) 9);
        this.c = c65Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public okd(c65 c65Var, char c) {
        super("com.google.android.gms.maps.internal.IOnMapLoadedCallback", (byte) 9);
        this.c = c65Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public okd(c65 c65Var, int i) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveStartedListener", (byte) 9);
        this.c = c65Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public okd(c65 c65Var, short s) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveListener", (byte) 9);
        this.c = c65Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public okd(x65 x65Var) {
        super("com.google.android.gms.maps.internal.IOnMapReadyCallback", (byte) 9);
        this.c = x65Var;
    }
}
