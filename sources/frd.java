// default package

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class frd extends jpd implements IInterface {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public frd(byte b) {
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

    public void T(Status status, et7 et7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void U(jtd jtdVar);

    public void V(Status status, gt7 gt7Var) {
        throw new UnsupportedOperationException();
    }

    @Override // jpd
    public final boolean b(int i, Parcel parcel, Parcel parcel2) {
        switch (this.b) {
            case 0:
                if (i == 1) {
                    Status status = (Status) lsd.a(parcel, Status.CREATOR);
                    et7 et7Var = (et7) lsd.a(parcel, et7.CREATOR);
                    lsd.d(parcel);
                    T(status, et7Var);
                    break;
                } else if (i == 2) {
                    Status status2 = (Status) lsd.a(parcel, Status.CREATOR);
                    gt7 gt7Var = (gt7) lsd.a(parcel, gt7.CREATOR);
                    lsd.d(parcel);
                    V(status2, gt7Var);
                    break;
                } else {
                    if (i == 3) {
                        lsd.d(parcel);
                        hpd.a();
                    } else if (i == 4) {
                        lsd.d(parcel);
                        hpd.a();
                    }
                    break;
                }
            default:
                switch (i) {
                    case 3:
                        lsd.d(parcel);
                        break;
                    case 4:
                        lsd.d(parcel);
                        break;
                    case 6:
                        lsd.d(parcel);
                        break;
                    case 7:
                        lsd.d(parcel);
                        break;
                    case 8:
                        jtd jtdVar = (jtd) lsd.a(parcel, jtd.CREATOR);
                        lsd.d(parcel);
                        U(jtdVar);
                        break;
                    case 9:
                        lsd.d(parcel);
                        break;
                }
                parcel2.writeNoException();
                break;
        }
        return true;
    }
}
