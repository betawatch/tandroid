// default package

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class pgd extends ted implements IInterface {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pgd(byte b) {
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

    public void T(Status status, kn7 kn7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void U(sid sidVar);

    public void V(Status status, mn7 mn7Var) {
        throw new UnsupportedOperationException();
    }

    @Override // ted
    public final boolean b(int i, Parcel parcel, Parcel parcel2) {
        switch (this.b) {
            case 0:
                if (i == 1) {
                    Status status = (Status) uhd.a(parcel, Status.CREATOR);
                    kn7 kn7Var = (kn7) uhd.a(parcel, kn7.CREATOR);
                    uhd.d(parcel);
                    T(status, kn7Var);
                    break;
                } else if (i == 2) {
                    Status status2 = (Status) uhd.a(parcel, Status.CREATOR);
                    mn7 mn7Var = (mn7) uhd.a(parcel, mn7.CREATOR);
                    uhd.d(parcel);
                    V(status2, mn7Var);
                    break;
                } else {
                    if (i == 3) {
                        uhd.d(parcel);
                        xad.b();
                    } else if (i == 4) {
                        uhd.d(parcel);
                        xad.b();
                    }
                    break;
                }
            default:
                switch (i) {
                    case 3:
                        uhd.d(parcel);
                        break;
                    case 4:
                        uhd.d(parcel);
                        break;
                    case 6:
                        uhd.d(parcel);
                        break;
                    case 7:
                        uhd.d(parcel);
                        break;
                    case 8:
                        sid sidVar = (sid) uhd.a(parcel, sid.CREATOR);
                        uhd.d(parcel);
                        U(sidVar);
                        break;
                    case 9:
                        uhd.d(parcel);
                        break;
                }
                parcel2.writeNoException();
                break;
        }
        return true;
    }
}
