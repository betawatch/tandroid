// default package

import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class pid extends zcd {
    public final /* synthetic */ byte b = 0;
    public final Object c;

    public pid(wr3 wr3Var) {
        super("com.google.android.gms.maps.internal.ICancelableCallback", (byte) 9);
        this.c = wr3Var;
    }

    @Override // zcd
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        byte b = this.b;
        gjd gjdVar = null;
        wje wjeVar = null;
        int i2 = 2;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (i == 1) {
                    IBinder readStrongBinder = parcel.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                        gjdVar = queryLocalInterface instanceof gjd ? (gjd) queryLocalInterface : new nvf(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                    }
                    oud.a(parcel);
                    ar6 ar6Var = new ar6(gjdVar);
                    HashMap hashMap = ((a65) ((c35) obj).b).b;
                    if (((z55) hashMap.get(ar6Var)) == null) {
                        hashMap.put(ar6Var, new z55(ar6Var));
                    }
                    parcel2.writeNoException();
                    parcel2.writeInt(1);
                    break;
                }
                break;
            case 1:
                wr3 wr3Var = (wr3) obj;
                if (i == 1) {
                    ((jj2) wr3Var.b).n();
                } else if (i == 2) {
                    ((jj2) wr3Var.b).n();
                }
                parcel2.writeNoException();
                break;
            case 2:
                if (i == 1) {
                    IBinder readStrongBinder2 = parcel.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.maps.internal.IGoogleMapDelegate");
                        wjeVar = queryLocalInterface2 instanceof wje ? (wje) queryLocalInterface2 : new wje(readStrongBinder2, "com.google.android.gms.maps.internal.IGoogleMapDelegate", (byte) 6);
                    }
                    oud.a(parcel);
                    c65 c65Var = (c65) obj;
                    kt4 kt4Var = new kt4(wjeVar);
                    ao2 ao2Var = c65Var.a;
                    vv2 vv2Var = c65Var.b;
                    a65 a65Var = new a65();
                    a65Var.b = new HashMap();
                    a65Var.c = new HashMap();
                    a65Var.a = kt4Var;
                    vv2Var.accept(a65Var);
                    ao2Var.k((pu) ao2Var.b);
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 3:
                if (i == 1) {
                    nq5 T = uy7.T(parcel.readStrongBinder());
                    oud.a(parcel);
                    ((f62) ((c35) obj).b).accept((Location) uy7.U(T));
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 4:
                if (i == 1) {
                    ((a62) ((c35) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 5:
                if (i == 1) {
                    int readInt = parcel.readInt();
                    oud.a(parcel);
                    op5 op5Var = (op5) ((c35) obj).b;
                    if (readInt != 2) {
                        i2 = 3;
                        if (readInt != 3) {
                            i2 = 1;
                        }
                    }
                    op5Var.c(i2);
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 6:
                if (i == 1) {
                    ((zh6) ((c35) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
            default:
                if (i == 1) {
                    ((a62) ((c35) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pid(c35 c35Var) {
        super("com.google.android.gms.maps.internal.IOnMarkerClickListener", (byte) 9);
        this.c = c35Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pid(c35 c35Var, byte b) {
        super("com.google.android.gms.maps.internal.IOnMyLocationChangeListener", (byte) 9);
        this.c = c35Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pid(c35 c35Var, byte b, boolean z) {
        super("com.google.android.gms.maps.internal.IOnCameraIdleListener", (byte) 9);
        this.c = c35Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pid(c35 c35Var, char c) {
        super("com.google.android.gms.maps.internal.IOnMapLoadedCallback", (byte) 9);
        this.c = c35Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pid(c35 c35Var, int i) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveStartedListener", (byte) 9);
        this.c = c35Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pid(c35 c35Var, short s) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveListener", (byte) 9);
        this.c = c35Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pid(c65 c65Var) {
        super("com.google.android.gms.maps.internal.IOnMapReadyCallback", (byte) 9);
        this.c = c65Var;
    }
}
