// default package

import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class qxd extends xrd {
    public final /* synthetic */ byte b = 0;
    public final Object c;

    public qxd(lo4 lo4Var) {
        super("com.google.android.gms.maps.internal.ICancelableCallback", (byte) 9);
        this.c = lo4Var;
    }

    @Override // xrd
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        byte b = this.b;
        gyd gydVar = null;
        qye qyeVar = null;
        int i2 = 2;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (i == 1) {
                    IBinder readStrongBinder = parcel.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                        gydVar = queryLocalInterface instanceof gyd ? (gyd) queryLocalInterface : new dag(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                    }
                    j9e.a(parcel);
                    cz6 cz6Var = new cz6(gydVar);
                    HashMap hashMap = ((sc5) ((g75) obj).b).b;
                    if (((rc5) hashMap.get(cz6Var)) == null) {
                        hashMap.put(cz6Var, new rc5(cz6Var));
                    }
                    parcel2.writeNoException();
                    parcel2.writeInt(1);
                    break;
                }
                break;
            case 1:
                lo4 lo4Var = (lo4) obj;
                if (i == 1) {
                    ((bm2) lo4Var.b).P();
                } else if (i == 2) {
                    ((bm2) lo4Var.b).P();
                }
                parcel2.writeNoException();
                break;
            case 2:
                if (i == 1) {
                    IBinder readStrongBinder2 = parcel.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.maps.internal.IGoogleMapDelegate");
                        qyeVar = queryLocalInterface2 instanceof qye ? (qye) queryLocalInterface2 : new qye(readStrongBinder2, "com.google.android.gms.maps.internal.IGoogleMapDelegate", (byte) 6);
                    }
                    j9e.a(parcel);
                    uc5 uc5Var = (uc5) obj;
                    ct4 ct4Var = new ct4(qyeVar);
                    rq2 rq2Var = uc5Var.a;
                    oy2 oy2Var = uc5Var.b;
                    sc5 sc5Var = new sc5();
                    sc5Var.b = new HashMap();
                    sc5Var.c = new HashMap();
                    sc5Var.a = ct4Var;
                    oy2Var.accept(sc5Var);
                    rq2Var.k((wga) rq2Var.b);
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 3:
                if (i == 1) {
                    lx5 T = a78.T(parcel.readStrongBinder());
                    j9e.a(parcel);
                    ((b82) ((g75) obj).b).accept((Location) a78.U(T));
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 4:
                if (i == 1) {
                    ((v72) ((g75) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 5:
                if (i == 1) {
                    int readInt = parcel.readInt();
                    j9e.a(parcel);
                    mw5 mw5Var = (mw5) ((g75) obj).b;
                    if (readInt != 2) {
                        i2 = 3;
                        if (readInt != 3) {
                            i2 = 1;
                        }
                    }
                    mw5Var.c(i2);
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 6:
                if (i == 1) {
                    ((np6) ((g75) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
            default:
                if (i == 1) {
                    ((v72) ((g75) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qxd(g75 g75Var) {
        super("com.google.android.gms.maps.internal.IOnMarkerClickListener", (byte) 9);
        this.c = g75Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qxd(g75 g75Var, byte b) {
        super("com.google.android.gms.maps.internal.IOnMyLocationChangeListener", (byte) 9);
        this.c = g75Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qxd(g75 g75Var, byte b, boolean z) {
        super("com.google.android.gms.maps.internal.IOnCameraIdleListener", (byte) 9);
        this.c = g75Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qxd(g75 g75Var, char c) {
        super("com.google.android.gms.maps.internal.IOnMapLoadedCallback", (byte) 9);
        this.c = g75Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qxd(g75 g75Var, int i) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveStartedListener", (byte) 9);
        this.c = g75Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qxd(g75 g75Var, short s) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveListener", (byte) 9);
        this.c = g75Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qxd(uc5 uc5Var) {
        super("com.google.android.gms.maps.internal.IOnMapReadyCallback", (byte) 9);
        this.c = uc5Var;
    }
}
