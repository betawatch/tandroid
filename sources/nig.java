// default package

import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class nig extends xcg {
    public final /* synthetic */ byte b = 1;
    public final Object c;

    public nig(bn3 bn3Var) {
        super("com.google.android.gms.maps.internal.ICancelableCallback", (byte) 9);
        this.c = bn3Var;
    }

    @Override // xcg
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        byte b = this.b;
        djg djgVar = null;
        mjh mjhVar = null;
        int i2 = 2;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (i == 1) {
                    IBinder readStrongBinder = parcel.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                        djgVar = queryLocalInterface instanceof djg ? (djg) queryLocalInterface : new wui(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                    }
                    hug.a(parcel);
                    jp6 jp6Var = new jp6(djgVar);
                    HashMap hashMap = ((p55) ((dz4) obj).b).b;
                    if (((o55) hashMap.get(jp6Var)) == null) {
                        hashMap.put(jp6Var, new o55(jp6Var));
                    }
                    parcel2.writeNoException();
                    parcel2.writeInt(1);
                    break;
                }
                break;
            case 1:
                bn3 bn3Var = (bn3) obj;
                if (i == 1) {
                    ((e17) bn3Var.b).g();
                } else if (i == 2) {
                    ((e17) bn3Var.b).g();
                }
                parcel2.writeNoException();
                break;
            case 2:
                if (i == 1) {
                    IBinder readStrongBinder2 = parcel.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.maps.internal.IGoogleMapDelegate");
                        mjhVar = queryLocalInterface2 instanceof mjh ? (mjh) queryLocalInterface2 : new mjh(readStrongBinder2, "com.google.android.gms.maps.internal.IGoogleMapDelegate", (byte) 6);
                    }
                    hug.a(parcel);
                    r55 r55Var = (r55) obj;
                    nw3 nw3Var = new nw3(mjhVar);
                    hm2 hm2Var = r55Var.a;
                    au2 au2Var = r55Var.b;
                    p55 p55Var = new p55();
                    p55Var.b = new HashMap();
                    p55Var.c = new HashMap();
                    p55Var.a = nw3Var;
                    au2Var.accept(p55Var);
                    hm2Var.r((o2a) hm2Var.b);
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 3:
                if (i == 1) {
                    jo5 T = nw7.T(parcel.readStrongBinder());
                    hug.a(parcel);
                    ((r42) ((dz4) obj).b).accept((Location) nw7.U(T));
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 4:
                if (i == 1) {
                    ((l42) ((dz4) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 5:
                if (i == 1) {
                    int readInt = parcel.readInt();
                    hug.a(parcel);
                    kn5 kn5Var = (kn5) ((dz4) obj).b;
                    if (readInt != 2) {
                        i2 = 3;
                        if (readInt != 3) {
                            i2 = 1;
                        }
                    }
                    kn5Var.c(i2);
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 6:
                if (i == 1) {
                    ((hg6) ((dz4) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
            default:
                if (i == 1) {
                    ((l42) ((dz4) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nig(dz4 dz4Var) {
        super("com.google.android.gms.maps.internal.IOnMarkerClickListener", (byte) 9);
        this.c = dz4Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nig(dz4 dz4Var, byte b) {
        super("com.google.android.gms.maps.internal.IOnMyLocationChangeListener", (byte) 9);
        this.c = dz4Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nig(dz4 dz4Var, byte b, boolean z) {
        super("com.google.android.gms.maps.internal.IOnCameraIdleListener", (byte) 9);
        this.c = dz4Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nig(dz4 dz4Var, char c) {
        super("com.google.android.gms.maps.internal.IOnMapLoadedCallback", (byte) 9);
        this.c = dz4Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nig(dz4 dz4Var, int i) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveStartedListener", (byte) 9);
        this.c = dz4Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nig(dz4 dz4Var, short s) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveListener", (byte) 9);
        this.c = dz4Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nig(r55 r55Var) {
        super("com.google.android.gms.maps.internal.IOnMapReadyCallback", (byte) 9);
        this.c = r55Var;
    }
}
