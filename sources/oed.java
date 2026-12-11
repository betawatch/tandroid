// default package

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class oed extends scd implements IInterface {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oed(byte b) {
        super("com.google.android.gms.common.moduleinstall.internal.IModuleInstallCallbacks", (byte) 1);
        this.b = b;
        switch (b) {
            case 1:
                super("com.google.android.gms.signin.internal.ISignInCallbacks", (byte) 1);
                break;
            default:
                break;
        }
    }

    public void T(Status status, km7 km7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void U(rgd rgdVar);

    public void V(Status status, mm7 mm7Var) {
        throw new UnsupportedOperationException();
    }

    @Override // scd
    public final boolean b(int i, Parcel parcel, Parcel parcel2) {
        switch (this.b) {
            case 0:
                if (i == 1) {
                    Status status = (Status) tfd.a(parcel, Status.CREATOR);
                    km7 km7Var = (km7) tfd.a(parcel, km7.CREATOR);
                    tfd.d(parcel);
                    T(status, km7Var);
                    break;
                } else if (i == 2) {
                    Status status2 = (Status) tfd.a(parcel, Status.CREATOR);
                    mm7 mm7Var = (mm7) tfd.a(parcel, mm7.CREATOR);
                    tfd.d(parcel);
                    V(status2, mm7Var);
                    break;
                } else {
                    if (i == 3) {
                        tfd.d(parcel);
                        t8d.b();
                    } else if (i == 4) {
                        tfd.d(parcel);
                        t8d.b();
                    }
                    break;
                }
            default:
                switch (i) {
                    case 3:
                        tfd.d(parcel);
                        break;
                    case 4:
                        tfd.d(parcel);
                        break;
                    case 6:
                        tfd.d(parcel);
                        break;
                    case 7:
                        tfd.d(parcel);
                        break;
                    case 8:
                        rgd rgdVar = (rgd) tfd.a(parcel, rgd.CREATOR);
                        tfd.d(parcel);
                        U(rgdVar);
                        break;
                    case 9:
                        tfd.d(parcel);
                        break;
                }
                parcel2.writeNoException();
                break;
        }
        return true;
    }
}
