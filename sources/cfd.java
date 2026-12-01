// default package

import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class cfd extends m9d {
    public final /* synthetic */ byte b = 2;
    public final Object c;

    public cfd(uh4 uh4Var) {
        super("com.google.android.gms.maps.internal.ICancelableCallback", (byte) 9);
        this.c = uh4Var;
    }

    @Override // m9d
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        byte b = this.b;
        tfd tfdVar = null;
        kge kgeVar = null;
        int i2 = 2;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (i == 1) {
                    IBinder readStrongBinder = parcel.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                        tfdVar = queryLocalInterface instanceof tfd ? (tfd) queryLocalInterface : new yrf(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                    }
                    brd.a(parcel);
                    jo6 jo6Var = new jo6(tfdVar);
                    HashMap hashMap = ((n35) ((u25) obj).b).b;
                    if (((m35) hashMap.get(jo6Var)) == null) {
                        hashMap.put(jo6Var, new m35(jo6Var));
                    }
                    parcel2.writeNoException();
                    parcel2.writeInt(1);
                    break;
                }
                break;
            case 1:
                uh4 uh4Var = (uh4) obj;
                if (i == 1) {
                    ((ni2) uh4Var.b).s();
                } else if (i == 2) {
                    ((ni2) uh4Var.b).s();
                }
                parcel2.writeNoException();
                break;
            case 2:
                if (i == 1) {
                    IBinder readStrongBinder2 = parcel.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.maps.internal.IGoogleMapDelegate");
                        kgeVar = queryLocalInterface2 instanceof kge ? (kge) queryLocalInterface2 : new kge(readStrongBinder2, "com.google.android.gms.maps.internal.IGoogleMapDelegate", (byte) 6);
                    }
                    brd.a(parcel);
                    p35 p35Var = (p35) obj;
                    ap4 ap4Var = new ap4(kgeVar);
                    dn2 dn2Var = p35Var.a;
                    su2 su2Var = p35Var.b;
                    n35 n35Var = new n35();
                    n35Var.b = new HashMap();
                    n35Var.c = new HashMap();
                    n35Var.a = ap4Var;
                    su2Var.accept(n35Var);
                    dn2Var.j((rt) dn2Var.b);
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 3:
                if (i == 1) {
                    bo5 T = iv7.T(parcel.readStrongBinder());
                    brd.a(parcel);
                    ((j52) ((u25) obj).b).accept((Location) iv7.U(T));
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 4:
                if (i == 1) {
                    ((e52) ((u25) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 5:
                if (i == 1) {
                    int readInt = parcel.readInt();
                    brd.a(parcel);
                    cn5 cn5Var = (cn5) ((u25) obj).b;
                    if (readInt != 2) {
                        i2 = 3;
                        if (readInt != 3) {
                            i2 = 1;
                        }
                    }
                    cn5Var.c(i2);
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 6:
                if (i == 1) {
                    ((kf6) ((u25) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
            default:
                if (i == 1) {
                    ((e52) ((u25) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cfd(u25 u25Var) {
        super("com.google.android.gms.maps.internal.IOnMarkerClickListener", (byte) 9);
        this.c = u25Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cfd(u25 u25Var, byte b) {
        super("com.google.android.gms.maps.internal.IOnMyLocationChangeListener", (byte) 9);
        this.c = u25Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cfd(u25 u25Var, byte b, boolean z) {
        super("com.google.android.gms.maps.internal.IOnCameraIdleListener", (byte) 9);
        this.c = u25Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cfd(u25 u25Var, char c) {
        super("com.google.android.gms.maps.internal.IOnMapLoadedCallback", (byte) 9);
        this.c = u25Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cfd(u25 u25Var, int i) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveStartedListener", (byte) 9);
        this.c = u25Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cfd(u25 u25Var, short s) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveListener", (byte) 9);
        this.c = u25Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cfd(p35 p35Var) {
        super("com.google.android.gms.maps.internal.IOnMapReadyCallback", (byte) 9);
        this.c = p35Var;
    }
}
