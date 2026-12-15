// default package

import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class bkd extends ked {
    public final /* synthetic */ byte b = 2;
    public final Object c;

    public bkd(ul4 ul4Var) {
        super("com.google.android.gms.maps.internal.ICancelableCallback", (byte) 9);
        this.c = ul4Var;
    }

    @Override // ked
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        byte b = this.b;
        skd skdVar = null;
        ile ileVar = null;
        int i2 = 2;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (i == 1) {
                    IBinder readStrongBinder = parcel.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                        skdVar = queryLocalInterface instanceof skd ? (skd) queryLocalInterface : new xwf(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                    }
                    zvd.a(parcel);
                    tr6 tr6Var = new tr6(skdVar);
                    HashMap hashMap = ((q65) ((x55) obj).b).b;
                    if (((p65) hashMap.get(tr6Var)) == null) {
                        hashMap.put(tr6Var, new p65(tr6Var));
                    }
                    parcel2.writeNoException();
                    parcel2.writeInt(1);
                    break;
                }
                break;
            case 1:
                ul4 ul4Var = (ul4) obj;
                if (i == 1) {
                    ((vj2) ul4Var.b).p();
                } else if (i == 2) {
                    ((vj2) ul4Var.b).p();
                }
                parcel2.writeNoException();
                break;
            case 2:
                if (i == 1) {
                    IBinder readStrongBinder2 = parcel.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.maps.internal.IGoogleMapDelegate");
                        ileVar = queryLocalInterface2 instanceof ile ? (ile) queryLocalInterface2 : new ile(readStrongBinder2, "com.google.android.gms.maps.internal.IGoogleMapDelegate", (byte) 6);
                    }
                    zvd.a(parcel);
                    s65 s65Var = (s65) obj;
                    vt4 vt4Var = new vt4(ileVar);
                    mo2 mo2Var = s65Var.a;
                    fw2 fw2Var = s65Var.b;
                    q65 q65Var = new q65();
                    q65Var.b = new HashMap();
                    q65Var.c = new HashMap();
                    q65Var.a = vt4Var;
                    fw2Var.accept(q65Var);
                    mo2Var.n((j7a) mo2Var.b);
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 3:
                if (i == 1) {
                    hr5 T = ez7.T(parcel.readStrongBinder());
                    zvd.a(parcel);
                    ((c62) ((x55) obj).b).accept((Location) ez7.U(T));
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 4:
                if (i == 1) {
                    ((w52) ((x55) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 5:
                if (i == 1) {
                    int readInt = parcel.readInt();
                    zvd.a(parcel);
                    iq5 iq5Var = (iq5) ((x55) obj).b;
                    if (readInt != 2) {
                        i2 = 3;
                        if (readInt != 3) {
                            i2 = 1;
                        }
                    }
                    iq5Var.c(i2);
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 6:
                if (i == 1) {
                    ((ui6) ((x55) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
            default:
                if (i == 1) {
                    ((w52) ((x55) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bkd(x55 x55Var) {
        super("com.google.android.gms.maps.internal.IOnMarkerClickListener", (byte) 9);
        this.c = x55Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bkd(x55 x55Var, byte b) {
        super("com.google.android.gms.maps.internal.IOnMyLocationChangeListener", (byte) 9);
        this.c = x55Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bkd(x55 x55Var, byte b, boolean z) {
        super("com.google.android.gms.maps.internal.IOnCameraIdleListener", (byte) 9);
        this.c = x55Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bkd(x55 x55Var, char c) {
        super("com.google.android.gms.maps.internal.IOnMapLoadedCallback", (byte) 9);
        this.c = x55Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bkd(x55 x55Var, int i) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveStartedListener", (byte) 9);
        this.c = x55Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bkd(x55 x55Var, short s) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveListener", (byte) 9);
        this.c = x55Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bkd(s65 s65Var) {
        super("com.google.android.gms.maps.internal.IOnMapReadyCallback", (byte) 9);
        this.c = s65Var;
    }
}
