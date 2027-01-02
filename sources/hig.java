// default package

import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class hig extends tcg {
    public final /* synthetic */ byte b = 0;
    public final Object c;

    public hig(kg4 kg4Var) {
        super("com.google.android.gms.maps.internal.ICancelableCallback", (byte) 9);
        this.c = kg4Var;
    }

    @Override // tcg
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        byte b = this.b;
        xig xigVar = null;
        fjh fjhVar = null;
        int i2 = 2;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (i == 1) {
                    IBinder readStrongBinder = parcel.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                        xigVar = queryLocalInterface instanceof xig ? (xig) queryLocalInterface : new pui(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                    }
                    aug.a(parcel);
                    dn6 dn6Var = new dn6(xigVar);
                    HashMap hashMap = ((t35) ((ix4) obj).b).b;
                    if (((s35) hashMap.get(dn6Var)) == null) {
                        hashMap.put(dn6Var, new s35(dn6Var));
                    }
                    parcel2.writeNoException();
                    parcel2.writeInt(1);
                    break;
                }
                break;
            case 1:
                kg4 kg4Var = (kg4) obj;
                if (i == 1) {
                    ((xy6) kg4Var.a).x();
                } else if (i == 2) {
                    ((xy6) kg4Var.a).x();
                }
                parcel2.writeNoException();
                break;
            case 2:
                if (i == 1) {
                    IBinder readStrongBinder2 = parcel.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.maps.internal.IGoogleMapDelegate");
                        fjhVar = queryLocalInterface2 instanceof fjh ? (fjh) queryLocalInterface2 : new fjh(readStrongBinder2, "com.google.android.gms.maps.internal.IGoogleMapDelegate", (byte) 6);
                    }
                    aug.a(parcel);
                    v35 v35Var = (v35) obj;
                    nf3 nf3Var = new nf3(fjhVar);
                    ll2 ll2Var = v35Var.a;
                    dt2 dt2Var = v35Var.b;
                    t35 t35Var = new t35();
                    t35Var.b = new HashMap();
                    t35Var.c = new HashMap();
                    t35Var.a = nf3Var;
                    dt2Var.accept(t35Var);
                    ll2Var.o((ey9) ll2Var.b);
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 3:
                if (i == 1) {
                    lm5 T = xt7.T(parcel.readStrongBinder());
                    aug.a(parcel);
                    ((e42) ((ix4) obj).b).accept((Location) xt7.U(T));
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 4:
                if (i == 1) {
                    ((y32) ((ix4) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 5:
                if (i == 1) {
                    int readInt = parcel.readInt();
                    aug.a(parcel);
                    ml5 ml5Var = (ml5) ((ix4) obj).b;
                    if (readInt != 2) {
                        i2 = 3;
                        if (readInt != 3) {
                            i2 = 1;
                        }
                    }
                    ml5Var.c(i2);
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 6:
                if (i == 1) {
                    ((ce6) ((ix4) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
            default:
                if (i == 1) {
                    ((y32) ((ix4) obj).b).run();
                    parcel2.writeNoException();
                    break;
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hig(ix4 ix4Var) {
        super("com.google.android.gms.maps.internal.IOnMarkerClickListener", (byte) 9);
        this.c = ix4Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hig(ix4 ix4Var, byte b) {
        super("com.google.android.gms.maps.internal.IOnMyLocationChangeListener", (byte) 9);
        this.c = ix4Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hig(ix4 ix4Var, byte b, boolean z) {
        super("com.google.android.gms.maps.internal.IOnCameraIdleListener", (byte) 9);
        this.c = ix4Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hig(ix4 ix4Var, char c) {
        super("com.google.android.gms.maps.internal.IOnMapLoadedCallback", (byte) 9);
        this.c = ix4Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hig(ix4 ix4Var, int i) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveStartedListener", (byte) 9);
        this.c = ix4Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hig(ix4 ix4Var, short s) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveListener", (byte) 9);
        this.c = ix4Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hig(v35 v35Var) {
        super("com.google.android.gms.maps.internal.IOnMapReadyCallback", (byte) 9);
        this.c = v35Var;
    }
}
