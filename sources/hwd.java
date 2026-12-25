// default package

import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class hwd extends oqd {
    public final /* synthetic */ byte b = 1;
    public final Object c;

    public hwd(jo4 jo4Var) {
        super("com.google.android.gms.maps.internal.ICancelableCallback", (byte) 9);
        this.c = jo4Var;
    }

    @Override // oqd
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        byte b = this.b;
        xwd xwdVar = null;
        hxe hxeVar = null;
        int i2 = 2;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (i == 1) {
                    IBinder readStrongBinder = parcel.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                        xwdVar = queryLocalInterface instanceof xwd ? (xwd) queryLocalInterface : new u8g(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                    }
                    a8e.a(parcel);
                    ny6 ny6Var = new ny6(xwdVar);
                    HashMap hashMap = ((pc5) ((w55) obj).b).b;
                    if (((oc5) hashMap.get(ny6Var)) == null) {
                        hashMap.put(ny6Var, new oc5(ny6Var));
                    }
                    parcel2.writeNoException();
                    parcel2.writeInt(1);
                    break;
                }
                break;
            case 1:
                jo4 jo4Var = (jo4) obj;
                if (i == 1) {
                    ((zl2) jo4Var.b).P();
                } else if (i == 2) {
                    ((zl2) jo4Var.b).P();
                }
                parcel2.writeNoException();
                break;
            case 2:
                if (i == 1) {
                    IBinder readStrongBinder2 = parcel.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.maps.internal.IGoogleMapDelegate");
                        hxeVar = queryLocalInterface2 instanceof hxe ? (hxe) queryLocalInterface2 : new hxe(readStrongBinder2, "com.google.android.gms.maps.internal.IGoogleMapDelegate", (byte) 6);
                    }
                    a8e.a(parcel);
                    rc5 rc5Var = (rc5) obj;
                    at4 at4Var = new at4(hxeVar);
                    pq2 pq2Var = rc5Var.a;
                    my2 my2Var = rc5Var.b;
                    pc5 pc5Var = new pc5();
                    pc5Var.b = new HashMap();
                    pc5Var.c = new HashMap();
                    pc5Var.a = at4Var;
                    my2Var.accept(pc5Var);
                    pq2Var.k((xfa) pq2Var.b);
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 3:
                if (i == 1) {
                    hx5 T = m68.T(parcel.readStrongBinder());
                    a8e.a(parcel);
                    ((z72) ((w55) obj).b).accept((Location) m68.U(T));
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 4:
                if (i == 1) {
                    ((t72) ((w55) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 5:
                if (i == 1) {
                    int readInt = parcel.readInt();
                    a8e.a(parcel);
                    iw5 iw5Var = (iw5) ((w55) obj).b;
                    if (readInt != 2) {
                        i2 = 3;
                        if (readInt != 3) {
                            i2 = 1;
                        }
                    }
                    iw5Var.c(i2);
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 6:
                if (i == 1) {
                    ((kp6) ((w55) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
            default:
                if (i == 1) {
                    ((t72) ((w55) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hwd(w55 w55Var) {
        super("com.google.android.gms.maps.internal.IOnMarkerClickListener", (byte) 9);
        this.c = w55Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hwd(w55 w55Var, byte b) {
        super("com.google.android.gms.maps.internal.IOnMyLocationChangeListener", (byte) 9);
        this.c = w55Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hwd(w55 w55Var, byte b, boolean z) {
        super("com.google.android.gms.maps.internal.IOnCameraIdleListener", (byte) 9);
        this.c = w55Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hwd(w55 w55Var, char c) {
        super("com.google.android.gms.maps.internal.IOnMapLoadedCallback", (byte) 9);
        this.c = w55Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hwd(w55 w55Var, int i) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveStartedListener", (byte) 9);
        this.c = w55Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hwd(w55 w55Var, short s) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveListener", (byte) 9);
        this.c = w55Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hwd(rc5 rc5Var) {
        super("com.google.android.gms.maps.internal.IOnMapReadyCallback", (byte) 9);
        this.c = rc5Var;
    }
}
