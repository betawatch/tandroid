// default package

import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class cvd extends jpd {
    public final /* synthetic */ byte b = 1;
    public final Object c;

    public cvd(hn4 hn4Var) {
        super("com.google.android.gms.maps.internal.ICancelableCallback", (byte) 9);
        this.c = hn4Var;
    }

    @Override // jpd
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        byte b = this.b;
        svd svdVar = null;
        cwe cweVar = null;
        int i2 = 2;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (i == 1) {
                    IBinder readStrongBinder = parcel.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                        svdVar = queryLocalInterface instanceof svd ? (svd) queryLocalInterface : new r7g(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                    }
                    u6e.a(parcel);
                    sx6 sx6Var = new sx6(svdVar);
                    HashMap hashMap = ((jb5) ((qa5) obj).b).b;
                    if (((ib5) hashMap.get(sx6Var)) == null) {
                        hashMap.put(sx6Var, new ib5(sx6Var));
                    }
                    parcel2.writeNoException();
                    parcel2.writeInt(1);
                    break;
                }
                break;
            case 1:
                hn4 hn4Var = (hn4) obj;
                if (i == 1) {
                    ((o97) hn4Var.b).D();
                } else if (i == 2) {
                    ((o97) hn4Var.b).D();
                }
                parcel2.writeNoException();
                break;
            case 2:
                if (i == 1) {
                    IBinder readStrongBinder2 = parcel.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.maps.internal.IGoogleMapDelegate");
                        cweVar = queryLocalInterface2 instanceof cwe ? (cwe) queryLocalInterface2 : new cwe(readStrongBinder2, "com.google.android.gms.maps.internal.IGoogleMapDelegate", (byte) 6);
                    }
                    u6e.a(parcel);
                    lb5 lb5Var = (lb5) obj;
                    lu4 lu4Var = new lu4(cweVar);
                    pp2 pp2Var = lb5Var.a;
                    lx2 lx2Var = lb5Var.b;
                    jb5 jb5Var = new jb5();
                    jb5Var.b = new HashMap();
                    jb5Var.c = new HashMap();
                    jb5Var.a = lu4Var;
                    lx2Var.accept(jb5Var);
                    pp2Var.m((gfa) pp2Var.b);
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 3:
                if (i == 1) {
                    ew5 T = l58.T(parcel.readStrongBinder());
                    u6e.a(parcel);
                    ((e72) ((qa5) obj).b).accept((Location) l58.U(T));
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 4:
                if (i == 1) {
                    ((y62) ((qa5) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 5:
                if (i == 1) {
                    int readInt = parcel.readInt();
                    u6e.a(parcel);
                    fv5 fv5Var = (fv5) ((qa5) obj).b;
                    if (readInt != 2) {
                        i2 = 3;
                        if (readInt != 3) {
                            i2 = 1;
                        }
                    }
                    fv5Var.c(i2);
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 6:
                if (i == 1) {
                    ((eo6) ((qa5) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
            default:
                if (i == 1) {
                    ((y62) ((qa5) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cvd(qa5 qa5Var) {
        super("com.google.android.gms.maps.internal.IOnMarkerClickListener", (byte) 9);
        this.c = qa5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cvd(qa5 qa5Var, byte b) {
        super("com.google.android.gms.maps.internal.IOnMyLocationChangeListener", (byte) 9);
        this.c = qa5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cvd(qa5 qa5Var, byte b, boolean z) {
        super("com.google.android.gms.maps.internal.IOnCameraIdleListener", (byte) 9);
        this.c = qa5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cvd(qa5 qa5Var, char c) {
        super("com.google.android.gms.maps.internal.IOnMapLoadedCallback", (byte) 9);
        this.c = qa5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cvd(qa5 qa5Var, int i) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveStartedListener", (byte) 9);
        this.c = qa5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cvd(qa5 qa5Var, short s) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveListener", (byte) 9);
        this.c = qa5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cvd(lb5 lb5Var) {
        super("com.google.android.gms.maps.internal.IOnMapReadyCallback", (byte) 9);
        this.c = lb5Var;
    }
}
