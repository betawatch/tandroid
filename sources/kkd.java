// default package

import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class kkd extends ted {
    public final /* synthetic */ byte b = 2;
    public final Object c;

    public kkd(wl4 wl4Var) {
        super("com.google.android.gms.maps.internal.ICancelableCallback", (byte) 9);
        this.c = wl4Var;
    }

    @Override // ted
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        byte b = this.b;
        bld bldVar = null;
        sle sleVar = null;
        int i2 = 2;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (i == 1) {
                    IBinder readStrongBinder = parcel.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                        bldVar = queryLocalInterface instanceof bld ? (bld) queryLocalInterface : new hxf(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                    }
                    jwd.a(parcel);
                    vr6 vr6Var = new vr6(bldVar);
                    HashMap hashMap = ((s65) ((z55) obj).b).b;
                    if (((r65) hashMap.get(vr6Var)) == null) {
                        hashMap.put(vr6Var, new r65(vr6Var));
                    }
                    parcel2.writeNoException();
                    parcel2.writeInt(1);
                    break;
                }
                break;
            case 1:
                wl4 wl4Var = (wl4) obj;
                if (i == 1) {
                    ((vj2) wl4Var.b).p();
                } else if (i == 2) {
                    ((vj2) wl4Var.b).p();
                }
                parcel2.writeNoException();
                break;
            case 2:
                if (i == 1) {
                    IBinder readStrongBinder2 = parcel.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.maps.internal.IGoogleMapDelegate");
                        sleVar = queryLocalInterface2 instanceof sle ? (sle) queryLocalInterface2 : new sle(readStrongBinder2, "com.google.android.gms.maps.internal.IGoogleMapDelegate", (byte) 6);
                    }
                    jwd.a(parcel);
                    u65 u65Var = (u65) obj;
                    xt4 xt4Var = new xt4(sleVar);
                    mo2 mo2Var = u65Var.a;
                    fw2 fw2Var = u65Var.b;
                    s65 s65Var = new s65();
                    s65Var.b = new HashMap();
                    s65Var.c = new HashMap();
                    s65Var.a = xt4Var;
                    fw2Var.accept(s65Var);
                    mo2Var.n((m7a) mo2Var.b);
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 3:
                if (i == 1) {
                    jr5 T = hz7.T(parcel.readStrongBinder());
                    jwd.a(parcel);
                    ((c62) ((z55) obj).b).accept((Location) hz7.U(T));
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 4:
                if (i == 1) {
                    ((w52) ((z55) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 5:
                if (i == 1) {
                    int readInt = parcel.readInt();
                    jwd.a(parcel);
                    kq5 kq5Var = (kq5) ((z55) obj).b;
                    if (readInt != 2) {
                        i2 = 3;
                        if (readInt != 3) {
                            i2 = 1;
                        }
                    }
                    kq5Var.c(i2);
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 6:
                if (i == 1) {
                    ((wi6) ((z55) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
            default:
                if (i == 1) {
                    ((w52) ((z55) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kkd(z55 z55Var) {
        super("com.google.android.gms.maps.internal.IOnMarkerClickListener", (byte) 9);
        this.c = z55Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kkd(z55 z55Var, byte b) {
        super("com.google.android.gms.maps.internal.IOnMyLocationChangeListener", (byte) 9);
        this.c = z55Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kkd(z55 z55Var, byte b, boolean z) {
        super("com.google.android.gms.maps.internal.IOnCameraIdleListener", (byte) 9);
        this.c = z55Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kkd(z55 z55Var, char c) {
        super("com.google.android.gms.maps.internal.IOnMapLoadedCallback", (byte) 9);
        this.c = z55Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kkd(z55 z55Var, int i) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveStartedListener", (byte) 9);
        this.c = z55Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kkd(z55 z55Var, short s) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveListener", (byte) 9);
        this.c = z55Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kkd(u65 u65Var) {
        super("com.google.android.gms.maps.internal.IOnMapReadyCallback", (byte) 9);
        this.c = u65Var;
    }
}
