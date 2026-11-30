// default package

import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class hcd extends r6d {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hcd(b15 b15Var) {
        super("com.google.android.gms.maps.internal.IOnMarkerClickListener", (byte) 9);
        this.c = b15Var;
    }

    @Override // r6d
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        byte b = this.b;
        ycd ycdVar = null;
        nde ndeVar = null;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (i == 1) {
                    IBinder readStrongBinder = parcel.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                        ycdVar = queryLocalInterface instanceof ycd ? (ycd) queryLocalInterface : new epf(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                    }
                    god.a(parcel);
                    im6 im6Var = new im6(ycdVar);
                    HashMap hashMap = ((u15) ((b15) obj).b).b;
                    if (((t15) hashMap.get(im6Var)) == null) {
                        hashMap.put(im6Var, new t15(im6Var));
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
                        ndeVar = queryLocalInterface2 instanceof nde ? (nde) queryLocalInterface2 : new nde(readStrongBinder2, "com.google.android.gms.maps.internal.IGoogleMapDelegate", (byte) 6);
                    }
                    god.a(parcel);
                    w15 w15Var = (w15) obj;
                    rn4 rn4Var = new rn4(ndeVar);
                    jm2 jm2Var = w15Var.a;
                    yt2 yt2Var = w15Var.b;
                    u15 u15Var = new u15();
                    u15Var.b = new HashMap();
                    u15Var.c = new HashMap();
                    u15Var.a = rn4Var;
                    yt2Var.accept(u15Var);
                    jm2Var.k((st) jm2Var.b);
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 2:
                if (i == 1) {
                    zl5 T = ws7.T(parcel.readStrongBinder());
                    god.a(parcel);
                    ((s42) ((b15) obj).b).accept((Location) ws7.U(T));
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 3:
                if (i == 1) {
                    ((n42) ((b15) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 4:
                if (i == 1) {
                    int readInt = parcel.readInt();
                    god.a(parcel);
                    al5 al5Var = (al5) ((b15) obj).b;
                    int i2 = 2;
                    if (readInt != 2) {
                        i2 = 3;
                        if (readInt != 3) {
                            i2 = 1;
                        }
                    }
                    al5Var.c(i2);
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 5:
                if (i == 1) {
                    ((hd6) ((b15) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
            default:
                if (i == 1) {
                    ((n42) ((b15) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hcd(b15 b15Var, byte b) {
        super("com.google.android.gms.maps.internal.IOnMyLocationChangeListener", (byte) 9);
        this.c = b15Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hcd(b15 b15Var, byte b, boolean z) {
        super("com.google.android.gms.maps.internal.IOnCameraIdleListener", (byte) 9);
        this.c = b15Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hcd(b15 b15Var, char c) {
        super("com.google.android.gms.maps.internal.IOnMapLoadedCallback", (byte) 9);
        this.c = b15Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hcd(b15 b15Var, int i) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveStartedListener", (byte) 9);
        this.c = b15Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hcd(b15 b15Var, short s) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveListener", (byte) 9);
        this.c = b15Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hcd(w15 w15Var) {
        super("com.google.android.gms.maps.internal.IOnMapReadyCallback", (byte) 9);
        this.c = w15Var;
    }
}
