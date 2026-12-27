// default package

import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class iff extends o9f {
    public final /* synthetic */ byte b = 1;
    public final Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iff(s55 s55Var) {
        super("com.google.android.gms.maps.internal.IOnMarkerClickListener", (byte) 9);
        this.c = s55Var;
    }

    @Override // o9f
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        byte b = this.b;
        yff yffVar = null;
        hgg hggVar = null;
        int i2 = 2;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (i == 1) {
                    IBinder readStrongBinder = parcel.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                        yffVar = queryLocalInterface instanceof yff ? (yff) queryLocalInterface : new vrh(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                    }
                    brf.a(parcel);
                    hy6 hy6Var = new hy6(yffVar);
                    HashMap hashMap = ((lc5) ((s55) obj).b).b;
                    if (((kc5) hashMap.get(hy6Var)) == null) {
                        hashMap.put(hy6Var, new kc5(hy6Var));
                    }
                    parcel2.writeNoException();
                    parcel2.writeInt(1);
                    break;
                }
                break;
            case 1:
                jc5 jc5Var = (jc5) obj;
                if (i == 1) {
                    ((rl2) jc5Var.b).Q();
                } else if (i == 2) {
                    ((rl2) jc5Var.b).Q();
                }
                parcel2.writeNoException();
                break;
            case 2:
                if (i == 1) {
                    IBinder readStrongBinder2 = parcel.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.maps.internal.IGoogleMapDelegate");
                        hggVar = queryLocalInterface2 instanceof hgg ? (hgg) queryLocalInterface2 : new hgg(readStrongBinder2, "com.google.android.gms.maps.internal.IGoogleMapDelegate", (byte) 6);
                    }
                    brf.a(parcel);
                    nc5 nc5Var = (nc5) obj;
                    ts4 ts4Var = new ts4(hggVar);
                    iq2 iq2Var = nc5Var.a;
                    fy2 fy2Var = nc5Var.b;
                    lc5 lc5Var = new lc5();
                    lc5Var.b = new HashMap();
                    lc5Var.c = new HashMap();
                    lc5Var.a = ts4Var;
                    fy2Var.accept(lc5Var);
                    iq2Var.j((qfa) iq2Var.b);
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 3:
                if (i == 1) {
                    ax5 T = h68.T(parcel.readStrongBinder());
                    brf.a(parcel);
                    ((t72) ((s55) obj).b).accept((Location) h68.U(T));
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 4:
                if (i == 1) {
                    ((n72) ((s55) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 5:
                if (i == 1) {
                    int readInt = parcel.readInt();
                    brf.a(parcel);
                    bw5 bw5Var = (bw5) ((s55) obj).b;
                    if (readInt != 2) {
                        i2 = 3;
                        if (readInt != 3) {
                            i2 = 1;
                        }
                    }
                    bw5Var.c(i2);
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 6:
                if (i == 1) {
                    ((ep6) ((s55) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
            default:
                if (i == 1) {
                    ((n72) ((s55) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iff(s55 s55Var, byte b) {
        super("com.google.android.gms.maps.internal.IOnMyLocationChangeListener", (byte) 9);
        this.c = s55Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iff(s55 s55Var, byte b, boolean z) {
        super("com.google.android.gms.maps.internal.IOnCameraIdleListener", (byte) 9);
        this.c = s55Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iff(s55 s55Var, char c) {
        super("com.google.android.gms.maps.internal.IOnMapLoadedCallback", (byte) 9);
        this.c = s55Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iff(s55 s55Var, int i) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveStartedListener", (byte) 9);
        this.c = s55Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iff(s55 s55Var, short s) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveListener", (byte) 9);
        this.c = s55Var;
    }

    public iff(jc5 jc5Var) {
        super("com.google.android.gms.maps.internal.ICancelableCallback", (byte) 9);
        this.c = jc5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iff(nc5 nc5Var) {
        super("com.google.android.gms.maps.internal.IOnMapReadyCallback", (byte) 9);
        this.c = nc5Var;
    }
}
