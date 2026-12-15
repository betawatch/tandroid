// default package

import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class mkd extends ved {
    public final /* synthetic */ byte b = 0;
    public final Object c;

    public mkd(xl4 xl4Var) {
        super("com.google.android.gms.maps.internal.ICancelableCallback", (byte) 9);
        this.c = xl4Var;
    }

    @Override // ved
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        byte b = this.b;
        dld dldVar = null;
        ule uleVar = null;
        int i2 = 2;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (i == 1) {
                    IBinder readStrongBinder = parcel.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                        dldVar = queryLocalInterface instanceof dld ? (dld) queryLocalInterface : new jxf(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                    }
                    lwd.a(parcel);
                    wr6 wr6Var = new wr6(dldVar);
                    HashMap hashMap = ((t65) ((a65) obj).b).b;
                    if (((s65) hashMap.get(wr6Var)) == null) {
                        hashMap.put(wr6Var, new s65(wr6Var));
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
                        uleVar = queryLocalInterface2 instanceof ule ? (ule) queryLocalInterface2 : new ule(readStrongBinder2, "com.google.android.gms.maps.internal.IGoogleMapDelegate", (byte) 6);
                    }
                    lwd.a(parcel);
                    v65 v65Var = (v65) obj;
                    yt4 yt4Var = new yt4(uleVar);
                    mo2 mo2Var = v65Var.a;
                    fw2 fw2Var = v65Var.b;
                    t65 t65Var = new t65();
                    t65Var.b = new HashMap();
                    t65Var.c = new HashMap();
                    t65Var.a = yt4Var;
                    fw2Var.accept(t65Var);
                    mo2Var.n((n7a) mo2Var.b);
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 3:
                if (i == 1) {
                    kr5 T = iz7.T(parcel.readStrongBinder());
                    lwd.a(parcel);
                    ((c62) ((a65) obj).b).accept((Location) iz7.U(T));
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 4:
                if (i == 1) {
                    ((w52) ((a65) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 5:
                if (i == 1) {
                    int readInt = parcel.readInt();
                    lwd.a(parcel);
                    lq5 lq5Var = (lq5) ((a65) obj).b;
                    if (readInt != 2) {
                        i2 = 3;
                        if (readInt != 3) {
                            i2 = 1;
                        }
                    }
                    lq5Var.c(i2);
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 6:
                if (i == 1) {
                    ((xi6) ((a65) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
            default:
                if (i == 1) {
                    ((w52) ((a65) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mkd(a65 a65Var) {
        super("com.google.android.gms.maps.internal.IOnMarkerClickListener", (byte) 9);
        this.c = a65Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mkd(a65 a65Var, byte b) {
        super("com.google.android.gms.maps.internal.IOnMyLocationChangeListener", (byte) 9);
        this.c = a65Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mkd(a65 a65Var, byte b, boolean z) {
        super("com.google.android.gms.maps.internal.IOnCameraIdleListener", (byte) 9);
        this.c = a65Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mkd(a65 a65Var, char c) {
        super("com.google.android.gms.maps.internal.IOnMapLoadedCallback", (byte) 9);
        this.c = a65Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mkd(a65 a65Var, int i) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveStartedListener", (byte) 9);
        this.c = a65Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mkd(a65 a65Var, short s) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveListener", (byte) 9);
        this.c = a65Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mkd(v65 v65Var) {
        super("com.google.android.gms.maps.internal.IOnMapReadyCallback", (byte) 9);
        this.c = v65Var;
    }
}
