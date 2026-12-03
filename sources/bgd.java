// default package

import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class bgd extends lad {
    public final /* synthetic */ byte b = 1;
    public final Object c;

    public bgd(do4 do4Var) {
        super("com.google.android.gms.maps.internal.ICancelableCallback", (byte) 9);
        this.c = do4Var;
    }

    @Override // lad
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        byte b = this.b;
        sgd sgdVar = null;
        ihe iheVar = null;
        int i2 = 2;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (i == 1) {
                    IBinder readStrongBinder = parcel.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                        sgdVar = queryLocalInterface instanceof sgd ? (sgd) queryLocalInterface : new ysf(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                    }
                    bsd.a(parcel);
                    dp6 dp6Var = new dp6(sgdVar);
                    HashMap hashMap = ((i45) ((p35) obj).b).b;
                    if (((h45) hashMap.get(dp6Var)) == null) {
                        hashMap.put(dp6Var, new h45(dp6Var));
                    }
                    parcel2.writeNoException();
                    parcel2.writeInt(1);
                    break;
                }
                break;
            case 1:
                do4 do4Var = (do4) obj;
                if (i == 1) {
                    ((bj2) do4Var.b).w();
                } else if (i == 2) {
                    ((bj2) do4Var.b).w();
                }
                parcel2.writeNoException();
                break;
            case 2:
                if (i == 1) {
                    IBinder readStrongBinder2 = parcel.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.maps.internal.IGoogleMapDelegate");
                        iheVar = queryLocalInterface2 instanceof ihe ? (ihe) queryLocalInterface2 : new ihe(readStrongBinder2, "com.google.android.gms.maps.internal.IGoogleMapDelegate", (byte) 6);
                    }
                    bsd.a(parcel);
                    k45 k45Var = (k45) obj;
                    up4 up4Var = new up4(iheVar);
                    sn2 sn2Var = k45Var.a;
                    mv2 mv2Var = k45Var.b;
                    i45 i45Var = new i45();
                    i45Var.b = new HashMap();
                    i45Var.c = new HashMap();
                    i45Var.a = up4Var;
                    mv2Var.accept(i45Var);
                    sn2Var.m((fu) sn2Var.b);
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 3:
                if (i == 1) {
                    wo5 T = zv7.T(parcel.readStrongBinder());
                    bsd.a(parcel);
                    ((x52) ((p35) obj).b).accept((Location) zv7.U(T));
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 4:
                if (i == 1) {
                    ((s52) ((p35) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 5:
                if (i == 1) {
                    int readInt = parcel.readInt();
                    bsd.a(parcel);
                    xn5 xn5Var = (xn5) ((p35) obj).b;
                    if (readInt != 2) {
                        i2 = 3;
                        if (readInt != 3) {
                            i2 = 1;
                        }
                    }
                    xn5Var.c(i2);
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 6:
                if (i == 1) {
                    ((fg6) ((p35) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
            default:
                if (i == 1) {
                    ((s52) ((p35) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bgd(p35 p35Var) {
        super("com.google.android.gms.maps.internal.IOnMarkerClickListener", (byte) 9);
        this.c = p35Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bgd(p35 p35Var, byte b) {
        super("com.google.android.gms.maps.internal.IOnMyLocationChangeListener", (byte) 9);
        this.c = p35Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bgd(p35 p35Var, byte b, boolean z) {
        super("com.google.android.gms.maps.internal.IOnCameraIdleListener", (byte) 9);
        this.c = p35Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bgd(p35 p35Var, char c) {
        super("com.google.android.gms.maps.internal.IOnMapLoadedCallback", (byte) 9);
        this.c = p35Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bgd(p35 p35Var, int i) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveStartedListener", (byte) 9);
        this.c = p35Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bgd(p35 p35Var, short s) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveListener", (byte) 9);
        this.c = p35Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bgd(k45 k45Var) {
        super("com.google.android.gms.maps.internal.IOnMapReadyCallback", (byte) 9);
        this.c = k45Var;
    }
}
