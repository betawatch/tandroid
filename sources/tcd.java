// default package

import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class tcd extends d7d {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tcd(ux4 ux4Var) {
        super("com.google.android.gms.maps.internal.IOnMarkerClickListener", (byte) 9);
        this.c = ux4Var;
    }

    @Override // d7d
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        byte b = this.b;
        kdd kddVar = null;
        bee beeVar = null;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (i == 1) {
                    IBinder readStrongBinder = parcel.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                        kddVar = queryLocalInterface instanceof kdd ? (kdd) queryLocalInterface : new qpf(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                    }
                    sod.a(parcel);
                    cn6 cn6Var = new cn6(kddVar);
                    HashMap hashMap = ((p25) ((ux4) obj).b).b;
                    if (((o25) hashMap.get(cn6Var)) == null) {
                        hashMap.put(cn6Var, new o25(cn6Var));
                    }
                    parcel2.writeNoException();
                    parcel2.writeInt(1);
                    break;
                }
                break;
            case 1:
                if (i == 1) {
                    IBinder readStrongBinder2 = parcel.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.maps.internal.IGoogleMapDelegate");
                        beeVar = queryLocalInterface2 instanceof bee ? (bee) queryLocalInterface2 : new bee(readStrongBinder2, "com.google.android.gms.maps.internal.IGoogleMapDelegate", (byte) 6);
                    }
                    sod.a(parcel);
                    r25 r25Var = (r25) obj;
                    do4 do4Var = new do4(beeVar);
                    hn2 hn2Var = r25Var.a;
                    uu2 uu2Var = r25Var.b;
                    p25 p25Var = new p25();
                    p25Var.b = new HashMap();
                    p25Var.c = new HashMap();
                    p25Var.a = do4Var;
                    uu2Var.accept(p25Var);
                    hn2Var.k((su) hn2Var.b);
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 2:
                if (i == 1) {
                    um5 T = gt7.T(parcel.readStrongBinder());
                    sod.a(parcel);
                    ((o52) ((ux4) obj).b).accept((Location) gt7.U(T));
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 3:
                if (i == 1) {
                    ((j52) ((ux4) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 4:
                if (i == 1) {
                    int readInt = parcel.readInt();
                    sod.a(parcel);
                    vl5 vl5Var = (vl5) ((ux4) obj).b;
                    int i2 = 2;
                    if (readInt != 2) {
                        i2 = 3;
                        if (readInt != 3) {
                            i2 = 1;
                        }
                    }
                    vl5Var.c(i2);
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 5:
                if (i == 1) {
                    ((ce6) ((ux4) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
            default:
                if (i == 1) {
                    ((j52) ((ux4) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tcd(ux4 ux4Var, byte b) {
        super("com.google.android.gms.maps.internal.IOnMyLocationChangeListener", (byte) 9);
        this.c = ux4Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tcd(ux4 ux4Var, byte b, boolean z) {
        super("com.google.android.gms.maps.internal.IOnCameraIdleListener", (byte) 9);
        this.c = ux4Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tcd(ux4 ux4Var, char c) {
        super("com.google.android.gms.maps.internal.IOnMapLoadedCallback", (byte) 9);
        this.c = ux4Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tcd(ux4 ux4Var, int i) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveStartedListener", (byte) 9);
        this.c = ux4Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tcd(ux4 ux4Var, short s) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveListener", (byte) 9);
        this.c = ux4Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tcd(r25 r25Var) {
        super("com.google.android.gms.maps.internal.IOnMapReadyCallback", (byte) 9);
        this.c = r25Var;
    }
}
