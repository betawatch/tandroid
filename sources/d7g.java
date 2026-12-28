// default package

import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class d7g extends n1g {
    public final /* synthetic */ byte b = 2;
    public final Object c;

    public d7g(mk4 mk4Var) {
        super("com.google.android.gms.maps.internal.ICancelableCallback", (byte) 9);
        this.c = mk4Var;
    }

    @Override // n1g
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        byte b = this.b;
        t7g t7gVar = null;
        e8h e8hVar = null;
        int i2 = 2;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (i == 1) {
                    IBinder readStrongBinder = parcel.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                        t7gVar = queryLocalInterface instanceof t7g ? (t7g) queryLocalInterface : new rji(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                    }
                    yig.a(parcel);
                    xr6 xr6Var = new xr6(t7gVar);
                    HashMap hashMap = ((j85) ((s15) obj).b).b;
                    if (((i85) hashMap.get(xr6Var)) == null) {
                        hashMap.put(xr6Var, new i85(xr6Var));
                    }
                    parcel2.writeNoException();
                    parcel2.writeInt(1);
                    break;
                }
                break;
            case 1:
                mk4 mk4Var = (mk4) obj;
                if (i == 1) {
                    ((v37) mk4Var.a).v();
                } else if (i == 2) {
                    ((v37) mk4Var.a).v();
                }
                parcel2.writeNoException();
                break;
            case 2:
                if (i == 1) {
                    IBinder readStrongBinder2 = parcel.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.maps.internal.IGoogleMapDelegate");
                        e8hVar = queryLocalInterface2 instanceof e8h ? (e8h) queryLocalInterface2 : new e8h(readStrongBinder2, "com.google.android.gms.maps.internal.IGoogleMapDelegate", (byte) 6);
                    }
                    yig.a(parcel);
                    l85 l85Var = (l85) obj;
                    jf4 jf4Var = new jf4(e8hVar);
                    un2 un2Var = l85Var.a;
                    ov2 ov2Var = l85Var.b;
                    j85 j85Var = new j85();
                    j85Var.b = new HashMap();
                    j85Var.c = new HashMap();
                    j85Var.a = jf4Var;
                    ov2Var.accept(j85Var);
                    un2Var.n((u6a) un2Var.b);
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 3:
                if (i == 1) {
                    nr5 T = oz7.T(parcel.readStrongBinder());
                    yig.a(parcel);
                    ((u52) ((s15) obj).b).accept((Location) oz7.U(T));
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 4:
                if (i == 1) {
                    ((o52) ((s15) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 5:
                if (i == 1) {
                    int readInt = parcel.readInt();
                    yig.a(parcel);
                    oq5 oq5Var = (oq5) ((s15) obj).b;
                    if (readInt != 2) {
                        i2 = 3;
                        if (readInt != 3) {
                            i2 = 1;
                        }
                    }
                    oq5Var.c(i2);
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 6:
                if (i == 1) {
                    ((aj6) ((s15) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
            default:
                if (i == 1) {
                    ((o52) ((s15) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7g(s15 s15Var) {
        super("com.google.android.gms.maps.internal.IOnMarkerClickListener", (byte) 9);
        this.c = s15Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7g(s15 s15Var, byte b) {
        super("com.google.android.gms.maps.internal.IOnMyLocationChangeListener", (byte) 9);
        this.c = s15Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7g(s15 s15Var, byte b, boolean z) {
        super("com.google.android.gms.maps.internal.IOnCameraIdleListener", (byte) 9);
        this.c = s15Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7g(s15 s15Var, char c) {
        super("com.google.android.gms.maps.internal.IOnMapLoadedCallback", (byte) 9);
        this.c = s15Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7g(s15 s15Var, int i) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveStartedListener", (byte) 9);
        this.c = s15Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7g(s15 s15Var, short s) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveListener", (byte) 9);
        this.c = s15Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7g(l85 l85Var) {
        super("com.google.android.gms.maps.internal.IOnMapReadyCallback", (byte) 9);
        this.c = l85Var;
    }
}
