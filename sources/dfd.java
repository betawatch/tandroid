// default package

import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class dfd extends n9d {
    public final /* synthetic */ byte b = 2;
    public final Object c;

    public dfd(th4 th4Var) {
        super("com.google.android.gms.maps.internal.ICancelableCallback", (byte) 9);
        this.c = th4Var;
    }

    @Override // n9d
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        byte b = this.b;
        ufd ufdVar = null;
        lge lgeVar = null;
        int i2 = 2;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (i == 1) {
                    IBinder readStrongBinder = parcel.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                        ufdVar = queryLocalInterface instanceof ufd ? (ufd) queryLocalInterface : new zrf(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                    }
                    crd.a(parcel);
                    io6 io6Var = new io6(ufdVar);
                    HashMap hashMap = ((m35) ((t25) obj).b).b;
                    if (((l35) hashMap.get(io6Var)) == null) {
                        hashMap.put(io6Var, new l35(io6Var));
                    }
                    parcel2.writeNoException();
                    parcel2.writeInt(1);
                    break;
                }
                break;
            case 1:
                th4 th4Var = (th4) obj;
                if (i == 1) {
                    ((ni2) th4Var.b).s();
                } else if (i == 2) {
                    ((ni2) th4Var.b).s();
                }
                parcel2.writeNoException();
                break;
            case 2:
                if (i == 1) {
                    IBinder readStrongBinder2 = parcel.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.maps.internal.IGoogleMapDelegate");
                        lgeVar = queryLocalInterface2 instanceof lge ? (lge) queryLocalInterface2 : new lge(readStrongBinder2, "com.google.android.gms.maps.internal.IGoogleMapDelegate", (byte) 6);
                    }
                    crd.a(parcel);
                    o35 o35Var = (o35) obj;
                    zo4 zo4Var = new zo4(lgeVar);
                    dn2 dn2Var = o35Var.a;
                    su2 su2Var = o35Var.b;
                    m35 m35Var = new m35();
                    m35Var.b = new HashMap();
                    m35Var.c = new HashMap();
                    m35Var.a = zo4Var;
                    su2Var.accept(m35Var);
                    dn2Var.j((rt) dn2Var.b);
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 3:
                if (i == 1) {
                    ao5 T = jv7.T(parcel.readStrongBinder());
                    crd.a(parcel);
                    ((j52) ((t25) obj).b).accept((Location) jv7.U(T));
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 4:
                if (i == 1) {
                    ((e52) ((t25) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 5:
                if (i == 1) {
                    int readInt = parcel.readInt();
                    crd.a(parcel);
                    bn5 bn5Var = (bn5) ((t25) obj).b;
                    if (readInt != 2) {
                        i2 = 3;
                        if (readInt != 3) {
                            i2 = 1;
                        }
                    }
                    bn5Var.c(i2);
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 6:
                if (i == 1) {
                    ((jf6) ((t25) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
            default:
                if (i == 1) {
                    ((e52) ((t25) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dfd(t25 t25Var) {
        super("com.google.android.gms.maps.internal.IOnMarkerClickListener", (byte) 9);
        this.c = t25Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dfd(t25 t25Var, byte b) {
        super("com.google.android.gms.maps.internal.IOnMyLocationChangeListener", (byte) 9);
        this.c = t25Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dfd(t25 t25Var, byte b, boolean z) {
        super("com.google.android.gms.maps.internal.IOnCameraIdleListener", (byte) 9);
        this.c = t25Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dfd(t25 t25Var, char c) {
        super("com.google.android.gms.maps.internal.IOnMapLoadedCallback", (byte) 9);
        this.c = t25Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dfd(t25 t25Var, int i) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveStartedListener", (byte) 9);
        this.c = t25Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dfd(t25 t25Var, short s) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveListener", (byte) 9);
        this.c = t25Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dfd(o35 o35Var) {
        super("com.google.android.gms.maps.internal.IOnMapReadyCallback", (byte) 9);
        this.c = o35Var;
    }
}
